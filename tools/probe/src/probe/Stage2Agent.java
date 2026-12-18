package probe;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.instrument.Instrumentation;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Stage 2: resolve the encrypted literals.
 *
 * calls.tsv (from tools/decompiler/extract_literals.py, keyed by the DECLARED
 * runtime class name):
 *     class <TAB> idx <TAB> K^acc <TAB> saltFieldHint <TAB> indyName <TAB> receiver
 * where K^acc = K_orig ^ C_chain and the decoder argument the original code
 * passes is K_orig ^ (saltField ^ C_chain) = (K^acc) ^ saltFieldValue.
 *
 * Depending on the bootstrap, the decoder returns either an int code unit
 * (length / char / index for buffer-fill sequences) or a whole String.
 *
 * decoded.tsv output:
 *     class <TAB> idx <TAB> K^acc <TAB> code          (numeric result)
 *     class <TAB> idx <TAB> K^acc <TAB> S:<base64>    (String result)
 *     class <TAB> idx <TAB> K^acc <TAB> ERR:<reason>
 */
public final class Stage2Agent {

    private Stage2Agent() { }

    static void start(Instrumentation instrumentation) {
        Thread t = new Thread(() -> run(instrumentation), "grim-stage2");
        t.setDaemon(true);
        t.start();
    }

    private static void run(Instrumentation inst) {
        Class<?> probe = null;
        for (int i = 0; i < 90 && probe == null; i++) {
            sleep(2_000);
            for (Class<?> c : inst.getAllLoadedClasses()) {
                if (c.getName().equals("a.x6")) { probe = c; break; }
            }
        }
        Dump.log("stage2: waited, a.x6=" + (probe != null));
        if (probe != null) {
            try {
                probeKnown(inst);
            } catch (Throwable t) {
                Dump.log("probeKnown error: " + t);
            }
        }
        try {
            loadConsts();
            loadParams();
            Path calls = outDir().resolve("calls.tsv");
            if (!Files.isRegularFile(calls)) {
                Dump.log("stage2: no calls.tsv at " + calls.toAbsolutePath());
                return;
            }
            Map<String, List<String[]>> byClass = readCalls(calls);
            int total = 0;
            for (List<String[]> v : byClass.values()) total += v.size();
            Dump.log("stage2: " + byClass.size() + " classes, " + total + " call sites");

            waitForClasses(inst, byClass.keySet(), probe);

            Files.deleteIfExists(outDir().resolve("decoded.tsv"));
            process(inst, byClass);
            dumpPools(inst);
        } catch (Throwable e) {
            Dump.log("stage2 failed: " + e);
        }
    }

    private static Map<String, List<String[]>> readCalls(Path calls) throws Exception {
        Map<String, List<String[]>> byClass = new LinkedHashMap<>();
        try (BufferedReader r = Files.newBufferedReader(calls, StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] p = line.split("\t", -1);
                if (p.length < 4) continue;
                // launch-probe.ps1 rewrites the carried TSVs with UTF-8 BOM (PS 5.1)
                if (!p[0].isEmpty() && p[0].charAt(0) == '\uFEFF') p[0] = p[0].substring(1);
                byClass.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p);
            }
        }
        return byClass;
    }

    /**
     * The previous version decoded the moment a.x6 appeared: at that point
     * most client classes were not loaded yet (5038/7347 rows skipped as
     * ERR:class). Poll for natural loading, then force-load the rest with
     * initialization (the salt field is only set by the class initializer).
     * Stop early when coverage is stale and every missing class was tried.
     */
    private static void waitForClasses(Instrumentation inst, Set<String> needed, Class<?> anchor) {
        ClassLoader loader = anchor != null ? anchor.getClassLoader() : null;
        if (loader == null) {
            for (Class<?> c : inst.getAllLoadedClasses()) {
                if (c.getName().startsWith("a.")) { loader = c.getClassLoader(); break; }
            }
        }
        Set<String> forceTried = new LinkedHashSet<>();
        Set<String> clientRetried = new LinkedHashSet<>();
        boolean byFailLogged = false;
        int lastCovered = -1;
        int stalePolls = 0;
        for (int poll = 0; poll < 150; poll++) {
            Set<String> loaded = new LinkedHashSet<>();
            for (Class<?> c : inst.getAllLoadedClasses()) loaded.add(c.getName());
            List<String> missing = new ArrayList<>();
            for (String n : needed) if (!loaded.contains(n)) missing.add(n);
            int covered = needed.size() - missing.size();
            if (missing.isEmpty()) {
                Dump.log("stage2: all " + needed.size() + " needed classes loaded");
                return;
            }
            if (covered == lastCovered) stalePolls++; else stalePolls = 0;
            lastCovered = covered;
            boolean shouldForce = poll >= 15 || (stalePolls >= 8 && loader != null);
            if (shouldForce && loader != null) {
                int ok = 0;
                for (String name : missing) {
                    // a.BY's <clinit> creates a TextureTarget: init must run on
                    // the render thread. A failed init poisons the class for the
                    // whole JVM run, so never try it on this agent thread first.
                    if (name.equals("a.BY")) {
                        if (!forceTried.contains(name)) {
                            forceTried.add(name);
                            if (initOnClientThread(name, loader)) ok++;
                        }
                        continue;
                    }
                    if (forceTried.contains(name) && poll % 10 != 0) continue;
                    forceTried.add(name);
                    try {
                        Class.forName(name, true, loader);
                        ok++;
                    } catch (Throwable t) {
                        StringWriter sw = new StringWriter();
                        t.printStackTrace(new PrintWriter(sw));
                        String stack = sw.toString();
                        if (name.equals("a.BY") && !byFailLogged) {
                            byFailLogged = true;
                            Dump.log("stage2: a.BY force-init failed:\n"
                                    + stack.substring(0, Math.min(1200, stack.length())));
                        }
                        // NOTE: a failed <clinit> poisons the class permanently in
                        // this JVM, so a wrong-thread retry cannot recover it.
                        // Render-thread-only classes (a.BY) go straight to
                        // initOnClientThread above instead of landing here.
                    }
                }
                if (ok > 0) {
                    Dump.log("stage2: force-loaded " + ok + " classes (poll " + poll
                            + ", covered " + covered + "/" + needed.size() + ")");
                    sleep(1_000);
                    continue;
                }
            }
            if (stalePolls >= 25 && forceTried.containsAll(missing)) {
                Dump.log("stage2: coverage stuck at " + covered + "/" + needed.size()
                        + ", missing=" + missing + " - proceeding");
                return;
            }
            if (poll % 15 == 0) {
                Dump.log("stage2: waiting for classes, covered " + covered + "/" + needed.size()
                        + " (poll " + poll + ", forceTried " + forceTried.size() + ")");
            }
            sleep(2_000);
        }
        Dump.log("stage2: giving up waiting, proceeding with loaded subset");
    }

    /**
     * Initialize a class on the Minecraft client (render) thread via
     * Minecraft.getInstance().execute(...). Some <clinit>s create render
     * resources (e.g. a.BY -> TextureTarget) and throw
     * "Rendersystem called from wrong thread" on this agent thread; a failed
     * init poisons the class for the whole JVM run, so the retry must happen
     * before any other init attempt of that class... in practice the first
     * wrong-thread failure already poisons it; the useful path is that
     * waitForClasses retries immediately, and classes whose clinit is
     * render-thread-only should be skipped on first failure (see BY note).
     */
    private static boolean initOnClientThread(String name, ClassLoader loader) {
        try {
            Class<?> mc = Class.forName("net.minecraft.client.Minecraft", false, loader);
            Object inst = mc.getMethod("getInstance").invoke(null);
            if (inst == null) {
                Dump.log("stage2: Minecraft instance not ready for " + name);
                return false;
            }
            java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
            Throwable[] err = new Throwable[1];
            Runnable task = () -> {
                try {
                    Class.forName(name, true, loader);
                } catch (Throwable t) {
                    err[0] = t;
                }
                latch.countDown();
            };
            inst.getClass().getMethod("execute", Runnable.class).invoke(inst, task);
            if (!latch.await(30, java.util.concurrent.TimeUnit.SECONDS)) {
                Dump.log("stage2: client-thread init timed out for " + name);
                return false;
            }
            if (err[0] != null) {
                Dump.log("stage2: client-thread init failed for " + name + ": " + err[0]);
                return false;
            }
            Dump.log("stage2: client-thread init OK for " + name);
            return true;
        } catch (Throwable t) {
            Dump.log("stage2: initOnClientThread failed for " + name + ": " + t);
            return false;
        }
    }

    /**
     * Replay the indy call the constructors perform (proven formula, see
     * RECOVERY_NOTES section 3.3): bootstrap a/x6.b(Lookup,"c",(IJ)I) invoked
     * with (19748, K ^ (d ^ C)) returns 8, the length of "Activation".
     */
    private static void probeKnown(Instrumentation inst) throws Throwable {
        Class<?> cls = null;
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (c.getName().equals("a.x6")) { cls = c; break; }
        }
        if (cls == null) { Dump.log("probeKnown: a.x6 not loaded"); return; }

        Method boot = findBootstrap(cls, "b");
        if (boot == null) { Dump.log("probeKnown: bootstrap b not found"); return; }

        Field df = cls.getDeclaredField("d");
        df.setAccessible(true);
        long d = df.getLong(null);
        long var1 = d ^ 24056062252604L;
        Dump.log("probeKnown: d=" + d + " var1=" + var1);

        MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(cls, MethodHandles.lookup());
        MethodType mt = MethodType.methodType(int.class, int.class, long.class);
        CallSite cs = (CallSite) boot.invoke(null, lookup, "c", mt);
        MethodHandle mh = cs.getTarget();
        Dump.log("probeKnown: target type = " + mh.type());

        Object r = mh.invokeWithArguments(19748, 2033635723154250756L ^ var1);
        Dump.log("probeKnown: invoke -> " + r + " (" + r.getClass().getSimpleName() + ")");
    }

    private static Method findBootstrap(Class<?> cls, String name) {
        for (Method m : cls.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (m.getName().equals(name) && p.length == 3
                    && p[0] == MethodHandles.Lookup.class && p[2] == MethodType.class) {
                m.setAccessible(true);
                return m;
            }
        }
        return null;
    }

    static Path outDir() {
        return Paths.get(System.getProperty("grim.probe.out", "run/probe-out"));
    }

    private static void process(Instrumentation inst, Map<String, List<String[]>> byClass) {
        Map<String, Class<?>> loaded = new HashMap<>();
        for (Class<?> c : inst.getAllLoadedClasses()) loaded.put(c.getName(), c);

        StringBuilder sb = new StringBuilder();
        int ok = 0, fail = 0, skipped = 0;
        for (Map.Entry<String, List<String[]>> e : byClass.entrySet()) {
            String clsName = e.getKey();
            Class<?> cls = loaded.get(clsName);
            Resolver res = null;
            if (cls != null) {
                try {
                    res = Resolver.forClass(cls, e.getValue());
                } catch (Throwable t) {
                    Dump.log("stage2: resolver of " + clsName + " failed: " + t);
                }
            }
            for (String[] row : e.getValue()) {
                int idx = Integer.parseInt(row[1]);
                long k = Long.parseLong(row[2]);
                String got;
                if (res == null) {
                    got = cls == null ? "ERR:class" : "ERR:boot";
                    skipped++;
                } else {
                    try {
                        got = res.decode(row, idx, k);
                        ok++;
                    } catch (Throwable t) {
                        got = "ERR:invoke";
                        fail++;
                    }
                }
                sb.append(clsName).append('\t').append(idx).append('\t').append(k)
                        .append('\t').append(got).append('\n');
            }
            if (sb.length() > 1_000_000) flush(sb);
        }
        flush(sb);
        Dump.log("stage2: ok=" + ok + " fail=" + fail + " skipped=" + skipped);
    }

    /**
     * Dump encrypted pools (String[] / long[] statics) for machinery classes
     * listed in -Dgrim.pools.classes=a.Qa,a.BY,... to pools.tsv:
     *   class <TAB> field <TAB> index <TAB> base64(bytes)   for String[]
     *   class <TAB> field <TAB> index <TAB> decimal long   for long[]
     * Used to verify the offline Python decoder model against JVM results.
     */
    private static void dumpPools(Instrumentation inst) {
        Set<String> names = new LinkedHashSet<>();
        Path targetsFile = outDir().resolve("pool_targets.txt");
        try {
            if (Files.isRegularFile(targetsFile)) {
                for (String line : Files.readAllLines(targetsFile, StandardCharsets.UTF_8)) {
                    String s = line.split("\t")[0].trim();
                    if (!s.isEmpty()) names.add(s);
                }
            }
        } catch (Exception e) {
            Dump.log("stage2: pool_targets read failed: " + e);
        }
        if (names.isEmpty()) {
            String wanted = System.getProperty("grim.pools.classes", "a.Qa,a.BY,a.iI,a.X6,a.x6");
            for (String s : wanted.split(",")) if (!s.isBlank()) names.add(s.trim());
        }
        Dump.log("stage2: pool dump targets=" + names.size());
        Map<String, Class<?>> loaded = new HashMap<>();
        for (Class<?> c : inst.getAllLoadedClasses()) loaded.put(c.getName(), c);
        StringBuilder sb = new StringBuilder();
        // Dump EVERY loaded copy (same binary name can exist under several
        // loaders with different pool state); tag = name@loaderIdentity.
        List<Class<?>> copies = new ArrayList<>();
        for (Class<?> c : inst.getAllLoadedClasses()) {
            if (names.contains(c.getName())) copies.add(c);
        }
        for (Class<?> cls0 : copies) {
            String name = cls0.getName() + "@"
                    + Integer.toHexString(System.identityHashCode(cls0.getClassLoader()));
            Class<?> cls = cls0;
            for (Field f : cls.getDeclaredFields()) {
                if (!java.lang.reflect.Modifier.isStatic(f.getModifiers())) continue;
                Class<?> ft = f.getType();
                f.setAccessible(true);
                if (ft == long.class || ft == int.class) {
                    try {
                        long v = ft == long.class ? f.getLong(null) : f.getInt(null);
                        sb.append(name).append('\t').append(f.getName()).append('\t')
                                .append(-1).append('\t').append(v).append('\n');
                    } catch (Throwable ignored) { }
                    continue;
                }
                if (!ft.isArray()) continue;
                try {
                    Object arr = f.get(null);
                    if (arr == null) continue;
                    int n = java.lang.reflect.Array.getLength(arr);
                    sb.append(name).append('\t').append(f.getName()).append('\t')
                            .append(-2).append('\t').append(n).append('\n');
                    if (ft == String[].class) {
                        for (int i = 0; i < n; i++) {
                            Object el = java.lang.reflect.Array.get(arr, i);
                            if (el == null) continue;
                            String b64 = Base64.getEncoder().encodeToString(
                                    ((String) el).getBytes(StandardCharsets.ISO_8859_1));
                            sb.append(name).append('\t').append(f.getName()).append('\t')
                                    .append(i).append('\t').append(b64).append('\n');
                        }
                    } else if (ft == long[].class) {
                        for (int i = 0; i < n; i++) {
                            long v = java.lang.reflect.Array.getLong(arr, i);
                            sb.append(name).append('\t').append(f.getName()).append('\t')
                                    .append(i).append('\t').append(v).append('\n');
                        }
                    } else if (ft == Object[].class) {
                        for (int i = 0; i < n; i++) {
                            Object el = java.lang.reflect.Array.get(arr, i);
                            if (el instanceof String s) {
                                String b64 = Base64.getEncoder().encodeToString(
                                        s.getBytes(StandardCharsets.ISO_8859_1));
                                sb.append(name).append('\t').append(f.getName()).append('\t')
                                        .append(i).append('\t').append(b64).append('\n');
                            }
                        }
                    }
                } catch (Throwable t) {
                    Dump.log("stage2: pool dump failed " + name + "." + f.getName() + ": " + t);
                }
                // (loop continues over fields)
            }
            Dump.log("stage2: pool dump done for " + name);
        }
        try {
            Files.writeString(outDir().resolve("pools.tsv"), sb.toString(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (Exception e) {
            Dump.log("stage2: pools write failed: " + e);
        }
    }

    private static void flush(StringBuilder sb) {
        if (sb.length() == 0) return;
        String s = sb.toString();
        sb.setLength(0);
        try {
            Files.writeString(outDir().resolve("decoded.tsv"), s, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception ex) {
            Dump.log("stage2 flush failed: " + ex);
        }
    }

    private static boolean plausibleResult(Object v) {
        if (v instanceof Number n) {
            long c = n.longValue();
            return c >= 0 && c <= 0x2FFFF;
        }
        if (v instanceof String s) {
            if (s.isEmpty() || s.length() > 100000) return false;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (ch == 0) return false;
            }
            return true;
        }
        if (v instanceof Character) return true;
        if (v instanceof Boolean) return true;
        return false;
    }

    /** Per-class decoder handles: one per indy name, salt resolved by scoring. */
    private static final class Resolver {
        final Class<?> cls;
        final Map<String, MethodHandle> handles = new HashMap<>();
        /** (indy + hint) -> chosen handle + field, decided once by scoring */
        final Map<String, MethodHandle> handleByKey = new HashMap<>();
        final Map<String, String> fieldByKey = new HashMap<>();
        /** (indy + hint) -> constant mask, for constructor-param patterns where
         *  the effective salt is a pure XOR of caller constants (no field). */
        final Map<String, Long> maskByKey = new HashMap<>();
        final Map<String, Long> salts = new HashMap<>();

        private Resolver(Class<?> cls) { this.cls = cls; }

        private static String indyOf(String[] row) {
            return row.length > 4 && !row[4].isEmpty() ? row[4] : "c";
        }

        private static String keyOf(String[] row) {
            return indyOf(row) + "\u0001" + row[3];
        }

        static Resolver forClass(Class<?> cls, List<String[]> rows) throws Exception {
            Resolver r = new Resolver(cls);
            List<Method> boots = new ArrayList<>();
            for (Method m : cls.getDeclaredMethods()) {
                Class<?>[] p = m.getParameterTypes();
                if (p.length == 3 && p[0] == MethodHandles.Lookup.class
                        && p[1] == String.class && p[2] == MethodType.class
                        && CallSite.class.isAssignableFrom(m.getReturnType())) {
                    m.setAccessible(true);
                    boots.add(m);
                }
            }
            if (boots.isEmpty()) return null;

            MethodType[] mts = {
                MethodType.methodType(int.class, int.class, long.class),
                MethodType.methodType(String.class, int.class, long.class),
                MethodType.methodType(long.class, int.class, long.class),
                MethodType.methodType(Object.class, int.class, long.class),
            };
            MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(cls, MethodHandles.lookup());

            // group sample rows by (indy, hint)
            Map<String, List<String[]>> groups = new LinkedHashMap<>();
            for (String[] row : rows) groups.computeIfAbsent(keyOf(row), k -> new ArrayList<>()).add(row);

            for (Map.Entry<String, List<String[]>> g : groups.entrySet()) {
                String key = g.getKey();
                String indy = indyOf(g.getValue().get(0));
                List<String[]> sample = g.getValue().subList(0, Math.min(20, g.getValue().size()));
                MethodHandle cached = r.handles.get(indy);
                MethodHandle bestHandle = cached;
                String bestField = null;
                int bestScore = -1;

                List<MethodHandle> candidates = new ArrayList<>();
                if (cached != null) candidates.add(cached);
                for (Method boot : boots) {
                    for (MethodType mt : mts) {
                        try {
                            CallSite cs = (CallSite) boot.invoke(null, lookup, indy, mt);
                            candidates.add(cs.getTarget());
                        } catch (Throwable ignored) { }
                    }
                }
                Set<String> fieldCandidates = new LinkedHashSet<>();
                fieldCandidates.add(g.getValue().get(0)[3]);
                fieldCandidates.addAll(r.numericFields());

                for (MethodHandle mh : candidates) {
                    for (String fc : fieldCandidates) {
                        int score = r.scoreWith(mh, fc, sample);
                        if (score > bestScore) {
                            bestScore = score;
                            bestHandle = mh;
                            bestField = fc;
                        }
                    }
                    if (bestScore == sample.size() && !sample.isEmpty()) break;
                }
                if (bestHandle != null && bestField != null) {
                    r.handles.put(indy, bestHandle);
                    r.handleByKey.put(key, bestHandle);
                    r.fieldByKey.put(key, bestField);
                }
                // Constructor-param pattern: var = field ^ var (in-place) with the
                // caller passing field ^ C1 ^ C2 ... leaves a pure constant mask.
                // Neither field scoring nor the hint can express it; brute-force
                // XOR masks from this class's own constants (singles + pairs).
                if (bestScore <= 0 && bestHandle != null) {
                    java.util.Set<Long> cs = CONSTS.get(cls.getName());
                    if (cs != null && !cs.isEmpty()) {
                        List<Long> carr = new ArrayList<>(cs);
                        List<Long> masks = new ArrayList<>();
                        masks.addAll(carr);
                        int lim = Math.min(carr.size(), 48);
                        for (int a = 0; a < lim; a++) {
                            for (int b = a + 1; b < lim; b++) masks.add(carr.get(a) ^ carr.get(b));
                        }
                        long bestMask = 0;
                        int bestMaskScore = 0;
                        for (long mask : masks) {
                            int s = 0;
                            for (String[] row : sample) {
                                try {
                                    Object v = bestHandle.invokeWithArguments(
                                            Integer.parseInt(row[1]),
                                            Long.parseLong(row[2]) ^ mask);
                                    if (plausibleResult(v)) s++;
                                } catch (Throwable ignored) { }
                            }
                            if (s > bestMaskScore) {
                                bestMaskScore = s;
                                bestMask = mask;
                                if (s == sample.size()) break;
                            }
                        }
                        if (bestMaskScore > 0) {
                            r.maskByKey.put(key, bestMask);
                            Dump.log("stage2: mask found for " + cls.getName() + " " + key
                                    + " score " + bestMaskScore + "/" + sample.size());
                        }
                    }
                }
                // Captured-parameter masks: values observed at runtime by the
                // capture agent (run/capture-out/params.tsv). For native-called
                // constructors the effective mask is param ^ salt(field) (the
                // in-place `var = field ^ var` cancels the field the caller
                // folded in), or the param itself when already folded.
                // Phase A tries every candidate handle with masks derived from
                // the group's hint field (the field-scoring winner above is
                // arbitrary when all scores are 0, so bestHandle alone misses).
                // Phase B falls back to all salts x params on the best handle.
                if (!r.maskByKey.containsKey(key) && bestHandle != null) {
                    java.util.Set<Long> pset = PARAMS.get(cls.getName());
                    if (pset != null && !pset.isEmpty()) {
                        String hint = g.getValue().get(0)[3];
                        List<Long> saltsList = new ArrayList<>();
                        for (String f : r.numericFields()) {
                            try { saltsList.add(r.salt(f)); } catch (Throwable ignored) { }
                        }
                        Long hintSalt = null;
                        try { hintSalt = r.salt(hint); } catch (Throwable ignored) { }
                        long bestMask = 0;
                        int bestMaskScore = 0;
                        MethodHandle bestMaskHandle = null;
                        int tried = 0;
                        // Phase A: all handles x {P, P^hintSalt}
                        phaseA:
                        for (MethodHandle mh : candidates) {
                            for (long p : pset) {
                                for (int variant = 0; variant < 2; variant++) {
                                    if (variant == 1 && hintSalt == null) continue;
                                    long mask = variant == 0 ? p : p ^ hintSalt;
                                    int s = 0;
                                    for (String[] row : sample) {
                                        try {
                                            Object v = mh.invokeWithArguments(
                                                    Integer.parseInt(row[1]),
                                                    Long.parseLong(row[2]) ^ mask);
                                            if (plausibleResult(v)) s++;
                                        } catch (Throwable ignored) { }
                                    }
                                    tried++;
                                    if (s > bestMaskScore) {
                                        bestMaskScore = s;
                                        bestMask = mask;
                                        bestMaskHandle = mh;
                                        if (s == sample.size()) break phaseA;
                                    }
                                    if (tried > 3000) break phaseA;
                                }
                            }
                        }
                        // Phase B: best handle x all salts
                        if (bestMaskScore < sample.size()) {
                            outerB:
                            for (long p : pset) {
                                for (int variant = 0; variant <= saltsList.size(); variant++) {
                                    long mask = variant == 0 ? p : p ^ saltsList.get(variant - 1);
                                    int s = 0;
                                    for (String[] row : sample) {
                                        try {
                                            Object v = bestHandle.invokeWithArguments(
                                                    Integer.parseInt(row[1]),
                                                    Long.parseLong(row[2]) ^ mask);
                                            if (plausibleResult(v)) s++;
                                        } catch (Throwable ignored) { }
                                    }
                                    tried++;
                                    if (s > bestMaskScore) {
                                        bestMaskScore = s;
                                        bestMask = mask;
                                        bestMaskHandle = bestHandle;
                                        if (s == sample.size()) break outerB;
                                    }
                                    if (tried > 6000) break outerB;
                                }
                            }
                        }
                        if (bestMaskScore == sample.size()
                                || (bestMaskScore >= 3 && bestMaskScore * 2 >= sample.size())) {
                            r.maskByKey.put(key, bestMask);
                            if (bestMaskHandle != null) {
                                r.handleByKey.put(key, bestMaskHandle);
                                r.handles.put(indy, bestMaskHandle);
                            }
                            Dump.log("stage2: capture-mask for " + cls.getName() + " " + key
                                    + " score " + bestMaskScore + "/" + sample.size()
                                    + " mask=" + bestMask);
                        }
                    }
                }
            }
            return r.handles.isEmpty() ? null : r;
        }

        /** Pure scoring: no caching side effects. */
        private int scoreWith(MethodHandle mh, String field, List<String[]> sample) {
            long salt;
            try {
                salt = readSalt(field);
            } catch (Throwable t) {
                return -1;
            }
            int score = 0;
            for (String[] row : sample) {
                try {
                    Object v = mh.invokeWithArguments(Integer.parseInt(row[1]),
                            Long.parseLong(row[2]) ^ salt);
                    if (plausibleResult(v)) score++;
                } catch (Throwable ignored) { }
            }
            return score;
        }

        String decode(String[] row, int idx, long k) throws Throwable {
            String key = keyOf(row);
            MethodHandle mh = handleByKey.get(key);
            if (mh == null) mh = handles.get(indyOf(row));
            if (mh == null) throw new IllegalStateException("no handle for " + key);
            Long mask = maskByKey.get(key);
            Object v;
            if (mask != null) {
                v = mh.invokeWithArguments(idx, k ^ mask.longValue());
            } else {
                String field = fieldByKey.get(key);
                if (field == null) throw new NoSuchFieldException(key);
                v = mh.invokeWithArguments(idx, k ^ salt(field));
            }
            if (v instanceof Number n) return Long.toString(n.longValue());
            if (v instanceof Character ch) return Integer.toString(ch);
            if (v instanceof Boolean b) return b ? "1" : "0";
            if (v instanceof String s) {
                return "S:" + Base64.getEncoder().encodeToString(s.getBytes(StandardCharsets.UTF_8));
            }
            throw new IllegalStateException("unsupported decoder result: " + v);
        }

        List<String> numericFields() {
            List<String> out = new ArrayList<>();
            for (Field f : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers())) continue;
                if (f.getType() == long.class || f.getType() == int.class) out.add(f.getName());
            }
            return out;
        }

        long salt(String field) throws Exception {
            Long v = salts.get(field);
            if (v == null) {
                v = readSalt(field);
                salts.put(field, v);
            }
            return v;
        }

        private long readSalt(String field) throws Exception {
            Field f = cls.getDeclaredField(field);
            if (!Modifier.isStatic(f.getModifiers())
                    || (f.getType() != long.class && f.getType() != int.class)) {
                throw new NoSuchFieldException(field + " is " + f.getType().getSimpleName());
            }
            f.setAccessible(true);
            return f.getType() == long.class ? f.getLong(null) : (long) f.getInt(null);
        }
    }

    /** class -> distinct per-method constants C, loaded from literals.tsv. */
    private static final Map<String, Set<Long>> CONSTS = new HashMap<>();

    /** dotted class -> distinct long param values captured at runtime (params.tsv). */
    private static final Map<String, Set<Long>> PARAMS = new HashMap<>();

    private static void loadParams() throws Exception {
        Path p = outDir().resolve("params.tsv");
        if (!Files.isRegularFile(p)) {
            Dump.log("stage2: no params.tsv at " + p.toAbsolutePath());
            return;
        }
        int n = 0;
        try (BufferedReader r = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] s = line.split("\t");
                if (s.length < 5) continue;
                String dotted = s[0].replace('/', '.');
                PARAMS.computeIfAbsent(dotted, _k -> new LinkedHashSet<>())
                      .add(Long.parseLong(s[4]));
                n++;
            }
        }
        Dump.log("stage2: loaded " + n + " captured params over " + PARAMS.size() + " classes");
    }

    private static void loadConsts() throws Exception {
        Path p = outDir().resolve("literals.tsv");
        if (!Files.isRegularFile(p)) {
            Dump.log("stage2: no literals.tsv at " + p.toAbsolutePath());
            return;
        }
        int n = 0;
        try (BufferedReader r = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] s = line.split("\t");
                if (s.length < 4) continue;
                CONSTS.computeIfAbsent(s[0], _k -> new LinkedHashSet<>())
                      .add(Long.parseLong(s[3]));
                n++;
            }
        }
        Dump.log("stage2: loaded " + n + " constants over " + CONSTS.size() + " classes");
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
