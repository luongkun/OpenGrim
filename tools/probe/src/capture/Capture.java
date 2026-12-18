package capture;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

/**
 * Registry sink for captured long-parameter values.
 * Line format: internalClass <TAB> methodName <TAB> descriptor <TAB> paramOrdinal <TAB> value
 * paramOrdinal counts long parameters only (0-based, in declaration order).
 */
public final class Capture {

    private static final Set<String> seen = new HashSet<>();
    private static BufferedWriter out;
    private static int written = 0;

    private Capture() { }

    static void init(Path outDir) {
        try {
            Files.createDirectories(outDir);
            out = new BufferedWriter(new FileWriter(outDir.resolve("params.tsv").toFile()));
            System.err.println("[grim-capture] writing " + outDir.resolve("params.tsv"));
        } catch (Exception e) {
            System.err.println("[grim-capture] init failed: " + e);
        }
    }

    private static synchronized void ensureInit() {
        if (out != null) return;
        Path outDir = Paths.get(System.getProperty("grim.capture.out", "run/capture-out"));
        init(outDir);
    }

    public static synchronized void record(String cls, String method, String desc, int ordinal, long value) {
        ensureInit();
        String key = cls + '' + method + '' + desc + '' + ordinal + '' + value;
        if (!seen.add(key)) return;
        try {
            if (out != null) {
                out.write(cls);
                out.write('\t');
                out.write(method);
                out.write('\t');
                out.write(desc);
                out.write('\t');
                out.write(Integer.toString(ordinal));
                out.write('\t');
                out.write(Long.toString(value));
                out.write('\n');
                out.flush();
                written++;
            }
        } catch (Exception e) {
            System.err.println("[grim-capture] write failed: " + e);
        }
    }

    static int written() {
        return written;
    }
}
