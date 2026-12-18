package probe;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;

/**
 * Stage 2b: watch the same static string fields across many sweeps.
 *
 * If a field is really decrypted lazily, its value must change from cipher
 * bytes into readable text at some point during startup.  Recording every
 * transition is direct evidence, and it also captures the decrypted value
 * even when our timing guesses are wrong — we just have to keep watching.
 */
public final class MutationWatcher {

    private static final Map<String, String> LAST = new java.util.concurrent.ConcurrentHashMap<>();

    private MutationWatcher() { }

    static void observe(Class<?> type) {
        if (type == null) return;
        String owner = type.getName();
        if (!owner.startsWith("a.")) return;

        for (Field f : type.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers())) continue;
            f.setAccessible(true);
            Object v;
            try {
                v = f.get(null);
            } catch (Throwable ignored) {
                continue;
            }
            walk(owner, f.getName(), v, 0);
        }
    }

    private static void walk(String owner, String key, Object v, int depth) {
        if (v == null || depth > 3) return;

        if (v instanceof CharSequence cs) {
            String s = cs.toString();
            if (s.isEmpty() || s.length() > 4096) return;
            String prev = LAST.get(owner + "#" + key);
            if (prev == null) {
                LAST.put(owner + "#" + key, s);
                return;
            }
            if (!prev.equals(s) && !s.equals(redact(prev))) {
                // A transition: log both sides so we can confirm the direction.
                Dump.line("mutations.tsv",
                        owner + "\t" + key + "\t" + escape(prev) + "\t" + escape(s));
                LAST.put(owner + "#" + key, s);
            }
            return;
        }

        if (v instanceof Map<?, ?> m) {
            int i = 0;
            for (Map.Entry<?, ?> e : m.entrySet()) {
                if (i++ > 2048) break;
                walk(owner, key + "{" + e.getKey() + "}", e.getValue(), depth + 1);
            }
            return;
        }
        if (v.getClass().isArray()) {
            int n = Array.getLength(v);
            if (n > 4096) return;
            for (int i = 0; i < n; i++) {
                try {
                    walk(owner, key + "[" + i + "]", Array.get(v, i), depth + 1);
                } catch (Throwable ignored) { }
            }
        }
    }

    /** Guard against rewriting when only the marker differs. */
    private static String redact(String s) {
        return s;
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\t", "\\t")
                .replace("\r", "\\r").replace("\n", "\\n");
    }
}
