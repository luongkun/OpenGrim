package probe;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Dump sink.  Everything is written under the game directory (run/probe-out/),
 * never into the payload jar.
 */
public final class Dump {

    private static final Path OUT = Paths.get(System.getProperty("grim.probe.out",
            System.getProperty("fabric.gameDir", ".") + "/probe-out")).toAbsolutePath();

    private static final ConcurrentHashMap<String, AtomicLong> seen = new ConcurrentHashMap<>();
    private static OutputStream classesOut;

    private Dump() { }

    static Path out() {
        return OUT;
    }

    static synchronized void start() {
        try {
            Files.createDirectories(OUT);
            Path classesDir = OUT.resolve("classes");
            Files.createDirectories(classesDir);
            System.err.println("[grim-probe] output dir = " + OUT);
        } catch (IOException e) {
            System.err.println("[grim-probe] cannot create output dir: " + e);
        }
    }

    /**
     * Persist raw classfile bytes exactly as the JVM is about to define them.
     * These are the *transformed* bytes, which is what we want: after J2CC and
     * Fabric Mixin have run, the constant pool still holds the encrypted longs,
     * but the class now has real (de-obfuscated) Minecraft references where the
     * recovered hooks applied.
     */
    static void recordClass(String internalName, byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return;
        }
        AtomicLong count = seen.computeIfAbsent(internalName, k -> new AtomicLong());
        if (count.getAndIncrement() != 0) {
            return; // only first definition
        }
        try {
            Path target = OUT.resolve("classes").resolve(internalName + ".class");
            Files.createDirectories(target.getParent());
            Files.write(target, bytes);
        } catch (IOException e) {
            System.err.println("[grim-probe] write failed for " + internalName + ": " + e);
        }
    }

    static synchronized void line(String file, String text) {
        try {
            Path target = OUT.resolve(file);
            Files.createDirectories(target.getParent());
            Files.write(target, (text + "\n").getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("[grim-probe] log failed: " + e);
        }
    }

    static void log(String msg) {
        System.err.println("[grim-probe] " + msg);
        line("probe.log", msg);
    }
}
