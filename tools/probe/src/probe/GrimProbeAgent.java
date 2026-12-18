package probe;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Stage 1 probe entry point.
 *
 * Two independent captures, both read-only:
 *
 *  (1) CLASS DUMP — a ClassFileTransformer records the bytes of every a.* class
 *      exactly as the JVM is about to define them.  Because we are a -javaagent
 *      running at premain (ahead of BundledRecovery's preLaunch), this catches
 *      essentially the whole client.  These .class files are the real substrate
 *      for source recovery: they still carry the encrypted literal pool, but all
 *      types/members/control flow are intact and decompilable.
 *
 *  (2) STATIC HARVEST — after startup, sweep initialized a.* classes and dump
 *      whatever string-shaped statics they now hold.  This recovers the plaintext
 *      that the DES/PRNG decoder resolved during <clinit>.
 */
public final class GrimProbeAgent {

    private static final AtomicInteger dumped = new AtomicInteger();

    public static void premain(String args, Instrumentation inst) {
        Dump.start();
        boolean dumpClasses = args == null || !args.contains("nostatic");
        Dump.log("premain; jvm=" + System.getProperty("java.version") + "; args='" + args + "'");
        Dump.log("output dir = " + Dump.out());

        inst.addTransformer(new ClassFileTransformer() {
            @Override
            public byte[] transform(ClassLoader loader, String className, Class<?> cbr,
                                    ProtectionDomain pd, byte[] buffer) {
                if (buffer == null || className == null) {
                    return null;
                }
                // a.* is the client; native.* is the J2CC bridge; the handful of
                // root glue classes are already on disk except the recovered ones.
                if (className.startsWith("a/")
                        || className.startsWith("native/")
                        || className.startsWith("recovery/")
                        || className.equals("NativeBootstrap")
                        || className.equals("BundledRecovery")
                        || className.equals("RecoveryEntry")) {
                    String saved = className.replace('/', '.');
                    Dump.recordClass(saved.replace('.', '/'), buffer);
                    dumped.incrementAndGet();
                }
                return null; // never modify
            }
        }, false);

        Harvester.start(inst);

        if (args != null && args.contains("stage2")) {
            Stage2Agent.start(inst);
        }
    }

    static int dumpedCount() {
        return dumped.get();
    }

    private GrimProbeAgent() { }
}
