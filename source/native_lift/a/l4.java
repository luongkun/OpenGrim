package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/l4
public class l4 {

    private static float c; // F
    private static float w; // F
    private static float a; // F
    public static float N; // F
    private static float e; // F
    private static double y; // D
    private static double T; // D
    private static double C; // D
    private static double v; // D
    private static double i; // D
    private static double M; // D
    private static double q; // D
    private static long b; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public l4() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bd47e10  ((La/CEs;La/SI;)F)
    // lift confidence: low
    public static float c(CEs arg0, SI arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x2, CallStaticFloatMethodA x4, CallStaticObjectMethodA x9, ExceptionCheck x197, ExceptionClear x8, ExceptionOccurred x14, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x7, NewGlobalRef x17, NewObjectArray x72, NewStringUTF x34, SetObjectArrayElement x220, Throw x2, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef3bd52a00  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private static float J(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticFloatMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x202, ExceptionClear x12, ExceptionOccurred x30, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x14, NewGlobalRef x19, NewObjectArray x77, NewStringUTF x38, SetObjectArrayElement x241, Throw x3, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef3bd5e4f0  ((La/CEs;)Z)
    // lift confidence: low
    public static boolean d(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v21;
            long v22;
            long v26;
            double v28;
            long v33;
            long v34;
            long v38;
            long v43;
            long v46;
            long v54;
            long v63;
            long v71;
            long v74;
            long v76;
            long v82;
            long v86;

        v9 = l4.b ^ 0x8723788D8F2;
        if (((int)(NativeSupport.raw(31416, v86))) == 0) {
            v43 = Object.lookup();
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v43.findStatic();
            v63 = new Class[4];
            v63[0] = Object.class;
            v63[1] = Float.TYPE;
            v71 = GetStaticObjectField(Long.class);
            v63[2] = v71;
            v63[3] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v43;
            v76[1] = "\u00ec";
            v76[2] = v74;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 31416, v82);
        }
        v11 = new Object[4];
        v11[0] = arg0;
        v16 = Float.valueOf();
        v11[1] = v16;
        v21 = Long.valueOf();
        v11[2] = v21;
        v22 = Long.valueOf();
        v11[3] = v22;
        v26 = InternalUtil.invokeSpread();
        v28 = v26.floatValue();
        v33 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v34 = (int)v28;
        v38 = Float.valueOf(v34);
        if (((int)v28) != 0) {
        // [invalid target] (int)v28[0] = /*value unresolved*/ null;
        }
            return (l4.U((int)v28) != 0);
    }

    // native EA: 0x46ef3bd5f2f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean U(Object[] arg0) {
            byte v7;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            Object[] v67 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_31;
        }
        v7 = arg0[0] instanceof Float;
        if (v7 == 0) {
            // goto LABEL_34;
        }
        if (arg0[0] == 0) {
            // goto LABEL_30;
        }
        arg0[0].floatValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // label LABEL_34:
            // label LABEL_31:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(31417, stack))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "f";
            v58[2] = v56;
            v64 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bd5fe30  ((La/CEs;La/SI;ZZ)Z)
    // lift confidence: low
    public static boolean K(CEs arg0, SI arg1, boolean arg2, boolean arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v59;
            long v60;
            long v62;
            long v64;
            long v71;
            long v79;
            long v82;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v109;
            long v117;
            long v120;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v145;
            long v153;
            long v156;
            long v165;
            long v167;
            long v171;
            long v173;
            long v175;
            long v181;
            long v189;
            long v197;
            long v199;
            long v203;
            long v207;
            long v210;
            long v215;
            long v216;
            long v219;
            long v222;
            long v224;
            long v231;
            long v239;
            long v248;
            long v250;
            long v254;
            long v256;
            long v261;
            long v262;
            long v266;
            boolean v269;
            long v271;
            long v273;
            long v279;
            long v287;
            long v296;
            long v298;
            long v302;
            long v308;
            long v310;
            long v311;
            long v312;
            long v316;
            long v317;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v332;
            long v337;
            long v353;
            long v354;
            long v356;
            long v359;

        v13 = l4.b ^ 0x5D3A5C9444A;
        if (((int)(NativeSupport.raw(31419, v353))) == 0) {
            v62 = Object.lookup();
            return false;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, Object.class);
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v62;
            v93[1] = "\u00ec";
            v93[2] = v91;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31419, v99);
        }
        v15 = new Object[3];
        v15[0] = arg0;
        v20 = Long.valueOf();
        v15[1] = v20;
        v21 = Long.valueOf();
        v15[2] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31420, v353))) == 0) {
            v101 = Object.lookup();
            return false;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v109 = MethodType.methodType();
            return false;
            v101.findStatic();
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v101;
            v131[1] = "\u00ec";
            v131[2] = v129;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31420, v135);
        }
        v28 = new Object[3];
        v28[0] = arg0;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31421, v353))) == 0) {
            v137 = Object.lookup();
            return false;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v145 = MethodType.methodType();
            return false;
            v137.findStatic();
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, Object.class);
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v137;
            v167[1] = "\u00ec";
            v167[2] = v165;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31421, v171);
        }
        v41 = new Object[3];
        v41[0] = arg0;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31422, v353))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            return false;
            v173.findStatic();
            v189 = new Class[3];
            v189[0] = Object.class;
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v173;
            v199[1] = "\u00ec";
            v199[2] = v197;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31422, v203);
        }
        v54 = new Object[3];
        v54[0] = arg0;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v207 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31423, v353))) == 0) {
            v271 = Object.lookup();
            return false;
            v273 = new Class[3];
            v273[0] = MethodHandles.Lookup.class;
            v273[1] = String.class;
            v273[2] = MethodType.class;
            v279 = MethodType.methodType();
            return false;
            v354 = v271.findStatic();
            v287 = new Class[3];
            v287[0] = Object.class;
            v287[1] = Long.TYPE;
            v287[2] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v271;
            v298[1] = "\u00ec";
            v298[2] = v296;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v302 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31423, v302);
        }
        v210 = new Object[3];
        v210[0] = arg0;
        v215 = Long.valueOf();
        v210[1] = v215;
        v216 = Long.valueOf();
        v210[2] = v216;
        v219 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31424, v353))) == 0) {
            v222 = Object.lookup();
            return false;
            v224 = new Class[3];
            v224[0] = MethodHandles.Lookup.class;
            v224[1] = String.class;
            v224[2] = MethodType.class;
            v231 = MethodType.methodType();
            return false;
            v359 = v222.findStatic();
            v239 = new Class[3];
            v239[0] = Object.class;
            v239[1] = Long.TYPE;
            v239[2] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v222;
            v250[1] = "\u00ec";
            v250[2] = v248;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 31424, v254);
        }
        v256 = new Object[3];
        v256[0] = arg0;
        v261 = Long.valueOf();
        v256[1] = v261;
        v262 = Long.valueOf();
        v256[2] = v262;
        v266 = InternalUtil.invokeSpread();
        v269 = (arg1 != 0) && ((arg1 instanceof zr) != 0);
        v356 = 9;
        v308 = Boolean.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_292;
        }
        arg3[0] = /*value unresolved*/ null;
        v310 = Boolean.valueOf(v269);
        if (v269 == 0) {
            // goto LABEL_292;
        }
        v269[0] = /*value unresolved*/ null;
        v311 = (int)(v266.booleanValue());
        v312 = Boolean.valueOf(v311);
        if (((int)(v266.booleanValue())) == 0) {
            // goto LABEL_292;
        }
        // [invalid target] (int)(v266.booleanValue())[0] = /*value unresolved*/ null;
        v316 = Long.valueOf((int)(v266.booleanValue()));
        // [invalid target] (int)(v266.booleanValue())[0] = /*value unresolved*/ null;
        v317 = (int)(v219.booleanValue());
        v322 = Boolean.valueOf(v317);
        if (((int)(v219.booleanValue())) == 0) {
            // goto LABEL_292;
        }
        // [invalid target] (int)(v219.booleanValue())[0] = /*value unresolved*/ null;
        v323 = (int)(v207.booleanValue());
        v324 = Boolean.valueOf(v323);
        if (((int)(v207.booleanValue())) == 0) {
            // goto LABEL_292;
        }
        // [invalid target] (int)(v207.booleanValue())[0] = /*value unresolved*/ null;
        v325 = (int)(v51.booleanValue());
        v326 = Boolean.valueOf(v325);
        if (((int)(v51.booleanValue())) == 0) {
            // goto LABEL_292;
        }
        // [invalid target] (int)(v51.booleanValue())[0] = /*value unresolved*/ null;
        v327 = (int)(v38.booleanValue());
        v328 = Boolean.valueOf(v327);
        if (((int)(v38.booleanValue())) == 0) {
            // goto LABEL_292;
        }
        // [invalid target] (int)(v38.booleanValue())[0] = /*value unresolved*/ null;
        v332 = Double.valueOf(v25.doubleValue());
        v25.doubleValue()[0] = /*value unresolved*/ null;
        v337 = Boolean.valueOf(arg2);
        if (arg2 != 0) {
            arg2[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_292:
        }
    }

    // native EA: 0x46ef3bd64110  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean F(Object[] arg0) {
            byte v10;
            int v14;
            int v17;
            int v20;
            int v23;
            int v26;
            byte v30;
            byte v35;
            byte v42;
            long v44;
            byte v48;
            long v52;
            long v55;
            long v62;
            long v66;
            long v73;
            long v75;
            long v81;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v110;
            long v117;
            long v119;
            long v121;
            long v123;
            long v128;
            long v129;
            long v132;
            long v134;
            long v136;
            long v143;
            long v148;
            long v157;
            long v159;
            long v165;
            long v167;
            long v172;
            long v173;
            long v177;
            long v178;
            Object[] v184 = new Object[9];
            long v185;
            long v186;
            long v187;
            long v189;
            long v192;
            int v193;
            int v194;

        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if (arg0.length <= 9) {
            // label LABEL_3:
            // goto LABEL_214;
        }
        v10 = arg0[9] instanceof Boolean;
        if (v10 == 0) {
            // goto LABEL_124;
        }
        if (arg0[9] == 0) {
            // goto LABEL_213;
        }
        v14 = (int)(arg0[9].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Boolean) == 0) {
            // goto LABEL_126;
        }
        if (arg0[2] == 0) {
            // goto LABEL_213;
        }
        v17 = (int)(arg0[2].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof Boolean) == 0) {
            // goto LABEL_126;
        }
        if (arg0[4] == 0) {
            // goto LABEL_213;
        }
        v20 = (int)(arg0[4].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Boolean) == 0) {
            // goto LABEL_126;
        }
        if (arg0[3] == 0) {
            // goto LABEL_213;
        }
        v23 = (int)(arg0[3].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Boolean) == 0) {
            // goto LABEL_126;
        }
        if (arg0[0] == 0) {
            // goto LABEL_213;
        }
        v26 = (int)(arg0[0].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // goto LABEL_3;
        }
        v30 = arg0[6] instanceof Long;
        if (v30 == 0) {
            // goto LABEL_124;
        }
        if (arg0[6] == 0) {
            // goto LABEL_213;
        }
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_3;
        }
        v35 = arg0[5] instanceof Boolean;
        if (v35 == 0) {
            // label LABEL_124:
            // label LABEL_125:
            // goto LABEL_214;
        }
        if (arg0[5] == 0) {
            // goto LABEL_213;
        }
        v194 = (int)(arg0[5].booleanValue());
        if ((((int)7) >= arg0.length) || (((int)7) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[7] instanceof Boolean) == 0) {
            // label LABEL_126:
            // goto LABEL_125;
        }
        if (arg0[7] == 0) {
            // goto LABEL_213;
        }
        v192 = (int)(arg0[7].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v42 = arg0[1] instanceof Double;
        if (v42 == 0) {
            // goto LABEL_124;
        }
        if (arg0[1] == 0) {
            // goto LABEL_213;
        }
        v44 = (long)(arg0[1].doubleValue());
        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if ((((int)8) >= arg0.length) || (((int)8) < 0)) {
            // goto LABEL_3;
        }
        v48 = arg0[8] instanceof Boolean;
        if (v48 == 0) {
            // goto LABEL_124;
        }
        if (arg0[8] == 0) {
            // goto LABEL_213;
        }
        v193 = (int)(arg0[8].booleanValue());
        v52 = l4.b ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(31425, v186))) == 0) {
            v189 = Object.lookup();
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v187 = v189.findStatic();
            v66 = new Class[2];
            v66[0] = Long.TYPE;
            v66[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v189;
            v75[1] = "f";
            v75[2] = v73;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 31425, v81);
        }
        v83 = new Object[2];
        v89 = Long.valueOf();
        v83[0] = v89;
        v90 = Long.valueOf();
        v83[1] = v90;
        v94 = InternalUtil.invokeSpread();
        if (v94 == 0) {
            if (v26 == 0) {
                return false;
            }
            v96.m128d_f64[0] = 0.0;
            if (v44.m128d_f64[0] <= 0.0) {
                if (v44.m128d_f64[0] >= 0.0) {
                    v26 = (int)((_mm_cmpneq_sd(v44, v96).m128d_f64)[0]);
                }
            }
        }
        if ((v52 > 0x3B5976AAB4A875E3) || (v94 != 0)) {
        } else {
            if (v26 <= 0) {
                return false;
            }
        }
        if ((v94 == 0) && (v26 == 0)) {
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (Boolean.class == 0) {
                // goto LABEL_168;
            }
            if (Boolean.class == 0) {
                // goto LABEL_168;
            }
            v102 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v185 = 6;
            v104 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+8);
            if (v14 == 0) {
                // goto LABEL_166;
            }
            v14[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v106 = Boolean.valueOf(v193);
            if (v193 == 0) {
                // goto LABEL_166;
            }
            v193[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            v102 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v110 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+6);
        // [invalid target] v52 ^ 0x5E98AC9E1777[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Boolean.class == 0) {
                // goto LABEL_168;
            }
            if (Boolean.class == 0) {
                // goto LABEL_168;
            }
            v102 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v117 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+5);
            if (v192 != 0) {
                v192[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v119 = Boolean.valueOf(v194);
                if (v194 != 0) {
                    v194[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_168;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_168;
                    }
                    v121 = Boolean.valueOf(v20);
                    if (v20 != 0) {
                        v20[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        v123 = Boolean.valueOf(v23);
                        if (v23 != 0) {
                            v23[0] = /*value unresolved*/ null;
                            v102 = env;
                            return false;
                            // goto LABEL_168;
                            // goto LABEL_169;
                            // label LABEL_168:
                            v129 = NativeSupport.exceptionOccurred();
                            // goto LABEL_171;
                        }
                    }
                }
            }
            // label LABEL_166:
            v128 = env;
            if (NullPointerException.class == 0) {
                v129 = NativeSupport.raw(a1);
                // label LABEL_171:
                v132 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v129, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(31431, v186))) == 0) {
                            v134 = Object.lookup();
                            return false;
                            v136 = new Class[3];
                            v136[0] = MethodHandles.Lookup.class;
                            v136[1] = String.class;
                            v136[2] = MethodType.class;
                            v143 = MethodType.methodType();
                            return false;
                            v134.findStatic();
                            return false;
                            v148 = new Class[3];
                            v148[0] = Object.class;
                            v148[1] = Long.TYPE;
                            v148[2] = Long.TYPE;
                            v157 = MethodType.methodType();
                            v159 = new Object[3];
                            v159[0] = v134;
                            v159[1] = "f";
                            v159[2] = v157;
                            v186 = InternalUtil.invokeMethodHandle();
                            v186 = InternalUtil.spreadOf();
                            v165 = NewGlobalRef(v186);
                            v186 = sub_46EF4360ED20(a1, 31431, v165);
                        }
                        v167 = new Object[3];
                        v167[0] = v129;
                        v172 = Long.valueOf();
                        v167[1] = v172;
                        v173 = Long.valueOf();
                        v167[2] = v173;
                        v177 = InternalUtil.invokeSpread();
                        if (v177 != 0) {
                            v178 = env;
                            // label LABEL_219:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_213;
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v178 = env;
                // goto LABEL_219;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_168;
            // label LABEL_169:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
    }

    // native EA: 0x46ef3bd665d0  ((La/CEs;La/SI;Z)Z)
    // lift confidence: low
    public static boolean H(CEs arg0, SI arg1, boolean arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v58;
            long v59;
            long v61;
            long v63;
            long v70;
            long v78;
            long v81;
            long v90;
            long v92;
            long v98;
            long v100;
            long v102;
            long v108;
            long v116;
            long v119;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v144;
            long v152;
            long v155;
            long v164;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v189;
            long v197;
            long v199;
            long v203;
            long v207;
            long v210;
            boolean v211;
            long v217;
            long v219;
            long v223;
            long v224;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v248;
            long v250;

        v12 = l4.b ^ 0x376244B41D17;
        if (((int)(NativeSupport.raw(31432, v248))) == 0) {
            v61 = Object.lookup();
            return false;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, Object.class);
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v61;
            v92[1] = "\u00ec";
            v92[2] = v90;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 31432, v98);
        }
        v14 = new Object[3];
        v14[0] = arg0;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31433, v248))) == 0) {
            v100 = Object.lookup();
            return false;
            v102 = new Class[3];
            v102[0] = MethodHandles.Lookup.class;
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v108 = MethodType.methodType();
            return false;
            v100.findStatic();
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v100;
            v130[1] = "\u00ec";
            v130[2] = v128;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 31433, v134);
        }
        v27 = new Object[3];
        v27[0] = arg0;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31434, v248))) == 0) {
            v136 = Object.lookup();
            return false;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v144 = MethodType.methodType();
            return false;
            v136.findStatic();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v136;
            v166[1] = "\u00ec";
            v166[2] = v164;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 31434, v170);
        }
        v40 = new Object[3];
        v40[0] = arg0;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31435, v248))) == 0) {
            v172 = Object.lookup();
            return false;
            v174 = new Class[3];
            v174[0] = MethodHandles.Lookup.class;
            v174[1] = String.class;
            v174[2] = MethodType.class;
            v181 = MethodType.methodType();
            return false;
            v172.findStatic();
            v189 = new Class[3];
            v189[0] = Object.class;
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v172;
            v199[1] = "\u00ec";
            v199[2] = v197;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 31435, v203);
        }
        v53 = new Object[3];
        v53[0] = arg0;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v207 = InternalUtil.invokeSpread();
        v210 = l4.b ^ 0x7BD105945C95;
        v211 = (arg1 != 0) && ((arg1 instanceof zr) != 0);
        v250 = 6;
        v217 = Boolean.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_200;
        }
        arg2[0] = /*value unresolved*/ null;
        v219 = Boolean.valueOf(v211);
        if (v211 == 0) {
            // goto LABEL_200;
        }
        v211[0] = /*value unresolved*/ null;
        v223 = Long.valueOf(v211);
        v211[0] = /*value unresolved*/ null;
        v224 = (int)(v207.booleanValue());
        v229 = Boolean.valueOf(v224);
        if (((int)(v207.booleanValue())) == 0) {
            // goto LABEL_200;
        }
        // [invalid target] (int)(v207.booleanValue())[0] = /*value unresolved*/ null;
        v230 = (int)(v50.booleanValue());
        v231 = Boolean.valueOf(v230);
        if (((int)(v50.booleanValue())) == 0) {
            // goto LABEL_200;
        }
        // [invalid target] (int)(v50.booleanValue())[0] = /*value unresolved*/ null;
        v232 = (int)(v37.booleanValue());
        v233 = Boolean.valueOf(v232);
        if (((int)(v37.booleanValue())) == 0) {
            // goto LABEL_200;
        }
        // [invalid target] (int)(v37.booleanValue())[0] = /*value unresolved*/ null;
        v234 = (int)(v24.booleanValue());
        v235 = Boolean.valueOf(v234);
        if (((int)(v24.booleanValue())) != 0) {
        // [invalid target] (int)(v24.booleanValue())[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_200:
        }
    }

    // native EA: 0x46ef3bd692c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean Y(Object[] arg0) {
            byte v10;
            byte v15;
            long v27;
            long v32;
            long v33;
            long v40;
            long v43;
            long v48;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            byte v73;
            byte v74;
            byte v75;
            long v76;
            long v78;

        if (arg0 == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_51;
        }
        v10 = arg0[4] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_54;
        }
        if (arg0[4] == 0) {
            // goto LABEL_50;
        }
        arg0[4].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v15 = arg0[2] instanceof Boolean;
        if (v15 == 0) {
            // label LABEL_54:
            // label LABEL_55:
            // label LABEL_51:
            return false;
        }
        if (arg0[2] == 0) {
            // goto LABEL_50;
        }
        arg0[2].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Boolean) == 0) {
            // goto LABEL_56;
        }
        if (arg0[0] == 0) {
            // goto LABEL_50;
        }
        arg0[0].booleanValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Boolean) == 0) {
            // goto LABEL_56;
        }
        if (arg0[3] == 0) {
            // goto LABEL_50;
        }
        arg0[3].booleanValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Boolean) == 0) {
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_50;
        }
        v73 = arg0[1].booleanValue();
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        if ((arg0[5] instanceof Boolean) == 0) {
            // goto LABEL_56;
        }
        if (arg0[5] == 0) {
            // label LABEL_50:
            // goto LABEL_51;
        }
        v75 = arg0[5].booleanValue();
        if (arg0.length <= 6) {
            // goto LABEL_3;
        }
        if ((arg0[6] instanceof Boolean) == 0) {
            // label LABEL_56:
            // goto LABEL_55;
        }
        if (arg0[6] == 0) {
            // goto LABEL_50;
        }
        v74 = arg0[6].booleanValue();
        if (((int)(NativeSupport.raw(31436, v76))) == 0) {
            v78 = Object.lookup();
            return false;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v48 = MethodType.methodType();
            v78 = v78.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v78;
            v63[1] = "f";
            v63[2] = v61;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 31436, v69);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bd6a100  (([Ljava/lang/Object;)F)
    // lift confidence: medium
    static float t(Object[] arg0) {
            byte v7;

        if (arg0 == 0) {
            // label LABEL_9:
            // goto LABEL_12;
        }
        if (arg0.length <= 0) {
            // goto LABEL_12;
        }
        v7 = arg0[0] instanceof Float;
        if (v7 == 0) {
            // label LABEL_12:
            return 0.0f;
        }
        if (arg0[0] != 0) {
            arg0[0].floatValue();
            return 0.0f;
        }
        // goto LABEL_9;
    }

    // native EA: 0x46ef3bd6a2a0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float m(Object[] arg0) {
            byte v10;
            byte v15;
            byte v20;

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_32;
        }
        v10 = arg0[3] instanceof Boolean;
        if (v10 == 0) {
            // goto LABEL_35;
        }
        if (arg0[3] == 0) {
            // goto LABEL_31;
        }
        arg0[3].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_35;
        }
        if (arg0[0] == 0) {
            // goto LABEL_31;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v20 = arg0[1] instanceof Float;
        if (v20 == 0) {
            // label LABEL_35:
            // label LABEL_36:
            // label LABEL_32:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // goto LABEL_31;
        }
        arg0[1].floatValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Float) == 0) {
            // goto LABEL_36;
        }
        if (arg0[2] == 0) {
            // label LABEL_31:
            // goto LABEL_32;
        }
        arg0[2].floatValue();
    }

    // native EA: 0x46ef3bd6a780  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float V(Object[] arg0) {
            byte v7;
            byte v15;
            long v21;
            long v26;
            long v27;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            Object[] v67 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_31;
        }
        v7 = arg0[0] instanceof Double;
        if (v7 == 0) {
            // goto LABEL_34;
        }
        if (arg0[0] == 0) {
            // goto LABEL_30;
        }
        arg0[0].doubleValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // label LABEL_34:
            // label LABEL_31:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(31443, stack))) == 0) {
            v33 = Object.lookup();
            return 0.0f;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return 0.0f;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "f";
            v58[2] = v56;
            v64 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bd6b340  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float S(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            byte v20;
            double v22;
            long v31;
            long v35;

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_41;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_44;
        }
        if (arg0[2] == 0) {
            // goto LABEL_40;
        }
        v13 = arg0[2].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v16 = arg0[1] instanceof Float;
        if (v16 == 0) {
            // goto LABEL_44;
        }
        if (arg0[1] == 0) {
            // goto LABEL_40;
        }
        arg0[1].floatValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v20 = arg0[0] instanceof Double;
        if (v20 == 0) {
            // label LABEL_44:
            // label LABEL_41:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // label LABEL_40:
            // goto LABEL_41;
        }
        v22 = arg0[0].doubleValue();
        arg0 = v22;
        v31 = Long.valueOf((v13 ^ l4.b) ^ 0x33BF690BC907);
        // [invalid target] (v13 ^ l4.b) ^ 0x33BF690BC907[0] = /*value unresolved*/ null;
        v35 = Double.valueOf(arg0);
        arg0[length] = /*value unresolved*/ null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bd6bab0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bd6bac0  ((JJ)I)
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
        if (l4.class == 0) {
            // goto LABEL_138;
        }
        if (l4.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (l4.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= l4.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (l4.f[0] != 0) {
            // goto LABEL_7;
        }
        if (l4.class == 0) {
            // goto LABEL_138;
        }
        if (l4.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (l4.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= l4.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((l4.d[0] != 0) && ((l4.d[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = l4.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (l4.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = l4.d[0].toCharArray();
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
                        if (l4.class == 0) {
                            break;
                        }
                        if (l4.f == 0) {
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
                        if (l4.f == 0) {
                            // goto LABEL_135;
                        }
                        l4.f[(int)v6] = v50;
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

    // native EA: 0x46ef3bd6c980  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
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
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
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
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            Object[] v360 = new Object[3];
            Object[] v363 = new Object[3];
            Object[] v365 = new Object[4];
            Object[] v367 = new Object[5];
            Object[] v370 = new Object[5];
            Object[] v373 = new Object[5];
            Object[] v376 = new Object[8];
            Object[] v379 = new Object[8];
            Object[] v382 = new Object[8];
            Object[] v385 = new Object[8];
            Object[] v388 = new Object[8];
            Object[] v391 = new Object[4];
            Object[] v392 = new Object[4];
            Object[] v393 = new Object[8];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[6];
            Object[] v397 = new Object[6];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[6];
            Object[] v402 = new Object[6];
            Object[] v403 = new Object[6];
            Object[] v404 = new Object[6];
            Object[] v405 = new Object[6];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[11];
            Object[] v411 = new Object[18];
            Object[] v412 = new Object[18];
            Object[] v413 = new Object[21];

        if (((int)(NativeSupport.raw(31448, v284))) != 0) {
            if (l4.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4F005500610040);
            v284 = v35.intern();
            v37 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(env, 31448, v37);
            if (l4.d != 0) {
                // label LABEL_7:
                l4.d[0] = v284;
                if (((int)(NativeSupport.raw(31449, v283))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x3D003A0036005A);
                    v283 = v39.intern();
                    v41 = NewGlobalRef(v283);
                    v283 = sub_46EF4360ED20(env, 31449, v41);
                }
                l4.d[1] = v283;
                if (((int)(NativeSupport.raw(31450, v282))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x29005B0073003A);
                    v282 = v42.intern();
                    v44 = NewGlobalRef(v282);
                    v282 = sub_46EF4360ED20(env, 31450, v44);
                }
                l4.d[2] = v282;
                if (((int)(NativeSupport.raw(31451, v281))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x4D007C007D005D);
                    v281 = v45.intern();
                    v47 = NewGlobalRef(v281);
                    v281 = sub_46EF4360ED20(env, 31451, v47);
                }
                l4.d[3] = v281;
                if (((int)(NativeSupport.raw(31452, v280))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x33003D002A002B);
                    v280 = v48.intern();
                    v50 = NewGlobalRef(v280);
                    v280 = sub_46EF4360ED20(env, 31452, v50);
                }
                l4.d[4] = v280;
                l4.d[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(31453, v279))) != 0) {
                    if (l4.f != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v279 = v51.intern();
                    v53 = NewGlobalRef(v279);
                    v279 = sub_46EF4360ED20(env, 31453, v53);
                    if (l4.f != 0) {
                        // label LABEL_29:
                        l4.f[5] = v279;
                        if (((int)(NativeSupport.raw(31455, v278))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x4F0005000E005F);
                            v278 = v54.intern();
                            v56 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 31455, v56);
                        }
                        l4.d[6] = v278;
                        if (((int)(NativeSupport.raw(31456, v277))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x7E003B00560012);
                            v277 = v57.intern();
                            v59 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 31456, v59);
                        }
                        l4.d[7] = v277;
                        if (((int)(NativeSupport.raw(31457, v276))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x16004F00030030);
                            v276 = v60.intern();
                            v62 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 31457, v62);
                        }
                        l4.d[8] = v276;
                        if (((int)(NativeSupport.raw(31458, v275))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0xA002D00100078);
                            v275 = v63.intern();
                            v65 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 31458, v65);
                        }
                        l4.d[9] = v275;
                        if (((int)(NativeSupport.raw(31460, v274))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x15005400330044);
                            v274 = v66.intern();
                            v68 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 31460, v68);
                        }
                        l4.d[10] = v274;
                        l4.d[11] = Float.TYPE;
                        if (((int)(NativeSupport.raw(31461, v273))) != 0) {
                            if (l4.f != 0) {
                                // label LABEL_54:
                                l4.f[11] = v273;
                                if (((int)(NativeSupport.raw(31462, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x72007100240054);
                                    v272 = v72.intern();
                                    v74 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 31462, v74);
                                }
                                l4.d[12] = v272;
                                if (((int)(NativeSupport.raw(31463, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x49000A0075005B);
                                    v271 = v75.intern();
                                    v77 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 31463, v77);
                                }
                                l4.d[13] = v271;
                                if (((int)(NativeSupport.raw(31464, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x3A0051004A0055);
                                    v270 = v78.intern();
                                    v80 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 31464, v80);
                                }
                                l4.d[14] = v270;
                                if (((int)(NativeSupport.raw(31465, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x70006B00150009);
                                    v269 = v81.intern();
                                    v83 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 31465, v83);
                                }
                                l4.d[15] = v269;
                                l4.d[16] = Double.TYPE;
                                if (((int)(NativeSupport.raw(31466, v268))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v268 = v92.intern();
                                    v94 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 31466, v94);
                                }
                                if (l4.f != 0) {
                                    l4.f[16] = v268;
                                    if (((int)(NativeSupport.raw(31467, v267))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x25003B0042004C);
                                        v267 = v96.intern();
                                        v98 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 31467, v98);
                                    }
                                    l4.d[17] = v267;
                                    if (((int)(NativeSupport.raw(31468, v266))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0xC000C00330025);
                                        v266 = v100.intern();
                                        v102 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 31468, v102);
                                    }
                                    l4.d[18] = v266;
                                    if (((int)(NativeSupport.raw(31469, v265))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x3F005F000D0055);
                                        v265 = v104.intern();
                                        v106 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 31469, v106);
                                    }
                                    l4.d[19] = v265;
                                    l4.d[20] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(31470, v264))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v115 = NativeSupport.newString(stack);
                                        v264 = v115.intern();
                                        v117 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 31470, v117);
                                    }
                                    if (l4.f != 0) {
                                        l4.f[20] = v264;
                                        if (((int)(NativeSupport.raw(31471, v263))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x15005000690068);
                                            v263 = v119.intern();
                                            v121 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 31471, v121);
                                        }
                                        l4.d[21] = v263;
                                        if (((int)(NativeSupport.raw(31472, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v262 = v123.intern();
                                            v125 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 31472, v125);
                                        }
                                        l4.d[22] = v262;
                                        if (((int)(NativeSupport.raw(31473, v261))) != 0) {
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
                                            v127 = NativeSupport.newString(stack);
                                            v261 = v127.intern();
                                            v129 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 31473, v129);
                                        }
                                        l4.d[23] = v261;
                                        if (((int)(NativeSupport.raw(31474, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v260 = v131.intern();
                                            v133 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 31474, v133);
                                        }
                                        l4.d[24] = v260;
                                        if (((int)(NativeSupport.raw(31475, v259))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v259 = v135.intern();
                                            v137 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 31475, v137);
                                        }
                                        l4.d[25] = v259;
                                        if (((int)(NativeSupport.raw(31476, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v258 = v139.intern();
                                            v141 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 31476, v141);
                                        }
                                        l4.d[26] = v258;
                                        if (((int)(NativeSupport.raw(31477, v257))) != 0) {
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
                                            v143 = NativeSupport.newString(stack);
                                            v257 = v143.intern();
                                            v145 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 31477, v145);
                                        }
                                        l4.d[27] = v257;
                                        if (((int)(NativeSupport.raw(31478, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v256 = v147.intern();
                                            v149 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 31478, v149);
                                        }
                                        l4.d[28] = v256;
                                        if (((int)(NativeSupport.raw(31479, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v255 = v151.intern();
                                            v153 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 31479, v153);
                                        }
                                        l4.d[29] = v255;
                                        if (((int)(NativeSupport.raw(31480, v254))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v254 = v155.intern();
                                            v157 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 31480, v157);
                                        }
                                        l4.d[30] = v254;
                                        if (((int)(NativeSupport.raw(31481, v253))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v253 = v159.intern();
                                            v161 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 31481, v161);
                                        }
                                        l4.d[31] = v253;
                                        if (((int)(NativeSupport.raw(31482, v252))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v252 = v163.intern();
                                            v165 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 31482, v165);
                                        }
                                        l4.d[32] = v252;
                                        if (((int)(NativeSupport.raw(31483, v251))) != 0) {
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
                                            v167 = NativeSupport.newString(stack);
                                            v251 = v167.intern();
                                            v169 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 31483, v169);
                                        }
                                        l4.d[33] = v251;
                                        if (((int)(NativeSupport.raw(31484, v250))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v250 = v171.intern();
                                            v173 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 31484, v173);
                                        }
                                        l4.d[34] = v250;
                                        if (((int)(NativeSupport.raw(31485, v249))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v249 = v175.intern();
                                            v177 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 31485, v177);
                                        }
                                        l4.d[35] = v249;
                                        if (((int)(NativeSupport.raw(31486, v248))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v248 = v179.intern();
                                            v181 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 31486, v181);
                                        }
                                        l4.d[36] = v248;
                                        if (((int)(NativeSupport.raw(31487, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v247 = v183.intern();
                                            v185 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 31487, v185);
                                        }
                                        l4.d[37] = v247;
                                        if (((int)(NativeSupport.raw(31488, v246))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v246 = v187.intern();
                                            v189 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 31488, v189);
                                        }
                                        l4.d[38] = v246;
                                        if (((int)(NativeSupport.raw(31489, v245))) != 0) {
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
                                            v191 = NativeSupport.newString(stack);
                                            v245 = v191.intern();
                                            v193 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 31489, v193);
                                        }
                                        l4.d[39] = v245;
                                        if (((int)(NativeSupport.raw(31490, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v244 = v195.intern();
                                            v197 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 31490, v197);
                                        }
                                        l4.d[40] = v244;
                                        if (((int)(NativeSupport.raw(31491, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v243 = v199.intern();
                                            v201 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 31491, v201);
                                        }
                                        l4.d[41] = v243;
                                        if (((int)(NativeSupport.raw(31492, v242))) != 0) {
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
                                            v203 = NativeSupport.newString(stack);
                                            v242 = v203.intern();
                                            v205 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 31492, v205);
                                        }
                                        l4.d[42] = v242;
                                        if (((int)(NativeSupport.raw(31493, v241))) != 0) {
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
                                            v207 = NativeSupport.newString(stack);
                                            v241 = v207.intern();
                                            v209 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 31493, v209);
                                        }
                                        l4.d[43] = v241;
                                        if (((int)(NativeSupport.raw(31494, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v240 = v211.intern();
                                            v213 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 31494, v213);
                                        }
                                        l4.d[44] = v240;
                                        if (((int)(NativeSupport.raw(31495, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v239 = v215.intern();
                                            v217 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 31495, v217);
                                        }
                                        l4.d[45] = v239;
                                        if (((int)(NativeSupport.raw(31496, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v238 = v219.intern();
                                            v221 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 31496, v221);
                                        }
                                        l4.d[46] = v238;
                                        if (((int)(NativeSupport.raw(31497, v237))) != 0) {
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
                                            v223 = NativeSupport.newString(stack);
                                            v237 = v223.intern();
                                            v225 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 31497, v225);
                                        }
                                        l4.d[47] = v237;
                                        if (((int)(NativeSupport.raw(31498, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v236 = v227.intern();
                                            v229 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 31498, v229);
                                        }
                                        l4.d[48] = v236;
                                        if (((int)(NativeSupport.raw(31499, v235))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v235 = v231.intern();
                                            v233 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 31499, v233);
                                        }
                                        l4.d[49] = v235;
                                        return;
                                    }
        }
                                // label LABEL_191:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v273 = v69.intern();
                            v71 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 31461, v71);
                            if (l4.f != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_191;
                    }
                }
                // goto LABEL_191;
            }
        }
        // goto LABEL_191;
    }

    // native EA: 0x46ef3bd71fb0  ((JJ)Ljava/lang/Class;)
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

        v53 = l4.a(arg0);
        v54 = v53;
        if (l4.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= l4.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((l4.d[0] == 0) || (v15 = l4.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((l4.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (l4.class == 0) {
            // goto LABEL_41;
        }
        if (l4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (l4.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, l4.class, l4.f);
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
        if (l4.class == 0) {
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
        if (l4.class == 0) {
            // goto LABEL_41;
        }
        if (l4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, l4.class, l4.d);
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

    // native EA: 0x46ef3bd72790  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bd72c10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (l4.class == 0) {
            // goto LABEL_4;
        }
        if (l4.a == 0) {
            // goto LABEL_4;
        }
        v30 = l4.a(arg0);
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
                if (l4.class == 0) {
                    // goto LABEL_4;
                }
                if (l4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = l4.b(v30);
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

    // native EA: 0x46ef3bd72ff0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (l4.class == 0) {
            // goto LABEL_4;
        }
        if (l4.a == 0) {
            // goto LABEL_4;
        }
        v150 = l4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (l4.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (l4.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= l4.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (l4.d[0] != 0) {
            v16 = l4.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (l4.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (l4.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < l4.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (l4.f[0] != 0) {
                        v150 = l4.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (l4.f[0] != 0) {
                            v150 = l4.f[0].substring(v151);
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
                            if (l4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (l4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = l4.b(v150);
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
                            if (l4.f[0] != 0) {
                                v150 = l4.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (l4.f[0] != 0) {
                                    v150 = l4.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (l4.f[0] != 0) {
                                        v150 = l4.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = l4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (l4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = l4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (l4.d == 0) {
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
                                                if (l4.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                l4.d[(int)v151] = v124;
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
                                                        if (l4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (l4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = l4.b(v150);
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
                                            if (l4.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = l4.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31454, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31454, v94);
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
                                                if (((int)(NativeSupport.raw(31459, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31459, v148);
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
                                            if (l4.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = l4.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = l4.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (l4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (l4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = l4.b(&0x58B1E5E6DED31);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = l4.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (l4.class == 0) {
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
        v108 = l4.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (l4.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = l4.d[0].getKey();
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

    // native EA: 0x46ef3bd75000  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bd75780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (l4.class == 0) {
            // goto LABEL_4;
        }
        if (l4.a == 0) {
            // goto LABEL_4;
        }
        v37 = l4.a(arg0);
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
                if (l4.class == 0) {
                    // goto LABEL_4;
                }
                if (l4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = l4.b(v37);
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

    // native EA: 0x46ef3bd75be0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (l4.class == 0) {
            // goto LABEL_4;
        }
        if (l4.a == 0) {
            // goto LABEL_4;
        }
        v315 = l4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (l4.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (l4.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= l4.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((l4.d[0] == 0) || (v16 = l4.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = l4.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (l4.d[0] != 0) {
                v315 = l4.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (l4.class == 0) {
            // goto LABEL_4;
        }
        if (l4.b == 0) {
            // goto LABEL_4;
        }
        v315 = l4.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (l4.class == 0) {
                    // goto LABEL_4;
                }
                if (l4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = l4.b(v315);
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
        if (l4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (l4.a == 0) {
                // goto LABEL_4;
            }
            v315 = l4.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(31500, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31500, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = l4.b(&0x58B1E5E6DED31);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (l4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (l4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = l4.b(v315);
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
                        if (l4.d == 0) {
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
                        if (l4.d == 0) {
                            // goto LABEL_289;
                        }
                        l4.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31501, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31501, v172);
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
                        if (((int)(NativeSupport.raw(31502, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31502, v197);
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
                        if (l4.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = l4.d[0].getName();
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
                        if (l4.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = l4.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(31503, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31503, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (l4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (l4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = l4.b(&0x58B1E5E6DED31);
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
            if (l4.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bd79100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 209)) > 0x24) || (, !(_bittest64(&0x1000080003, (int)(v139 + 47))))) {
            if (l4.class == 0) {
                // goto LABEL_18;
            }
            if (l4.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (l4.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, l4.class, l4.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (l4.d == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, l4.class, l4.d);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (l4.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, l4.class, l4.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 102) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 236) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (l4.class == 0) {
            // goto LABEL_18;
        }
        if (l4.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, l4.class, l4.c, arg4);
        v20 = env;
        if (l4.d == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, l4.class, l4.d);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (l4.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, l4.class, l4.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 209:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(31507, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 31507, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31508, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 31508, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(31509, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31509, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3bd7af50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = l4.a(arg0);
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

    // native EA: 0x46ef3bd7b5d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (l4.class == 0) {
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
        if (l4.class == 0) {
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
        if (((int)(NativeSupport.raw(31504, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31504, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31505, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31505, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31506, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31506, v79);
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
            super.<init>(v86, l4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bd7c780  (()V)
    // lift confidence: high
    private static void _70b70eb8f95fc213cf065bbd07c44cce() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            l4.b = odd.zh(v5.lookupClass());
            l4.d = new Object[(int)50];
            l4.f = new String[(int)50];
            l4.a();
        }
    }

}
