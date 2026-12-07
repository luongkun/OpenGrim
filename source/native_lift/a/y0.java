package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/y0
public class y0 extends yN {

    public static String r; // Ljava/lang/String;
    private static o h; // La/o;
    private static float Z; // F
    private jP m; // La/jP;
    private boolean K; // Z
    private static long a; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap n; // Ljava/util/concurrent/ConcurrentMap;
    private static Map u; // Ljava/util/Map;
    private static Object[] v; // [Ljava/lang/Object;
    private static String[] y; // [Ljava/lang/String;

    public y0(yg arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42d27120  (()V)
    // lift confidence: medium
    public static void O() {
            long v10;
            long v15;
            long v16;
            long v21;
            long v23;
            long v30;
            long v35;
            long v38;
            long v46;
            long v48;
            long v54;
            long v55;
            long v58;

        if (((int)(NativeSupport.raw(3346, v58))) == 0) {
            v21 = Object.lookup();
            return;
            v23 = new Class[3];
            v23[0] = MethodHandles.Lookup.class;
            v23[1] = String.class;
            v23[2] = MethodType.class;
            v30 = MethodType.methodType();
            v55 = &aBxes[2];
            v21.findStatic();
            return;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, Object.class);
            v35[1] = Long.TYPE;
            v35[2] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v21;
            v48[1] = "r";
            v48[2] = v46;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(a1, 3346, v54);
        }
        v10 = new Object[3];
        v10[0] = y0.h;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d27ac0  (()V)
    // lift confidence: medium
    public void T() {
            long v11;
            long v15;
            long v19;
            long v23;
            int v25;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            Object[] v70 = new Object[10];

        if (self.m == 0) {
            // label LABEL_37:
            return;
        }
        self.m.l();
        if (((int)(NativeSupport.raw(3348, stack))) == 0) {
            v33 = Object.lookup();
            return;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return;
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23.intValue();
        self.K = v25;
        super.T();
        return;
        // goto LABEL_37;
    }

    public void k(_F arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void U() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef42d28810  (()La/eX;)
    // lift confidence: low
    protected eX r() {
        Object[] stack = new Object[256];
            long v4;

        v4 = new eX();
        if (v4 != 0) {
            super.<init>(1141309440, stack[1]);
        }
            return v4 = new eX();
    }

    private static y0 U(long arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42d288f0  ((SII)Ljava/util/List;)
    // lift confidence: medium
    private static List n(short arg0, int arg1, int arg2) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v32;
            long v34;
            long v36;
            long v42;
            long v43;
            long v47;
            long v48;
            long v52;
            long v55;
            long v63;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v94;
            long v99;
            long v105;
            long v108;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v136;
            long v141;
            long v144;
            long v152;
            long v154;
            long v160;
            long v162;
            long v164;
            long v171;
            long v176;
            long v179;
            long v187;
            long v189;
            long v195;
            long v199;
            long v200;
            long v201;
            long v203;
            long v206;
            long v208;

        if (((int)(NativeSupport.raw(3350, v206))) == 0) {
            v52 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v199 = &aBxes[2];
            v208 = v52.findStatic();
            return null;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v52;
            v78[1] = "Z";
            v78[2] = v76;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 3350, v84);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3351, v206))) == 0) {
            v86 = Object.lookup();
            return null;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v94 = MethodType.methodType();
            return null;
            v200 = &aBxes[2];
            v208 = v86.findStatic();
            return null;
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v86;
            v110[1] = "Z";
            v110[2] = v108;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 3351, v114);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 | v16) == 0) {
            List.of();
            return null;
            v32 = NativeSupport.exceptionOccurred();
            v34 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(3354, v206))) == 0) {
                        v162 = Object.lookup();
                        return null;
                        v164 = new Class[3];
                        v164[0] = MethodHandles.Lookup.class;
                        v164[1] = String.class;
                        v164[2] = MethodType.class;
                        v171 = MethodType.methodType();
                        return null;
                        v203 = &aBxes[2];
                        v162.findStatic();
                        return null;
                        v176 = new Class[3];
                        v179 = env;
                        NativeSupport.raw(a1, v176, 0, Object.class);
                        v176[1] = Long.TYPE;
                        v176[2] = Long.TYPE;
                        v187 = MethodType.methodType();
                        v189 = new Object[3];
                        v189[0] = v162;
                        v189[1] = "Z";
                        v189[2] = v187;
                        v206 = InternalUtil.invokeMethodHandle();
                        v206 = InternalUtil.spreadOf();
                        v195 = NewGlobalRef(v206);
                        v206 = sub_46EF4360ED20(a1, 3354, v195);
                    }
                    v36 = new Object[3];
                    v36[0] = v32;
                    v42 = Long.valueOf();
                    v36[1] = v42;
                    v43 = Long.valueOf();
                    v36[2] = v43;
                    v47 = InternalUtil.invokeSpread();
                    if (v47 == 0) {
                        return null;
                    }
                    v48 = env;
                    // label LABEL_136:
                    NativeSupport.raw(a1, v47);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v48 = env;
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(3356, v206))) == 0) {
            v127 = Object.lookup();
            return null;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v136 = MethodType.methodType();
            return null;
            v201 = &aBxes[2];
            v127.findStatic();
            return null;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v127;
            v154[1] = "r";
            v154[2] = v152;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 3356, v160);
        }
        v116 = new Object[3];
        v116[0] = v28;
        v121 = Long.valueOf();
        v116[1] = v121;
        v122 = Long.valueOf();
        v116[2] = v122;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42d2ac10  ((JLa/Pe;)La/jP;)
    // lift confidence: low
    private static jP lambda$made$0(long arg0, Pe arg1) {
            long v11;
            long v12;
            long v14;
            long v18;
            long v24;
            long v25;
            long v29;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v46;
            long v48;
            long v52;
            long v54;
            long v57;
            long v63;
            long v69;
            long v72;
            long v80;
            long v82;
            long v88;
            long v106;
            long v109;
            long v112;
            long v118;
            long v132;
            long v134;
            long v136;
            long v139;
            long v145;
            long v147;
            long v153;
            long v168;
            long v170;
            long v176;
            long v179;
            long v182;
            long v190;
            long v194;
            long v208;
            long v210;
            long v214;
            long v218;
            long v222;
            long v226;
            long v232;
            long v234;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v255;
            long v256;
            long v257;
            long v258;
            int v259;
            int v260;

        v11 = arg0 ^ y0.a;
        v257 = 48;
        v12 = v11 ^ 0x259553486E84;
        v255 = v11 ^ 0x259553486E84;
        v256 = v11 ^ 0x259553486E84;
        v14 = new jP();
        if (v14 != 0) {
            if (((int)(NativeSupport.raw(3358, v245))) == 0) {
                v54 = Object.lookup();
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                v232 = &aBxes[2];
                v54.findStatic();
                return null;
                v69 = new Class[3];
                v72 = env;
                NativeSupport.raw(a1, v69, 0, Object.class);
                v69[1] = Long.TYPE;
                v69[2] = Long.TYPE;
                v80 = MethodType.methodType();
                v82 = new Object[3];
                v82[0] = v54;
                v82[1] = "r";
                v82[2] = v80;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v88 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 3358, v88);
            }
            v18 = new Object[3];
            v18[0] = arg1;
            v24 = Long.valueOf();
            v18[1] = v24;
            v25 = Long.valueOf();
            v18[2] = v25;
            v29 = InternalUtil.invokeSpread();
            v257 = v11 >> 48;
            v258 = v12 >> 16;
            v259 = (int)v12;
            if (((int)(NativeSupport.raw(3359, v245))) == 0) {
                v250 = Object.lookup();
                return null;
                v246 = new Class[0];
                v247 = MethodType.methodType();
                v244 = new Class[3];
                v244[0] = Short.TYPE;
                v244[1] = Integer.TYPE;
                v244[2] = Integer.TYPE;
                v234 = (int)(((int)(v244 >>> 32)) >>> 32);
                v248 = MethodType.methodType();
                v234 = 6;
                v251 = MethodHandleNatives.linkMethodHandleConstant();
                v106 = new Class[0];
                v252 = MethodType.methodType();
                v109 = new Class[6];
                v112 = env;
                NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                v109[1] = String.class;
                v109[2] = MethodType.class;
                v109[3] = MethodType.class;
                v109[4] = MethodHandle.class;
                v109[5] = MethodType.class;
                v118 = MethodType.methodType();
                v248 = v250.findStatic();
                v249 = new Class[3];
                v249[0] = Short.TYPE;
                v249[1] = Integer.TYPE;
                v249[2] = Integer.TYPE;
                v132 = MethodType.methodType();
                v134 = new Object[6];
                v134[0] = v250;
                v134[1] = "get";
                v134[2] = v132;
                v134[3] = v247;
                v134[4] = v251;
                v136 = env;
                NativeSupport.raw(a1, v134, 5, v252);
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v139 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 3359, v139);
            }
            v31 = new Object[3];
            v35 = Short.valueOf();
            v31[0] = v35;
            v40 = Integer.valueOf();
            v31[1] = v40;
            v41 = Integer.valueOf();
            v31[2] = v41;
            v45 = InternalUtil.invokeSpread();
            v46 = v11 ^ 0x43A306A0594E;
            v258 = (int)(v46 >>> 32);
            v259 = ((int)v46) >> 16;
            v260 = (int)v46;
            if (((int)(NativeSupport.raw(3361, v245))) == 0) {
                v250 = Object.lookup();
                v145 = env;
                v246 = NativeSupport.raw(a1, Void.class);
                v147 = new Class[1];
                v147[0] = Object.class;
                v251 = MethodType.methodType();
                v153 = new Class[4];
                v153[0] = Integer.TYPE;
                v153[1] = Short.TYPE;
                v153[2] = Character.TYPE;
                v168 = env;
                NativeSupport.raw(a1, v153, 3);
                v170 = MethodType.methodType();
                v247 = MethodHandleNatives.linkMethodHandleConstant();
                v176 = new Class[1];
                v176[0] = WN.class;
                v252 = MethodType.methodType();
                v179 = new Class[6];
                v182 = env;
                NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v179[3] = MethodType.class;
                v179[4] = MethodHandle.class;
                v179[5] = MethodType.class;
                v190 = MethodType.methodType();
                v250 = v250.findStatic();
                v194 = new Class[3];
                v194[0] = Integer.TYPE;
                v194[1] = Short.TYPE;
                v194[2] = Character.TYPE;
                v208 = MethodType.methodType();
                v210 = new Object[6];
                v210[0] = v250;
                v210[1] = "accept";
                v210[2] = v208;
                v210[3] = v251;
                v210[4] = v247;
                v210[5] = v252;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v214 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 3361, v214);
            }
            v48 = new Object[3];
            v52 = Integer.valueOf();
            v48[0] = v52;
            v218 = Short.valueOf();
            v48[1] = v218;
            v222 = Character.valueOf();
            v48[2] = v222;
            v226 = InternalUtil.invokeSpread();
            super.<init>(v29);
        }
    }

    // native EA: 0x46ef42d2d7b0  ((ISCLa/WN;)V)
    // lift confidence: high
    private static void lambda$made$1(int arg0, short arg1, char arg2, WN arg3) {
            long v8;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v29;
            long v31;
            long v38;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v62;
            Object[] v64 = new Object[2];
            long v66;

        v8 = ((long)arg0) << 32;
        v66 = (int)arg1;
        v66 = ((v8 | arg2) | ((long)((int)(arg1 << 16)))) ^ y0.a;
        if (((int)(NativeSupport.raw(3364, stack))) == 0) {
            v29 = Object.lookup();
            return;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v62 = &aBxes[2];
            return;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v54[1] = "Z";
            v54[2] = v52;
            v60 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v26 = v24.Q();
            if (v26 != 0) {
                v26.A(arg3);
                return;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42d2e1e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42d2e1f0  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String b(byte[] arg0) {
            long v7;
            int v8;
            int v9;
            int v12;
            long v14;
            long v17;
            int v19;
            long v20;
            int v21;
            long v23;
            long v24;
            Object v25;
            long v28;
            int v29;
            String v33;
            long v41;
            int v47;
            String v48;
            String v50;
            Object v52;
            Object v53;
            long v54;
            long v55;
            byte v56;
            Object[] v57 = new Object[11];
            int v64;
            long v70;
            long v71;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v70 = arg0.length;
        if (arg0.length >= 0) {
            v7 = new char[(int)arg0.length];
            if (v7 == 0) {
                // goto LABEL_51;
            }
            v70 = 0;
            v71 = arg0.length;
            if (arg0.length > 0) {
                v64 = arg0.length - 2;
                while (1) {
                    v70 = 255;
                    v72 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_48;
                    }
                    if ((((int)v72) >= arg0.length) || (((int)v72) < 0)) {
                        // goto LABEL_54;
                    }
                    v14 = GetPrimitiveArrayCritical(arg0, 0);
                    v71 = *(v14 + ((int)v72));
                    ReleasePrimitiveArrayCritical(arg0, v14, 2);
                    v70 = v70 v71;
                    if (((int)v70) <= 191) {
                        break;
                    }
                    if (((int)v70) <= 223) {
                        v71 = ++v9;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v28 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v28 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v28, 2);
                        v29 = ((v70 & 0x1F) << 6) | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v29;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // label LABEL_54:
                            // goto LABEL_49;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // goto LABEL_32;
                    }
                    v70 = 0;
                    v72 = 2;
                    v71 = v64;
                    if (0 < v64) {
                        v71 = 0 + 1;
                        if (((int)v71) >= arg0.length) {
                            // goto LABEL_54;
                        }
                        if (((int)v71) < 0) {
                            // goto LABEL_54;
                        }
                        v17 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v17 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v17, 2);
                        v72 = 6;
                        v71 = 2;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v19 = ((v70 & 0x3F) << 6) | ((int)(v70 << 12));
                        v20 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v20 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v20, 2);
                        v21 = v19 | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v21;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // label LABEL_32:
                        NativeSupport.raw(a1, v7, v23, 1, v25);
                    }
                    if (0 < 0xFF) {
                        ++v8;
        }
                    v70 = 2 + 1;
                    v71 = arg0.length;
                    ++v9;
                    if ((2 + 1) >= arg0.length) {
                        // goto LABEL_41;
                    }
                }
                v71 = 0;
                v72 = v70;
                if (v7 == 0) {
                    // goto LABEL_48;
                }
                v23 = (int)v71;
                if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                    // goto LABEL_54;
                }
                ++v12;
                v24 = env;
                v25 = v72;
                // goto LABEL_32;
            }
            // label LABEL_41:
            if (String.class == 0) {
                // goto LABEL_51;
            }
            v41 = new String();
            // label LABEL_51:
            if (0 == 0) {
                return null;
            }
            // goto LABEL_52;
            if (v71 != 0) {
                super.method(v72);
                if (0 != 0) {
                    PopLocalFrame(v41);
                }
                return null;
                // goto LABEL_51;
            }
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        if (NegativeArraySizeException.class == 0) {
            // goto LABEL_51;
        }
        if (arg0.length < 0) {
            v47 = -arg0.length;
            v48 = v56;
            do {
                *v48 = (v47 - (10 * 0xA)) | 0x30;
                v50 = --v48;
            } while (v47 > 9);
            *v50 = 45;
        } else {
            do {
                *(--v33) = (arg0.length - (10 * 0xA)) | 0x30;
            } while (arg0.length > 9);
        }
        if ((stack) == (stack)) {
            *((&0) + 1) = 15;
            LOBYTE(0) = 0;
            v53 = &0;
        } else {
            v52 = &0;
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
            if ((*((&0) + 1)) >= 0x10) {
            }
        }
        if ((*((&0) + 1)) >= 0x10) {
            if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                v55 = (*((&0) + 1)) + 1;
            } else {
                v54 = *(0 - 8);
                if (((long)((0 - 8) - v54)) >= 0x20) {
                    sub_46EF43B3873C(0, 0, 0, 0);
                    __debugbreak();
                }
                v55 = (*((&0) + 1)) + 40;
            }
            NativeSupport.raw(v54, v55);
        }
        0 = 0;
        *((&0) + 1) = 15;
        LOBYTE(0) = 0;
        if (0 != 0) {
            // label LABEL_52:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42d2eae0  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7C63;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (y0.class == 0) {
            // goto LABEL_186;
        }
        if (y0.f == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (y0.f == 0) {
            // goto LABEL_183;
        }
        v129 = y0.f.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (y0.class == 0) {
            // goto LABEL_23;
        }
        if (y0.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (y0.j == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, y0.class, y0.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(3375, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 3375, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(3377, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 3377, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, y0.class, y0.j);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (y0.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= y0.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(3384, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 3384, v112);
                                    }
                                    if (y0.e[0] == 0) {
                                        break;
                                    }
                                    v129 = y0.e[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = y0.b(v129);
                                    if (y0.f == 0) {
                                        break;
                                    }
                                    v129 = y0.f.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(3381, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x300079002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 3381, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42d30810  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef42d308e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = y0.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef42d31420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (y0.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (y0.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(3394, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 3394, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(3396, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 3396, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(3397, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 3397, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, y0.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42d325d0  ((IJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1) {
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
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v130;
            long v137;
            long v141;
            long v144;
            long v148;
            long v149;
            long v150;
            long v153;
            long v155;
            long v158;
            long v159;
            long v160;
            long v161;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x17A2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (y0.n == 0) {
            // goto LABEL_206;
        }
        v158 = y0.n.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v25);
        v160 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v27);
        v160 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v29);
        v160 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v31);
        v160 = 7;
        v161 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v161 = (byte)arg1;
        if ((((int)v160) >= v20.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v159 = v6;
        if (y0.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= y0.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(y0.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(y0.k, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v47 = (int)(v158 >>> 32);
        v47 = SBYTE4(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v47);
        v160 = 4;
        v49 = v158 >> 24;
        v49 = SBYTE3(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v49);
        v160 = 5;
        v51 = v158 >> 16;
        v51 = SBYTE2(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v51);
        v160 = 6;
        v53 = v158 >> 8;
        v53 = SBYTE1(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v53);
        v160 = 7;
        v161 = (int)(((int)(v158 >>> 32)) >>> 32);
        v161 = (byte)v158;
        if ((((int)v160) >= v42.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v158 = Thread.currentThread();
        if (v158 == 0) {
            // goto LABEL_206;
        }
        v158 = v158.threadId();
        v158 = Long.valueOf(v158);
        if (y0.u == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = y0.u.get(v158);
        if ((v158 instanceof Object[]) == 0) {
            // goto LABEL_131;
        }
        if (v158 == 0) {
            v158 = 3;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v112 = new Object[(int)v158];
            if (v112 == 0) {
                // goto LABEL_185;
            }
            v159 = 0;
            if (((int)(NativeSupport.raw(3400, v183))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v180 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v183 = v180.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v119 = NewGlobalRef(v183);
                v114 = sub_46EF4360ED20(a1, 3400, v119);
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_188;
            }
            v160 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 1;
            if (((int)(NativeSupport.raw(3403, v182))) != 0) {
            } else {
                __rdtsc();
                v123 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v182 = v123.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v125 = NewGlobalRef(v182);
                v122 = sub_46EF4360ED20(a1, 3403, v125);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // label LABEL_189:
                v144 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v141, Exception.class)) != 0) {
                        v148 = new RuntimeException();
                        if (v148 == 0) {
                            return 0;
                        }
                        if (((int)(NativeSupport.raw(3406, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 3406, v155);
                        }
                        if (v148 == 0) {
                            // goto LABEL_206;
                        }
                        super.<init>(v149);
                        v150 = env;
                        // label LABEL_197:
                        NativeSupport.raw(a1, v148);
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_197;
            }
            v160 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v149);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v148 == 0) {
                // goto LABEL_182;
            }
            v148[(int)v148] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_187:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v130 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v130 == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (self. >= init>) {
                // goto LABEL_185;
            }
            if (v130 == 0) {
                // goto LABEL_182;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (y0.class == 0) {
                // goto LABEL_185;
            }
            if (y0.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (y0.u == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, y0.class, y0.u);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Map.class == 0) {
                // goto LABEL_185;
            }
            if (self.put == 0) {
                // goto LABEL_185;
            }
            if (v158 == 0) {
                // goto LABEL_182;
            }
            v158 = v158.put(v158);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_187;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (self. >= init>) {
            // goto LABEL_185;
        }
        if (v73 == 0) {
            // goto LABEL_182;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 1;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if ((v158 instanceof SecretKeyFactory) == 0) {
            // label LABEL_138:
            // label LABEL_140:
            // goto LABEL_183;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // label LABEL_182:
            // label LABEL_183:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // goto LABEL_186;
        }
        v158 = v158.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 0;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (Cipher.class == 0) {
            // label LABEL_185:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if ((v158 instanceof Cipher) == 0) {
            // goto LABEL_138;
        }
        v159 = 2;
        if ((((int)2) >= v112.length) || (((int)2) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v112[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_140;
        }
        if (Cipher.class == 0) {
            // goto LABEL_185;
        }
        if (self.init == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158.init(v159);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (self.doFinal == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158 = v158.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 4;
        if (v158 == 0) {
            // goto LABEL_206;
        }
        if (((int)v159) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v159) < 0) {
            // goto LABEL_129;
        }
        v93 = GetPrimitiveArrayCritical(v158, 0);
        v158 = *(v93 + ((int)v159));
        ReleasePrimitiveArrayCritical(v158, v93, 2);
        v158 = ((int)v158) << 24;
        v160 = 5;
        if (((int)v160) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        v95 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v95 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v95, 2);
        v158 = (((int)v159) << 16) | v158;
        v160 = 6;
        if ((((((int)v160) >= v158.length) || (((int)v160) < 0)) || (v97 = GetPrimitiveArrayCritical(v158, 0), v159 = *(v97 + ((int)v160)), ReleasePrimitiveArrayCritical(v158, v97, 2), v158 = ((int)(((int)v159) << 8)) | ((int)v158), , v160 = 7, , ((int)v160) >= v158.length)) || (((int)v160) < 0)) {
            // label LABEL_129:
            // goto LABEL_207;
        }
        v99 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v99 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v99, 2);
        v160 = 255;
        v159 = (int)v159;
        v158 = ((int)v159) | ((int)v158);
        v158 = Integer.valueOf(v158);
        if (y0.n == 0) {
            // goto LABEL_206;
        }
        v158 = y0.n.putIfAbsent(v9);
        if (v158 == 0) {
        }
        // label LABEL_13:
        v17 = v158 instanceof Integer;
        if (v17 == 0) {
            // label LABEL_131:
            // goto LABEL_207;
        }
        if (v158 != 0) {
            v158 = v158.intValue();
            return 0;
        }
        // goto LABEL_206;
    }

    // native EA: 0x46ef42d348b0  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef42d34980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v32;
            long v38;
            long v52;
            long v54;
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
            return 0;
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
        v73 = y0.c(v73);
        v32 = new Class[5];
        v32[0] = Integer.TYPE;
        v38 = env;
        NativeSupport.raw(a1, v32, 1, Long.TYPE);
        v32[2] = Integer.TYPE;
        v32[3] = Integer.TYPE;
        v32[4] = Long.TYPE;
        v70 = (int)(((int)(v32 >>> 32)) >>> 32);
        v52 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v54 = new Object[(int)v76];
        if (v54 != 0) {
            v54[0] = Integer.valueOf(v73);
            v54[1] = Long.valueOf(v73);
            v54[2] = Integer.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef42d35580  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (y0.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(3404, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 3404, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(3405, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 3405, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(3407, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 3407, v86);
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

    // native EA: 0x46ef42d367f0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (y0.class == 0) {
            // goto LABEL_138;
        }
        if (y0.y == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y0.y == 0) {
            // goto LABEL_135;
        }
        if (v6 >= y0.y.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (y0.y[0] != 0) {
            // goto LABEL_7;
        }
        if (y0.class == 0) {
            // goto LABEL_138;
        }
        if (y0.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y0.v == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= y0.v.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((y0.v[0] != 0) && ((y0.v[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = y0.v[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (y0.v[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = y0.v[0].toCharArray();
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
                        if (y0.class == 0) {
                            break;
                        }
                        if (y0.y == 0) {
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
                        if (y0.y == 0) {
                            // goto LABEL_135;
                        }
                        y0.y[(int)v6] = v50;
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

    // native EA: 0x46ef42d376b0  (()V)
    // lift confidence: low
    private static void b() {
            long v35;
            long v37;
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            Object[] v331 = new Object[4];
            Object[] v334 = new Object[4];
            Object[] v337 = new Object[3];
            Object[] v339 = new Object[3];
            Object[] v341 = new Object[4];
            Object[] v343 = new Object[5];
            Object[] v346 = new Object[5];
            Object[] v349 = new Object[5];
            Object[] v352 = new Object[5];
            Object[] v355 = new Object[5];
            Object[] v358 = new Object[6];
            Object[] v361 = new Object[6];
            Object[] v364 = new Object[6];
            Object[] v366 = new Object[6];
            Object[] v368 = new Object[8];
            Object[] v371 = new Object[8];
            Object[] v374 = new Object[8];
            Object[] v377 = new Object[4];
            Object[] v378 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[6];
            Object[] v382 = new Object[6];
            Object[] v383 = new Object[6];
            Object[] v384 = new Object[6];
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[11];
            Object[] v388 = new Object[21];

        if (((int)(NativeSupport.raw(3408, v260))) != 0) {
            if (y0.v != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x410046003E0075);
            v260 = v39.intern();
            v41 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(env, 3408, v41);
            if (y0.v != 0) {
                // label LABEL_7:
                y0.v[0] = v260;
                if (((int)(NativeSupport.raw(3409, v259))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x4F001B0002002E);
                    v259 = v43.intern();
                    v45 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 3409, v45);
                }
                y0.v[1] = v259;
                if (((int)(NativeSupport.raw(3410, v258))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x73001200270057);
                    v258 = v46.intern();
                    v48 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 3410, v48);
                }
                y0.v[2] = v258;
                if (((int)(NativeSupport.raw(3411, v257))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v257 = v49.intern();
                    v51 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(env, 3411, v51);
                }
                y0.v[3] = v257;
                if (((int)(NativeSupport.raw(3412, v256))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x4E0046006F001C);
                    v256 = v52.intern();
                    v54 = NewGlobalRef(v256);
                    v256 = sub_46EF4360ED20(env, 3412, v54);
                }
                y0.v[4] = v256;
                if (((int)(NativeSupport.raw(3413, v255))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x350064006C0035);
                    v255 = v55.intern();
                    v57 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 3413, v57);
                }
                y0.v[5] = v255;
                if (((int)(NativeSupport.raw(3414, v254))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x12000900240014);
                    v254 = v58.intern();
                    v60 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 3414, v60);
                }
                y0.v[6] = v254;
                if (((int)(NativeSupport.raw(3415, v253))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v253 = v61.intern();
                    v63 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 3415, v63);
                }
                y0.v[7] = v253;
                y0.v[8] = Void.TYPE;
                if (((int)(NativeSupport.raw(3416, v252))) != 0) {
                    if (y0.y != 0) {
                        // label LABEL_38:
                        y0.y[8] = v252;
                        if (((int)(NativeSupport.raw(3417, v251))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x34000700410068);
                            v251 = v67.intern();
                            v69 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 3417, v69);
                        }
                        y0.v[9] = v251;
                        if (((int)(NativeSupport.raw(3418, v250))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x5D002D00110038);
                            v250 = v70.intern();
                            v72 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 3418, v72);
                        }
                        y0.v[10] = v250;
                        if (((int)(NativeSupport.raw(3419, v249))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x1D000B006F001F);
                            v249 = v73.intern();
                            v75 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 3419, v75);
                        }
                        y0.v[11] = v249;
                        if (((int)(NativeSupport.raw(3420, v248))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v76 = NativeSupport.newString(stack);
                            v248 = v76.intern();
                            v78 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 3420, v78);
                        }
                        y0.v[12] = v248;
                        if (((int)(NativeSupport.raw(3421, v247))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(stack);
                            v247 = v79.intern();
                            v81 = NewGlobalRef(v247);
                            v247 = sub_46EF4360ED20(env, 3421, v81);
                        }
                        y0.v[13] = v247;
                        if (((int)(NativeSupport.raw(3422, v246))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x78002A00700013);
                            v246 = v82.intern();
                            v84 = NewGlobalRef(v246);
                            v246 = sub_46EF4360ED20(env, 3422, v84);
                        }
                        y0.v[14] = v246;
                        y0.v[15] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(3423, v245))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v245 = v35.intern();
                            v37 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 3423, v37);
                        }
                        if (y0.y != 0) {
                            y0.y[15] = v245;
                            if (((int)(NativeSupport.raw(3424, v244))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&0x2F00550003002D);
                                v244 = v85.intern();
                                v87 = NewGlobalRef(v244);
                                v244 = sub_46EF4360ED20(env, 3424, v87);
                            }
                            y0.v[16] = v244;
                            if (((int)(NativeSupport.raw(3425, v243))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&2162790);
                                v243 = v89.intern();
                                v91 = NewGlobalRef(v243);
                                v243 = sub_46EF4360ED20(env, 3425, v91);
                            }
                            y0.v[17] = v243;
                            if (((int)(NativeSupport.raw(3426, v242))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x7D001000030049);
                                v242 = v93.intern();
                                v95 = NewGlobalRef(v242);
                                v242 = sub_46EF4360ED20(env, 3426, v95);
                            }
                            y0.v[18] = v242;
                            if (((int)(NativeSupport.raw(3427, v241))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(stack);
                                v241 = v97.intern();
                                v99 = NewGlobalRef(v241);
                                v241 = sub_46EF4360ED20(env, 3427, v99);
                            }
                            y0.v[19] = v241;
                            if (((int)(NativeSupport.raw(3428, v240))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v101 = NativeSupport.newString(stack);
                                v240 = v101.intern();
                                v103 = NewGlobalRef(v240);
                                v240 = sub_46EF4360ED20(env, 3428, v103);
                            }
                            y0.v[20] = v240;
                            if (((int)(NativeSupport.raw(3429, v239))) != 0) {
                            } else {
                                __rdtsc();
                                v105 = NativeSupport.newString(&0x70016000A003F);
                                v239 = v105.intern();
                                v107 = NewGlobalRef(v239);
                                v239 = sub_46EF4360ED20(env, 3429, v107);
                            }
                            y0.v[21] = v239;
                            if (((int)(NativeSupport.raw(3430, v238))) != 0) {
                            } else {
                                __rdtsc();
                                v109 = NativeSupport.newString(&0xC0010002D005F);
                                v238 = v109.intern();
                                v111 = NewGlobalRef(v238);
                                v238 = sub_46EF4360ED20(env, 3430, v111);
                            }
                            y0.v[22] = v238;
                            if (((int)(NativeSupport.raw(3431, v237))) != 0) {
                            } else {
                                __rdtsc();
                                v113 = NativeSupport.newString(&0x4D00190016006B);
                                v237 = v113.intern();
                                v115 = NewGlobalRef(v237);
                                v237 = sub_46EF4360ED20(env, 3431, v115);
                            }
                            y0.v[23] = v237;
                            if (((int)(NativeSupport.raw(3432, v236))) != 0) {
                            } else {
                                __rdtsc();
                                v117 = NativeSupport.newString(&0x6001D003D0027);
                                v236 = v117.intern();
                                v119 = NewGlobalRef(v236);
                                v236 = sub_46EF4360ED20(env, 3432, v119);
                            }
                            y0.v[24] = v236;
                            if (((int)(NativeSupport.raw(3433, v235))) != 0) {
                            } else {
                                __rdtsc();
                                v121 = NativeSupport.newString(&2228277);
                                v235 = v121.intern();
                                v123 = NewGlobalRef(v235);
                                v235 = sub_46EF4360ED20(env, 3433, v123);
                            }
                            y0.v[25] = v235;
                            if (((int)(NativeSupport.raw(3434, v234))) != 0) {
                            } else {
                                __rdtsc();
                                v125 = NativeSupport.newString(&0x51000D0024003B);
                                v234 = v125.intern();
                                v127 = NewGlobalRef(v234);
                                v234 = sub_46EF4360ED20(env, 3434, v127);
                            }
                            y0.v[26] = v234;
                            if (((int)(NativeSupport.raw(3435, v233))) != 0) {
                            } else {
                                __rdtsc();
                                v129 = NativeSupport.newString(&0x2F006500630068);
                                v233 = v129.intern();
                                v131 = NewGlobalRef(v233);
                                v233 = sub_46EF4360ED20(env, 3435, v131);
                            }
                            y0.v[27] = v233;
                            if (((int)(NativeSupport.raw(3436, v232))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v232 = v133.intern();
                                v135 = NewGlobalRef(v232);
                                v232 = sub_46EF4360ED20(env, 3436, v135);
                            }
                            y0.v[28] = v232;
                            if (((int)(NativeSupport.raw(3437, v231))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v231 = v137.intern();
                                v139 = NewGlobalRef(v231);
                                v231 = sub_46EF4360ED20(env, 3437, v139);
                            }
                            y0.v[29] = v231;
                            if (((int)(NativeSupport.raw(3438, v230))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v141 = NativeSupport.newString(stack);
                                v230 = v141.intern();
                                v143 = NewGlobalRef(v230);
                                v230 = sub_46EF4360ED20(env, 3438, v143);
                            }
                            y0.v[30] = v230;
                            if (((int)(NativeSupport.raw(3439, v229))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v229 = v145.intern();
                                v147 = NewGlobalRef(v229);
                                v229 = sub_46EF4360ED20(env, 3439, v147);
                            }
                            y0.v[31] = v229;
                            if (((int)(NativeSupport.raw(3441, v228))) != 0) {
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
                                v149 = NativeSupport.newString(stack);
                                v228 = v149.intern();
                                v151 = NewGlobalRef(v228);
                                v228 = sub_46EF4360ED20(env, 3441, v151);
                            }
                            y0.v[32] = v228;
                            if (((int)(NativeSupport.raw(3442, v227))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v153 = NativeSupport.newString(stack);
                                v227 = v153.intern();
                                v155 = NewGlobalRef(v227);
                                v227 = sub_46EF4360ED20(env, 3442, v155);
                            }
                            y0.v[33] = v227;
                            if (((int)(NativeSupport.raw(3444, v226))) != 0) {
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
                                v157 = NativeSupport.newString(stack);
                                v226 = v157.intern();
                                v159 = NewGlobalRef(v226);
                                v226 = sub_46EF4360ED20(env, 3444, v159);
                            }
                            y0.v[34] = v226;
                            if (((int)(NativeSupport.raw(3445, v225))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v161 = NativeSupport.newString(stack);
                                v225 = v161.intern();
                                v163 = NewGlobalRef(v225);
                                v225 = sub_46EF4360ED20(env, 3445, v163);
                            }
                            y0.v[35] = v225;
                            if (((int)(NativeSupport.raw(3446, v224))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v165 = NativeSupport.newString(stack);
                                v224 = v165.intern();
                                v167 = NewGlobalRef(v224);
                                v224 = sub_46EF4360ED20(env, 3446, v167);
                            }
                            y0.v[36] = v224;
                            if (((int)(NativeSupport.raw(3447, v223))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v169 = NativeSupport.newString(stack);
                                v223 = v169.intern();
                                v171 = NewGlobalRef(v223);
                                v223 = sub_46EF4360ED20(env, 3447, v171);
                            }
                            y0.v[37] = v223;
                            if (((int)(NativeSupport.raw(3448, v222))) != 0) {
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
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v173 = NativeSupport.newString(stack);
                                v222 = v173.intern();
                                v175 = NewGlobalRef(v222);
                                v222 = sub_46EF4360ED20(env, 3448, v175);
                            }
                            y0.v[38] = v222;
                            if (((int)(NativeSupport.raw(3449, v221))) != 0) {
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
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v177 = NativeSupport.newString(stack);
                                v221 = v177.intern();
                                v179 = NewGlobalRef(v221);
                                v221 = sub_46EF4360ED20(env, 3449, v179);
                            }
                            y0.v[39] = v221;
                            if (((int)(NativeSupport.raw(3450, v220))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v181 = NativeSupport.newString(stack);
                                v220 = v181.intern();
                                v183 = NewGlobalRef(v220);
                                v220 = sub_46EF4360ED20(env, 3450, v183);
                            }
                            y0.v[40] = v220;
                            if (((int)(NativeSupport.raw(3451, v219))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v185 = NativeSupport.newString(stack);
                                v219 = v185.intern();
                                v187 = NewGlobalRef(v219);
                                v219 = sub_46EF4360ED20(env, 3451, v187);
                            }
                            y0.v[41] = v219;
                            if (((int)(NativeSupport.raw(3452, v218))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v189 = NativeSupport.newString(stack);
                                v218 = v189.intern();
                                v191 = NewGlobalRef(v218);
                                v218 = sub_46EF4360ED20(env, 3452, v191);
                            }
                            y0.v[42] = v218;
                            if (((int)(NativeSupport.raw(3453, v217))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v193 = NativeSupport.newString(stack);
                                v217 = v193.intern();
                                v195 = NewGlobalRef(v217);
                                v217 = sub_46EF4360ED20(env, 3453, v195);
                            }
                            y0.v[43] = v217;
                            if (((int)(NativeSupport.raw(3455, v216))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v197 = NativeSupport.newString(stack);
                                v216 = v197.intern();
                                v199 = NewGlobalRef(v216);
                                v216 = sub_46EF4360ED20(env, 3455, v199);
                            }
                            y0.v[44] = v216;
                            if (((int)(NativeSupport.raw(3456, v215))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v201 = NativeSupport.newString(stack);
                                v215 = v201.intern();
                                v203 = NewGlobalRef(v215);
                                v215 = sub_46EF4360ED20(env, 3456, v203);
                            }
                            y0.v[45] = v215;
                            if (((int)(NativeSupport.raw(3457, v214))) != 0) {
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
                                v205 = NativeSupport.newString(stack);
                                v214 = v205.intern();
                                v207 = NewGlobalRef(v214);
                                v214 = sub_46EF4360ED20(env, 3457, v207);
                            }
                            y0.v[46] = v214;
                            if (((int)(NativeSupport.raw(3459, v213))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v209 = NativeSupport.newString(stack);
                                v213 = v209.intern();
                                v211 = NewGlobalRef(v213);
                                v213 = sub_46EF4360ED20(env, 3459, v211);
                            }
                            y0.v[47] = v213;
                            return;
                        }
                        // label LABEL_138:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v252 = v64.intern();
                    v66 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 3416, v66);
                    if (y0.y != 0) {
                        // goto LABEL_38;
                    }
                }
                // goto LABEL_138;
            }
        }
        // goto LABEL_138;
    }

    // native EA: 0x46ef42d3c320  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = y0.e(arg0);
        v54 = v53;
        if (y0.v == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= y0.v.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((y0.v[0] == 0) || (v15 = y0.v[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((y0.v[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (y0.class == 0) {
            // goto LABEL_41;
        }
        if (y0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (y0.y == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, y0.class, y0.y);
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
        if (y0.class == 0) {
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
        if (y0.class == 0) {
            // goto LABEL_41;
        }
        if (y0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, y0.class, y0.v);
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

    // native EA: 0x46ef42d3cb00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef42d3cf80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.c == 0) {
            // goto LABEL_4;
        }
        v30 = y0.c(arg0);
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
                if (y0.class == 0) {
                    // goto LABEL_4;
                }
                if (y0.d == 0) {
                    // goto LABEL_4;
                }
                v30 = y0.d(v30);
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

    // native EA: 0x46ef42d3d360  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.e == 0) {
            // goto LABEL_4;
        }
        v150 = y0.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y0.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (y0.v == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= y0.v.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (y0.v[0] != 0) {
            v16 = y0.v[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (y0.y == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (y0.y == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < y0.y.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (y0.y[0] != 0) {
                        v150 = y0.y[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (y0.y[0] != 0) {
                            v150 = y0.y[0].substring(v151);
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
                            if (y0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (y0.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = y0.f(v150);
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
                            if (y0.y[0] != 0) {
                                v150 = y0.y[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (y0.y[0] != 0) {
                                    v150 = y0.y[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (y0.y[0] != 0) {
                                        v150 = y0.y[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = y0.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (y0.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = y0.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (y0.v == 0) {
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
                                                if (y0.v == 0) {
                                                    // goto LABEL_182;
                                                }
                                                y0.v[(int)v151] = v124;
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
                                                        if (y0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (y0.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = y0.d(v150);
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
                                            if (y0.y[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = y0.y[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(3440, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 3440, v94);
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
                                                if (((int)(NativeSupport.raw(3443, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 3443, v148);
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
                                            if (y0.y[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = y0.y[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = y0.y[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (y0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (y0.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = y0.f(&0x4D110DA18509D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = y0.y[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (y0.class == 0) {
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
        v108 = y0.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (y0.v[0] == 0) {
            // goto LABEL_182;
        }
        v150 = y0.v[0].getKey();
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

    // native EA: 0x46ef42d3f340  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef42d3fac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.c == 0) {
            // goto LABEL_4;
        }
        v37 = y0.c(arg0);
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
                if (y0.class == 0) {
                    // goto LABEL_4;
                }
                if (y0.d == 0) {
                    // goto LABEL_4;
                }
                v37 = y0.d(v37);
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

    // native EA: 0x46ef42d3ff20  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.e == 0) {
            // goto LABEL_4;
        }
        v315 = y0.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y0.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (y0.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= y0.v.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((y0.v[0] == 0) || (v16 = y0.v[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = y0.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (y0.v[0] != 0) {
                v315 = y0.v[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.y == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.y == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.y.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.y[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.y[0].substring(v316);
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
        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.f == 0) {
            // goto LABEL_4;
        }
        v315 = y0.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.y[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.y[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.y[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.y[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.y[0].substring(v316);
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
                if (y0.class == 0) {
                    // goto LABEL_4;
                }
                if (y0.f == 0) {
                    // goto LABEL_4;
                }
                v315 = y0.f(v315);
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
        if (y0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (y0.c == 0) {
                // goto LABEL_4;
            }
            v315 = y0.c(&AbstractMap.SimpleImmutableEntry.y[0]);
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
            if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.y[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3454, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 3454, v105);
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
            if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.y[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = y0.f(&0x4D110DA18509D);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.y[0].getInterfaces();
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
                            if (y0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (y0.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = y0.d(v315);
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
                        if (y0.v == 0) {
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
                        if (y0.v == 0) {
                            // goto LABEL_289;
                        }
                        y0.v[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(3458, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 3458, v172);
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
                        if (((int)(NativeSupport.raw(3460, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 3460, v197);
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
                        if (y0.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y0.v[0].getName();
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
                        if (y0.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y0.v[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.y[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.y[0][0];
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
                                if (((int)(NativeSupport.raw(3461, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 3461, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.y[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.y[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.y[0].toString();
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
                        if (y0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (y0.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = y0.f(&0x4D110DA18509D);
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
            if (y0.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.v == 0) {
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
        if (Class.v == 0) {
            // goto LABEL_289;
        }
        Class.v[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42d43440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 110)) > 5) || (, !(_bittest(&37, (int)(v139 - 110))))) {
            if (((int)v139) != 252) {
                if (y0.class == 0) {
                    // goto LABEL_19;
                }
                if (y0.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (y0.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, y0.class, y0.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (y0.v == 0) {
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
                v139 = NativeSupport.raw(a1, y0.class, y0.v);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (y0.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, y0.class, y0.e, arg4);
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
                                    if (v139 == 90) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (y0.class == 0) {
            // goto LABEL_19;
        }
        if (y0.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, y0.class, y0.g, arg4);
        v20 = env;
        if (y0.v == 0) {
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
        v139 = NativeSupport.raw(a1, y0.class, y0.v);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (y0.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, y0.class, y0.e, arg4);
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
                            case 112:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 115:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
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
        if (((int)(NativeSupport.raw(3465, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 3465, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(3466, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 3466, v111);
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
        if (((int)(NativeSupport.raw(3467, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 3467, v114);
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

    // native EA: 0x46ef42d45250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = y0.b(arg0);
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

    // native EA: 0x46ef42d458d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite e(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (y0.class == 0) {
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
        if (y0.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(3462, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 3462, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(3463, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 3463, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(3464, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 3464, v79);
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
            super.<init>(v86, y0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42d46a80  (()V)
    // lift confidence: low
    private static void _cedbac3e6b3099a985a524e5996b9614() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v36;
            long v40;
            long v43;
            int v44;
            int v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v54;
            int v55;
            long v62;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            int v78;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            long v114;
            long v119;
            long v121;
            long v127;
            long v131;
            long v141;
            long v143;
            long v149;
            long v151;
            long v155;
            long v159;
            long v163;
            long v169;
            long v174;
            long v175;
            long v177;
            long v182;
            long v183;
            long v185;
            long v189;
            long v192;
            int v193;
            int v194;
            long v201;
            int v203;
            long v214;
            long v219;
            long v221;
            long v222;
            long v224;
            int v230;
            long v233;
            long v234;
            long v236;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            int v260;
            int v262;
            long v264;
            int v265;
            long v267;
            int v268;
            long v270;
            int v271;
            long v273;
            int v274;
            int v276;
            int v280;
            long v281;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v304;
            int v313;
            int v314;
            long v323;
            long v329;
            long v343;
            long v348;
            long v349;
            long v351;
            long v353;
            long v356;
            long v364;
            long v369;
            long v372;
            long v377;
            long v383;
            long v385;
            long v389;
            long v393;
            long v403;
            long v408;
            long v409;
            long v410;
            long v411;
            long v414;
            long v415;
            long v416;
            long v418;
            long v431;
            long v432;
            long v433;
            long v434;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            int v493;
            int v496;
            Object[] v497 = new Object[2];
            Object[] v499 = new Object[2];
            Object[] v501 = new Object[4];
            Object[] v503 = new Object[4];
            Object[] v504 = new Object[6];
            Object[] v505 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v408 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v408 == 0) {
            // goto LABEL_405;
        }
        v408 = v408.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.LJ == 0) {
            // goto LABEL_4;
        }
        v408 = odd.LJ(v408);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.a == 0) {
            // goto LABEL_4;
        }
        y0.a = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = y0.a ^ 0x169C0FF2B5AA;
        v408 = (int)(((y0.a ^ 0x169C0FF2B5AA) >> 32) >>> 32);
        v410.m256i_i64[0] = 0x70EAA77B374D;
        v15 = y0.a ^ 0x6676A88982E7;
        v409 = y0.a ^ 0x6676A88982E7;
        v408 = 48;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v408 = new Object[(int)v408];
        if (v408 == 0) {
            // goto LABEL_4;
        }
        if (y0.v == 0) {
            // goto LABEL_4;
        }
        y0.v = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v408 = 48;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v408 = new String[(int)v408];
        if (v408 == 0) {
            // goto LABEL_4;
        }
        if (y0.y == 0) {
            // goto LABEL_4;
        }
        y0.y = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y0.b == 0) {
            // goto LABEL_4;
        }
        y0.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v410.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_405;
        }
        super.<init>(v410);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y0.class == 0) {
            // goto LABEL_4;
        }
        if (y0.j == 0) {
            // goto LABEL_4;
        }
        y0.j = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(3469, v444))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v444 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v444);
            v31 = sub_46EF4360ED20(a1, 3469, v48);
        }
        v408 = Cipher.getInstance(v31);
        v409 = (int)(((int)(v408 >>> 32)) >>> 32);
        v409 = 2;
        if (((int)(NativeSupport.raw(3471, v443))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v443 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v443);
            v36 = sub_46EF4360ED20(a1, 3471, v51);
        }
        v410.m256i_i64[0] = v36;
        v410.m256i_i64[0] = SecretKeyFactory.getInstance(v410);
        v410.m256i_i32[2] = 8;
        v40 = new byte[8];
        v410.m256i_i64[1] = v40;
        if (v40 != 0) {
            v410.m256i_i64[2] = v40;
            v410.m256i_i32[6] = 0;
            v434 = HIBYTE(y0.a);
            v418 = SHIBYTE(y0.a);
            v411 = (int)(SHIBYTE(y0.a));
            if ((v410.m256i_i32[6] >= v40.length) || (v410.m256i_i32[6] < 0)) {
                // label LABEL_332:
                // goto LABEL_406;
            }
            NativeSupport.setByteArrayRegion(v40, v410.m256i_u32[6], 1, v411);
            while (1) {
                v410.m256i_i64[2] = v410.m256i_i64[1];
                v415 = 1;
                v410.m256i_i32[6] = 1;
                v54 = ((long)(v14 << 8)) >> 56;
                v411 = (int)(((int)(v54 >>> 32)) >>> 32);
                v411 = (byte)v54;
                if (v410.m256i_i64[1] == 0) {
                    break;
                }
                v55 = v410.m256i_i64[1].length;
                if ((v410.m256i_i32[6] >= v55) || (v410.m256i_i32[6] < 0)) {
                    // goto LABEL_332;
                }
                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                if (0 < 0xFF) {
                    ++v45;
                } else {
                    v496 = *v410.m256i_i8;
                    *v410.m256i_i8 = v496;
                }
                v44 = v415 + 1;
                v410.m256i_i32[4] = v415 + 1;
                v410.m256i_i32[6] = 8;
                v43 = 8 + 8;
                v414 = 0;
                if (v43 == 64) {
                    v410.m256i_i64[2] = new DESKeySpec();
                    if (v410.m256i_i64[2] != 0) {
                        *(v410.m256i_u64[2]) = *(v410.m256i_u64[1]);
                        v410.m256i_i64[1] = v410.m256i_i64[3];
                        v410.m256i_i64[2] = v410.m256i_i64[3];
                        v410.m256i_i64[3] = v410.m256i_i64[2];
                        if (v410.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v410.m256i_u64[3]);
                        if (v410.m256i_i64[0] == 0) {
                            break;
                        }
                        v410.m256i_i64[0] = v410.m256i_i64[0].generateSecret(v410.m256i_u64[1]);
                        v62 = new IvParameterSpec();
                        v410.m256i_i64[1] = v62;
                        if (v62 != 0) {
                            v410.m256i_i64[2] = v62;
                            v410.m256i_i32[6] = 8;
                            v410.m256i_i64[3] = new byte[8];
                            if (v410.m256i_i64[3] != 0) {
                                if (v410.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v410.m256i_u64[3]);
                                if (v408 == 0) {
                                    break;
                                }
                                v408.init(v409);
                                v408 = 2;
                                v69 = env;
                                v70 = NativeSupport.raw(a1, (int)v408, String.class, 0);
                                if (v70 != 0) {
                                    v408 = 0;
                                    if (((int)(NativeSupport.raw(3472, v442))) != 0) {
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
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v442 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v442);
                                        v72 = sub_46EF4360ED20(a1, 3472, v75);
                                    }
                                    v408 = sub_46EF4360F510(a1, v72);
                                    v436 = v408;
                                    while (1) {
                                        v431 = v414;
                                        v433 = 0;
                                        v83 = (-1) + 1;
                                        v409 = (-1) + 1;
                                        v84 = (int)(((int)(v409 >>> 32)) >>> 32);
                                        v410.m256i_i32[2] = 32;
                                        v84 = (32 + (-1)) + 1;
                                        v410.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v408 = v72.substring(v409);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v409 = -1;
                                        if (((int)(NativeSupport.raw(3475, v441))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v441 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v441);
                                            v87 = sub_46EF4360ED20(a1, 3475, v90);
                                        }
                                        v410.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v408 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v408.getBytes(v410);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v410.m256i_i64[0] = v409;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v408 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v408.doFinal(v410);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (y0.class == 0) {
                                            break;
                                        }
                                        if (y0.b == 0) {
                                            break;
                                        }
                                        v409 = y0.b(v409);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v409 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v409.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v431) < 0xFF) {
                                            v104 = v431 + 1;
        }
                                        v431 = 0;
                                        v410.m256i_i32[0] = v433;
                                        v410.m256i_i64[0] = v409;
                                        if (v70 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v70[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v408 = 32 + v83;
                                        v409 = __PAIR64__((int)(v408 >>> 32), v436);
                                        if ((32 + v83) >= ((int)v436)) {
                                            y0.e = v70;
                                            v114 = new ConcurrentHashMap();
                                            if (v114 != 0) {
                                                if (v114 == 0) {
                                                    // goto LABEL_405;
                                                }
                                                super.<init>();
                                                y0.f = v114;
                                                v408 = 19775;
                                                v410.m256i_i64[0] = v14;
                                                v409 = y0.a ^ 0x341F74E4FAD668B4;
                                                if (((int)(NativeSupport.raw(3474, v432))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v119 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v127 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v433 = v119.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131 = new Class[2];
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v141 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v143 = new Object[3];
                                                    v143[0] = v119;
                                                    v143[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                    v143[2] = v141;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v432 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v432 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v149 = NewGlobalRef(v432);
                                                    v432 = sub_46EF4360ED20(a1, 3474, v149);
                                                }
                                                v151 = new Object[2];
                                                v155 = Integer.valueOf();
                                                v151[0] = v155;
                                                v159 = Long.valueOf();
                                                v151[1] = v159;
                                                v163 = InternalUtil.invokeSpread();
                                                y0.r = v163;
                                                v169 = new HashMap();
                                                if (v169 != 0) {
                                                    v410.m256i_i32[0] = 13;
                                                    if (v169 == 0) {
                                                        // goto LABEL_405;
                                                    }
                                                    super.<init>(v410);
                                                    y0.u = v169;
                                                    if (((int)(NativeSupport.raw(3477, v440))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v175 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v440 = v175.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v177 = NewGlobalRef(v440);
                                                        v174 = sub_46EF4360ED20(a1, 3477, v177);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v408 = Cipher.getInstance(v174);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v409 = (int)(((int)(v408 >>> 32)) >>> 32);
                                                    v409 = 2;
                                                    if (((int)(NativeSupport.raw(3479, v439))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v183 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v439 = v183.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v185 = NewGlobalRef(v439);
                                                        v182 = sub_46EF4360ED20(a1, 3479, v185);
                                                    }
                                                    v410.m256i_i64[0] = v182;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i64[0] = SecretKeyFactory.getInstance(v410);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i32[2] = 8;
                                                    v189 = new byte[8];
                                                    v410.m256i_i64[1] = v189;
                                                    if (v189 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i64[2] = v189;
                                                    v410.m256i_i32[6] = 0;
                                                    v411 = __PAIR64__((int)(v434 >>> 32), v418);
                                                    if ((v410.m256i_i32[6] >= v189.length) || (v410.m256i_i32[6] < 0)) {
                                                        // goto LABEL_332;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v189, v410.m256i_u32[6], 1, v411);
                                                    while (1) {
                                                        v410.m256i_i64[2] = v410.m256i_i64[1];
                                                        v416 = 1;
                                                        v410.m256i_i32[6] = 1;
                                                        v201 = ((long)(v14 << 8)) >> 56;
                                                        v411 = (int)(((int)(v201 >>> 32)) >>> 32);
                                                        v411 = (byte)v201;
                                                        if (v410.m256i_i64[1] == 0) {
                                                            // goto LABEL_405;
                                                        }
                                                        v203 = v410.m256i_i64[1].length;
                                                        if ((v410.m256i_i32[6] >= v203) || (v410.m256i_i32[6] < 0)) {
                                                            // goto LABEL_332;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                        if (v431 >= 0xFF) {
                                                            v493 = *v410.m256i_i8;
                                                            *v410.m256i_i8 = v493;
                                                        } else {
                                                            ++v194;
                                                        }
                                                        v193 = v416 + 1;
                                                        v410.m256i_i32[4] = v416 + 1;
                                                        v410.m256i_i32[6] = 8;
                                                        v192 = 8 + 8;
                                                        v418 = 0;
                                                        if (v192 == 64) {
                                                            v410.m256i_i64[2] = new DESKeySpec();
                                                            if (v410.m256i_i64[2] != 0) {
                                                                *(v410.m256i_u64[2]) = *(v410.m256i_u64[1]);
                                                                v410.m256i_i64[1] = v410.m256i_i64[3];
                                                                v410.m256i_i64[2] = v410.m256i_i64[3];
                                                                v410.m256i_i64[3] = v410.m256i_i64[2];
                                                                if (v410.m256i_i64[2] == 0) {
                                                                    // goto LABEL_405;
                                                                }
                                                                super.<init>(v410.m256i_u64[3]);
                                                                if (v410.m256i_i64[0] == 0) {
                                                                    // goto LABEL_405;
                                                                }
                                                                v410.m256i_i64[0] = v410.m256i_i64[0].generateSecret(v410.m256i_u64[1]);
                                                                v214 = new IvParameterSpec();
                                                                v410.m256i_i64[1] = v214;
                                                                if (v214 != 0) {
                                                                    v410.m256i_i64[2] = v214;
                                                                    v410.m256i_i32[6] = 8;
                                                                    v410.m256i_i64[3] = new byte[8];
                                                                    if (v410.m256i_i64[3] != 0) {
                                                                        if (v410.m256i_i64[2] == 0) {
                                                                            // goto LABEL_405;
                                                                        }
                                                                        super.<init>(v410.m256i_u64[3]);
                                                                        if (v408 == 0) {
                                                                            // goto LABEL_405;
                                                                        }
                                                                        v408.init(v409);
                                                                        v408 = 2;
                                                                        v219 = new long[2];
                                                                        if (v219 != 0) {
                                                                            v408 = 0;
                                                                            if (((int)(NativeSupport.raw(3481, v438))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v222 = NativeSupport.newString(stack);
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v438 = v222.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v224 = NewGlobalRef(v438);
                                                                                v221 = sub_46EF4360ED20(a1, 3481, v224);
                                                                            }
                                                                            v408 = sub_46EF4360F510(a1, v221);
                                                                            v436 = v408;
                                                                            v409 = 0;
                                                                            v410.m256i_i32[0] = 8;
                                                                            while (1) {
                                                                                v415 = 0;
                                                                                v434 = 8;
                                                                                if (self.substring == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v221 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v408 = v221.substring(v409);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(3482, v437))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v234 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v437 = v234.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v236 = NewGlobalRef(v437);
                                                                                    v233 = sub_46EF4360ED20(a1, 3482, v236);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v408 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v408 = v408.getBytes(v233);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v409 = v415;
                                                                                v410.m256i_i64[0] = v408;
                                                                                v410.m256i_i32[2] = 0;
                                                                                if (v408 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                if (v410.m256i_i32[2] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[2] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v240 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[0] = *(v240 + v410.m256i_i32[2]);
                                                                                ReleasePrimitiveArrayCritical(v408, v240, 2);
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u32[0]) << 56;
                                                                                v410.m256i_i64[1] = v408;
                                                                                v410.m256i_i32[4] = 1;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v242 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v242 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v242, 2);
                                                                                v410.m256i_i64[2] = 2;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 48;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v244 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v244 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v244, 2);
                                                                                v410.m256i_i64[2] = 3;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 40;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v246 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v246 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v246, 2);
                                                                                v410.m256i_i64[2] = 4;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 32;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v248 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v248 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v248, 2);
                                                                                v410.m256i_i64[2] = 5;
                                                                                v410.m256i_i64[0] = (int)(v410.m256i_i32[2] << 24);
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v250 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v250 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v250, 2);
                                                                                v410.m256i_i64[2] = 6;
                                                                                v410.m256i_i64[0] = v410.m256i_u8[8] << 16;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v252 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v252 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v252, 2);
                                                                                v410.m256i_i64[2] = 7;
                                                                                v410.m256i_i64[0] = (int)(v410.m256i_i16[4] << 8);
                                                                                v410.m256i_i64[1] = v408;
                                                                                if ((v410.m256i_i32[4] >= v408.length) || (v410.m256i_i32[4] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v254 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v254 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v254, 2);
                                                                                v410.m256i_i64[0] = v410.m256i_u8[8];
                                                                                v410.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v410.m256i_u64[1]) = *v410.m256i_i8;
                                                                                v410.m256i_i64[0] = v410.m256i_i64[2];
                                                                                v410.m256i_i32[2] = 8;
                                                                                v256 = new byte[8];
                                                                                v410.m256i_i64[1] = v256;
                                                                                if (v256 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v410.m256i_i64[2] = v256;
                                                                                v410.m256i_i32[6] = 0;
                                                                                v411 = (int)(SHIBYTE(v410.m256i_u64[1]));
                                                                                if (v410.m256i_i32[6] >= v256.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v256, v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 1;
                                                                                v411 = (int)(SBYTE6(v410.m256i_u64[1]));
                                                                                v260 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v260) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 2;
                                                                                v411 = (int)(SBYTE5(v410.m256i_u64[1]));
                                                                                v262 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v262) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 3;
                                                                                v264 = (int)(v410.m256i_u64[1] >>> 32);
                                                                                v264 = SBYTE4(v410.m256i_u64[1]);
                                                                                v265 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v265) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v264);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 4;
                                                                                v267 = v410.m256i_u64[1] >> 24;
                                                                                v267 = SBYTE3(v410.m256i_u64[1]);
                                                                                v268 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v268) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v267);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 5;
                                                                                v270 = v410.m256i_u64[1] >> 16;
                                                                                v270 = SBYTE2(v410.m256i_u64[1]);
                                                                                v271 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v271) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v270);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 6;
                                                                                v273 = v410.m256i_u64[1] >> 8;
                                                                                v273 = SBYTE1(v410.m256i_u64[1]);
                                                                                v274 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v274) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v273);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 7;
                                                                                v411 = (int)(((int)(v410.m256i_u64[1] >>> 32)) >>> 32);
                                                                                v411 = (byte)v410.m256i_u64[1];
                                                                                v276 = v410.m256i_i64[1].length;
                                                                                if ((v410.m256i_i32[6] >= v276) || (v410.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[1] = v408;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                if (Cipher.class == 0) {
                                                                                    break;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v410.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v410.m256i_i64[1] = v410.m256i_i64[1].doFinal(v410.m256i_u64[2]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                v410.m256i_i32[4] = 0;
                                                                                if (v410.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v280 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[4] >= v280) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v281 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[2] = *(v281 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v281, 2);
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u32[2]) << 56;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 1;
                                                                                v282 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v282) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v283 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v283 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v283, 2);
                                                                                v410.m256i_i64[3] = 2;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 48;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v284 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v284) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v285 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v285 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v285, 2);
                                                                                v410.m256i_i64[3] = 3;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 40;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v286 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v286) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v287 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v287 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v287, 2);
                                                                                v410.m256i_i64[3] = 4;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 32;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v288 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v288) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v289 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v289 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v289, 2);
                                                                                v410.m256i_i64[3] = 5;
                                                                                v410.m256i_i64[1] = (int)(v410.m256i_i32[4] << 24);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v290 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v290) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v291 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v291 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v291, 2);
                                                                                v410.m256i_i64[3] = 6;
                                                                                v410.m256i_i64[1] = v410.m256i_u8[16] << 16;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v292 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v292) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v293 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v293 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v293, 2);
                                                                                v410.m256i_i64[3] = 7;
                                                                                v410.m256i_i64[1] = (int)(v410.m256i_i16[8] << 8);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v294 = v410.m256i_i64[1].length;
                                                                                if ((v410.m256i_i32[6] >= v294) || (v410.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v295 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v295 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v295, 2);
                                                                                v410.m256i_i64[3] = 255;
                                                                                v410.m256i_i64[1] = v410.m256i_u8[16];
                                                                                *(v410.m256i_u64[1]) = *v410.m256i_i8;
                                                                                v410.m256i_i64[0] = v410.m256i_i64[2];
                                                                                if (v418 < 0xFF) {
                                                                                    v304 = v418 + 1;
        }
                                                                                if (v219 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                if ((((int)v409) >= v219.length) || (((int)v409) < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                SetLongArrayRegion(v219, (int)v409, 1, v410.m256i_i64[0]);
                                                                                v408 = v434;
                                                                                v409 = v436;
                                                                                if (((int)v434) >= ((int)v436)) {
                                                                                    y0.k = v219;
                                                                                    v323 = new ConcurrentHashMap();
                                                                                    if (v323 != 0) {
                                                                                        if (v323 == 0) {
                                                                                            // goto LABEL_405;
                                                                                        }
                                                                                        super.<init>();
                                                                                        y0.n = v323;
                                                                                        v329 = new o();
                                                                                        if (v329 != 0) {
                                                                                            v410.m256i_i64[0] = v15;
                                                                                            if (((int)(NativeSupport.raw(3485, v432))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v415 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                new Class[0];
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v414 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (y0.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodHandleNatives.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v343 = new Class[1];
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v348 = env;
                                                                                                v349 = NativeSupport.raw(a1, Long.class);
                                                                                                v343[0] = v349;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v403 = (int)(((int)(v343 >>> 32)) >>> 32);
                                                                                                v351 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v403 = 6;
                                                                                                v418 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v353 = new Class[0];
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v416 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356 = new Class[6];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[2] = MethodType.class;
                                                                                                v356[3] = MethodType.class;
                                                                                                if (MethodHandle.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[4] = MethodHandle.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[5] = MethodType.class;
                                                                                                v364 = MethodType.methodType();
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
                                                                                                v415 = v415.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v369 = new Class[1];
                                                                                                v369[0] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v372 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v377 = new Object[6];
                                                                                                v377[0] = v415;
                                                                                                v377[1] = "get";
                                                                                                v377[2] = v372;
                                                                                                v377[3] = v414;
                                                                                                v377[4] = v418;
                                                                                                v377[5] = v416;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v432 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v432 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v383 = NewGlobalRef(v432);
                                                                                                v432 = sub_46EF4360ED20(a1, 3485, v383);
                                                                                            }
                                                                                            v385 = new Object[1];
                                                                                            v389 = Long.valueOf();
                                                                                            v385[0] = v389;
                                                                                            v393 = InternalUtil.invokeSpread();
                                                                                            v410.m256i_i64[0] = v393;
                                                                                            if (v329 == 0) {
                                                                                                // goto LABEL_405;
                                                                                            }
                                                                                            super.<init>(v410);
                                                                                            y0.h = v329;
                                                                                        }
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (0 == 255) {
                                                                                } else {
                                                                                    v313 = 0 + 1;
                                                                                }
                                                                                v409 = Long.TYPE;
                                                                                v314 = Long.TYPE + 8;
                                                                                v410.m256i_i32[0] = Long.TYPE + 8;
                                                                                v230 = v415 + 1;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v409 = 32 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v415 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v408 = v415.charAt(v409);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v418) == 255) {
                                        } else {
                                            v78 = v418 + 1;
                                        }
                                        v81 = v408 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_405:
            // label LABEL_406:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
