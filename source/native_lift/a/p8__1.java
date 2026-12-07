package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/p8
public class p8 {

    private static float j; // F
    private static float y; // F
    private static float k; // F
    private static float B; // F
    private static float c; // F
    private static float J; // F
    private static float U; // F
    private static int I; // I
    private static int e; // I
    private static AY[] S; // [La/AY;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public p8() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e77bc80  ((La/zr;La/CEK;F)F)
    // lift confidence: low
    public static float V(zr arg0, CEK arg1, float arg2) {
        // assembly fallback; JNI calls observed: CallStaticFloatMethodA x4, CallStaticObjectMethodA x11, ExceptionCheck x360, ExceptionClear x29, ExceptionOccurred x63, GetStaticLongField x1, GetStaticObjectField x77, IsInstanceOf x27, NewGlobalRef x34, NewObjectArray x137, NewStringUTF x68, SetObjectArrayElement x413, Throw x7, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef3e790620  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private static float W(Object[] arg0) {
            byte v12;
            double v15;
            int v16;
            byte v23;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            float v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v57;
            long v62;
            long v63;
            long v67;
            float v69;
            long v75;
            long v79;
            long v85;
            long v87;
            int v91;
            long v93;
            long v95;
            long v102;
            long v107;
            long v116;
            long v118;
            long v124;
            long v126;
            long v131;
            long v132;
            long v135;
            long v137;
            long v139;
            long v146;
            long v151;
            long v159;
            long v161;
            long v165;
            long v167;
            long v172;
            long v173;
            long v176;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v207;
            long v209;
            long v214;
            long v215;
            long v219;
            long v221;
            long v223;
            long v230;
            long v239;
            long v250;
            long v252;
            long v256;
            long v258;
            long v262;
            long v267;
            long v268;
            long v272;
            double v274;
            long v281;
            long v283;
            long v289;
            long v291;
            long v298;
            long v306;
            long v315;
            long v317;
            long v323;
            long v325;
            long v327;
            long v334;
            long v339;
            long v345;
            long v348;
            long v350;
            long v354;
            long v356;
            long v358;
            long v365;
            long v374;
            long v384;
            long v386;
            long v390;
            long v391;
            long v409;
            Object[] v410 = new Object[6];
            long v411;
            long v412;
            long v414;
            long v415;

        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_258;
        }
        if ((arg0[0] instanceof zr) == 0) {
            // goto LABEL_256;
        }
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        v12 = arg0[3] instanceof Float;
        if (v12 == 0) {
            // goto LABEL_261;
        }
        if (arg0[3] == 0) {
            // goto LABEL_255;
        }
        v15 = arg0[3].floatValue();
        v16 = (int)v15;
        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof CEK) == 0) {
            // label LABEL_256:
            // label LABEL_257:
            // label LABEL_258:
            return 0.0f;
        }
        if (arg0 == 0) {
            // label LABEL_255:
            // goto LABEL_258;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_6;
        }
        v414 = *(arg0 + 1);
        v23 = arg0[2] instanceof Long;
        if (v23 == 0) {
            // label LABEL_261:
            // goto LABEL_257;
        }
        if (arg0[2] == 0) {
            // goto LABEL_255;
        }
        v25 = arg0[2].longValue();
        v29 = p8.a ^ v25;
        if (((int)(NativeSupport.raw(23938, v409))) == 0) {
            v289 = Object.lookup();
            return 0.0f;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v298 = MethodType.methodType();
            v289.findStatic();
            v306 = new Class[3];
            v306[0] = Object.class;
            v306[1] = Long.TYPE;
            v306[2] = Long.TYPE;
            v315 = MethodType.methodType();
            v317 = new Object[3];
            v317[0] = v289;
            v317[1] = "c";
            v317[2] = v315;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(env, 23938, v323);
        }
        v31 = new Object[3];
        v31[0] = arg0[0];
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v43 = (float)((int)(v41.intValue()));
        if (((int)(NativeSupport.raw(23939, v409))) == 0) {
            v325 = Object.lookup();
            return 0.0f;
            v327 = new Class[3];
            v327[0] = MethodHandles.Lookup.class;
            v327[1] = String.class;
            v327[2] = MethodType.class;
            v334 = MethodType.methodType();
            return 0.0f;
            v412 = v325.findStatic();
            return 0.0f;
            v339 = new Class[2];
            v345 = GetStaticObjectField(Long.class);
            v339[0] = v345;
            v339[1] = Long.TYPE;
            v348 = MethodType.methodType();
            v350 = new Object[3];
            v350[0] = v325;
            v350[1] = "\u00c4";
            v350[2] = v348;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(env, 23939, v354);
        }
        v45 = new Object[2];
        v50 = Long.valueOf();
        v45[0] = v50;
        v51 = Long.valueOf();
        v45[1] = v51;
        v55 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(23940, v409))) == 0) {
            v356 = Object.lookup();
            return 0.0f;
            v358 = new Class[3];
            v358[0] = MethodHandles.Lookup.class;
            v358[1] = String.class;
            v358[2] = MethodType.class;
            v365 = MethodType.methodType();
            return 0.0f;
            v412 = v356.findStatic();
            v374 = new Class[4];
            v374[0] = Object.class;
            v374[1] = Object.class;
            v374[2] = Long.TYPE;
            v374[3] = Long.TYPE;
            v384 = MethodType.methodType();
            v386 = new Object[3];
            v386[0] = v356;
            v386[1] = "c";
            v386[2] = v384;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v390 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(env, 23940, v390);
        }
        v57 = new Object[4];
        v57[0] = arg0[0];
        v57[1] = v55;
        v62 = Long.valueOf();
        v57[2] = v62;
        v63 = Long.valueOf();
        v57[3] = v63;
        v67 = InternalUtil.invokeSpread();
        v69 = v67.doubleValue();
        v410 = v43;
        v410 = v69;
        return 0.0f;
        v411 = 3;
        v75 = Float.valueOf(v29);
        if (v29 == 0) {
            // goto LABEL_255;
        }
        v29[0] = /*value unresolved*/ null;
        v79 = Long.valueOf(v29 ^ 0x136BD275A6E3);
        // [invalid target] v29 ^ 0x136BD275A6E3[0] = /*value unresolved*/ null;
        v85 = Float.valueOf(v55);
        if (v55 == 0) {
            // goto LABEL_255;
        }
        v55[0] = /*value unresolved*/ null;
        v87 = Float.valueOf(v16);
        if (v16 == 0) {
            // goto LABEL_255;
        }
        v16[0] = /*value unresolved*/ null;
        v91 = p8.M(v16);
        if (((int)(NativeSupport.raw(23941, v409))) == 0) {
            v93 = Object.lookup();
            return 0.0f;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v102 = MethodType.methodType();
            v412 = v93.findStatic();
            return 0.0f;
            v107 = new Class[3];
            v107[0] = Object.class;
            v107[1] = Long.TYPE;
            v107[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v93;
            v118[1] = "c";
            v118[2] = v116;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(env, 23941, v124);
        }
        v126 = new Object[3];
        v126[0] = v414;
        v131 = Long.valueOf();
        v126[1] = v131;
        v132 = Long.valueOf();
        v126[2] = v132;
        v135 = InternalUtil.invokeSpread();
        if (v135 != 0) {
            if (((int)(NativeSupport.raw(23942, v409))) == 0) {
                v137 = Object.lookup();
                return 0.0f;
                v139 = new Class[3];
                v139[0] = MethodHandles.Lookup.class;
                v139[1] = String.class;
                v139[2] = MethodType.class;
                v146 = MethodType.methodType();
                return 0.0f;
                v415 = v137.findStatic();
                return 0.0f;
                v151 = new Class[2];
                v151[0] = Long.TYPE;
                v151[1] = Long.TYPE;
                v159 = MethodType.methodType();
                v161 = new Object[3];
                v161[0] = v137;
                v161[1] = "O";
                v161[2] = v159;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v409);
                v409 = sub_46EF4360ED20(env, 23942, v165);
            }
            v167 = new Object[2];
            v172 = Long.valueOf();
            v167[0] = v172;
            v173 = Long.valueOf();
            v167[1] = v173;
            v176 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(23943, v409))) == 0) {
                v178 = Object.lookup();
                return 0.0f;
                v180 = new Class[3];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v187 = MethodType.methodType();
                return 0.0f;
                v415 = v178.findStatic();
                return 0.0f;
                v192 = new Class[3];
                v192[0] = Object.class;
                v192[1] = Long.TYPE;
                v192[2] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v178;
                v203[1] = "c";
                v203[2] = v201;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v409);
                v409 = sub_46EF4360ED20(env, 23943, v207);
            }
            v209 = new Object[3];
            v209[0] = v176;
            v214 = Long.valueOf();
            v209[1] = v214;
            v215 = Long.valueOf();
            v209[2] = v215;
            v219 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(23944, v409))) == 0) {
                v221 = Object.lookup();
                return 0.0f;
                v223 = new Class[3];
                v223[0] = MethodHandles.Lookup.class;
                v223[1] = String.class;
                v223[2] = MethodType.class;
                v230 = MethodType.methodType();
                return 0.0f;
                v414 = v221.findStatic();
                v239 = new Class[7];
                v239[0] = Object.class;
                v239[1] = Object.class;
                v239[2] = Object.class;
                v239[3] = Object.class;
                v239[4] = Float.TYPE;
                v239[5] = Long.TYPE;
                v239[6] = Long.TYPE;
                v250 = MethodType.methodType();
                v252 = new Object[3];
                v252[0] = v221;
                v252[1] = "c";
                v252[2] = v250;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v256 = NewGlobalRef(v409);
                v409 = sub_46EF4360ED20(env, 23944, v256);
            }
            v258 = new Object[7];
            v258[0] = v219;
            v258[1] = v135;
            v258[2] = arg0[0];
            v258[3] = v414;
            v262 = Float.valueOf();
            v258[4] = v262;
            v267 = Long.valueOf();
            v258[5] = v267;
            v268 = Long.valueOf();
            v258[6] = v268;
            v272 = InternalUtil.invokeSpread();
            v274 = v272.floatValue();
            v91 = (int)v274;
        }
        v281 = Float.valueOf(v91);
        if (v91 == 0) {
            // goto LABEL_255;
        }
        v91[0] = /*value unresolved*/ null;
        v283 = Float.valueOf(v16);
        if (v16 == 0) {
            // goto LABEL_255;
        }
        v16[0] = /*value unresolved*/ null;
        v391 = Long.valueOf(v29 ^ 0x5A1AB7C674D9);
        // [invalid target] v29 ^ 0x5A1AB7C674D9[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef3e7951f0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float F(Object[] arg0) {
            byte v10;
            byte v15;
            int v17;
            byte v20;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v43;
            long v48;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            byte v76;
            int v78;
            long v80;
            int v81;
            long v85;
            long v87;

        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_82;
        }
        v10 = arg0[1] instanceof Float;
        if (v10 == 0) {
            // goto LABEL_85;
        }
        if (arg0[1] == 0) {
            // goto LABEL_81;
        }
        arg0[1].floatValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v15 = arg0[3] instanceof Boolean;
        if (v15 == 0) {
            // goto LABEL_85;
        }
        if (arg0[3] == 0) {
            // goto LABEL_81;
        }
        v17 = arg0[3].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v20 = arg0[0] instanceof Long;
        if (v20 == 0) {
            // goto LABEL_85;
        }
        if (arg0[0] == 0) {
            // goto LABEL_81;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(23949, v85))) == 0) {
            v87 = Object.lookup();
            return 0.0f;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v48 = MethodType.methodType();
            v87 = v87.findStatic();
            return 0.0f;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v87;
            v63[1] = "O";
            v63[2] = v61;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(a1, 23949, v69);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            // goto LABEL_38;
        }
        if (v17 == 0) {
            return 0.0f;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v76 = arg0[2] instanceof vy;
        if (v76 == 0) {
            // label LABEL_85:
            // label LABEL_82:
            return 0.0f;
        }
        if (arg0[2] == 0) {
            // goto LABEL_81;
        }
        v78 = arg0[2].ordinal();
        if (pb.Z == 0) {
            // label LABEL_81:
            // goto LABEL_82;
        }
        if ((v78 < 0) || (v78 >= pb.Z.length)) {
            // goto LABEL_3;
        }
        v80 = GetPrimitiveArrayCritical(pb.Z, 0);
        v81 = *(v80 + (4 * ((int)v78)));
        ReleasePrimitiveArrayCritical(pb.Z, v80, 2);
        // label LABEL_38:
        if (v81 == 2) {
            sub_46EF4360F650(a1);
        }
    }

    // native EA: 0x46ef3e7960c0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float M(Object[] arg0) {
            byte v8;
            byte v19;
            long v25;
            long v30;
            long v32;
            long v33;
            long v38;
            long v39;
            long v43;
            long v47;
            long v49;
            long v56;
            long v65;
            long v77;
            long v79;
            long v85;
            Object[] v88 = new Object[3];

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Float;
        if (v8 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // goto LABEL_45;
        }
        arg0[0].floatValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if ((arg0[1] instanceof Float) == 0) {
            // goto LABEL_51;
        }
        if (arg0[1] == 0) {
            // label LABEL_45:
            // goto LABEL_46;
        }
        arg0[1].floatValue();
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        if ((arg0[3] instanceof Float) == 0) {
            // label LABEL_51:
            // goto LABEL_50;
        }
        if (arg0[3] == 0) {
            // goto LABEL_45;
        }
        arg0[3].floatValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v19 = arg0[2] instanceof Long;
        if (v19 == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // label LABEL_46:
            return 0.0f;
        }
        if (arg0[2] == 0) {
            // goto LABEL_45;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(23959, stack))) == 0) {
            v47 = Object.lookup();
            return 0.0f;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v65 = new Class[5];
            v65[0] = Float.TYPE;
            v65[1] = Float.TYPE;
            v65[2] = Float.TYPE;
            v65[3] = Long.TYPE;
            v65[4] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v47;
            v79[1] = "O";
            v79[2] = v77;
            v85 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v25 = new Object[5];
        v30 = Float.valueOf();
        v25[0] = v30;
        v32 = Float.valueOf();
        v25[1] = v32;
        v33 = Float.valueOf();
        v25[2] = v33;
        v38 = Long.valueOf();
        v25[3] = v38;
        v39 = Long.valueOf();
        v25[4] = v39;
        v43 = InternalUtil.invokeSpread();
        v43.floatValue();
    }

    // native EA: 0x46ef3e796fb0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float s(Object[] arg0) {
            byte v10;
            byte v15;
            byte v22;
            long v25;
            long v30;
            long v32;
            long v33;
            long v38;
            long v39;
            long v43;
            long v47;
            long v49;
            long v56;
            long v65;
            long v77;
            long v79;
            long v85;
            Object[] v88 = new Object[3];

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_45;
        }
        v10 = arg0[1] instanceof Float;
        if (v10 == 0) {
            // goto LABEL_48;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        arg0[1].floatValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        arg0[0].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v22 = arg0[2] instanceof Float;
        if (v22 == 0) {
            // label LABEL_48:
            // label LABEL_45:
            return 0.0f;
        }
        if (arg0[2] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        arg0[2].floatValue();
        if (((int)(NativeSupport.raw(24083, stack))) == 0) {
            v47 = Object.lookup();
            return 0.0f;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            return 0.0f;
            v65 = new Class[5];
            v65[0] = Float.TYPE;
            v65[1] = Float.TYPE;
            v65[2] = Float.TYPE;
            v65[3] = Long.TYPE;
            v65[4] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v47;
            v79[1] = "O";
            v79[2] = v77;
            v85 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v25 = new Object[5];
        v30 = Float.valueOf();
        v25[0] = v30;
        v32 = Float.valueOf();
        v25[1] = v32;
        v33 = Float.valueOf();
        v25[2] = v33;
        v38 = Long.valueOf();
        v25[3] = v38;
        v39 = Long.valueOf();
        v25[4] = v39;
        v43 = InternalUtil.invokeSpread();
        v43.floatValue();
    }

    // native EA: 0x46ef3e797e90  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float C(Object[] arg0) {
            byte v10;
            byte v15;
            byte v19;
            long v25;
            long v29;
            long v33;
            long v37;
            long v41;
            long v43;
            long v46;
            long v52;
            long v59;
            long v66;
            long v68;
            long v74;
            long v77;
            long v78;

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_43;
        }
        v10 = arg0[2] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_46;
        }
        if (arg0[2] == 0) {
            // goto LABEL_42;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Float;
        if (v15 == 0) {
            // goto LABEL_46;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        arg0[0].floatValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v19 = arg0[1] instanceof Long;
        if (v19 == 0) {
            // label LABEL_46:
            // label LABEL_43:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(23987, v78))) == 0) {
            v41 = Object.lookup();
            return 0.0f;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v77 = v41.findStatic();
            v59 = new Class[2];
            v59[0] = Integer.TYPE;
            v59[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v41;
            v68[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v68[2] = v66;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 23987, v74);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.intValue();
        sub_46EF4360F760(a1);
    }

    // native EA: 0x46ef3e798c20  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float p(Object[] arg0) {
            byte v7;
            byte v15;
            long v24;
            long v29;
            long v31;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v48;
            long v55;
            long v64;
            long v76;
            long v78;
            long v84;
            Object[] v87 = new Object[3];

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_46;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Float;
        if (v15 == 0) {
            // label LABEL_46:
            // label LABEL_47:
            // label LABEL_43:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // goto LABEL_42;
        }
        arg0[1].floatValue();
        if (arg0.length <= 2) {
            // label LABEL_10:
            // goto LABEL_43;
        }
        if ((arg0[2] instanceof Float) == 0) {
            // goto LABEL_47;
        }
        if (arg0[2] == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        arg0[2].floatValue();
        if (((int)(NativeSupport.raw(23988, stack))) == 0) {
            v46 = Object.lookup();
            return 0.0f;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            return 0.0f;
            v64 = new Class[5];
            v64[0] = Float.TYPE;
            v64[1] = Float.TYPE;
            v64[2] = Float.TYPE;
            v64[3] = Long.TYPE;
            v64[4] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v46;
            v78[1] = "O";
            v78[2] = v76;
            v84 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v24 = new Object[5];
        v29 = Float.valueOf();
        v24[0] = v29;
        v31 = Float.valueOf();
        v24[1] = v31;
        v32 = Float.valueOf();
        v24[2] = v32;
        v37 = Long.valueOf();
        v24[3] = v37;
        v38 = Long.valueOf();
        v24[4] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.floatValue();
    }

    public static void N(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] t() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e799ab0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e799ac0  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1B51;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (p8.d == 0) {
            // goto LABEL_206;
        }
        v158 = p8.d.get(v9);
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
        if (p8.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= p8.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(p8.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(p8.b, v40, 2);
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
        if (p8.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = p8.f.get(v158);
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
            if (((int)(NativeSupport.raw(23989, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 23989, v119);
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
            if (((int)(NativeSupport.raw(23990, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 23990, v125);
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
                        if (((int)(NativeSupport.raw(23991, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x380070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 23991, v155);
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
            if (p8.class == 0) {
                // goto LABEL_185;
            }
            if (p8.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (p8.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, p8.class, p8.f);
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
        if (p8.d == 0) {
            // goto LABEL_206;
        }
        v158 = p8.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3e79bda0  ((IJIIJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3e79bea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = p8.a(v73);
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

    // native EA: 0x46ef3e79caa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (p8.class == 0) {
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
        if (((int)(NativeSupport.raw(23992, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 23992, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(23993, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 23993, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(23994, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 23994, v86);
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

    // native EA: 0x46ef3e79dd10  ((JJ)I)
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
        if (p8.class == 0) {
            // goto LABEL_138;
        }
        if (p8.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p8.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= p8.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (p8.h[0] != 0) {
            // goto LABEL_7;
        }
        if (p8.class == 0) {
            // goto LABEL_138;
        }
        if (p8.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p8.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= p8.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((p8.g[0] != 0) && ((p8.g[0] instanceof String) != 0)) {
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
                    v62 = ((-24) + ((v5 >> 35) & 0x7F)) + ((((-24) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = p8.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (p8.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = p8.g[0].toCharArray();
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
                        if (p8.class == 0) {
                            break;
                        }
                        if (p8.h == 0) {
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
                        if (p8.h == 0) {
                            // goto LABEL_135;
                        }
                        p8.h[(int)v6] = v50;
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

    // native EA: 0x46ef3e79ebd0  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v99;
            long v101;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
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
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            Object[] v397 = new Object[3];
            Object[] v400 = new Object[3];
            Object[] v402 = new Object[4];
            Object[] v404 = new Object[4];
            Object[] v406 = new Object[5];
            Object[] v409 = new Object[5];
            Object[] v412 = new Object[5];
            Object[] v415 = new Object[5];
            Object[] v418 = new Object[5];
            Object[] v421 = new Object[5];
            Object[] v424 = new Object[5];
            Object[] v427 = new Object[5];
            Object[] v430 = new Object[8];
            Object[] v433 = new Object[8];
            Object[] v436 = new Object[8];
            Object[] v439 = new Object[4];
            Object[] v440 = new Object[4];
            Object[] v441 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v445 = new Object[6];
            Object[] v446 = new Object[6];
            Object[] v447 = new Object[6];
            Object[] v448 = new Object[6];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[6];
            Object[] v454 = new Object[6];
            Object[] v455 = new Object[11];
            Object[] v457 = new Object[14];
            Object[] v459 = new Object[21];

        if (((int)(NativeSupport.raw(23995, v311))) != 0) {
            if (p8.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x48007C0065001E);
            v311 = v43.intern();
            v45 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(env, 23995, v45);
            if (p8.g != 0) {
                // label LABEL_7:
                p8.g[0] = v311;
                if (((int)(NativeSupport.raw(23996, v310))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x160010003D0029);
                    v310 = v47.intern();
                    v49 = NewGlobalRef(v310);
                    v310 = sub_46EF4360ED20(env, 23996, v49);
                }
                p8.g[1] = v310;
                if (((int)(NativeSupport.raw(23997, v309))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x2200050038001A);
                    v309 = v50.intern();
                    v52 = NewGlobalRef(v309);
                    v309 = sub_46EF4360ED20(env, 23997, v52);
                }
                p8.g[2] = v309;
                if (((int)(NativeSupport.raw(23998, v308))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x5D001200030000);
                    v308 = v53.intern();
                    v55 = NewGlobalRef(v308);
                    v308 = sub_46EF4360ED20(env, 23998, v55);
                }
                p8.g[3] = v308;
                if (((int)(NativeSupport.raw(23999, v307))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x11007B00070008);
                    v307 = v56.intern();
                    v58 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(env, 23999, v58);
                }
                p8.g[4] = v307;
                if (((int)(NativeSupport.raw(24000, v306))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x5B003500500075);
                    v306 = v59.intern();
                    v61 = NewGlobalRef(v306);
                    v306 = sub_46EF4360ED20(env, 24000, v61);
                }
                p8.g[5] = v306;
                if (((int)(NativeSupport.raw(24001, v305))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x4E000B006C0029);
                    v305 = v62.intern();
                    v64 = NewGlobalRef(v305);
                    v305 = sub_46EF4360ED20(env, 24001, v64);
                }
                p8.g[6] = v305;
                if (((int)(NativeSupport.raw(24002, v304))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x760002004A001B);
                    v304 = v65.intern();
                    v67 = NewGlobalRef(v304);
                    v304 = sub_46EF4360ED20(env, 24002, v67);
                }
                p8.g[7] = v304;
                p8.g[8] = Float.TYPE;
                if (((int)(NativeSupport.raw(24003, v303))) != 0) {
                    if (p8.h != 0) {
                        // goto LABEL_38;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v303 = v68.intern();
                    v70 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(env, 24003, v70);
                    if (p8.h != 0) {
                        // label LABEL_38:
                        p8.h[8] = v303;
                        if (((int)(NativeSupport.raw(24004, v302))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x410023006C0001);
                            v302 = v71.intern();
                            v73 = NewGlobalRef(v302);
                            v302 = sub_46EF4360ED20(env, 24004, v73);
                        }
                        p8.g[9] = v302;
                        if (((int)(NativeSupport.raw(24005, v301))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x350021004E0024);
                            v301 = v74.intern();
                            v76 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(env, 24005, v76);
                        }
                        p8.g[10] = v301;
                        p8.g[11] = Double.TYPE;
                        if (((int)(NativeSupport.raw(24006, v300))) != 0) {
                            if (p8.h != 0) {
                                // label LABEL_54:
                                p8.h[11] = v300;
                                p8.g[12] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(24007, v299))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v299 = v39.intern();
                                    v41 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 24007, v41);
                                }
                                if (p8.h != 0) {
                                    p8.h[12] = v299;
                                    if (((int)(NativeSupport.raw(24008, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x7007500300026);
                                        v298 = v80.intern();
                                        v82 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 24008, v82);
                                    }
                                    p8.g[13] = v298;
                                    if (((int)(NativeSupport.raw(24009, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x2E000100780037);
                                        v297 = v84.intern();
                                        v86 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 24009, v86);
                                    }
                                    p8.g[14] = v297;
                                    if (((int)(NativeSupport.raw(24010, v296))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x480073004A0017);
                                        v296 = v88.intern();
                                        v90 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 24010, v90);
                                    }
                                    p8.g[15] = v296;
                                    p8.g[16] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(24011, v295))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v99 = NativeSupport.newString(stack);
                                        v295 = v99.intern();
                                        v101 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 24011, v101);
                                    }
                                    if (p8.h != 0) {
                                        p8.h[16] = v295;
                                        p8.g[17] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(24012, v294))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v110 = NativeSupport.newString(stack);
                                            v294 = v110.intern();
                                            v112 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 24012, v112);
                                        }
                                        if (p8.h != 0) {
                                            p8.h[17] = v294;
                                            if (((int)(NativeSupport.raw(24013, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v114 = NativeSupport.newString(&0x7500420014007A);
                                                v293 = v114.intern();
                                                v116 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 24013, v116);
                                            }
                                            p8.g[18] = v293;
                                            if (((int)(NativeSupport.raw(24014, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v118 = NativeSupport.newString(&0x38000F00300013);
                                                v292 = v118.intern();
                                                v120 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 24014, v120);
                                            }
                                            p8.g[19] = v292;
                                            if (((int)(NativeSupport.raw(24015, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v122 = NativeSupport.newString(&0x79006B00550047);
                                                v291 = v122.intern();
                                                v124 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 24015, v124);
                                            }
                                            p8.g[20] = v291;
                                            if (((int)(NativeSupport.raw(24016, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v126 = NativeSupport.newString(&0x320013007F005A);
                                                v290 = v126.intern();
                                                v128 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 24016, v128);
                                            }
                                            p8.g[21] = v290;
                                            if (((int)(NativeSupport.raw(24017, v289))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v130 = NativeSupport.newString(&0x6700600030000A);
                                                v289 = v130.intern();
                                                v132 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 24017, v132);
                                            }
                                            p8.g[22] = v289;
                                            if (((int)(NativeSupport.raw(24018, v288))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v134 = NativeSupport.newString(&0x2D0002000D002D);
                                                v288 = v134.intern();
                                                v136 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 24018, v136);
                                            }
                                            p8.g[23] = v288;
                                            if (((int)(NativeSupport.raw(24019, v287))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v138 = NativeSupport.newString(&0x29001500210043);
                                                v287 = v138.intern();
                                                v140 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 24019, v140);
                                            }
                                            p8.g[24] = v287;
                                            if (((int)(NativeSupport.raw(24020, v286))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v142 = NativeSupport.newString(&0x2E00090011004D);
                                                v286 = v142.intern();
                                                v144 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 24020, v144);
                                            }
                                            p8.g[25] = v286;
                                            if (((int)(NativeSupport.raw(24021, v285))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v146 = NativeSupport.newString(&0x41002E00780060);
                                                v285 = v146.intern();
                                                v148 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 24021, v148);
                                            }
                                            p8.g[26] = v285;
                                            if (((int)(NativeSupport.raw(24022, v284))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v150 = NativeSupport.newString(stack);
                                                v284 = v150.intern();
                                                v152 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 24022, v152);
                                            }
                                            p8.g[27] = v284;
                                            if (((int)(NativeSupport.raw(24023, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v154 = NativeSupport.newString(stack);
                                                v283 = v154.intern();
                                                v156 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 24023, v156);
                                            }
                                            p8.g[28] = v283;
                                            if (((int)(NativeSupport.raw(24024, v282))) != 0) {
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
                                                v158 = NativeSupport.newString(stack);
                                                v282 = v158.intern();
                                                v160 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 24024, v160);
                                            }
                                            p8.g[29] = v282;
                                            if (((int)(NativeSupport.raw(24025, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v162 = NativeSupport.newString(stack);
                                                v281 = v162.intern();
                                                v164 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 24025, v164);
                                            }
                                            p8.g[30] = v281;
                                            if (((int)(NativeSupport.raw(24026, v280))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v166 = NativeSupport.newString(stack);
                                                v280 = v166.intern();
                                                v168 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 24026, v168);
                                            }
                                            p8.g[31] = v280;
                                            if (((int)(NativeSupport.raw(24027, v279))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v279 = v170.intern();
                                                v172 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 24027, v172);
                                            }
                                            p8.g[32] = v279;
                                            if (((int)(NativeSupport.raw(24028, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v278 = v174.intern();
                                                v176 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 24028, v176);
                                            }
                                            p8.g[33] = v278;
                                            if (((int)(NativeSupport.raw(24029, v277))) != 0) {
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
                                                v178 = NativeSupport.newString(stack);
                                                v277 = v178.intern();
                                                v180 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 24029, v180);
                                            }
                                            p8.g[34] = v277;
                                            if (((int)(NativeSupport.raw(24030, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v182 = NativeSupport.newString(stack);
                                                v276 = v182.intern();
                                                v184 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 24030, v184);
                                            }
                                            p8.g[35] = v276;
                                            if (((int)(NativeSupport.raw(24031, v275))) != 0) {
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
                                                v186 = NativeSupport.newString(stack);
                                                v275 = v186.intern();
                                                v188 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 24031, v188);
                                            }
                                            p8.g[36] = v275;
                                            if (((int)(NativeSupport.raw(24032, v274))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v274 = v190.intern();
                                                v192 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 24032, v192);
                                            }
                                            p8.g[37] = v274;
                                            if (((int)(NativeSupport.raw(24033, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v273 = v194.intern();
                                                v196 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 24033, v196);
                                            }
                                            p8.g[38] = v273;
                                            if (((int)(NativeSupport.raw(24034, v272))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v272 = v198.intern();
                                                v200 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 24034, v200);
                                            }
                                            p8.g[39] = v272;
                                            if (((int)(NativeSupport.raw(24035, v271))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v271 = v202.intern();
                                                v204 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 24035, v204);
                                            }
                                            p8.g[40] = v271;
                                            if (((int)(NativeSupport.raw(24036, v270))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v270 = v206.intern();
                                                v208 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 24036, v208);
                                            }
                                            p8.g[41] = v270;
                                            if (((int)(NativeSupport.raw(24037, v269))) != 0) {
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
                                                v210 = NativeSupport.newString(stack);
                                                v269 = v210.intern();
                                                v212 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 24037, v212);
                                            }
                                            p8.g[42] = v269;
                                            if (((int)(NativeSupport.raw(24038, v268))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v268 = v214.intern();
                                                v216 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 24038, v216);
                                            }
                                            p8.g[43] = v268;
                                            if (((int)(NativeSupport.raw(24039, v267))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v267 = v218.intern();
                                                v220 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 24039, v220);
                                            }
                                            p8.g[44] = v267;
                                            if (((int)(NativeSupport.raw(24040, v266))) != 0) {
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
                                                v222 = NativeSupport.newString(stack);
                                                v266 = v222.intern();
                                                v224 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 24040, v224);
                                            }
                                            p8.g[45] = v266;
                                            if (((int)(NativeSupport.raw(24041, v265))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v265 = v226.intern();
                                                v228 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 24041, v228);
                                            }
                                            p8.g[46] = v265;
                                            if (((int)(NativeSupport.raw(24042, v264))) != 0) {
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
                                                v230 = NativeSupport.newString(stack);
                                                v264 = v230.intern();
                                                v232 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 24042, v232);
                                            }
                                            p8.g[47] = v264;
                                            if (((int)(NativeSupport.raw(24043, v263))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v263 = v234.intern();
                                                v236 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 24043, v236);
                                            }
                                            p8.g[48] = v263;
                                            if (((int)(NativeSupport.raw(24044, v262))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v262 = v238.intern();
                                                v240 = NewGlobalRef(v262);
                                                v262 = sub_46EF4360ED20(env, 24044, v240);
                                            }
                                            p8.g[49] = v262;
                                            if (((int)(NativeSupport.raw(24045, v261))) != 0) {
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
                                                v242 = NativeSupport.newString(stack);
                                                v261 = v242.intern();
                                                v244 = NewGlobalRef(v261);
                                                v261 = sub_46EF4360ED20(env, 24045, v244);
                                            }
                                            p8.g[50] = v261;
                                            if (((int)(NativeSupport.raw(24046, v260))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v246 = NativeSupport.newString(stack);
                                                v260 = v246.intern();
                                                v248 = NewGlobalRef(v260);
                                                v260 = sub_46EF4360ED20(env, 24046, v248);
                                            }
                                            p8.g[51] = v260;
                                            if (((int)(NativeSupport.raw(24047, v259))) != 0) {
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
                                                v250 = NativeSupport.newString(stack);
                                                v259 = v250.intern();
                                                v252 = NewGlobalRef(v259);
                                                v259 = sub_46EF4360ED20(env, 24047, v252);
                                            }
                                            p8.g[52] = v259;
                                            if (((int)(NativeSupport.raw(24048, v258))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v258 = v254.intern();
                                                v256 = NewGlobalRef(v258);
                                                v258 = sub_46EF4360ED20(env, 24048, v256);
                                            }
                                            p8.g[53] = v258;
                                            return;
                                        }
        }
        }
                                // label LABEL_179:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v77 = NativeSupport.newString(stack);
                            v300 = v77.intern();
                            v79 = NewGlobalRef(v300);
                            v300 = sub_46EF4360ED20(env, 24006, v79);
                            if (p8.h != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_179;
                    }
                }
                // goto LABEL_179;
            }
        }
        // goto LABEL_179;
    }

    // native EA: 0x46ef3e7a4740  ((JJ)Ljava/lang/Class;)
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

        v53 = p8.a(arg0);
        v54 = v53;
        if (p8.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= p8.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((p8.g[0] == 0) || (v15 = p8.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((p8.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (p8.class == 0) {
            // goto LABEL_41;
        }
        if (p8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (p8.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, p8.class, p8.h);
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
        if (p8.class == 0) {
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
        if (p8.class == 0) {
            // goto LABEL_41;
        }
        if (p8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, p8.class, p8.g);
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

    // native EA: 0x46ef3e7a4f20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e7a53a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        v30 = p8.a(arg0);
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
                if (p8.class == 0) {
                    // goto LABEL_4;
                }
                if (p8.b == 0) {
                    // goto LABEL_4;
                }
                v30 = p8.b(v30);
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

    // native EA: 0x46ef3e7a5780  ((JJ)Ljava/lang/reflect/Field;)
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

        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        v150 = p8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p8.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (p8.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= p8.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (p8.g[0] != 0) {
            v16 = p8.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (p8.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (p8.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < p8.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (p8.h[0] != 0) {
                        v150 = p8.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (p8.h[0] != 0) {
                            v150 = p8.h[0].substring(v151);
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
                            if (p8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p8.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = p8.b(v150);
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
                            if (p8.h[0] != 0) {
                                v150 = p8.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (p8.h[0] != 0) {
                                    v150 = p8.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (p8.h[0] != 0) {
                                        v150 = p8.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = p8.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (p8.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = p8.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (p8.g == 0) {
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
                                                if (p8.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                p8.g[(int)v151] = v124;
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
                                                        if (p8.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (p8.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = p8.b(v150);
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
                                            if (p8.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p8.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24049, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24049, v94);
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
                                                if (((int)(NativeSupport.raw(24050, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24050, v148);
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
                                            if (p8.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p8.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = p8.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (p8.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p8.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = p8.b(&0x6C006F567B3ED);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = p8.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (p8.class == 0) {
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
        v108 = p8.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (p8.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = p8.g[0].getKey();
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

    // native EA: 0x46ef3e7a7760  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e7a7ee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        v37 = p8.a(arg0);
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
                if (p8.class == 0) {
                    // goto LABEL_4;
                }
                if (p8.b == 0) {
                    // goto LABEL_4;
                }
                v37 = p8.b(v37);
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

    // native EA: 0x46ef3e7a8340  ((JJ)Ljava/lang/reflect/Method;)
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

        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        v315 = p8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p8.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (p8.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= p8.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((p8.g[0] == 0) || (v16 = p8.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = p8.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (p8.g[0] != 0) {
                v315 = p8.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.b == 0) {
            // goto LABEL_4;
        }
        v315 = p8.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (p8.class == 0) {
                    // goto LABEL_4;
                }
                if (p8.b == 0) {
                    // goto LABEL_4;
                }
                v315 = p8.b(v315);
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
        if (p8.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (p8.a == 0) {
                // goto LABEL_4;
            }
            v315 = p8.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(24051, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24051, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = p8.b(&0x6C006F567B3ED);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (p8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p8.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = p8.b(v315);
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
                        if (p8.g == 0) {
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
                        if (p8.g == 0) {
                            // goto LABEL_289;
                        }
                        p8.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24052, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24052, v172);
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
                        if (((int)(NativeSupport.raw(24053, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24053, v197);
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
                        if (p8.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p8.g[0].getName();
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
                        if (p8.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p8.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(24054, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24054, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (p8.class == 0) {
                            // goto LABEL_4;
                        }
                        if (p8.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = p8.b(&0x6C006F567B3ED);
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
            if (p8.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3e7ab860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 196)) > 0x10) || (, !(_bittest(&69633, (int)(v139 + 60))))) {
            if (((int)v139) != 81) {
                if (p8.class == 0) {
                    // goto LABEL_19;
                }
                if (p8.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (p8.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, p8.class, p8.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (p8.g == 0) {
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
                v139 = NativeSupport.raw(a1, p8.class, p8.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (p8.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, p8.class, p8.a, arg4);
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
                                    if (v139 == 79) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 99) {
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
        if (p8.class == 0) {
            // goto LABEL_19;
        }
        if (p8.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, p8.class, p8.c, arg4);
        v20 = env;
        if (p8.g == 0) {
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
        v139 = NativeSupport.raw(a1, p8.class, p8.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (p8.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, p8.class, p8.a, arg4);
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
                            case 208:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 196:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 81:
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
        if (((int)(NativeSupport.raw(24055, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 24055, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24056, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 24056, v111);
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
        if (((int)(NativeSupport.raw(24057, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 24057, v114);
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

    // native EA: 0x46ef3e7ad670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = p8.a(arg0);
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

    // native EA: 0x46ef3e7adcf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (p8.class == 0) {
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
        if (p8.class == 0) {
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
        if (((int)(NativeSupport.raw(24058, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24058, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24059, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24059, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24060, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24060, v79);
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
            super.<init>(v86, p8.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e7aeea0  (()V)
    // lift confidence: low
    private static void _8797d8a5c1d198404f135e2b8d0a9fd1() {
            long v13;
            long v24;
            long v30;
            long v35;
            long v36;
            long v40;
            long v45;
            long v49;
            int v53;
            long v57;
            long v59;
            long v66;
            long v74;
            long v77;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            int v124;
            long v129;
            long v130;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            int v156;
            int v158;
            long v160;
            int v161;
            long v163;
            int v164;
            long v166;
            int v167;
            long v169;
            int v170;
            int v172;
            int v176;
            long v177;
            int v178;
            long v179;
            int v180;
            long v181;
            int v182;
            long v183;
            int v184;
            long v185;
            int v186;
            long v187;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            int v202;
            int v204;
            long v213;
            long v219;
            long v221;
            long v228;
            long v237;
            long v244;
            long v246;
            long v252;
            long v254;
            long v258;
            long v262;
            long v266;
            long v272;
            long v274;
            long v281;
            long v290;
            long v297;
            long v299;
            long v305;
            long v307;
            long v311;
            long v315;
            long v319;
            long v330;
            long v331;
            long v332;
            long v333;
            long v336;
            long v349;
            long v351;
            long v352;
            long v353;
            long v354;
            int v377;
            Object[] v378 = new Object[2];
            Object[] v380 = new Object[4];
            Object[] v382 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v330 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v330 == 0) {
            // goto LABEL_311;
        }
        v330 = v330.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.uh == 0) {
            // goto LABEL_4;
        }
        v330 = odd.uh(v330);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        p8.a = v330;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = p8.a ^ 0x69E74E0A9E8C;
        v330 = (int)(((p8.a ^ 0x69E74E0A9E8C) >> 32) >>> 32);
        v330 = 54;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v330 = new Object[(int)v330];
        if (v330 == 0) {
            // goto LABEL_4;
        }
        if (p8.g == 0) {
            // goto LABEL_4;
        }
        p8.g = v330;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v330 = 54;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v330 = new String[(int)v330];
        if (v330 == 0) {
            // goto LABEL_4;
        }
        if (p8.h == 0) {
            // goto LABEL_4;
        }
        p8.h = v330;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p8.a == 0) {
            // goto LABEL_4;
        }
        p8.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        v332.m256i_i64[0] = v24;
        v332.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v332.m256i_i64[0] == 0) {
            // goto LABEL_311;
        }
        super.<init>(v332.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p8.class == 0) {
            // goto LABEL_4;
        }
        if (p8.f == 0) {
            // goto LABEL_4;
        }
        p8.f = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v332.m256i_i64[0] = v13;
        if (((int)(NativeSupport.raw(24061, v336))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v57 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v59 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v59[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v59[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v57.findStatic();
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
            v74 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77 = env;
            NativeSupport.raw(a1, v74, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v74[1] = Long.TYPE;
            v74[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v57;
            v88[1] = "O";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v336 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v336 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 24061, v94);
        }
        v30 = new Object[3];
        v30[0] = 0;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24062, v354))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v354 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v354);
            v40 = sub_46EF4360ED20(a1, 24062, v97);
        }
        v330 = Cipher.getInstance(v40);
        v331 = (int)(((int)(v330 >>> 32)) >>> 32);
        v331 = 2;
        if (((int)(NativeSupport.raw(24063, v353))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v353 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v353);
            v45 = sub_46EF4360ED20(a1, 24063, v100);
        }
        v332.m256i_i64[0] = v45;
        v332.m256i_i64[0] = SecretKeyFactory.getInstance(v332);
        v332.m256i_i32[2] = 8;
        v49 = new byte[8];
        v332.m256i_i64[1] = v49;
        if (v49 != 0) {
            v332.m256i_i64[2] = v49;
            v332.m256i_i32[6] = 0;
            v333 = (int)(SHIBYTE(p8.a));
            if ((v332.m256i_i32[6] >= v49.length) || (v332.m256i_i32[6] < 0)) {
                // label LABEL_211:
                // goto LABEL_312;
            }
            NativeSupport.setByteArrayRegion(v49, v332.m256i_u32[6], 1, v333);
            while (1) {
                v332.m256i_i64[2] = v332.m256i_i64[1];
                v332.m256i_i32[6] = 1;
                v333 = (int)((byte)(((long)(v13 << 8)) >> 56));
                if (v332.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v332.m256i_i64[1].length;
                if ((v332.m256i_i32[6] >= v105) || (v332.m256i_i32[6] < 0)) {
                    // goto LABEL_211;
                }
                NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v333);
                if (0 >= 0xFF) {
                    v377 = *v332.m256i_i8;
                    *v332.m256i_i8 = v377;
                } else {
                    v102 = 0 + 1;
                }
                v332.m256i_i32[4] = ++v53;
                v332.m256i_i32[6] = 8;
                if (8 == 64) {
                    v332.m256i_i64[2] = new DESKeySpec();
                    if (v332.m256i_i64[2] != 0) {
                        *(v332.m256i_u64[2]) = *(v332.m256i_u64[1]);
                        v332.m256i_i64[1] = v332.m256i_i64[3];
                        v332.m256i_i64[2] = v332.m256i_i64[3];
                        v332.m256i_i64[3] = v332.m256i_i64[2];
                        if (v332.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v332.m256i_u64[3]);
                        if (v332.m256i_i64[0] == 0) {
                            break;
                        }
                        v332.m256i_i64[0] = v332.m256i_i64[0].generateSecret(v332.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v332.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v332.m256i_i64[2] = v112;
                            v332.m256i_i32[6] = 8;
                            v332.m256i_i64[3] = new byte[8];
                            if (v332.m256i_i64[3] != 0) {
                                if (v332.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v332.m256i_u64[3]);
                                if (v330 == 0) {
                                    break;
                                }
                                v330.init(v331);
                                v330 = 3;
                                v117 = new long[3];
                                if (v117 != 0) {
                                    v330 = 0;
                                    if (((int)(NativeSupport.raw(24064, v352))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v352 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v352);
                                        v119 = sub_46EF4360ED20(a1, 24064, v122);
                                    }
                                    v330 = sub_46EF4360F510(a1, v119);
                                    v331 = 0;
                                    v332.m256i_i32[0] = 8;
                                    while (1) {
                                        v349 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_311;
                                        }
                                        v330 = v119.substring(v331);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(24065, v351))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v130 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v351 = v130.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v132 = NewGlobalRef(v351);
                                            v129 = sub_46EF4360ED20(a1, 24065, v132);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v330 == 0) {
                                            // goto LABEL_311;
                                        }
                                        v330 = v330.getBytes(v129);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v331 = v349;
                                        v332.m256i_i64[0] = v330;
                                        v332.m256i_i32[2] = 0;
                                        if (v330 == 0) {
                                            // goto LABEL_311;
                                        }
                                        if (v332.m256i_i32[2] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[2] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[0] = *(v136 + v332.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v330, v136, 2);
                                        v332.m256i_i64[0] = ((long)v332.m256i_u32[0]) << 56;
                                        v332.m256i_i64[1] = v330;
                                        v332.m256i_i32[4] = 1;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v138 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v138, 2);
                                        v332.m256i_i64[2] = 2;
                                        v332.m256i_i64[0] = ((long)v332.m256i_u8[8]) << 48;
                                        v332.m256i_i64[1] = v330;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v140 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v140, 2);
                                        v332.m256i_i64[2] = 3;
                                        v332.m256i_i64[0] = ((long)v332.m256i_u8[8]) << 40;
                                        v332.m256i_i64[1] = v330;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v142 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v142, 2);
                                        v332.m256i_i64[2] = 4;
                                        v332.m256i_i64[0] = ((long)v332.m256i_u8[8]) << 32;
                                        v332.m256i_i64[1] = v330;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v144 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v144, 2);
                                        v332.m256i_i64[2] = 5;
                                        v332.m256i_i64[0] = (int)(v332.m256i_i32[2] << 24);
                                        v332.m256i_i64[1] = v330;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v146 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v146, 2);
                                        v332.m256i_i64[2] = 6;
                                        v332.m256i_i64[0] = v332.m256i_u8[8] << 16;
                                        v332.m256i_i64[1] = v330;
                                        if (v332.m256i_i32[4] >= v330.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v148 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v148, 2);
                                        v332.m256i_i64[2] = 7;
                                        v332.m256i_i64[0] = (int)(v332.m256i_i16[4] << 8);
                                        v332.m256i_i64[1] = v330;
                                        if ((v332.m256i_i32[4] >= v330.length) || (v332.m256i_i32[4] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v330, 0);
                                        v332.m256i_i32[2] = *(v150 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v330, v150, 2);
                                        v332.m256i_i64[0] = v332.m256i_u8[8];
                                        v332.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v332.m256i_u64[1]) = *v332.m256i_i8;
                                        v332.m256i_i64[0] = v332.m256i_i64[2];
                                        v332.m256i_i32[2] = 8;
                                        v152 = new byte[8];
                                        v332.m256i_i64[1] = v152;
                                        if (v152 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v332.m256i_i64[2] = v152;
                                        v332.m256i_i32[6] = 0;
                                        v333 = (int)(SHIBYTE(v332.m256i_u64[1]));
                                        if (v332.m256i_i32[6] >= v152.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v152, v332.m256i_u32[6], 1, v333);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 1;
                                        v333 = (int)(SBYTE6(v332.m256i_u64[1]));
                                        v156 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v156) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v333);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 2;
                                        v333 = (int)(SBYTE5(v332.m256i_u64[1]));
                                        v158 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v158) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v333);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 3;
                                        v160 = (int)(v332.m256i_u64[1] >>> 32);
                                        v160 = SBYTE4(v332.m256i_u64[1]);
                                        v161 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v161) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v160);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 4;
                                        v163 = v332.m256i_u64[1] >> 24;
                                        v163 = SBYTE3(v332.m256i_u64[1]);
                                        v164 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v164) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v163);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 5;
                                        v166 = v332.m256i_u64[1] >> 16;
                                        v166 = SBYTE2(v332.m256i_u64[1]);
                                        v167 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v167) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v166);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 6;
                                        v169 = v332.m256i_u64[1] >> 8;
                                        v169 = SBYTE1(v332.m256i_u64[1]);
                                        v170 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v170) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v169);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 7;
                                        v333 = (int)(((int)(v332.m256i_u64[1] >>> 32)) >>> 32);
                                        v333 = (byte)v332.m256i_u64[1];
                                        v172 = v332.m256i_i64[1].length;
                                        if ((v332.m256i_i32[6] >= v172) || (v332.m256i_i32[6] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v332.m256i_i64[1], v332.m256i_u32[6], 1, v333);
                                        v332.m256i_i64[1] = v330;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v332.m256i_i64[1] == 0) {
                                            // goto LABEL_311;
                                        }
                                        v332.m256i_i64[1] = v332.m256i_i64[1].doFinal(v332.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v332.m256i_i32[4] = 0;
                                        if (v332.m256i_i64[1] == 0) {
                                            // goto LABEL_311;
                                        }
                                        v176 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[4] >= v176) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v177 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[2] = *(v177 + v332.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v177, 2);
                                        v332.m256i_i64[1] = ((long)v332.m256i_u32[2]) << 56;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v332.m256i_i32[6] = 1;
                                        v178 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v178) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v179 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v179 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v179, 2);
                                        v332.m256i_i64[3] = 2;
                                        v332.m256i_i64[1] = ((long)v332.m256i_u8[16]) << 48;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v180 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v180) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v181 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v181, 2);
                                        v332.m256i_i64[3] = 3;
                                        v332.m256i_i64[1] = ((long)v332.m256i_u8[16]) << 40;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v182 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v182) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v183 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v183, 2);
                                        v332.m256i_i64[3] = 4;
                                        v332.m256i_i64[1] = ((long)v332.m256i_u8[16]) << 32;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v184 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v184) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v185 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v185, 2);
                                        v332.m256i_i64[3] = 5;
                                        v332.m256i_i64[1] = (int)(v332.m256i_i32[4] << 24);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v186 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v186) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v187 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v187, 2);
                                        v332.m256i_i64[3] = 6;
                                        v332.m256i_i64[1] = v332.m256i_u8[16] << 16;
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v188 = v332.m256i_i64[1].length;
                                        if (v332.m256i_i32[6] >= v188) {
                                            // goto LABEL_211;
                                        }
                                        if (v332.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v189 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v189, 2);
                                        v332.m256i_i64[3] = 7;
                                        v332.m256i_i64[1] = (int)(v332.m256i_i16[8] << 8);
                                        v332.m256i_i64[2] = v332.m256i_i64[1];
                                        v190 = v332.m256i_i64[1].length;
                                        if ((v332.m256i_i32[6] >= v190) || (v332.m256i_i32[6] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v332.m256i_i64[1], 0);
                                        v332.m256i_i32[4] = *(v191 + v332.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v332.m256i_i64[1], v191, 2);
                                        v332.m256i_i64[3] = 255;
                                        v332.m256i_i64[1] = v332.m256i_u8[16];
                                        *(v332.m256i_u64[1]) = *v332.m256i_i8;
                                        v332.m256i_i64[0] = v332.m256i_i64[2];
                                        v192 = v102 + 1;
                                        if ((v102 + 1) < 0x100) {
        }
                                        if (v117 == 0) {
                                            // goto LABEL_311;
                                        }
                                        if ((((int)v331) >= v117.length) || (((int)v331) < 0)) {
                                            // goto LABEL_211;
                                        }
                                        SetLongArrayRegion(v117, (int)v331, 1, v332.m256i_i64[0]);
                                        v330 = 8;
                                        v331 = v330;
                                        if (8 >= v330) {
                                            p8.b = v117;
                                            v213 = new ConcurrentHashMap();
                                            if (v213 != 0) {
                                                if (v213 == 0) {
                                                    // goto LABEL_311;
                                                }
                                                super.<init>();
                                                p8.d = v213;
                                                v330 = 27800;
                                                v332.m256i_i64[0] = 0x7C9D8A3E948E8930;
                                                v331 = p8.a ^ 0x7C9DE3D9DA8417BC;
                                                if (((int)(NativeSupport.raw(24066, v336))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v219 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v221 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v221[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v221[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v221[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v228 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v219.findStatic();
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
                                                    v237 = new Class[2];
                                                    v237[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v237[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v244 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v246 = new Object[3];
                                                    v246[0] = v219;
                                                    v246[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                    v246[2] = v244;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v336 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v336 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v252 = NewGlobalRef(v336);
                                                    v336 = sub_46EF4360ED20(a1, 24066, v252);
                                                }
                                                v254 = new Object[2];
                                                v258 = Integer.valueOf();
                                                v254[0] = v258;
                                                v262 = Long.valueOf();
                                                v254[1] = v262;
                                                v266 = InternalUtil.invokeSpread();
                                                v330 = v266.intValue();
                                                p8.e = (int)v330;
                                                v330 = 10137;
                                                v332.m256i_i64[0] = 0x51A3E7A4AAFCC232;
                                                v331 = p8.a ^ 0x51A38E43E4F65CBE;
                                                if (((int)(NativeSupport.raw(24067, v336))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v272 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v274 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v274[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v274[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v274[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v281 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v272.findStatic();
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
                                                    v290 = new Class[2];
                                                    v290[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v290[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v297 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v299 = new Object[3];
                                                    v299[0] = v272;
                                                    v299[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                    v299[2] = v297;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v336 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v336 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v305 = NewGlobalRef(v336);
                                                    v336 = sub_46EF4360ED20(a1, 24067, v305);
                                                }
                                                v307 = new Object[2];
                                                v311 = Integer.valueOf();
                                                v307[0] = v311;
                                                v315 = Long.valueOf();
                                                v307[1] = v315;
                                                v319 = InternalUtil.invokeSpread();
                                                v330 = v319.intValue();
                                                p8.I = (int)v330;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v202 = 0 + 1;
                                        }
                                        v331 = 8;
                                        v204 = 8 + 8;
                                        v332.m256i_i32[0] = 8 + 8;
                                        v124 = v349 + 1;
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
            // label LABEL_311:
            // label LABEL_312:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
