package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/NR
public class NR {

    private int i; // I
    private Object w; // Ljava/lang/Object;
    private boolean r; // Z
    private boolean F; // Z
    private boolean U; // Z
    private int N; // I
    private long K; // J
    private Priority s; // La/Priority;
    private static int p; // I
    private static long a; // J
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public NR(Object arg0, int arg1, long arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d474260  ((Z)La/NR;)
    // lift confidence: high
    public NR j(boolean arg0) {
            return self.r = arg0;
    }

    // native EA: 0x46ef3d474360  ((Z)La/NR;)
    // lift confidence: high
    public NR v(boolean arg0) {
            return self.F = arg0;
    }

    // native EA: 0x46ef3d474460  ((Z)La/NR;)
    // lift confidence: high
    public NR w(boolean arg0) {
            return self.U = arg0;
    }

    // native EA: 0x46ef3d474560  ((I)La/NR;)
    // lift confidence: high
    public NR H(int arg0) {
            return self.N = arg0;
    }

    // native EA: 0x46ef3d474660  ((J)La/NR;)
    // lift confidence: high
    public NR R(long arg0) {
            return self.K = arg0;
    }

    // native EA: 0x46ef3d474760  (()La/NR;)
    // lift confidence: high
    public NR M() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v22;
            long v25;
            long v27;
            long v34;
            long v42;
            long v52;
            long v54;
            long v60;
            Object[] v64 = new Object[10];

        if (((int)(NativeSupport.raw(73386, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v42[0] = Integer.TYPE;
            v42[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v25;
            v54[1] = "o";
            v54[2] = v52;
            v60 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.longValue();
        self.K = v22;
    }

    // native EA: 0x46ef3d4752f0  ((La/Priority;)La/NR;)
    // lift confidence: high
    public NR O(Priority arg0) {
            return self.s = arg0;
    }

    // native EA: 0x46ef3d4753f0  (()La/CFG;)
    // lift confidence: low
    public CFG d() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v52;
            long v54;
            long v61;
            long v69;
            long v81;
            long v83;
            long v89;
            long v91;
            long v95;
            long v100;
            long v101;
            long v106;
            long v108;
            long v115;
            long v123;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v143;
            long v153;
            long v155;
            long v162;
            long v170;
            long v175;
            long v178;
            long v180;
            long v186;
            long v189;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            long v208;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v234;
            long v235;
            long v239;
            long v244;
            long v245;
            long v249;
            long v250;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v284;
            long v286;
            long v289;
            long v295;
            long v299;
            long v306;
            long v307;
            long v308;
            long v309;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v318;

        v7 = NR.a ^ 0x207613B335F;
        if (((int)(NativeSupport.raw(73388, v306))) == 0) {
            v106 = Object.lookup();
            return null;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            v106.findStatic();
            v123 = new Class[2];
            v129 = GetStaticObjectField(Long.class);
            v123[0] = v129;
            v123[1] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v106;
            v134[1] = aWd;
            v134[2] = v132;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 73388, v140);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v308 = (int)(v19.booleanValue());
        v23 = env;
        if (CFG.class == 0) {
            // goto LABEL_189;
        }
        v24 = NativeSupport.raw(a1, CFG.class);
        if (v24 == 0) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (NR.class == 0) {
            // goto LABEL_137;
        }
        if (self.w == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.i == 0) {
            // goto LABEL_137;
        }
        v311 = self.i;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.r == 0) {
            // goto LABEL_137;
        }
        v312 = self.r;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.F == 0) {
            // goto LABEL_137;
        }
        v313 = self.F;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.U == 0) {
            // goto LABEL_137;
        }
        v314 = self.U;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.N == 0) {
            // goto LABEL_137;
        }
        v315 = self.N;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.K == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
        }
        if (self.s == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (CFG.class == 0) {
            // goto LABEL_137;
        }
        if (CFG.class == 0) {
            // goto LABEL_137;
        }
        if (self. >= init>) {
            // goto LABEL_137;
        }
        if (v24 == 0) {
            v142 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_137;
            // label LABEL_210:
            v143 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        super.<init>(self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (((int)(NativeSupport.raw(73391, v306))) != 0) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        if (lookup == 0) {
            // goto LABEL_137;
        }
        v153 = Object.lookup();
        // goto LABEL_137;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_296;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v155, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v155, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_137;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        // goto LABEL_137;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_137;
        }
        v23 = env;
        if (self.findStatic == 0) {
            // label LABEL_189:
            v143 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, aBxes);
        v307 = v153.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (Boolean.class == 0) {
            // goto LABEL_137;
        }
        v142 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_210;
        }
        v318 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_296;
        }
        v170 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_137:
            v143 = NativeSupport.exceptionOccurred();
            // goto LABEL_190;
        }
        v142 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_210;
        }
        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v170[0] = v175;
        v170[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_137;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_296;
        }
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v170, v162);
        v180[0] = v153;
        v180[1] = aWd;
        v180[2] = v178;
        if (InternalUtil.class == 0) {
            // goto LABEL_137;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_137;
        }
        v306 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_137;
        }
        v306 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v186 = NewGlobalRef(v306);
        v306 = sub_46EF4360ED20(a1, 73391, v186);
        // label LABEL_50:
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_296:
            v143 = NativeSupport.raw(a1);
            // label LABEL_190:
            v189 = env;
            if (Pl.class == 0) {
                // goto LABEL_246;
            }
            if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
                // goto LABEL_247;
            }
            if (((int)(NativeSupport.raw(73393, v306))) != 0) {
                // label LABEL_193:
                v191 = env;
                v192 = NativeSupport.raw(a1, 3, Object.class, 0);
                v192[0] = v143;
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_209;
                }
                v198 = Long.valueOf();
                v192[1] = v198;
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v199 = Long.valueOf();
                v192[2] = v199;
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_209;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_209;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_209;
                }
                v203 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (v203 != 0) {
                    Throw();
                    // label LABEL_209:
                    v206 = NativeSupport.exceptionOccurred();
                    // goto LABEL_231;
                }
                v286 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_209;
                v206 = NativeSupport.raw(a1);
                // label LABEL_231:
                v189 = env;
                if ((NativeSupport.raw(a1, v206, Pl.class)) != 0) {
                    // label LABEL_234:
                    if (((int)(NativeSupport.raw(73394, v306))) == 0) {
                        v253 = Object.lookup();
                        return null;
                        v255 = new Class[3];
                        v255[0] = MethodHandles.Lookup.class;
                        v255[1] = String.class;
                        v255[2] = MethodType.class;
                        v262 = MethodType.methodType();
                        return null;
                        v253.findStatic();
                        return null;
                        v267 = new Class[3];
                        v267[0] = Object.class;
                        v267[1] = Long.TYPE;
                        v267[2] = Long.TYPE;
                        v276 = MethodType.methodType();
                        v278 = new Object[3];
                        v278[0] = v253;
                        v278[1] = aWd;
                        v278[2] = v276;
                        v306 = InternalUtil.invokeMethodHandle();
                        v306 = InternalUtil.spreadOf();
                        v284 = NewGlobalRef(v306);
                        v306 = sub_46EF4360ED20(a1, 73394, v284);
                    }
                    v239 = new Object[3];
                    v239[0] = v206;
                    v244 = Long.valueOf();
                    v239[1] = v244;
                    v245 = Long.valueOf();
                    v239[2] = v245;
                    v249 = InternalUtil.invokeSpread();
                    if (v249 == 0) {
                        return null;
                    }
                    v250 = env;
                    // label LABEL_248:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_247:
                v250 = env;
                // goto LABEL_248;
                // label LABEL_246:
                NativeSupport.raw(a1);
                // goto LABEL_247;
                // label LABEL_230:
                v206 = NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v205 = Object.lookup();
            // goto LABEL_209;
            v191 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
            v191 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
            v191 = env;
            if (String.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v208, 1, String.class);
            v191 = env;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v208, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v217 = env;
            if (self.findStatic == 0) {
                v206 = NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            v299 = NativeSupport.raw(a1, aBxes);
            v205.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_247;
            }
            v222 = env;
            v223 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v215);
            v222 = env;
            NativeSupport.raw(a1, v223, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            v228 = env;
            if (Long.TYPE == 0) {
                v235 = NativeSupport.raw(a1);
                // goto LABEL_293;
            }
            v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v223[1] = v230;
            v223[2] = Long.TYPE;
            // label LABEL_229:
            // label LABEL_293:
            if ((v235 instanceof Pl) == 0) {
                v250 = env;
                // goto LABEL_248;
            }
            // goto LABEL_234;
            v222 = env;
            v289 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
            v289[0] = v205;
            v289[1] = aWd;
            v289[2] = v234;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v295 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 73393, v295);
            // goto LABEL_193;
            // goto LABEL_229;
            v235 = NativeSupport.raw(a1);
            // goto LABEL_293;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        if (Long.class == 0) {
            // goto LABEL_137;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_137;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_137;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_137;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_137;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (Boolean.class == 0) {
            // goto LABEL_137;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_137;
        }
        v309 = (int)(v49.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (((int)v309) == 0) {
            return null;
        }
        v309 = v308 == 0;
        if (((int)(NativeSupport.raw(73395, v306))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            return null;
            v52.findStatic();
            v69 = new Class[3];
            v69[0] = Boolean.TYPE;
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v52;
            v83[1] = aWd;
            v83[2] = v81;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 73395, v89);
        }
        v91 = new Object[3];
        v95 = Boolean.valueOf();
        v91[0] = v95;
        v100 = Long.valueOf();
        v91[1] = v100;
        v101 = Long.valueOf();
        v91[2] = v101;
        InternalUtil.invokeSpread();
    }

    public static void Q(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int i() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int G() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d478be0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d478bf0  ((IJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1) {
            int v6;
            long v9;
            byte v17;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v40;
            long v42;
            long v47;
            long v49;
            long v51;
            long v53;
            long v72;
            long v73;
            byte v87;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x34E5;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (NR.d == 0) {
            // goto LABEL_214;
        }
        v166 = NR.d.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (NR.c == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= NR.c.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(NR.c, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(NR.c, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (NR.e == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = NR.e.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(73396, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 73396, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(73397, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 73397, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(73401, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x52004E002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 73401, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (NR.class == 0) {
                // goto LABEL_193;
            }
            if (NR.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (NR.e == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, NR.class, NR.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (NR.d == 0) {
            // goto LABEL_214;
        }
        v166 = NR.d.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3d47b230  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef3d47b330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
            long v70;
            long v73;
            long v74;
            long v76;

        v74 = 0;
        if (arg3 == 0) {
            // goto LABEL_55;
        }
        if (arg3.length <= 0) {
            // goto LABEL_56;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            return 0L;
        }
        if (arg3[0] == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        v73 = arg3[0].intValue();
        v74 = 1;
        if ((((int)v74) >= arg3.length) || (((int)v74) < 0)) {
            // label LABEL_56:
            // goto LABEL_58;
        }
        v73 = arg3[v74];
        v16 = v73 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (v73 == 0) {
            // goto LABEL_55;
        }
        v73 = v73.longValue();
        v73 = v73;
        v73 = NR.a(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3d47bf60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v14;
            long v16;
            long v18;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v51;
            long v60;
            long v63;
            long v65;
            long v67;
            long v71;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v92;
            long v93;
            long v94;
            long v98;
            long v99;
            long v100;
            Object[] v112 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_63:
            return null;
        }
        super.<init>(arg2);
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v21 = env;
        if (TYPE == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        NativeSupport.raw(a1, v18, TYPE);
        v23 = env;
        if (Class.class == 0) {
            v35 = NativeSupport.raw(a1);
            // label LABEL_21:
            v38 = env;
            if (Exception.class == 0) {
                // goto LABEL_102;
            }
            // goto LABEL_22;
        }
        v24 = NativeSupport.raw(a1, 4, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v24, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 1, MutableCallSite.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 2, String.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v67 = env;
        if (NR.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
        v92 = v16.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        if (arg2 == 0) {
            // goto LABEL_111;
        }
        v94 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v92 == 0) {
            // label LABEL_111:
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            v34 = NativeSupport.raw(a1);
            // label LABEL_99:
            v38 = env;
            if ((NativeSupport.raw(a1, v34, Exception.class)) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_103:
            v60 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v34);
            return null;
            // label LABEL_102:
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v92 = v92.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v93 = 0;
        v94 = 3;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v71 = new Object[(int)v94];
        if (v71 == 0) {
            // goto LABEL_19;
        }
        v71[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, insertArguments, v92);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_19;
        }
        if (self.setTarget == 0) {
            // goto LABEL_19;
        }
        if (v34 != 0) {
            v34.setTarget(v92);
            return null;
            // goto LABEL_19;
        }
        // goto LABEL_111;
        v34 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v36 = NativeSupport.raw(a1);
        v38 = env;
        if (Exception.class == 0) {
            // goto LABEL_102;
        }
        // label LABEL_22:
        if ((NativeSupport.raw(a1, v36, Exception.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_24:
        v41 = new RuntimeException();
        if (v41 == 0) {
            return null;
        }
        v44 = new StringBuilder();
        if (v44 == 0) {
            return null;
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(73398, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73398, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73399, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73399, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73400, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73400, v86);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v51);
        if (arg2 == 0) {
            // goto LABEL_63;
        }
        v94 = arg2.toString();
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v94);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.toString();
        if (v41 != 0) {
            super.<init>(v93, v14, v88, v33);
            v60 = env;
            // goto LABEL_104;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef3d47d1d0  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v16;
            int v19;
            int v22;
            byte v26;
            int v32;
            int v33;
            int v38;
            long v40;
            long v41;
            long v50;
            long v55;
            int v57;
            int v62;
            int v63;
            int v64;

        v5 = arg0 ^ (arg1 | (arg1 << 48));
        v6 = v5 >> 46;
        if (NR.class == 0) {
            // goto LABEL_138;
        }
        if (NR.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NR.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= NR.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (NR.g[0] != 0) {
            // goto LABEL_7;
        }
        if (NR.class == 0) {
            // goto LABEL_138;
        }
        if (NR.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NR.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= NR.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((NR.f[0] != 0) && ((NR.f[0] instanceof String) != 0)) {
            switch ((v5 >> 42) & 0x3F) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0xA:
                    break;
                case 0xB:
                    break;
                case 0xC:
                    break;
                case 0xD:
                    break;
                case 0xE:
                    break;
                case 0xF:
                    break;
                case 0x10:
                    break;
                case 0x11:
                    break;
                case 0x12:
                    break;
                case 0x13:
                    break;
                case 0x14:
                    break;
                case 0x15:
                    break;
                case 0x16:
                    break;
                case 0x17:
                    break;
                case 0x18:
                    break;
                case 0x19:
                    break;
                case 0x1A:
                    break;
                case 0x1B:
                    break;
                case 0x1C:
                    break;
                case 0x1D:
                    break;
                case 0x1E:
                    break;
                case 0x1F:
                    break;
                case 0x20:
                    break;
                case 0x21:
                    break;
                case 0x22:
                    break;
                case 0x23:
                    break;
                case 0x24:
                    break;
                case 0x25:
                    break;
                case 0x26:
                    break;
                case 0x27:
                    break;
                case 0x28:
                    break;
                case 0x29:
                    break;
                case 0x2A:
                    break;
                case 0x2B:
                    break;
                case 0x2C:
                    break;
                case 0x2D:
                    break;
                case 0x2E:
                    break;
                case 0x2F:
                    break;
                case 0x30:
                    break;
                case 0x31:
                    break;
                case 0x32:
                    break;
                case 0x33:
                    break;
                case 0x34:
                    break;
                case 0x35:
                    break;
                case 0x36:
                    break;
                case 0x37:
                    break;
                case 0x38:
                    break;
                case 0x39:
                    break;
                case 0x3A:
                    break;
                case 0x3B:
                    break;
                case 0x3C:
                    break;
                case 0x3D:
                    break;
                case 0x3E:
                    break;
                case 0x3F:
                    break;
                default:
                    abort();
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_135;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_122;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = NR.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (NR.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = NR.f[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_135;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_135;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_138;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_138;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_135;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_122;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_125;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_135;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                if (0 < 0) {
                                    // goto LABEL_122;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_125;
                                }
                            }
                        }
                        // label LABEL_125:
                        if (NR.class == 0) {
                            break;
                        }
                        if (NR.g == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        v50 = new String();
                        if (v50 == 0) {
                            break;
                        }
                        if (self. >= init>) {
                            break;
                        }
                        super.<init>(v55);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (NR.g == 0) {
                            // goto LABEL_135;
                        }
                        NR.g[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_138:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_139;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_139:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef3d47e090  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            Object[] v128 = new Object[2];
            Object[] v130 = new Object[3];
            Object[] v132 = new Object[4];
            Object[] v134 = new Object[4];
            Object[] v136 = new Object[5];
            Object[] v139 = new Object[8];
            Object[] v142 = new Object[4];
            Object[] v143 = new Object[8];
            Object[] v145 = new Object[8];
            Object[] v147 = new Object[6];
            Object[] v148 = new Object[6];
            Object[] v149 = new Object[11];

        if (((int)(NativeSupport.raw(73402, v107))) != 0) {
            if (NR.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x35003B001E003C);
            v107 = v38.intern();
            v40 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 73402, v40);
            if (NR.f == 0) {
                // goto LABEL_65;
            }
        }
        NR.f[0] = v107;
        NR.f[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(73403, v106))) != 0) {
            if (NR.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v106 = v42.intern();
            v44 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 73403, v44);
            if (NR.g == 0) {
                // goto LABEL_65;
            }
        }
        NR.g[1] = v106;
        NR.f[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(73404, v105))) != 0) {
            if (NR.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v105 = v45.intern();
            v47 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 73404, v47);
            if (NR.g == 0) {
                // goto LABEL_65;
            }
        }
        NR.g[2] = v105;
        if (((int)(NativeSupport.raw(73405, v104))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v104 = v48.intern();
            v50 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 73405, v50);
        }
        NR.f[3] = v104;
        if (((int)(NativeSupport.raw(73406, v103))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x1E0071007D006E);
            v103 = v51.intern();
            v53 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 73406, v53);
        }
        NR.f[4] = v103;
        NR.f[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(73407, v102))) != 0) {
            if (NR.g != 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v102 = v54.intern();
            v56 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 73407, v56);
            if (NR.g != 0) {
                // label LABEL_43:
                NR.g[5] = v102;
                if (((int)(NativeSupport.raw(73408, v101))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x62007D00240033);
                    v101 = v57.intern();
                    v59 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 73408, v59);
                }
                NR.f[6] = v101;
                if (((int)(NativeSupport.raw(73409, v100))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x3100090049005B);
                    v100 = v60.intern();
                    v62 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 73409, v62);
                }
                NR.f[7] = v100;
                if (((int)(NativeSupport.raw(73410, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v99 = v63.intern();
                    v65 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 73410, v65);
                }
                NR.f[8] = v99;
                if (((int)(NativeSupport.raw(73411, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v98 = v66.intern();
                    v68 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 73411, v68);
                }
                NR.f[9] = v98;
                if (((int)(NativeSupport.raw(73412, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v97 = v69.intern();
                    v71 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 73412, v71);
                }
                NR.f[10] = v97;
                if (((int)(NativeSupport.raw(73413, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v96 = v72.intern();
                    v74 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 73413, v74);
                }
                NR.f[11] = v96;
                if (((int)(NativeSupport.raw(73415, v95))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v95 = v76.intern();
                    v78 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 73415, v78);
                }
                NR.f[12] = v95;
                if (((int)(NativeSupport.raw(73417, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v94 = v80.intern();
                    v82 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 73417, v82);
                }
                NR.f[13] = v94;
                if (((int)(NativeSupport.raw(73418, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v93 = v84.intern();
                    v86 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 73418, v86);
                }
                NR.f[14] = v93;
                if (((int)(NativeSupport.raw(73419, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v92 = v88.intern();
                    v90 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 73419, v90);
                }
                NR.f[15] = v92;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3d47fdc0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class b(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = NR.a(arg0);
        v54 = v53;
        if (NR.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= NR.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((NR.f[0] == 0) || (v15 = NR.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((NR.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (NR.class == 0) {
            // goto LABEL_41;
        }
        if (NR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (NR.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, NR.class, NR.g);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v54 = v53;
        if (v53 == 0) {
            // goto LABEL_37;
        }
        if ((((int)v54) >= v53.length) || (((int)v54) < 0)) {
            // label LABEL_39:
            v19 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // goto LABEL_60;
        }
        v53 = v53[v54];
        v54 = 0;
        if (Class.class == 0) {
            // goto LABEL_41;
        }
        if (self.getClassLoader == 0) {
            // goto LABEL_41;
        }
        if (NR.class == 0) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v25 = env;
        v53 = NativeSupport.raw(a1, Class.class, Class.forName, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (NR.class == 0) {
            // goto LABEL_41;
        }
        if (NR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, NR.class, NR.f);
        v54 = v53;
        if (v53 != 0) {
            v53[v53] = v53;
            return null;
            // goto LABEL_41;
        }
        // goto LABEL_37;
        // goto LABEL_41;
        // label LABEL_60:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_42;
        v38 = NativeSupport.raw(a1);
        // label LABEL_42:
        v41 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, v38, Exception.class)) == 0) {
            // label LABEL_58:
            v49 = env;
            // goto LABEL_59;
        }
        v45 = new RuntimeException();
        if (v45 == 0) {
            return null;
        }
        if (v38 == 0) {
            // goto LABEL_54;
        }
        if (v45 != 0) {
            super.<init>(v38.toString());
            v49 = env;
            // label LABEL_59:
            NativeSupport.raw(a1, v45);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef3d4805a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field a(Class arg0, String arg1, Class arg2) {
            int v10;
            int v11;
            long v15;
            long v19;
            long v27;
            long v28;
            int v29;
            long v30;
            long v31;

        if (Class.class == 0) {
            // goto LABEL_34;
        }
        if (self.getDeclaredFields == 0) {
            // goto LABEL_34;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        v27 = arg0.getDeclaredFields();
        if (v27 == 0) {
            // label LABEL_31:
            // label LABEL_32:
            // goto LABEL_34;
        }
        v31 = v27.length;
        if (((int)v31) > 0) {
            do {
                v31 = 0;
                if (v27 == 0) {
                    // goto LABEL_31;
                }
                if ((((int)v31) >= v27.length) || (((int)v31) < 0)) {
                    // goto LABEL_32;
                }
                v15 = v27[v31];
                if (Field.class == 0) {
                    // goto LABEL_34;
                }
                if (self.getName == 0) {
                    // goto LABEL_34;
                }
                if (v15 == 0) {
                    // goto LABEL_31;
                }
                v28 = v15.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (String.class == 0) {
                    // goto LABEL_34;
                }
                if (self.equals == 0) {
                    // goto LABEL_34;
                }
                if (v28 == 0) {
                    // goto LABEL_31;
                }
                v29 = v28.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (v29 != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_34;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_34;
                    }
                    v30 = v15.getType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_34;
                    }
                    if (v30 == arg2) {
                        if (0 == 0) {
                            return null;
                        }
                        v19 = env;
                        // goto LABEL_30;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    ++v10;
                }
                ++v11;
                v31 = v31;
            } while (v31 != 0);
        }
        if (0 != 0) {
            v19 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3d480a20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        v30 = NR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v30 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v30 = arg0.getInterfaces();
        if (v30 != 0) {
            v30 = 0;
            while (1) {
                v31 = v30.length;
                if (((int)v30) >= ((int)v31)) {
                    if (0 == 0) {
                        return null;
                    }
                    v27 = env;
                    // goto LABEL_33;
                }
                v31 = 0;
                if ((((int)v31) >= v30.length) || (((int)v31) < 0)) {
                    // goto LABEL_26;
                }
                v30 = v30[v31];
                if (NR.class == 0) {
                    // goto LABEL_4;
                }
                if (NR.b == 0) {
                    // goto LABEL_4;
                }
                v30 = NR.b(v30);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v30 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v15;
        }
                v30 = ++v16;
                if (v30 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v27 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v30);
        }
    }

    // native EA: 0x46ef3d480e00  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(long arg0, long arg1) {
            byte v16;
            int v33;
            long v57;
            int v65;
            int v73;
            long v80;
            long v91;
            long v92;
            long v94;
            int v97;
            byte v108;
            long v113;
            long v119;
            long v124;
            long v128;
            long v131;
            long v142;
            long v146;
            long v148;
            long v150;
            long v151;
            long v152;
            long v156;
            long v161;
            long v164;
            long v165;
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[15];

        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        v150 = NR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NR.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (NR.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= NR.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (NR.f[0] != 0) {
            v16 = NR.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (NR.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (NR.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < NR.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NR.g[0] != 0) {
                        v150 = NR.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (NR.g[0] != 0) {
                            v150 = NR.g[0].substring(v151);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v151 = 36;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.parseLong == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Long.parseLong(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NR.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = NR.b(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v33 = v150 + 1;
                            v151 = 8;
                            v152 = v33;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_4;
                            }
                            if (NR.g[0] != 0) {
                                v150 = NR.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (NR.g[0] != 0) {
                                    v150 = NR.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (NR.g[0] != 0) {
                                        v150 = NR.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = NR.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (NR.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = NR.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (NR.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = v150;
                                                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v124 = new AbstractMap.SimpleImmutableEntry();
                                                if (v124 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_133:
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v124 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>(v150, v150);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (NR.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                NR.f[(int)v151] = v124;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v113 = env;
                                                // goto LABEL_118;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getInterfaces == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.getInterfaces();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v57 = 0 & 0xFFFFFFFF00000000;
                                                v150 = 0;
                                                v151 = v150.length;
                                                if (((int)v150) < ((int)v151)) {
                                                    while (1) {
                                                        v161 = v156;
                                                        v151 = 0;
                                                        if ((((int)v151) >= v150.length) || (((int)v151) < 0)) {
                                                            // goto LABEL_107;
                                                        }
                                                        v150 = v150[v151];
                                                        if (NR.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NR.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = NR.b(v150);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v150 != 0) {
                                                            v151 = v150;
                                                            v119 = new AbstractMap.SimpleImmutableEntry();
                                                            if (v119 != 0) {
                                                                // goto LABEL_133;
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v161) >= 0xFF) {
                                                        } else {
                                                            v73 = v161 + 1;
                                                        }
                                                        v150 = v57 + 1;
                                                        if (v150 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v65 = v57 + 1;
                                                        v80 = ((int)(v57 + 1)) | (v57 & 0xFFFFFFFF00000000);
                                                        v151 = v150.length;
                                                        if (((int)v150) >= v150.length) {
                                                            // goto LABEL_75;
                                                        }
                                                    }
                                                }
                                                // label LABEL_75:
        }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getName == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (NR.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NR.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73414, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v92 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v165 = v92.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v94 = NewGlobalRef(v165);
                                                v91 = sub_46EF4360ED20(a1, 73414, v94);
                                            }
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.equals == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.equals(v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v150) != 0) {
                                                if (StringBuffer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = new StringBuffer();
                                                if (v128 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(73416, v164))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = v146.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = NewGlobalRef(v164);
                                                    v131 = sub_46EF4360ED20(a1, 73416, v148);
                                                }
                                                if (self.append == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 != 0) {
                                                    v150 = v128.append(v131);
                                                    if (0 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = 0.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = v150.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v150);
                                                    v142 = new RuntimeException();
                                                    if (v142 != 0) {
                                                        if (v128 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v152 = v128.toString();
                                                        if (v142 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        super.<init>(v152);
                                                        Throw(v142);
                                                    }
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_182;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getSuperclass == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (NR.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NR.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = NR.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (NR.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NR.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = NR.b(&0x23A6391361A92);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = NR.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (NR.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_182;
                                    // label LABEL_4:
                                    if (0 != 0) {
                                        PopLocalFrame(0);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_182:
                    // label LABEL_183:
                    // goto LABEL_4;
                }
                // label LABEL_107:
                // goto LABEL_183;
            }
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v108 = NR.f[0] instanceof AbstractMap.SimpleImmutableEntry;
        if (v108 == 0) {
            // label LABEL_120:
            // goto LABEL_183;
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        if (self.getKey == 0) {
            // goto LABEL_4;
        }
        if (NR.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = NR.f[0].getKey();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Field.class == 0) {
            // goto LABEL_4;
        }
        if ((v150 instanceof Field) == 0) {
            // goto LABEL_120;
        }
        if (0 != 0) {
            v113 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, v150);
        }
    }

    // native EA: 0x46ef3d48e7c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v17;
            long v21;
            int v32;
            int v33;
            int v39;
            long v55;
            long v59;
            long v60;
            int v61;
            long v62;
            long v63;
            long v65;
            long v66;

        if (Class.class == 0) {
            // goto LABEL_51;
        }
        if (self.getDeclaredMethods == 0) {
            // goto LABEL_51;
        }
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v59 = arg0.getDeclaredMethods();
        if (v59 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        v66 = v59.length;
        if (v59.length > 0) {
            do {
                v66 = 0;
                if (v59 == 0) {
                    // goto LABEL_48;
                }
                if ((((int)v66) >= v59.length) || (((int)v66) < 0)) {
                    // label LABEL_57:
                    // goto LABEL_49;
                }
                v21 = v59[v66];
                if (Method.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getName == 0) {
                    // goto LABEL_51;
                }
                if (v21 == 0) {
                    // goto LABEL_48;
                }
                v60 = v21.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (String.class == 0) {
                    // goto LABEL_51;
                }
                if (self.equals == 0) {
                    // goto LABEL_51;
                }
                if (v60 == 0) {
                    // goto LABEL_48;
                }
                v61 = v60.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v61 != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getReturnType == 0) {
                        // goto LABEL_51;
                    }
                    v62 = v21.getReturnType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (v62 == arg2) {
                        if (self.getParameterTypes == 0) {
                            // goto LABEL_51;
                        }
                        v63 = v21.getParameterTypes();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (v63 == 0) {
                            // goto LABEL_48;
                        }
                        v66 = arg3;
                        if (v63.length == arg3) {
                            if (arg3 > 0) {
                                while (1) {
                                    v66 = 0;
                                    if (v63 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((((int)v66) >= v63.length) || (((int)v66) < 0)) {
                                        // goto LABEL_57;
                                    }
                                    v65 = v63[v66];
                                    if (arg4 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((0 >= arg4.length) || (0 < 0)) {
                                        // goto LABEL_57;
                                    }
                                    if (v65 != arg4[0]) {
                                        // goto LABEL_31;
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v32;
                                    }
                                    ++v33;
                                    v66 = arg3;
                                    if (arg3 == 0) {
                                        // goto LABEL_59;
                                    }
                                }
                            }
                            // label LABEL_59:
                            if (0 != 0) {
                                v55 = env;
                                // goto LABEL_56;
                            }
                            return null;
                        }
                    }
                }
                // label LABEL_31:
                v39 = 0 + 1;
                if (v39 >= 0x100) {
        }
                v66 = v59.length;
                v17 = 0 + 1;
            } while ((0 + 1) != v59.length);
        }
        if (0 != 0) {
            v55 = env;
            // label LABEL_56:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3d482de0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        v37 = NR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v37 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v37 = arg0.getInterfaces();
        if (v37 != 0) {
            v37 = 0;
            while (1) {
                v38 = v37.length;
                if (((int)v37) >= ((int)v38)) {
                    if (0 == 0) {
                        return null;
                    }
                    v33 = env;
                    // goto LABEL_33;
                }
                v38 = 0;
                if ((((int)v38) >= v37.length) || (((int)v38) < 0)) {
                    // goto LABEL_26;
                }
                v37 = v37[v38];
                if (NR.class == 0) {
                    // goto LABEL_4;
                }
                if (NR.b == 0) {
                    // goto LABEL_4;
                }
                v37 = NR.b(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v37 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v18;
        }
                v19 = 0 + 1;
                v37 = 0 + 1;
                if (v37 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef3d483240  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(long arg0, long arg1) {
            byte v16;
            int v32;
            int v37;
            byte v41;
            int v48;
            int v56;
            long v59;
            int v67;
            int v78;
            long v102;
            long v103;
            long v105;
            int v108;
            long v118;
            long v120;
            long v138;
            int v152;
            long v169;
            long v170;
            long v172;
            int v176;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            int v216;
            int v217;
            long v220;
            long v221;
            long v223;
            int v225;
            long v232;
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[6];
            long v303;
            long v304;
            long v305;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v321;

        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        v315 = NR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NR.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (NR.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= NR.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((NR.f[0] == 0) || (v16 = NR.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = NR.f[0] instanceof AbstractMap.SimpleImmutableEntry;
            if (v41 == 0) {
                // label LABEL_53:
                // goto LABEL_290;
            }
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (NR.f[0] != 0) {
                v315 = NR.f[0].getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Method.class == 0) {
                    // goto LABEL_4;
                }
                if ((v315 instanceof Method) != 0) {
                    return null;
                }
                // goto LABEL_53;
            }
            // label LABEL_289:
            // label LABEL_290:
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
            // label LABEL_272:
            // goto LABEL_290;
        }
        v316 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 36;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.parseLong == 0) {
            // goto LABEL_4;
        }
        v315 = Long.parseLong(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.b == 0) {
            // goto LABEL_4;
        }
        v315 = NR.b(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = v315 + 1;
        v316 = 8;
        v317 = v32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 8;
        v313 = v315 + 1;
        v317 = v315 + 1;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.indexOf == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v316 = (int)(((int)(v315 >>> 32)) >>> 32);
            v316 = -1;
            if (((int)v315) < 0) {
                break;
            }
            if (0 < 0xFF) {
                v48 = 0 + 1;
        }
            v316 = 8;
            v317 = v315 + 1;
            v37 = v321 - 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v315 = ~((int)v321);
        v56 = ~((int)v321);
        if (((int)v321) >= 0) {
            sub_46EF43746ED0(stack, (int)v315);
            if (v238[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if ((Class.class == 0) || (v59 = new Class[(int)v315], , v59 == 0)) {
            // label LABEL_4:
            if (0 != 0) {
            }
            return null;
        }
        v310 = -((int)v321);
        if (((-((int)v321)) >= 0) && (((int)v321) != 0)) {
            while (1) {
                v321 = 0;
                v314 = 0;
                v316 = 8;
                v317 = v313;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = 36;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.parseLong == 0) {
                    // goto LABEL_4;
                }
                v315 = Long.parseLong(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NR.class == 0) {
                    // goto LABEL_4;
                }
                if (NR.b == 0) {
                    // goto LABEL_4;
                }
                v315 = NR.b(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v321) < v56) {
                    v316 = v321;
                    if (v59 == 0) {
                        // goto LABEL_289;
                    }
                    v59[(int)v321] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v316 = 1;
                v308 = v315 + 1;
                v315 = v315 + 1;
                if (((int)v314) >= 0xFF) {
                } else {
                    v78 = v314 + 1;
                }
                v67 = v321 + 1;
                v315 = v67;
                v316 = v310;
                if (((int)v310) == v67) {
                    // goto LABEL_94;
                }
            }
        }
        // label LABEL_94:
        v310 = v78;
        v318 = v56;
        if (NR.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (NR.a == 0) {
                // goto LABEL_4;
            }
            v315 = NR.a(&AbstractMap.SimpleImmutableEntry.g[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 != 0) {
                break;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getName == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(73420, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v103 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v103.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v105 = NewGlobalRef(v303);
                v102 = sub_46EF4360ED20(a1, 73420, v105);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.equals == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_289;
            }
            v315 = v315.equals(v102);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) != 0) {
                // goto LABEL_138;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getSuperclass == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = NR.b(&0x23A6391361A92);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v315 = 0;
                        v138 = 0 & 0xFFFFFFFF00000000;
                        v312 = 0;
                        while (1) {
                            v314 = v310;
                            v316 = v315.length;
                            if (((int)v315) >= ((int)v316)) {
                                // goto LABEL_158;
                            }
                            v316 = v312;
                            if ((((int)v316) >= v315.length) || (((int)v316) < 0)) {
                                // goto LABEL_272;
                            }
                            v315 = v315[v316];
                            v318 = v56;
                            if (NR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NR.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = NR.b(v315);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v315 != 0) {
                                break;
                            }
                            if (((int)v314) >= 0xFF) {
                            } else {
                                v152 = v314 + 1;
                            }
                            v138 = ((int)(v138 + 1)) | (v138 & 0xFFFFFFFF00000000);
                            v315 = v138 + 1;
                            v312 = v138 + 1;
                            if (v315 == 0) {
                                // goto LABEL_289;
                            }
                        }
                        if (NR.f == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = v315;
                        if (AbstractMap.SimpleImmutableEntry.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = new AbstractMap.SimpleImmutableEntry();
                        if (v188 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v188 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>(v315);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NR.f == 0) {
                            // goto LABEL_289;
                        }
                        NR.f[(int)v316] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            return null;
                        }
                        v120 = env;
                        // goto LABEL_51;
                    }
                    // label LABEL_158:
                    v321 = v314;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(73421, v304))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v170 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v304 = v170.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v172 = NewGlobalRef(v304);
                        v169 = sub_46EF4360ED20(a1, 73421, v172);
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_4;
                    }
                    if (v315 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = v315.equals(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v315) != 0) {
                        if (StringBuffer.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new StringBuffer();
                        if (v192 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(73422, v305))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v195 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v305 = v195.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v197 = NewGlobalRef(v305);
                            v194 = sub_46EF4360ED20(a1, 73422, v197);
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v192.append(v194);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (NR.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NR.f[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (NR.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NR.f[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 40;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v56 > 0) {
                            v317 = 0;
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.getName == 0) {
                                    // goto LABEL_4;
                                }
                                if (v316 == 0) {
                                    // goto LABEL_289;
                                }
                                v316 = v316.getName();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v316);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v315 = ++v216;
                                v316 = v56;
                                if (v56 <= 0) {
                                    if (((int)(v308 - 255)) <= 0xFFFFFEFF) {
                                    }
                                    // goto LABEL_276;
                                }
                                if (((int)(NativeSupport.raw(73423, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    v221 = NativeSupport.newString(&2097196);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v306 = v221.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v223 = NewGlobalRef(v306);
                                    v220 = sub_46EF4360ED20(a1, 73423, v223);
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v220);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v225 = v308 + 1;
                                if (((int)(v308 + 1)) >= 0x100) {
        }
                                v321 = 0;
                                v317 = 0;
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
                            if (v232 == 0) {
                                // goto LABEL_289;
                            }
                            super.<init>(v317);
                            Throw(v232);
                        }
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getSuperclass == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getSuperclass();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // label LABEL_187:
                            // goto LABEL_188;
                        }
                    } else {
                        if (NR.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NR.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = NR.b(&0x23A6391361A92);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // goto LABEL_187;
                        }
                    }
                    // label LABEL_188:
                    v313 = v176;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (v310 >= 0xFF) {
            } else {
                v108 = v310 + 1;
            }
            v313 = v108;
            v318 = v56;
            if (NR.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v118 = new AbstractMap.SimpleImmutableEntry();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_289;
        }
        super.<init>(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d486760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v16;
            long v20;
            long v21;
            long v25;
            long v28;
            long v35;
            long v40;
            long v46;
            long v47;
            long v50;
            byte v54;
            long v67;
            byte v71;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v134;
            long v139;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;

        v140 = 0;
        v139 = arg2.charAt(v140);
        if ((((int)(v139 - 213)) > 0x17) || (, !(_bittest(&8421377, (int)(v139 + 43))))) {
            if (((int)v139) != 108) {
                if (NR.class == 0) {
                    // goto LABEL_19;
                }
                if (NR.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (NR.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, NR.class, NR.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (NR.f == 0) {
                    // label LABEL_219:
                    v47 = NativeSupport.raw(a1);
                    // label LABEL_220:
                    v28 = env;
                    if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                        // goto LABEL_24;
                    }
                    // goto LABEL_224;
                    // goto LABEL_223;
                }
                v139 = NativeSupport.raw(a1, NR.class, NR.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (NR.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, NR.class, NR.a, arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v139 == 0) {
                    // goto LABEL_216;
                }
                if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                    // goto LABEL_217;
                }
                v139 = v139[v140];
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
                if (v71 != 0) {
                    if (AbstractMap.SimpleImmutableEntry.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getValue == 0) {
                        // goto LABEL_48;
                    }
                    if (v139 == 0) {
                        // goto LABEL_216;
                    }
                    v139 = v139.getValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_48;
                    }
                    if ((v139 instanceof Class) != 0) {
                        if (Method.class == 0) {
                            // goto LABEL_48;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_48;
                        }
                        if (v139 != 0) {
                            v139 = v139.getName();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getReturnType == 0) {
                                // goto LABEL_48;
                            }
                            if (v139 != 0) {
                                v139 = v139.getReturnType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (self.getParameterTypes == 0) {
                                    // goto LABEL_48;
                                }
                                if (v139 != 0) {
                                    v140 = v139.getParameterTypes();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    v67 = env;
                                    v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (v139 == 119) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 218) {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        } else {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        }
                                    }
                                    if (self.findSpecial == 0) {
                                        // goto LABEL_48;
                                    }
                                    v139 = arg0.findSpecial(v139);
                                    // goto LABEL_176;
                                    // goto LABEL_48;
                                    // goto LABEL_216;
                                    // label LABEL_106:
                                    v47 = NativeSupport.raw(a1);
                                    // goto LABEL_220;
                                }
                            }
                        }
                        // label LABEL_216:
                        // label LABEL_217:
                        v46 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_48;
                        // goto LABEL_219;
                    }
        }
                // goto LABEL_217;
            }
        }
        if (NR.class == 0) {
            // goto LABEL_19;
        }
        if (NR.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, NR.class, NR.c, arg4);
        v20 = env;
        if (NR.f == 0) {
            // label LABEL_197:
            v21 = NativeSupport.raw(a1);
            // label LABEL_198:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v106 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_223;
        }
        v139 = NativeSupport.raw(a1, NR.class, NR.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (NR.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, NR.class, NR.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v139 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_195;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v139 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v139) {
                            case 108:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 213:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 228:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_14;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        // label LABEL_176:
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_203;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_203;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_203;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // label LABEL_20:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_156;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(73427, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 73427, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73428, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 73428, v111);
                }
                // goto LABEL_129;
            }
        }
        if (v94 == 0) {
            // goto LABEL_156;
        }
        v140 = v94.toString();
        // label LABEL_129:
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(73429, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 73429, v114);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_156;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3d488570  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
            int v11;
            long v12;
            byte v14;
            long v18;
            int v19;
            long v20;
            long v21;
            long v33;
            long v42;
            long v43;
            long v44;
            long v45;

        if (arg4 == 0) {
            // goto LABEL_35;
        }
        v43 = 2;
        v11 = arg4.length - 2;
        if (((arg4.length - 2) >= arg4.length) || (v11 < 0)) {
            // goto LABEL_36;
        }
        v12 = arg4[(int)v11];
        v14 = v12 instanceof Long;
        if (v14 != 0) {
            if (v12 != 0) {
                v18 = v12.longValue();
                v19 = arg4.length - 1;
                if (v19 < arg4.length) {
                    v20 = arg4[(int)v19];
                    if ((v20 instanceof Long) != 0) {
                        if (v20 != 0) {
                            v21 = v20.longValue();
                            v42 = NR.a(arg0);
                            v43 = Object.explicitCastArguments(v42);
                            arg1.setTarget(v43);
                            v44 = arg4.length;
                            if (v42 != 0) {
                                v42 = v42.asSpreader(Object[].class);
                                v43 = (int)(((int)(arg4 >>> 32)) >>> 32);
                                v43 = 1;
                                v33 = new Object[(int)v43];
                                if (v33 != 0) {
                                    v45 = 0;
                                    v33[0] = arg4;
                                    v42 = InternalUtil.invokeMethodHandle(v42);
                                }
                                return null;
                            }
                        }
                        // goto LABEL_35;
                    }
                    // goto LABEL_41;
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
            // label LABEL_35:
            // goto LABEL_37;
        }
        // label LABEL_41:
        // label LABEL_37:
    }

    // native EA: 0x46ef3d488bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v65;
            long v72;
            long v74;
            long v76;
            long v77;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;
            long v92;
            long v93;
            Object[] v105 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (NR.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v21 = NativeSupport.raw(a1, 5, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (MutableCallSite.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 1, MutableCallSite.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 2, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 3, MethodType.class);
        v20 = env;
        if (Object[].class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v29 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v62 = env;
        if (NR.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "a");
        v85 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        v87 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v85 != 0) {
            v85 = v85.asCollector(Object[].class);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v86 = 0;
            v87 = 4;
            v65 = new Object[4];
            if (v65 == 0) {
                // goto LABEL_19;
            }
            v65[0] = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[1] = v10;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[2] = arg1;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[3] = arg2;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, insertArguments, v85);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v85);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (MutableCallSite.class == 0) {
                // goto LABEL_19;
            }
            if (self.setTarget == 0) {
                // goto LABEL_19;
            }
            if (v10 != 0) {
                v10.setTarget(v85);
                return null;
                // goto LABEL_19;
            }
            // goto LABEL_102;
            // label LABEL_96:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        // label LABEL_102:
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v30 = NativeSupport.raw(a1);
        // label LABEL_20:
        v33 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1, v30, Exception.class)) == 0) {
            // label LABEL_64:
            v55 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v30);
            return null;
        }
        v36 = new RuntimeException();
        if (v36 == 0) {
            return null;
        }
        v39 = new StringBuilder();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(73424, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73424, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73425, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73425, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73426, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73426, v79);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v46);
        if (arg2 == 0) {
            // goto LABEL_61;
        }
        v87 = arg2.toString();
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v87);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.toString();
        if (v36 != 0) {
            super.<init>(v86, NR.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d489da0  (()V)
    // lift confidence: low
    private static void _e66cc8ac8467ae630a8a3e0199371493() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v56;
            long v60;
            long v62;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v113;
            long v121;
            long v126;
            long v132;
            long v136;
            long v138;
            long v142;
            long v143;
            long v145;
            long v146;
            long v148;
            int v150;
            long v160;
            long v166;
            long v174;
            long v177;
            long v180;
            long v183;
            long v189;
            int v190;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            int v206;
            long v214;
            long v219;
            long v220;
            long v222;
            long v226;
            long v227;
            long v228;
            long v230;
            long v234;
            long v237;
            int v239;
            long v245;
            long v258;
            long v263;
            long v265;
            long v266;
            long v268;
            int v274;
            long v277;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v299;
            long v300;
            long v308;
            long v311;
            long v314;
            long v317;
            long v323;
            int v324;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            int v346;
            int v351;
            int v353;
            long v362;
            long v374;
            byte v393;
            byte v394;
            byte v395;
            long v398;
            long v399;
            long v401;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            int v409;
            long v424;
            long v441;
            int v442;
            long v444;
            int v445;
            Object[] v446 = new Object[2];
            Object[] v448 = new Object[4];
            Object[] v450 = new Object[4];
            Object[] v452 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_360;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xi == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NR.class == 0) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        NR.a = odd.xi(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = NR.a ^ 0x3E9F6184FA83;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (NR.f == 0) {
            // goto LABEL_4;
        }
        NR.f = new Object[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (NR.g == 0) {
            // goto LABEL_4;
        }
        NR.g = new String[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NR.a == 0) {
            // goto LABEL_4;
        }
        NR.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(73430, v398))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v86 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = aWd;
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v398 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v398 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v398);
            v398 = sub_46EF4360ED20(a1, 73430, v103);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(v34.intValue())) == 0) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(73431, v398))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v105 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v107[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v107[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v107[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v105.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v126 = env;
            NativeSupport.raw(a1, v121, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v132 = GetStaticObjectField(Long.class);
            v121[1] = v132;
            v121[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v138 = new Object[3];
            v138[0] = v105;
            v138[1] = aWd;
            v138[2] = v136;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v398 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v398 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v142 = NewGlobalRef(v398);
            v398 = sub_46EF4360ED20(a1, 73431, v142);
        }
        v37 = new Object[3];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v46 = Long.valueOf();
        v37[1] = v46;
        v47 = Long.valueOf();
        v37[2] = v47;
        InternalUtil.invokeSpread();
        // label LABEL_54:
        if (((int)(NativeSupport.raw(73432, v408))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v143 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v408 = v143.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v145 = NewGlobalRef(v408);
            v51 = sub_46EF4360ED20(a1, 73432, v145);
        }
        v55 = Cipher.getInstance(v51);
        if (((int)(NativeSupport.raw(73433, v407))) != 0) {
        } else {
            __rdtsc();
            v146 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v407 = v146.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v148 = NewGlobalRef(v407);
            v56 = sub_46EF4360ED20(a1, 73433, v148);
        }
        v60 = new byte[8];
        if (v60 != 0) {
            v62 = HIBYTE(NR.a);
            v374 = (int)(((int)(v62 >>> 32)) >>> 32);
            v401 = (byte)v62;
            v374 = (byte)v62;
            if ((((int)0) >= v60.length) || (((int)0) < 0)) {
                // label LABEL_348:
                // goto LABEL_361;
            }
            NativeSupport.setByteArrayRegion(v60, (int)0, 1, v374);
            while (1) {
                v374 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v60 == 0) {
                    break;
                }
                if ((((int)1) >= v60.length) || (((int)1) < 0)) {
                    // goto LABEL_348;
                }
                NativeSupport.setByteArrayRegion(v60, (int)1, 1, v374);
                if (0 >= 0xFF) {
                    v444 = Cipher.getInstance(v51);
                    v445 = SecretKeyFactory.getInstance(v56);
                    SecretKeyFactory.getInstance(v56) = v445;
                } else {
                    v150 = 0 + 1;
                }
                if (8 == 64) {
                    if (v60 == 0) {
                        break;
                    }
                    super.<init>(v60);
                    if ((SecretKeyFactory.getInstance(v56)) == 0) {
                        break;
                    }
                    v160 = new IvParameterSpec();
                    if (v160 != 0) {
                        if (v160 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v444 == 0) {
                            break;
                        }
                        v444.init(2, SecretKeyFactory.getInstance(v56).generateSecret(v60), v160);
                        v166 = new byte[8];
                        if (v166 != 0) {
                            if (((int)0) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v395 = (int)(SHIBYTE(0x7279B4A6D852126D));
                            NativeSupport.setByteArrayRegion(v166, (int)0, 1, v395);
                            if (((int)1) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v394 = (int)(SBYTE6(0x7279B4A6D852126D));
                            NativeSupport.setByteArrayRegion(v166, (int)1, 1, v394);
                            if (((int)2) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v393 = (int)(SBYTE5(0x7279B4A6D852126D));
                            NativeSupport.setByteArrayRegion(v166, (int)2, 1, v393);
                            v174 = (int)(0x7279B4A6D852126D >>> 32);
                            v174 = SBYTE4(0x7279B4A6D852126D);
                            if (((int)3) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v166, (int)3, 1, v174);
                            v177 = 0x7279B4A6D852126D >> 24;
                            v177 = SBYTE3(0x7279B4A6D852126D);
                            if (((int)4) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v166, (int)4, 1, v177);
                            v180 = 0x7279B4A6D852126D >> 16;
                            v180 = SBYTE2(0x7279B4A6D852126D);
                            if (((int)5) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v166, (int)5, 1, v180);
                            v183 = 0x7279B4A6D852126D >> 8;
                            v183 = SBYTE1(0x7279B4A6D852126D);
                            if (((int)6) >= v166.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v166, (int)6, 1, v183);
                            if ((((int)7) >= v166.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v166, (int)7, 1, &0x7279B4A6D852126D);
                            if (v55 == 0) {
                                break;
                            }
                            v189 = v55.doFinal(v166);
                            if ((v55.doFinal(v166)) == 0) {
                                break;
                            }
                            v190 = v55.doFinal(v166).length;
                            if (((int)0) >= v190) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v191 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v191, 2);
                            if (((int)1) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v193 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v193, 2);
                            if (((int)2) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v195 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v195, 2);
                            if (((int)3) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            v197 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v197, 2);
                            if (((int)4) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            v199 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v199, 2);
                            if (((int)5) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            v201 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v201, 2);
                            if (((int)6) >= v189.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            v203 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v203, 2);
                            if ((((int)7) >= v189.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            v205 = GetPrimitiveArrayCritical(v189, 0);
                            ReleasePrimitiveArrayCritical(v189, v205, 2);
                            if (v150 == 255) {
                            } else {
                                v206 = v150 + 1;
                            }
                            NR.b = 0x7279B4A6D852126D;
                            v214 = new HashMap();
                            if (v214 != 0) {
                                if (v214 == 0) {
                                    break;
                                }
                                super.<init>(13);
                                NR.e = v214;
                                if (((int)(NativeSupport.raw(73434, v406))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v220 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v406 = v220.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v222 = NewGlobalRef(v406);
                                    v219 = sub_46EF4360ED20(a1, 73434, v222);
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.getInstance == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v226 = Cipher.getInstance(v219);
                                if (((int)(NativeSupport.raw(73435, v405))) != 0) {
                                } else {
                                    __rdtsc();
                                    v228 = NativeSupport.newString(&4522052);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v405 = v228.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v230 = NewGlobalRef(v405);
                                    v227 = sub_46EF4360ED20(a1, 73435, v230);
                                }
                                if (SecretKeyFactory.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (SecretKeyFactory.getInstance == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v234 = new byte[8];
                                if (v234 == 0) {
                                    // goto LABEL_4;
                                }
                                v374 = __PAIR64__((int)(v62 >>> 32), v401);
                                if ((((int)0) >= v234.length) || (((int)0) < 0)) {
                                    // goto LABEL_348;
                                }
                                NativeSupport.setByteArrayRegion(v234, (int)0, 1, v374);
                                while (1) {
                                    v245 = ((long)(v14 << 8)) >> 56;
                                    v374 = (int)(((int)(v245 >>> 32)) >>> 32);
                                    v374 = (byte)v245;
                                    if (v234 == 0) {
                                        // goto LABEL_360;
                                    }
                                    if ((((int)1) >= v234.length) || (((int)1) < 0)) {
                                        // goto LABEL_348;
                                    }
                                    NativeSupport.setByteArrayRegion(v234, (int)1, 1, v374);
                                    if (v206 >= 0xFF) {
                                        v441 = Cipher.getInstance(v219);
                                        v442 = SecretKeyFactory.getInstance(v227);
                                        SecretKeyFactory.getInstance(v227) = v442;
                                    } else {
                                        ++v239;
                                    }
                                    v237 = 8 + 8;
                                    if (8 == 56) {
                                        if (v234 == 0) {
                                            // goto LABEL_360;
                                        }
                                        super.<init>(v234);
                                        if ((SecretKeyFactory.getInstance(v227)) == 0) {
                                            // goto LABEL_360;
                                        }
                                        v258 = new IvParameterSpec();
                                        if (v258 != 0) {
                                            if (v258 == 0) {
                                                // goto LABEL_360;
                                            }
                                            super.<init>(new byte[8]);
                                            if (v441 == 0) {
                                                // goto LABEL_360;
                                            }
                                            v441.init(2, SecretKeyFactory.getInstance(v227).generateSecret(v234), v258);
                                            v263 = new long[2];
                                            if (v263 != 0) {
                                                if (((int)(NativeSupport.raw(73436, v404))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v266 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v404 = v266.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v268 = NewGlobalRef(v404);
                                                    v265 = sub_46EF4360ED20(a1, 73436, v268);
                                                }
                                                v409 = sub_46EF4360F510(a1, v265);
                                                while (1) {
                                                    v399 = 0;
                                                    v401 = 8;
                                                    if (self.substring == 0) {
                                                        break;
                                                    }
                                                    if (v265 == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (((int)(NativeSupport.raw(73437, v403))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v278 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v403 = v278.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v280 = NewGlobalRef(v403);
                                                        v277 = sub_46EF4360ED20(a1, 73437, v280);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if ((v265.substring(0, 8)) == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v282 = v265.substring(0, 8).getBytes(v277);
                                                    if (v282 == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    if (((int)0) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v284 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v284, 2);
                                                    if (((int)1) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v286 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v286, 2);
                                                    if (((int)2) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v288 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v288, 2);
                                                    if (((int)3) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v290 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v290, 2);
                                                    if (((int)4) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v292 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v292, 2);
                                                    if (((int)5) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v294 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v294, 2);
                                                    if (((int)6) >= v282.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v296 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v296, 2);
                                                    if ((((int)7) >= v282.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v298 = GetPrimitiveArrayCritical(v282, 0);
                                                    ReleasePrimitiveArrayCritical(v282, v298, 2);
                                                    v299 = LOBYTE(*(v298 + ((int)7)));
                                                    v300 = new byte[8];
                                                    if (v300 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v374 = (int)(SHIBYTE(v299));
                                                    if (((int)0) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)0, 1, v374);
                                                    v374 = (int)(SBYTE6(v299));
                                                    if (((int)1) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)1, 1, v374);
                                                    v374 = (int)(SBYTE5(v299));
                                                    if (((int)2) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)2, 1, v374);
                                                    v308 = (int)(v299 >>> 32);
                                                    v308 = SBYTE4(v299);
                                                    if (((int)3) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)3, 1, v308);
                                                    v311 = v299 >> 24;
                                                    v311 = SBYTE3(v299);
                                                    if (((int)4) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)4, 1, v311);
                                                    v314 = v299 >> 16;
                                                    v314 = SBYTE2(v299);
                                                    if (((int)5) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)5, 1, v314);
                                                    v317 = v299 >> 8;
                                                    v317 = SBYTE1(v299);
                                                    if (((int)6) >= v300.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)6, 1, v317);
                                                    v374 = (int)(((int)(v299 >>> 32)) >>> 32);
                                                    v374 = (byte)v299;
                                                    if ((((int)7) >= v300.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v300, (int)7, 1, v374);
                                                    if (Cipher.class == 0) {
                                                        break;
                                                    }
                                                    if (self.doFinal == 0) {
                                                        break;
                                                    }
                                                    if (v226 == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v323 = v226.doFinal(v300);
                                                    if ((v226.doFinal(v300)) == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    v324 = v226.doFinal(v300).length;
                                                    if (((int)0) >= v324) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v325 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v325, 2);
                                                    if (((int)1) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v327 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v327, 2);
                                                    if (((int)2) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v329 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v329, 2);
                                                    if (((int)3) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v331 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v331, 2);
                                                    if (((int)4) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v333 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v333, 2);
                                                    if (((int)5) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v335 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v335, 2);
                                                    if (((int)6) >= v323.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v337 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v337, 2);
                                                    if ((((int)7) >= v323.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v339 = GetPrimitiveArrayCritical(v323, 0);
                                                    ReleasePrimitiveArrayCritical(v323, v339, 2);
                                                    if (0 < 0xFF) {
                                                        v346 = 0 + 1;
        }
                                                    if (v263 == 0) {
                                                        // goto LABEL_360;
                                                    }
                                                    if ((((int)v399) >= v263.length) || (((int)v399) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v424 = LOBYTE(*(v298 + ((int)7)));
                                                    SetLongArrayRegion(v263, (int)v399, 1, v424);
                                                    if (((int)v401) >= v409) {
                                                        NR.c = v263;
                                                        v362 = new ConcurrentHashMap();
                                                        if (v362 != 0) {
                                                            if (v362 == 0) {
                                                                // goto LABEL_360;
                                                            }
                                                            super.<init>();
                                                            NR.d = v362;
                                                        }
                                                        // goto LABEL_4;
                                                    }
                                                    if (0 == 255) {
                                                    } else {
                                                        v351 = 0 + 1;
                                                    }
                                                    v353 = v401 + 8;
                                                    v274 = v399 + 1;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_360:
            // label LABEL_361:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
