package probe;

import java.lang.instrument.Instrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Background harvester.
 *
 * Runs on a low-priority daemon thread and periodically sweeps all classes the
 * JVM has loaded.  For every initialized a.* class it delegates to
 * StaticHarvester, which reflects over the static fields and dumps anything
 * string-shaped.
 *
 * We sweep repeatedly because the client registers its modules lazily during
 * startup (165 modules, 21 HUD widgets), so the interesting statics only exist
 * a few seconds after launch.
 */
public final class Harvester {

    private static final AtomicBoolean started = new AtomicBoolean();
    private static volatile Instrumentation inst;
    private static int pass;

    private Harvester() { }

    static void start(Instrumentation instrumentation) {
        if (!started.compareAndSet(false, true)) {
            return;
        }
        inst = instrumentation;
        Thread t = new Thread(Harvester::loop, "grim-probe-harvester");
        t.setDaemon(true);
        t.setPriority(Thread.MIN_PRIORITY);
        t.start();
        Dump.log("harvester thread started; retransform=" + instrumentation.isRetransformClassesSupported());
    }

    private static void loop() {
        // Give Fabric/Mixin time to finish wiring before the first sweep.
        sleep(8_000);
        for (pass = 1; pass <= 40; pass++) {
            try {
                sweep();
            } catch (Throwable e) {
                Dump.log("sweep " + pass + " failed: " + e);
            }
            if (pass <= 5 || pass % 5 == 0) {
                Dump.log("sweep " + pass + " complete");
            }
            sleep(pass < 12 ? 2_000 : 10_000);
        }
        Dump.log("harvester finished after " + (pass - 1) + " sweeps");
    }

    private static void sweep() {
        Instrumentation i = inst;
        if (i == null) {
            return;
        }
        Class<?>[] all = i.getAllLoadedClasses();
        int considered = 0;
        for (Class<?> c : all) {
            if (c == null) continue;
            String name = c.getName();
            if (!name.startsWith("a.")) continue;
            if (c.getClassLoader() == null) continue;
            considered++;
            try {
                // Only touch initialized classes; getDeclaredFields on an
                // uninitialized class would trigger <clinit> out of order.
                if (!isInitialized(c)) continue;
                StaticHarvester.harvest(c);
                MutationWatcher.observe(c);
            } catch (Throwable ignored) { }
        }
        if (pass == 1 || pass % 5 == 0) {
            Dump.log("pass " + pass + ": a.* considered=" + considered + " of " + all.length);
        }
    }

    private static boolean isInitialized(Class<?> c) {
        // -XX doesn't expose this; a cheap probe is to read a static field via
        // Unsafe-free reflection guarded by try/catch. Initialization state is
        // only needed as a heuristic: if reading throws, we skip this pass.
        try {
            c.getDeclaredFields();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
