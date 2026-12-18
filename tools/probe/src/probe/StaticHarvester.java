package probe;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Every class that calls native/Loader.initClass is a J2CC obfuscated class.
 * After its <clinit> has run, its static fields hold the *resolved* string
 * arrays / maps.  We walk those statics and dump anything string-like.
 *
 * We deliberately keep the (field name -> value) association so the harness can
 * reconstruct which array slot feeds which setting.
 */
public final class StaticHarvester {

    /** Deduplicate across sweeps: the same static is revisited every pass. */
    private static final java.util.Set<String> EMITTED =
            java.util.concurrent.ConcurrentHashMap.newKeySet();

    private StaticHarvester() { }

    /** Called after a target class finished initializing. */
    public static void harvest(Class<?> type) {
        if (type == null || type.getClassLoader() == null) {
            return;
        }
        String name = type.getName();
        if (!name.startsWith("a.")) {
            return; // only J2CC client classes
        }
        Field[] fields = type.getDeclaredFields();
        Map<String, String> rows = new LinkedHashMap<>();
        for (Field f : fields) {
            if (!Modifier.isStatic(f.getModifiers())) {
                continue;
            }
            f.setAccessible(true);
            Object value;
            try {
                value = f.get(null);
            } catch (Throwable ignored) {
                continue;
            }
            flatten(name, f.getName(), value, rows, 0);
        }
        if (!rows.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> e : rows.entrySet()) {
                String row = name + '\t' + e.getKey() + '\t' + escape(e.getValue());
                if (!EMITTED.add(row)) {
                    continue;
                }
                sb.append(row).append('\n');
            }
            if (sb.length() > 0) {
                Dump.line("statics.tsv", sb.toString().stripTrailing());
            }
        }
    }

    private static void flatten(String owner, String field, Object value, Map<String, String> out, int depth) {
        if (value == null || depth > 6) {
            return;
        }
        // Stage 2 needs the per-class static salt (a `long`), which the string
        // filter below would have dropped.
        if (depth == 0 && value instanceof Long l) {
            out.put(owner + "." + field, "L" + l);
            return;
        }
        if (value instanceof String s) {
            if (!s.isEmpty() && isMostlyText(s)) {
                out.put(owner + "." + field, s);
            }
            return;
        }
        Class<?> c = value.getClass();
        if (c.isArray()) {
            int n = java.lang.reflect.Array.getLength(value);
            if (n > 4096) {
                return;
            }
            for (int i = 0; i < n; i++) {
                try {
                    flatten(owner, field + "[" + i + "]", java.lang.reflect.Array.get(value, i), out, depth + 1);
                } catch (Throwable ignored) { }
            }
            return;
        }
        if (value instanceof Map<?, ?> m) {
            int i = 0;
            for (Map.Entry<?, ?> e : m.entrySet()) {
                if (i++ > 2048) break;
                flatten(owner, field + "{" + e.getKey() + "}", e.getValue(), out, depth + 1);
            }
            return;
        }
        if (value instanceof Iterable<?> it) {
            int i = 0;
            for (Object o : it) {
                if (i++ > 2048) break;
                flatten(owner, field + "(" + i + ")", o, out, depth + 1);
            }
        }
    }

    static boolean isMostlyText(String s) {
        if (s.length() > 4096) {
            return false;
        }
        int printable = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 0x20 && ch != 0x7f) {
                printable++;
            }
        }
        return printable * 10 >= s.length() * 9;
    }

    static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\r", "\\r")
                .replace("\n", "\\n");
    }
}
