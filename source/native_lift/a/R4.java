package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/R4
public class R4 {

    private xC z; // La/xC;
    private AQ w; // La/AQ;
    private AQ F; // La/AQ;
    private AQ B; // La/AQ;
    private boolean Q; // Z
    private boolean l; // Z
    private static int W; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public R4(xC arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fa7a4c0  (()Z)
    // lift confidence: low
    public boolean a() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v38;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v85;
            long v89;
            long v92;
            long v96;
            long v99;
            long v102;
            long v104;
            long v110;
            long v113;
            long v119;
            long v120;
            long v124;
            long v128;
            long v134;
            long v135;
            long v139;
            byte v141;
            long v143;
            long v146;
            long v148;
            long v149;
            long v156;
            long v158;
            long v164;
            long v169;
            long v172;
            long v174;
            long v176;
            long v178;
            long v184;
            long v190;
            long v195;
            long v199;
            long v201;
            long v207;
            long v209;
            long v211;
            long v214;
            long v217;
            long v226;
            long v231;
            long v235;
            long v237;
            long v243;
            long v246;
            long v248;
            long v249;
            long v255;
            long v256;
            long v260;
            long v262;
            long v263;
            long v265;
            long v267;
            long v270;
            long v274;
            long v276;
            long v281;
            long v282;
            long v287;
            long v289;
            long v293;
            long v294;
            long v398;
            long v402;
            long v408;
            long v419;
            long v425;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            byte v443;
            long v451;
            long v454;
            long v456;
            long v458;
            long v461;
            long v470;
            long v471;
            long v472;

        if (((int)(NativeSupport.raw(65873, v470))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v68[2] = v66;
            v470 = InternalUtil.invokeMethodHandle();
            v470 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 65873, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (((int)(NativeSupport.raw(65874, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v76 = Object.lookup();
            // goto LABEL_59;
            v22 = env;
            if (Class.class == 0) {
                // goto LABEL_198;
            }
            v78 = NativeSupport.raw(a1, 3, Class.class, 0);
            v22 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v22 = env;
            if (String.class == 0) {
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, v78, 1, String.class);
            v22 = env;
            if (MethodType.class == 0) {
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, v78, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (R4.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_324;
            }
            v454 = NativeSupport.raw(a1, aBxes);
            v471 = v76.findStatic();
            // goto LABEL_59;
            v22 = env;
            if (Class.class == 0) {
                // goto LABEL_198;
            }
            v92 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v85);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v96 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_337;
            }
            v99 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[0] = v99;
            v92[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v22 = env;
            if (Object.class == 0) {
                // goto LABEL_198;
            }
            v104 = NativeSupport.raw(a1, 3, Object.class, 0, v92);
            v104[0] = v76;
            v104[1] = "P";
            v104[2] = v102;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v110 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 65874, v110);
        }
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        v23 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v29 = Long.valueOf();
        v23[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v30 = Long.valueOf();
        v23[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v34 = InternalUtil.invokeSpread();
        v36 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_28:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(65875, v470))) != 0) {
            // goto LABEL_86;
        }
        if (Object.class == 0) {
            // goto LABEL_59;
        }
        if (lookup == 0) {
            // goto LABEL_59;
        }
        v176 = Object.lookup();
        // goto LABEL_59;
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v22 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
        v22 = env;
        if (String.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v178, 1, String.class);
        v22 = env;
        if (MethodType.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v178, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (R4.class == 0) {
            // goto LABEL_59;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v89 = env;
        if (self.findStatic == 0) {
            // goto LABEL_324;
        }
        v458 = NativeSupport.raw(a1, aBxes);
        v176.findStatic();
        // goto LABEL_59;
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v190 = NativeSupport.raw(a1, 3, Class.class, 0, v458, v184);
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v190, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v96 = env;
        v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v190[1] = v195;
        v190[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v199 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        v201 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
        v201[0] = v176;
        v201[1] = "\u00cc";
        v201[2] = v199;
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_59;
        }
        v470 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_59;
        }
        v470 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v207 = NewGlobalRef(v470);
        v470 = sub_46EF4360ED20(a1, 65875, v207);
        // label LABEL_86:
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        v113 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v113[0] = v34;
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v119 = Long.valueOf();
        v113[1] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v120 = Long.valueOf();
        v113[2] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v124 = InternalUtil.invokeSpread();
        v36 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(65876, v470))) != 0) {
            // goto LABEL_98;
        }
        // label LABEL_59:
        v38 = NativeSupport.exceptionOccurred();
        // goto LABEL_199;
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v211 = NativeSupport.raw(a1, 3, Class.class, 0);
        v22 = env;
        // label LABEL_198:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_199;
        NativeSupport.raw(a1, MethodType.methodType, 2, v214);
        if (methodType == 0) {
            // goto LABEL_59;
        }
        v217 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (R4.class == 0) {
            // goto LABEL_59;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v89 = env;
        NativeSupport.raw(a1, aBxes);
        v209.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (Boolean.class == 0) {
            // goto LABEL_59;
        }
        v96 = env;
        v472 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v226 = NativeSupport.raw(a1, 3, Class.class, 0);
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v226, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v96 = env;
        v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v226[1] = v231;
        v226[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v235 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v22 = env;
        v237 = NativeSupport.raw(a1, 3, Object.class, 0, v226, v217);
        v237[0] = v209;
        v237[1] = "\u00cc";
        v237[2] = v235;
        v470 = InternalUtil.invokeMethodHandle();
        v470 = InternalUtil.spreadOf();
        v243 = NewGlobalRef(v470);
        v470 = sub_46EF4360ED20(a1, 65876, v243);
        // label LABEL_98:
        v22 = env;
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
        v128[0] = v124;
        v134 = Long.valueOf();
        v128[1] = v134;
        v135 = Long.valueOf();
        v128[2] = v135;
        v139 = InternalUtil.invokeSpread();
        v141 = v139.booleanValue();
        if ((v20 == 0) || (v141 == 0)) {
            return false;
        }
        if (self == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
        }
        if (R4.class == 0) {
            // goto LABEL_393;
        }
        v143 = env;
        if (self.w == 0) {
            // goto LABEL_394;
        }
        v471 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // label LABEL_393:
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_395;
        }
        if (((int)(NativeSupport.raw(65878, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_393;
            }
            if (lookup == 0) {
                // goto LABEL_393;
            }
            v146 = Object.lookup();
            // goto LABEL_393;
            v148 = env;
            if (Class.class == 0) {
                // goto LABEL_140;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v148 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_140;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v148 = env;
            if (String.class == 0) {
                // goto LABEL_140;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v148 = env;
            if (MethodType.class == 0) {
                // goto LABEL_140;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_393;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            // goto LABEL_393;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_393;
            }
            v158 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v456 = NativeSupport.raw(a1, aBxes);
            v472 = v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            if (Object.class == 0) {
                // goto LABEL_393;
            }
            v148 = env;
            if (Class.class == 0) {
                // goto LABEL_140;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v456, v156);
            v164[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_393;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_394;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v169;
            v164[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_393;
            }
            v172 = MethodType.methodType();
            v148 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_140:
                v174 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v419 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v419[0] = v146;
            v419[1] = "\u00cc";
            v419[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_393;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_393;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_393;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            v425 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 65878, v425);
        }
        v148 = env;
        if (Object.class == 0) {
            // goto LABEL_140;
        }
        v428 = NativeSupport.raw(a1, 3, Object.class, 0);
        v428[0] = v471;
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_393;
        }
        v434 = Long.valueOf();
        v428[1] = v434;
        if (NativeSupport.hasException()) {
            // goto LABEL_393;
        }
        v435 = Long.valueOf();
        v428[2] = v435;
        if (NativeSupport.hasException()) {
            // goto LABEL_393;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_393;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_393;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_393;
        }
        v439 = InternalUtil.invokeSpread();
        v441 = env;
        if (NativeSupport.hasException()) {
            v174 = NativeSupport.raw(a1);
            // goto LABEL_395;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_393;
        }
        v143 = env;
        v443 = NativeSupport.raw(a1, v439, Boolean.class);
        if (v443 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_393;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_393;
            }
            if (v439 != 0) {
                v439.booleanValue();
                return false;
                // goto LABEL_393;
            }
        }
        v143 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_393;
        // label LABEL_394:
        v174 = NativeSupport.raw(a1);
        // label LABEL_395:
        v451 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_291;
        }
        if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
            if ((v174 instanceof Pl) != 0) {
                // goto LABEL_277;
            }
            // goto LABEL_291;
        }
        // goto LABEL_239;
        // goto LABEL_59;
        // goto LABEL_198;
        // goto LABEL_59;
        // goto LABEL_198;
        // goto LABEL_337;
        // label LABEL_324:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_199;
        // label LABEL_337:
        v38 = NativeSupport.raw(a1);
        // label LABEL_199:
        v246 = env;
        if (Pl.class == 0) {
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
            // goto LABEL_291;
        }
        if (((int)(NativeSupport.raw(65877, v470))) != 0) {
            // label LABEL_202:
            v248 = env;
            v249 = NativeSupport.raw(a1, 3, Object.class, 0);
            v249[0] = v38;
            v255 = Long.valueOf();
            v249[1] = v255;
            v256 = Long.valueOf();
            v249[2] = v256;
            v260 = InternalUtil.invokeSpread();
            v262 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                if (v260 != 0) {
                    Throw(v260);
                } else {
                    v398 = env;
                    if (NullPointerException.class == 0) {
                        v263 = NativeSupport.raw(a1);
                        // goto LABEL_237;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_216:
            v263 = NativeSupport.exceptionOccurred();
            // goto LABEL_237;
            // goto LABEL_236;
        }
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        if (lookup == 0) {
            // goto LABEL_216;
        }
        v265 = Object.lookup();
        // goto LABEL_216;
        v248 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v267 = NativeSupport.raw(a1, 3, Class.class, 0);
        v248 = env;
        // label LABEL_236:
        v263 = NativeSupport.raw(a1);
        // goto LABEL_237;
        NativeSupport.raw(a1, v267, 2, v270);
        if (methodType == 0) {
            // goto LABEL_216;
        }
        v274 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        // goto LABEL_216;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_216;
        }
        v276 = env;
        if (self.findStatic == 0) {
            v263 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        v461 = NativeSupport.raw(a1, aBxes);
        v265.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (Pl.class == 0) {
            // goto LABEL_332;
        }
        v281 = env;
        v282 = NativeSupport.raw(a1, 3, Class.class, 0, v461, v274);
        v281 = env;
        NativeSupport.raw(a1, v282, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_235:
            v294 = NativeSupport.exceptionOccurred();
            // goto LABEL_348;
        }
        v287 = env;
        if (Long.TYPE == 0) {
            v294 = NativeSupport.raw(a1);
            // goto LABEL_348;
        }
        v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v282[1] = v289;
        v282[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_235;
        }
        v293 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        v281 = env;
        v402 = NativeSupport.raw(a1, 3, Object.class, 0, v282);
        v402[0] = v265;
        v402[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v402[2] = v293;
        v470 = InternalUtil.invokeMethodHandle();
        v470 = InternalUtil.spreadOf();
        v408 = NewGlobalRef(v470);
        v470 = sub_46EF4360ED20(a1, 65877, v408);
        // goto LABEL_202;
        // goto LABEL_235;
        v294 = NativeSupport.raw(a1);
        // label LABEL_348:
        if ((v294 instanceof Pl) == 0) {
            // goto LABEL_291;
        }
        // goto LABEL_239;
    }

    // native EA: 0x46ef3fa7f210  (()Z)
    // lift confidence: low
    public boolean X() {
            long v6;
            long v11;
            long v12;
            long v16;
            int v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v36;
            long v38;
            long v40;
            long v47;
            long v55;
            long v63;
            long v65;
            long v71;
            long v73;
            long v75;
            long v82;
            long v84;
            long v88;
            long v92;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v115;
            long v116;
            long v120;
            long v124;
            long v130;
            long v131;
            long v135;
            byte v137;
            long v142;
            long v144;
            long v145;
            long v152;
            long v154;
            long v159;
            long v163;
            long v165;
            long v168;
            long v170;
            long v176;
            long v178;
            long v179;
            long v185;
            long v186;
            long v191;
            long v192;
            long v194;
            long v196;
            long v202;
            long v207;
            long v212;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v231;
            long v234;
            long v242;
            long v247;
            long v250;
            long v252;
            long v258;
            long v261;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v277;
            long v279;
            long v281;
            long v288;
            long v290;
            long v295;
            long v296;
            long v301;
            long v303;
            long v307;
            long v308;
            long v310;
            long v311;
            long v313;
            long v319;
            byte v321;
            long v323;
            long v325;
            long v332;
            long v340;
            long v347;
            long v350;
            long v352;
            long v359;
            long v363;
            long v369;
            long v370;
            long v374;
            long v426;
            long v428;
            long v430;
            long v433;
            long v441;
            long v442;
            long v443;
            long v444;

        if (((int)(NativeSupport.raw(65881, v441))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v55[0] = Long.TYPE;
            v55[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v65[2] = v63;
            v441 = InternalUtil.invokeMethodHandle();
            v441 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 65881, v71);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v18 = v16.intValue();
        if (((int)(NativeSupport.raw(65882, v441))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v73 = Object.lookup();
            // goto LABEL_59;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v75 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_213;
            }
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_213;
            }
            NativeSupport.raw(a1, v75, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_213;
            }
            NativeSupport.raw(a1, v75, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v82 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v84 = env;
            if (self.findStatic == 0) {
                // goto LABEL_254;
            }
            v426 = NativeSupport.raw(a1, aBxes);
            v442 = v73.findStatic();
            // goto LABEL_59;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v88 = NativeSupport.raw(a1, 2, Class.class, 0, v426, v82, MethodHandles.Lookup.class, v441);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v92 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_260;
            }
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v88[0] = v95;
            v88[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            v100 = NativeSupport.raw(a1, 3, Object.class, 0, v88);
            v100[0] = v73;
            v100[1] = "P";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v441 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v441 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v106 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 65882, v106);
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v21 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v27 = Long.valueOf();
        v21[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v28 = Long.valueOf();
        v21[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_28:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(65883, v441))) != 0) {
            // goto LABEL_86;
        }
        if (Object.class == 0) {
            // goto LABEL_59;
        }
        if (lookup == 0) {
            // goto LABEL_59;
        }
        v194 = Object.lookup();
        // goto LABEL_59;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v196 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v196, 1, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v196, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v202 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v84 = env;
        if (self.findStatic == 0) {
            // goto LABEL_254;
        }
        v430 = NativeSupport.raw(a1, aBxes);
        v194.findStatic();
        // goto LABEL_59;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v207 = NativeSupport.raw(a1, 3, Class.class, 0, v430, v202, MethodHandles.Lookup.class);
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v207, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v92 = env;
        v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v207[1] = v212;
        v207[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
        v218[0] = v194;
        v218[1] = "\u00cc";
        v218[2] = v216;
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_59;
        }
        v441 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_59;
        }
        v441 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v224 = NewGlobalRef(v441);
        v441 = sub_46EF4360ED20(a1, 65883, v224);
        // label LABEL_86:
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v109 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
        v109[0] = v32;
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v115 = Long.valueOf();
        v109[1] = v115;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v116 = Long.valueOf();
        v109[2] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v120 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(65884, v441))) != 0) {
            // goto LABEL_98;
        }
        // label LABEL_59:
        v36 = NativeSupport.exceptionOccurred();
        // goto LABEL_214;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        // label LABEL_213:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_214;
        NativeSupport.raw(a1, v228, 2, v231);
        if (methodType == 0) {
            // goto LABEL_59;
        }
        v234 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v84 = env;
        NativeSupport.raw(a1, aBxes);
        v226.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (Boolean.class == 0) {
            // goto LABEL_59;
        }
        v92 = env;
        v443 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v242, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v92 = env;
        v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v242[1] = v247;
        v242[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v250 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v20 = env;
        v252 = NativeSupport.raw(a1, 3, Object.class, 0, v242, v234);
        v252[0] = v226;
        v252[1] = "\u00cc";
        v252[2] = v250;
        v441 = InternalUtil.invokeMethodHandle();
        v441 = InternalUtil.spreadOf();
        v258 = NewGlobalRef(v441);
        v441 = sub_46EF4360ED20(a1, 65884, v258);
        // label LABEL_98:
        v20 = env;
        v124 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
        v124[0] = v120;
        v130 = Long.valueOf();
        v124[1] = v130;
        v131 = Long.valueOf();
        v124[2] = v131;
        v135 = InternalUtil.invokeSpread();
        v137 = v135.booleanValue();
        if ((v18 == 0) || (v137 == 0)) {
            return false;
        }
        if (H5.class == 0) {
            // goto LABEL_231;
        }
        if (H5.class == 0) {
            // goto LABEL_231;
        }
        if (H5.M == 0) {
            // goto LABEL_231;
        }
        v442 = H5.M();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(65886, v441))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            if (lookup == 0) {
                // goto LABEL_302;
            }
            v142 = Object.lookup();
            // goto LABEL_302;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_305;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v144 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v144 = env;
            if (String.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v145, 1, String.class);
            v144 = env;
            if (MethodType.class == 0) {
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, v145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_302;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            // goto LABEL_302;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            v154 = env;
            if (self.findStatic == 0) {
                // goto LABEL_303;
            }
            v428 = NativeSupport.raw(a1, aBxes);
            v443 = v142.findStatic();
            // goto LABEL_302;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_305;
            }
            v159 = NativeSupport.raw(a1, 2, Class.class, 0, v428, v152, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_302;
            }
            v163 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_304;
            }
            v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v159[0] = v165;
            v159[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v144 = env;
            v170 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
            v170[0] = v142;
            v170[1] = "P";
            v170[2] = v168;
            if (InternalUtil.class == 0) {
                // goto LABEL_302;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_302;
            }
            v441 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_302;
            }
            v441 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v176 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(a1, 65886, v176);
        }
        v178 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v179 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_231;
        }
        if (Long.class == 0) {
            // goto LABEL_231;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_231;
        }
        v185 = Long.valueOf();
        v179[0] = v185;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v186 = Long.valueOf();
        v179[1] = v186;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_231;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_231;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_231;
        }
        v443 = InternalUtil.invokeSpread();
        v191 = env;
        if (NativeSupport.hasException()) {
            v192 = NativeSupport.raw(a1);
            // goto LABEL_306;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(65887, v441))) != 0) {
            // goto LABEL_310;
        }
        if (Object.class == 0) {
            // goto LABEL_231;
        }
        if (lookup == 0) {
            // goto LABEL_231;
        }
        v323 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        // goto LABEL_231;
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_305;
        }
        v325 = NativeSupport.raw(a1, 3, Class.class, 0);
        v144 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
        v144 = env;
        if (String.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v325, 1, String.class);
        v144 = env;
        if (MethodType.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v325, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_302;
        }
        v332 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        // goto LABEL_302;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_302;
        }
        v154 = env;
        NativeSupport.raw(a1, aBxes);
        v444 = v323.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (Boolean.class == 0) {
            // goto LABEL_302;
        }
        v163 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v144 = env;
        v340 = NativeSupport.raw(a1, 4, Class.class, 0);
        v144 = env;
        NativeSupport.raw(a1, v340, 0, Object.class);
        v340[1] = Object.class;
        v163 = env;
        v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v340[2] = v347;
        v340[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_302;
        }
        v350 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v144 = env;
        v352 = NativeSupport.raw(a1, 3, Object.class, 0, v340, v332);
        v352[0] = v323;
        v352[1] = "\u00cc";
        v352[2] = v350;
        if (InternalUtil.class == 0) {
            // goto LABEL_302;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_302;
        }
        v441 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_302;
        }
        v441 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v359 = NewGlobalRef(v441);
        v441 = sub_46EF4360ED20(a1, 65887, v359);
        // label LABEL_310:
        v178 = env;
        v363 = NativeSupport.raw(a1, 4, Object.class, 0, v179);
        v363[0] = v442;
        v363[1] = v443;
        v369 = Long.valueOf();
        v363[2] = v369;
        v370 = Long.valueOf();
        v363[3] = v370;
        v374 = InternalUtil.invokeSpread();
        v374.booleanValue();
        return false;
        // goto LABEL_231;
        // goto LABEL_324;
        // goto LABEL_305;
        // label LABEL_304:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_306;
        // label LABEL_302:
        v192 = NativeSupport.exceptionOccurred();
        // goto LABEL_306;
        // goto LABEL_305;
        // label LABEL_303:
        v192 = NativeSupport.raw(a1);
        // goto LABEL_306;
        // goto LABEL_59;
        // goto LABEL_213;
        // goto LABEL_59;
        // goto LABEL_213;
        // goto LABEL_260;
        // label LABEL_254:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_214;
        // label LABEL_260:
        v36 = NativeSupport.raw(a1);
        // label LABEL_214:
        v261 = env;
        if (Pl.class == 0) {
            // goto LABEL_340;
        }
        if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
            // goto LABEL_341;
        }
        if (((int)(NativeSupport.raw(65885, v441))) != 0) {
            // label LABEL_217:
            v178 = env;
            v263 = NativeSupport.raw(a1, 3, Object.class, 0);
            v263[0] = v36;
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_231;
            }
            v269 = Long.valueOf();
            v263[1] = v269;
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            v270 = Long.valueOf();
            v263[2] = v270;
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_231;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_231;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_231;
            }
            v274 = InternalUtil.invokeSpread();
            v276 = env;
            if (NativeSupport.hasException()) {
                v277 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_231;
            }
            if (v274 != 0) {
                Throw(v274);
                // goto LABEL_231;
            }
            v310 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_231;
            v277 = NativeSupport.raw(a1);
            // label LABEL_325:
            v261 = env;
            v321 = NativeSupport.raw(a1, v277, Pl.class);
            // label LABEL_327:
            if (v321 != 0) {
                // goto LABEL_328;
            }
            // goto LABEL_341;
            // label LABEL_340:
            NativeSupport.raw(a1);
            // goto LABEL_341;
            // label LABEL_324:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        if (Object.class == 0) {
            // goto LABEL_231;
        }
        if (lookup == 0) {
            // goto LABEL_231;
        }
        v279 = Object.lookup();
        // goto LABEL_231;
        v178 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0);
        v178 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
        v178 = env;
        if (String.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v281, 1, String.class);
        v178 = env;
        if (MethodType.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v281, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_231;
        }
        v288 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_231;
        }
        // goto LABEL_231;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_231;
        }
        v290 = env;
        if (self.findStatic == 0) {
            v277 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        v433 = NativeSupport.raw(a1, aBxes);
        v279.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_231:
            v277 = NativeSupport.exceptionOccurred();
            // goto LABEL_325;
        }
        if (Pl.class == 0) {
            v311 = NativeSupport.exceptionOccurred();
            // goto LABEL_339;
        }
        v295 = env;
        v296 = NativeSupport.raw(a1, 3, Class.class, 0, v433, v288, MethodHandles.Lookup.class);
        v295 = env;
        NativeSupport.raw(a1, v296, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_250;
        }
        v301 = env;
        if (Long.TYPE == 0) {
            v308 = NativeSupport.raw(a1);
            // goto LABEL_270;
        }
        v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v296[1] = v303;
        v296[2] = Long.TYPE;
        // label LABEL_250:
        // label LABEL_270:
        v321 = v308 instanceof Pl;
        // goto LABEL_327;
        v295 = env;
        v313 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
        v313[0] = v279;
        v313[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v313[2] = v307;
        v441 = InternalUtil.invokeMethodHandle();
        v441 = InternalUtil.spreadOf();
        v319 = NewGlobalRef(v441);
        v441 = sub_46EF4360ED20(a1, 65885, v319);
        // goto LABEL_217;
        // goto LABEL_250;
        v308 = NativeSupport.raw(a1);
        // goto LABEL_270;
    }

    // native EA: 0x46ef3fa83c80  (()La/IR;)
    // lift confidence: medium
    public IR F() {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            int v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v44;
            long v52;
            long v60;
            long v68;
            long v70;
            long v71;
            long v76;
            long v79;
            long v81;
            long v87;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v116;
            long v118;
            long v119;

        v8 = R4.a ^ 0x7D75A1D8F709;
        if (((int)(NativeSupport.raw(65890, v116))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v60 = new Class[2];
            v60[0] = Integer.TYPE;
            v60[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v71 = &aBxes[3];
            v70[1] = v71;
            v70[2] = v68;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 65890, v76);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.intValue();
        self.Q = v24;
        if (((int)(NativeSupport.raw(65891, v116))) == 0) {
            v79 = Object.lookup();
            return null;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v87 = MethodType.methodType();
            return null;
            v118 = v79.findStatic();
            return null;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v79;
            v103[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v103[2] = v101;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 65891, v109);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v119 = v37.y(self.z);
        }
    }

    // native EA: 0x46ef3fa85160  (()Z)
    // lift confidence: low
    public boolean l() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v21;
            long v23;
            byte v24;
            long v26;
            long v27;
            long v29;
            long v31;
            long v37;
            long v38;
            long v43;
            long v46;
            byte v47;
            int v50;
            long v55;
            long v59;
            long v63;
            long v65;
            long v67;
            long v74;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v104;
            long v107;
            long v113;
            long v114;
            long v118;
            long v120;
            long v122;
            long v127;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v148;
            long v156;
            long v158;
            long v164;
            long v168;
            long v175;
            long v177;
            long v182;
            long v183;
            long v188;
            long v190;
            long v194;
            long v195;
            long v200;
            long v203;
            long v206;
            long v211;
            long v212;
            long v216;
            long v219;
            long v222;
            long v228;
            long v231;
            long v237;
            long v238;
            long v242;
            long v243;
            long v247;
            long v249;
            long v256;
            long v261;
            long v264;
            long v272;
            long v274;
            long v281;
            long v283;
            long v290;
            long v299;
            long v306;
            long v308;
            long v309;
            long v314;
            long v320;
            int v322;
            long v326;
            long v332;
            long v338;
            long v340;
            long v346;
            long v347;
            long v349;

        if (((int)(NativeSupport.raw(65900, v346))) == 0) {
            v65 = Object.lookup();
            return false;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v65;
            v93[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v93[2] = v91;
            v346 = InternalUtil.invokeMethodHandle();
            v346 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 65900, v99);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 != 0) {
            // goto LABEL_19;
            v23 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_91;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            v23 = env;
            v24 = NativeSupport.raw(a1, self, self.Q);
            if (v24 == 0) {
                // label LABEL_47:
                // goto LABEL_48;
            }
            if (self == 0) {
                v26 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_286;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
            }
            if (R4.class == 0) {
                // goto LABEL_112;
            }
            v26 = env;
            if (self.F == 0) {
                // label LABEL_286:
                v120 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            v27 = NativeSupport.raw(a1, self, self.F);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (((int)(NativeSupport.raw(65907, v346))) != 0) {
                // label LABEL_28:
                v29 = env;
                v31 = NativeSupport.raw(a1, 3, Object.class, 0);
                v31[0] = v27;
                v37 = Long.valueOf();
                v31[1] = v37;
                v38 = Long.valueOf();
                v31[2] = v38;
                v21 = InternalUtil.invokeSpread();
                v43 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_39;
                }
                // goto LABEL_112;
                // label LABEL_105:
                v120 = NativeSupport.raw(a1);
                // label LABEL_204:
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_218;
                }
                if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                    // goto LABEL_219;
                }
                // label LABEL_206:
                if (((int)(NativeSupport.raw(65909, v346))) == 0) {
                    v247 = Object.lookup();
                    return false;
                    v249 = new Class[3];
                    v249[0] = MethodHandles.Lookup.class;
                    v249[1] = String.class;
                    v249[2] = MethodType.class;
                    v256 = MethodType.methodType();
                    return false;
                    v247.findStatic();
                    return false;
                    v261 = new Class[3];
                    v264 = env;
                    NativeSupport.raw(a1, v261, 0, Object.class);
                    v261[1] = Long.TYPE;
                    v261[2] = Long.TYPE;
                    v272 = MethodType.methodType();
                    v274 = new Object[3];
                    v274[0] = v247;
                    v274[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v274[2] = v272;
                    v346 = InternalUtil.invokeMethodHandle();
                    v346 = InternalUtil.spreadOf();
                    v164 = NewGlobalRef(v346);
                    // goto LABEL_249;
                }
                // label LABEL_207:
                v231 = new Object[3];
                v231[0] = v120;
                v237 = Long.valueOf();
                v231[1] = v237;
                v238 = Long.valueOf();
                v231[2] = v238;
                v242 = InternalUtil.invokeSpread();
                if (v242 == 0) {
                    return false;
                }
                // goto LABEL_217;
                // goto LABEL_112;
                // goto LABEL_202;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v347 = Object.lookup();
            // goto LABEL_112;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            // label LABEL_202:
            // goto LABEL_203;
            NativeSupport.raw(a1, Long.TYPE, 2, v203);
            if (methodType == 0) {
                // goto LABEL_112;
            }
            v206 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v177 = env;
            v340 = NativeSupport.raw(a1, aBxes);
            v349 = v347.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            v29 = env;
            v211 = NativeSupport.raw(a1, 3, Class.class, 0, v340, v206, MethodHandles.Lookup.class, v346);
            v212 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            v26 = env;
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v216;
            v211[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_112;
            }
            v219 = Object.methodType();
            v29 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_203:
                v120 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            v222 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
            v222[0] = v347;
            v222[1] = "\u00cc";
            v222[2] = v219;
            if (InternalUtil.class == 0) {
                // goto LABEL_112;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_112;
            }
            v346 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_112;
            }
            v346 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v228 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 65907, v228);
            // goto LABEL_28;
            // goto LABEL_286;
            // goto LABEL_202;
            // label LABEL_283:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_204;
            // goto LABEL_90;
            // label LABEL_91:
            v101 = NativeSupport.raw(a1);
            // label LABEL_92:
            v104 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_219;
            }
            if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                if ((v101 instanceof Pl) == 0) {
                    // goto LABEL_219;
                }
                // goto LABEL_206;
            }
            if (((int)(NativeSupport.raw(65903, v346))) != 0) {
                // label LABEL_95:
                v29 = env;
                v107 = NativeSupport.raw(a1, 3, Object.class, 0);
                v107[0] = v101;
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_112;
                }
                v113 = Long.valueOf();
                v107[1] = v113;
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v114 = Long.valueOf();
                v107[2] = v114;
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_112;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_112;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_112;
                }
                v118 = InternalUtil.invokeSpread();
                v43 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // label LABEL_112:
                    v120 = NativeSupport.exceptionOccurred();
                    // goto LABEL_204;
                }
                if (v118 != 0) {
                    Throw(v118);
                    // goto LABEL_112;
                }
                v26 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_112;
                // goto LABEL_286;
                // goto LABEL_202;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v122 = Object.lookup();
            // goto LABEL_112;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v168, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v168, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v177 = env;
            if (self.findStatic == 0) {
                // goto LABEL_283;
            }
            v338 = NativeSupport.raw(a1, aBxes);
            v122.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Pl.class == 0) {
                v242 = NativeSupport.exceptionOccurred();
                // label LABEL_217:
                v243 = env;
                // label LABEL_220:
                NativeSupport.raw(a1, v242);
                return false;
            }
            v182 = env;
            v183 = NativeSupport.raw(a1, 3, Class.class, 0, v338, v175, MethodHandles.Lookup.class, v346);
            v182 = env;
            NativeSupport.raw(a1, v183, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_168:
                v195 = NativeSupport.exceptionOccurred();
                // goto LABEL_310;
            }
            v188 = env;
            if (Long.TYPE == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_310;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v183[1] = v190;
            v183[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v182 = env;
            v326 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
            v326[0] = v122;
            v326[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v326[2] = v194;
            v346 = InternalUtil.invokeMethodHandle();
            v346 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 65903, v332);
            // goto LABEL_95;
            // goto LABEL_168;
            v195 = NativeSupport.raw(a1);
            // label LABEL_310:
            if ((v195 instanceof Pl) == 0) {
                // goto LABEL_219;
            }
            // goto LABEL_206;
            // label LABEL_90:
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_92;
        }
        // label LABEL_39:
        v46 = env;
        if (Boolean.class == 0) {
            // goto LABEL_117;
        }
        v47 = NativeSupport.raw(a1, v21, Boolean.class);
        if (v47 == 0) {
            // goto LABEL_114;
        }
        if (Boolean.class == 0) {
            // goto LABEL_116;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_116;
        }
        if (v21 == 0) {
            // label LABEL_114:
            v46 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_116;
            // label LABEL_117:
            v127 = NativeSupport.raw(a1);
            // label LABEL_118:
            v129 = env;
            if ((NativeSupport.raw(a1, v127, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(65912, v346))) == 0) {
                    v131 = Object.lookup();
                    return false;
                    v133 = new Class[3];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v140 = MethodType.methodType();
                    return false;
                    v131.findStatic();
                    return false;
                    v145 = new Class[3];
                    v148 = env;
                    NativeSupport.raw(a1, v145, 0, Object.class);
                    v145[1] = Long.TYPE;
                    v145[2] = Long.TYPE;
                    v156 = MethodType.methodType();
                    v158 = new Object[3];
                    v158[0] = v131;
                    v158[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v158[2] = v156;
                    v346 = InternalUtil.invokeMethodHandle();
                    v346 = InternalUtil.spreadOf();
                    v164 = NewGlobalRef(v346);
                    // label LABEL_249:
                    v346 = sub_46EF4360ED20(a1, 65912, v164);
                    // goto LABEL_207;
                }
                // goto LABEL_207;
            }
            // label LABEL_219:
            v243 = env;
            // goto LABEL_220;
            // label LABEL_218:
            NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v50 = v21.booleanValue();
        if ((int)(NativeSupport.hasException())) {
            // label LABEL_116:
            v127 = NativeSupport.exceptionOccurred();
            // goto LABEL_118;
        }
        if (v20 != 0) {
            LOBYTE(NativeSupport.hasException()) = 1;
            if (((int)v50) != 0) {
                // goto LABEL_48;
            }
            // goto LABEL_47;
        }
        // label LABEL_48:
        self.l = v50;
        if (((int)(NativeSupport.raw(65914, v346))) == 0) {
            v281 = Object.lookup();
            return false;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v290 = MethodType.methodType();
            return false;
            v281.findStatic();
            v299 = new Class[2];
            v299[0] = Integer.TYPE;
            v299[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v281;
            v309 = &aBxes[3];
            v308[1] = v309;
            v308[2] = v306;
            v346 = InternalUtil.invokeMethodHandle();
            v346 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v346);
            v346 = sub_46EF4360ED20(a1, 65914, v314);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v320 = InternalUtil.invokeSpread();
        v322 = v320.intValue();
        self.Q = v322;
    }

    // native EA: 0x46ef3fa88c50  (()Z)
    // lift confidence: high
    public boolean c() {
            return (self.l != 0);
    }

    // native EA: 0x46ef3fa88d50  (()Z)
    // lift confidence: low
    public boolean e() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v38;
            long v42;
            long v47;
            long v48;
            long v52;
            long v56;
            long v58;
            long v65;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v100;
            long v105;
            long v111;
            long v114;
            long v116;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v136;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v175;
            long v178;
            long v182;
            long v184;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v201;
            long v203;
            long v205;
            long v211;
            long v212;
            long v216;
            long v218;
            long v220;
            long v227;
            long v229;
            long v234;
            long v235;
            long v240;
            long v242;
            long v245;
            long v247;
            long v253;
            long v255;
            long v256;
            long v260;
            long v265;
            long v266;
            long v270;
            long v271;
            long v274;
            long v276;
            long v283;
            long v288;
            long v297;
            long v299;
            long v305;
            long v307;
            long v309;
            long v315;
            long v327;
            long v329;
            long v335;
            long v337;
            long v338;
            long v342;
            long v347;
            long v348;
            long v352;
            long v354;
            long v356;
            long v363;
            long v368;
            long v377;
            long v379;
            long v385;
            long v389;
            long v391;
            long v397;
            long v405;
            long v406;
            long v411;
            long v414;
            long v417;
            long v423;
            long v425;
            long v426;
            long v430;
            long v432;
            long v439;
            long v444;
            long v453;
            long v455;
            long v463;
            long v469;
            long v475;
            long v478;
            long v481;
            long v483;
            long v488;
            long v492;
            long v493;
            long v494;
            long v497;

        v7 = R4.a ^ 0x19817505959C;
        if (((int)(NativeSupport.raw(65904, v492))) == 0) {
            v56 = Object.lookup();
            return false;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v84[2] = v82;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 65904, v90);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v493 = v19.intValue();
        if (((int)(NativeSupport.raw(65906, v492))) == 0) {
            v92 = Object.lookup();
            return false;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v100 = MethodType.methodType();
            return false;
            v497 = v92.findStatic();
            return false;
            v105 = new Class[2];
            v111 = GetStaticObjectField(Long.class);
            v105[0] = v111;
            v105[1] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v92;
            v116[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v116[2] = v114;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 65906, v120);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v32 == 0) {
            // goto LABEL_119;
        }
        v494 = v32.z(self.z);
        v494 = v493;
        if (v493 == 0) {
            if (IR.class == 0) {
                v131 = NativeSupport.exceptionOccurred();
                v133 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                        // goto LABEL_135;
                    }
                    if ((v131 instanceof Pl) != 0) {
                        // goto LABEL_212;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v131);
                return false;
            }
            v126 = env;
            if (IR.N == 0) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            v494 = NativeSupport.raw(a1, IR.class, IR.N);
            if (v494 != v494) {
                // goto LABEL_177;
            }
            v494 = 0;
            if (self == 0) {
                v255 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_453;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
            }
            if (R4.class == 0) {
                // goto LABEL_257;
            }
            if (self.B == 0) {
                // goto LABEL_257;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if (((int)(NativeSupport.raw(65915, v492))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_257;
                }
                if (lookup == 0) {
                    // goto LABEL_257;
                }
                v389 = Object.lookup();
                // goto LABEL_257;
                v157 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                v157 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v391, 0, MethodHandles.Lookup.class);
                v157 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v391, 1, String.class);
                v157 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v391, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_257;
                }
                v397 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (R4.class == 0) {
                    // goto LABEL_257;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_257;
                }
                v229 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_448;
                }
                v488 = NativeSupport.raw(a1, aBxes);
                v497 = v389.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (Object.class == 0) {
                    // goto LABEL_257;
                }
                v157 = env;
                if (Class.class == 0) {
                    // label LABEL_402:
                    // goto LABEL_403;
                }
                v405 = NativeSupport.raw(a1, 3, Class.class, 0, v488, v397, MethodHandles.Lookup.class);
                v406 = env;
                NativeSupport.raw(a1, v405, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_257;
                }
                v255 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_453;
                }
                v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v405[1] = v411;
                v405[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_257;
                }
                v414 = MethodType.methodType();
                v157 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_403:
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                v417 = NativeSupport.raw(a1, 3, Object.class, 0, v405);
                v417[0] = v389;
                v417[1] = "\u00cc";
                v417[2] = v414;
                if (InternalUtil.class == 0) {
                    // goto LABEL_257;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_257;
                }
                v492 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_257;
                }
                v492 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                v423 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 65915, v423);
            }
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0);
            v158[0] = self.B;
            v164 = Long.valueOf();
            v158[1] = v164;
            v165 = Long.valueOf();
            v158[2] = v165;
            v169 = InternalUtil.invokeSpread();
            // goto LABEL_36;
            // goto LABEL_257;
            // goto LABEL_402;
            v127 = NativeSupport.exceptionOccurred();
            // label LABEL_133:
            v136 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_150:
                // goto LABEL_440;
            }
            if ((NativeSupport.raw(a1, v127, Pl.class)) != 0) {
                // label LABEL_135:
                if (((int)(NativeSupport.raw(65908, v492))) != 0) {
                    // goto LABEL_136;
                }
                // label LABEL_154:
                v154 = NativeSupport.exceptionOccurred();
                // label LABEL_210:
                v203 = env;
                if (Pl.class == 0) {
                    // goto LABEL_439;
                }
                if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
                    // goto LABEL_440;
                }
                // goto LABEL_212;
                v139 = env;
                if (Class.class == 0) {
                    // goto LABEL_209;
                }
                v175 = NativeSupport.raw(a1, 3, Class.class, 0);
                v139 = env;
                // label LABEL_209:
                v154 = NativeSupport.raw(a1);
                // goto LABEL_210;
                NativeSupport.raw(a1, v175, 2, v178);
                if (methodType == 0) {
                    // goto LABEL_154;
                }
                v182 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v184 = env;
                if (self.findStatic == 0) {
                    v154 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                }
                v481 = NativeSupport.raw(a1, aBxes);
                v153.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (Pl.class == 0) {
                    // label LABEL_454:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_150;
                }
                v189 = env;
                v190 = NativeSupport.raw(a1, 3, Class.class, 0, v481, v182, MethodHandles.Lookup.class);
                v189 = env;
                NativeSupport.raw(a1, v190, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_208;
                }
                v195 = env;
                if (Long.TYPE == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v190[1] = v197;
                v190[2] = Long.TYPE;
                // label LABEL_208:
                // label LABEL_472:
                if ((v201 instanceof Pl) == 0) {
                    // goto LABEL_474;
                }
                // label LABEL_213:
                if (((int)(NativeSupport.raw(65910, v492))) != 0) {
                    // goto LABEL_214;
                }
                if (Object.class == 0) {
                    // goto LABEL_257;
                }
                if (lookup == 0) {
                    // goto LABEL_257;
                }
                v218 = Object.lookup();
                // goto LABEL_257;
                v157 = env;
                v220 = NativeSupport.raw(a1, 3, Class.class, 0);
                v157 = env;
                NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
                v157 = env;
                NativeSupport.raw(a1, v220, 1, String.class);
                v157 = env;
                NativeSupport.raw(a1, v220, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_257;
                }
                v227 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                // goto LABEL_257;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_257;
                }
                v229 = env;
                v483 = NativeSupport.raw(a1, aBxes);
                v218.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                v234 = env;
                v235 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v227, MethodHandles.Lookup.class);
                v234 = env;
                NativeSupport.raw(a1, v235, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                v240 = env;
                if (Long.TYPE == 0) {
                    v253 = NativeSupport.raw(a1);
                    // label LABEL_457:
                    if ((v253 instanceof Pl) != 0) {
                        // label LABEL_261:
                        if (((int)(NativeSupport.raw(65917, v492))) == 0) {
                            v274 = Object.lookup();
                            return false;
                            v276 = new Class[3];
                            v276[0] = MethodHandles.Lookup.class;
                            v276[1] = String.class;
                            v276[2] = MethodType.class;
                            v283 = MethodType.methodType();
                            return false;
                            v274.findStatic();
                            return false;
                            v288 = new Class[3];
                            v288[0] = Object.class;
                            v288[1] = Long.TYPE;
                            v288[2] = Long.TYPE;
                            v297 = MethodType.methodType();
                            v299 = new Object[3];
                            v299[0] = v274;
                            v299[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                            v299[2] = v297;
                            v492 = InternalUtil.invokeMethodHandle();
                            v492 = InternalUtil.spreadOf();
                            v305 = NewGlobalRef(v492);
                            v492 = sub_46EF4360ED20(a1, 65917, v305);
                        }
                        v260 = new Object[3];
                        v260[0] = v253;
                        v265 = Long.valueOf();
                        v260[1] = v265;
                        v266 = Long.valueOf();
                        v260[2] = v266;
                        v270 = InternalUtil.invokeSpread();
                        if (v270 != 0) {
                            // label LABEL_272:
                            v271 = env;
                            // label LABEL_441:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_273;
                    }
                    // label LABEL_474:
                    v271 = env;
                    // goto LABEL_441;
                }
                v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v235[1] = v242;
                v235[2] = Long.TYPE;
                // label LABEL_254:
                // goto LABEL_457;
                v234 = env;
                v247 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                v247[0] = v218;
                v247[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v247[2] = v245;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v478 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 65910, v478);
                // label LABEL_214:
                v157 = env;
                v205 = NativeSupport.raw(a1, 3, Object.class, 0);
                v205[0] = v270;
                if (Long.class == 0) {
                    // goto LABEL_257;
                }
                if (Long.class == 0) {
                    // goto LABEL_257;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_257;
                }
                v211 = Long.valueOf();
                v205[1] = v211;
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                v212 = Long.valueOf();
                v205[2] = v212;
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_257;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_257;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_257;
                }
                v216 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_257;
                }
                if (v216 != 0) {
                    Throw();
                    // label LABEL_257:
                    v256 = NativeSupport.exceptionOccurred();
                    // label LABEL_258:
                    v203 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_439;
                    }
                    if ((NativeSupport.raw(a1, v256, Pl.class)) == 0) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_261;
                }
                v255 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_257;
                // label LABEL_453:
                v256 = NativeSupport.raw(a1);
                // goto LABEL_258;
                // goto LABEL_402;
                // goto LABEL_254;
                v253 = NativeSupport.raw(a1);
                // goto LABEL_457;
                // goto LABEL_454;
                // label LABEL_448:
                v256 = NativeSupport.raw(a1);
                // goto LABEL_258;
                // goto LABEL_402;
                v189 = env;
                v469 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                v469[0] = v153;
                v469[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v469[2] = v200;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v475 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 65908, v475);
                // label LABEL_136:
                v139 = env;
                v140 = NativeSupport.raw(a1, 3, Object.class, 0);
                v140[0] = v256;
                v146 = Long.valueOf();
                v140[1] = v146;
                v147 = Long.valueOf();
                v140[2] = v147;
                v151 = InternalUtil.invokeSpread();
                if (v151 != 0) {
                    Throw();
                } else {
                    v463 = env;
                    if (NullPointerException.class == 0) {
                        v154 = NativeSupport.raw(a1);
                        // goto LABEL_210;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_154;
                // goto LABEL_209;
                // goto LABEL_208;
                v201 = NativeSupport.raw(a1);
                // goto LABEL_472;
            }
            if ((v154 instanceof Pl) == 0) {
                // goto LABEL_440;
            }
            // label LABEL_212:
            // goto LABEL_213;
        }
        // label LABEL_36:
        v38 = v154 instanceof Boolean;
        if (v38 == 0) {
            // goto LABEL_126;
        }
        if (v154 == 0) {
            // label LABEL_273:
            // label LABEL_126:
            // goto LABEL_119;
        }
        v493 = (int)(v154.booleanValue());
        if (((int)v493) == 0) {
            // goto LABEL_177;
        }
        if (((int)(NativeSupport.raw(65919, v492))) == 0) {
            v307 = Object.lookup();
            return false;
            v309 = new Class[3];
            v309[0] = MethodHandles.Lookup.class;
            v309[1] = String.class;
            v309[2] = MethodType.class;
            v315 = MethodType.methodType();
            return false;
            v307.findStatic();
            return false;
            v497 = new Class[2];
            v497[0] = Long.TYPE;
            v497[1] = Long.TYPE;
            v327 = MethodType.methodType();
            v329 = new Object[3];
            v329[0] = v307;
            v329[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v329[2] = v327;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v335 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 65919, v335);
        }
        v42 = new Object[2];
        v47 = Long.valueOf();
        v42[0] = v47;
        v48 = Long.valueOf();
        v42[1] = v48;
        v52 = InternalUtil.invokeSpread();
        if (v52 == 0) {
            // label LABEL_345:
            // label LABEL_119:
            return false;
        }
        v493 = v52.K(self.z);
        // label LABEL_177:
        if (v493 != 0) {
            v494 = (int)(v493.C());
            if (v493 == 0) {
                v494 = v494 == 0;
            }
            if (self == 0) {
                v425 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_446;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
            }
            if (R4.class == 0) {
                // goto LABEL_406;
            }
            if (self.l == 0) {
                // goto LABEL_406;
            }
            self.l = (int)v494;
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_188;
            v425 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_188:
            v493 = self.l;
            return false;
            // label LABEL_406:
            v426 = NativeSupport.exceptionOccurred();
            // goto LABEL_407;
            // label LABEL_446:
            v426 = NativeSupport.raw(a1);
            // label LABEL_407:
            v203 = env;
            if ((NativeSupport.raw(a1, v426, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(65928, v492))) == 0) {
                    v430 = Object.lookup();
                    return false;
                    v432 = new Class[3];
                    v432[0] = MethodHandles.Lookup.class;
                    v432[1] = String.class;
                    v432[2] = MethodType.class;
                    v439 = MethodType.methodType();
                    return false;
                    v430.findStatic();
                    return false;
                    v444 = new Class[3];
                    v444[0] = Object.class;
                    v444[1] = Long.TYPE;
                    v444[2] = Long.TYPE;
                    v453 = MethodType.methodType();
                    v455 = new Object[3];
                    v455[0] = v430;
                    v455[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v455[2] = v453;
                    v492 = InternalUtil.invokeMethodHandle();
                    v492 = InternalUtil.spreadOf();
                    v385 = NewGlobalRef(v492);
                    // label LABEL_438:
                    v492 = sub_46EF4360ED20(a1, 65928, v385);
                    // goto LABEL_335;
                }
                // goto LABEL_335;
            }
            // goto LABEL_440;
            // goto LABEL_439;
        } else {
            v337 = env;
            if (NullPointerException.class == 0) {
                v338 = NativeSupport.raw(a1);
                // label LABEL_332:
                v203 = env;
                if ((NativeSupport.raw(a1, v338, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(65927, v492))) == 0) {
                        v354 = Object.lookup();
                        return false;
                        v356 = new Class[3];
                        v356[0] = MethodHandles.Lookup.class;
                        v356[1] = String.class;
                        v356[2] = MethodType.class;
                        v363 = MethodType.methodType();
                        return false;
                        v354.findStatic();
                        return false;
                        v368 = new Class[3];
                        v368[0] = Object.class;
                        v368[1] = Long.TYPE;
                        v368[2] = Long.TYPE;
                        v377 = MethodType.methodType();
                        v379 = new Object[3];
                        v379[0] = v354;
                        v379[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                        v379[2] = v377;
                        v492 = InternalUtil.invokeMethodHandle();
                        v492 = InternalUtil.spreadOf();
                        v385 = NewGlobalRef(v492);
                        // goto LABEL_438;
                    }
                    // label LABEL_335:
                    v342 = new Object[3];
                    v342[0] = v338;
                    v347 = Long.valueOf();
                    v342[1] = v347;
                    v348 = Long.valueOf();
                    v342[2] = v348;
                    v352 = InternalUtil.invokeSpread();
                    if (v352 == 0) {
                        // goto LABEL_345;
                    }
                    // goto LABEL_272;
                }
                // label LABEL_440:
                v271 = env;
                // goto LABEL_441;
                // label LABEL_439:
                NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v338 = NativeSupport.exceptionOccurred();
        // goto LABEL_332;
    }

    // native EA: 0x46ef3fa8e640  (()V)
    // lift confidence: medium
    public void R() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v29;
            long v33;
            long v37;
            long v41;
            long v45;
            long v49;
            long v53;
            long v57;
            long v59;
            long v62;
            long v68;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v92;
            long v94;
            long v100;
            long v109;
            long v116;
            long v118;
            long v119;
            long v124;
            long v127;
            long v129;
            long v136;
            long v145;
            long v152;
            long v154;
            long v155;
            long v160;
            long v166;
            long v167;
            long v168;
            long v170;

        v8 = R4.a ^ 0x775523E57916;
        if (((int)(NativeSupport.raw(65911, v166))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v68 = MethodType.methodType();
            v167 = v57.findStatic();
            return;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v82[2] = v80;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 65911, v88);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            v20.Q(self.z);
            v170 = 1649;
            v23 = R4.a ^ 0x5BAD645B53AC2870;
            if (((int)(NativeSupport.raw(65913, v166))) == 0) {
                v92 = Object.lookup();
                return;
                v94 = new Class[3];
                v94[0] = MethodHandles.Lookup.class;
                v94[1] = String.class;
                v94[2] = MethodType.class;
                v100 = MethodType.methodType();
                return;
                v168 = v92.findStatic();
                v109 = new Class[2];
                v109[0] = Integer.TYPE;
                v109[1] = Long.TYPE;
                v116 = MethodType.methodType();
                v118 = new Object[3];
                v118[0] = v92;
                v119 = &aBxes[3];
                v118[1] = v119;
                v118[2] = v116;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v124 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 65913, v124);
            }
            v25 = new Object[2];
            v29 = Integer.valueOf();
            v25[0] = v29;
            v33 = Long.valueOf();
            v25[1] = v33;
            v37 = InternalUtil.invokeSpread();
            v170 = v37.intValue();
            self.Q = (int)v170;
            v170 = 1649;
            if (((int)(NativeSupport.raw(65916, v166))) == 0) {
                v127 = Object.lookup();
                return;
                v129 = new Class[3];
                v129[0] = MethodHandles.Lookup.class;
                v129[1] = String.class;
                v129[2] = MethodType.class;
                v136 = MethodType.methodType();
                return;
                v127.findStatic();
                v145 = new Class[2];
                v145[0] = Integer.TYPE;
                v145[1] = Long.TYPE;
                v152 = MethodType.methodType();
                v154 = new Object[3];
                v154[0] = v127;
                v155 = &aBxes[3];
                v154[1] = v155;
                v154[2] = v152;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v160 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 65916, v160);
            }
            v41 = new Object[2];
            v45 = Integer.valueOf();
            v41[0] = v45;
            v49 = Long.valueOf();
            v41[1] = v49;
            v53 = InternalUtil.invokeSpread();
            v170 = v53.intValue();
            self.l = (int)v170;
        }
    }

    // native EA: 0x46ef3fa90510  ((JB)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$0(long arg0, byte arg1) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            byte v40;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            byte v59;
            long v63;
            long v65;
            long v72;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v101;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v119;
            long v121;
            long v122;
            long v124;
            long v131;
            long v133;
            long v138;
            long v139;
            long v144;
            long v146;
            long v149;
            long v150;
            long v155;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v194;
            long v200;
            long v204;
            long v209;
            long v210;
            long v214;
            long v216;
            long v219;
            long v222;
            long v228;
            long v230;
            long v236;
            long v242;
            long v248;
            long v251;
            long v256;
            long v258;
            long v265;
            long v272;
            long v273;
            long v277;
            long v280;
            long v284;
            long v289;
            long v290;
            long v294;
            long v296;
            long v298;
            long v305;
            long v310;
            long v319;
            long v321;
            long v328;
            long v334;
            long v336;
            long v339;
            long v340;
            long v346;
            long v347;
            long v348;
            long v349;
            long v351;

        v348 = 56;
        v346 = arg1 | ((long)(arg0 << 8));
        v9 = v346 ^ R4.a;
        if (((int)(NativeSupport.raw(65918, v349))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v91[2] = v89;
            v349 = InternalUtil.invokeMethodHandle();
            v349 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v349);
            v349 = sub_46EF4360ED20(a1, 65918, v97);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v346 = v21.intValue();
        if (self == 0) {
            v99 = env;
            if (NullPointerException.class == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
        }
        // label LABEL_95:
        v100 = NativeSupport.exceptionOccurred();
        // label LABEL_96:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_272;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            // goto LABEL_273;
        }
        // goto LABEL_98;
        v347 = v346;
        if (v346 == 0) {
            // goto LABEL_57;
        }
        if (((int)(NativeSupport.raw(65920, v349))) != 0) {
            // label LABEL_23:
            v26 = env;
            v27 = NativeSupport.raw(a1, 3, Object.class, 0);
            v27[0] = self;
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_120;
            }
            v33 = Long.valueOf();
            v27[1] = v33;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v34 = Long.valueOf();
            v27[2] = v34;
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_120;
            }
            v38 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Boolean.class == 0) {
                // goto LABEL_120;
            }
            v40 = v38 instanceof Boolean;
            if (v40 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_120;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_120;
                }
                if (v38 != 0) {
                    v346 = (int)(v38.booleanValue());
                    if (((int)v346) == 0) {
                        // goto LABEL_208;
                    }
                    if (self == 0) {
                        v236 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_307;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                    }
                    if (R4.class == 0) {
                        // goto LABEL_115;
                    }
                    if (self.w == 0) {
                        // goto LABEL_115;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_115;
                    }
                    if (((int)(NativeSupport.raw(65922, v349))) != 0) {
                        // goto LABEL_46;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_115;
                    }
                    if (lookup == 0) {
                        // goto LABEL_115;
                    }
                    v256 = Object.lookup();
                    // goto LABEL_115;
                    v45 = env;
                    if (Class.class == 0) {
                        // goto LABEL_256;
                    }
                    v258 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v45 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_256;
                    }
                    NativeSupport.raw(a1, v258, 0, MethodHandles.Lookup.class);
                    v45 = env;
                    if (String.class == 0) {
                        // goto LABEL_256;
                    }
                    NativeSupport.raw(a1, v258, 1, String.class);
                    v45 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_256;
                    }
                    NativeSupport.raw(a1, v258, 2, MethodType.class);
                    // label LABEL_115:
                    v119 = NativeSupport.exceptionOccurred();
                    // label LABEL_257:
                    v103 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_272;
                    }
                    if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
                        // goto LABEL_273;
                    }
                    // goto LABEL_259;
                    v133 = env;
                    v340 = NativeSupport.raw(a1, aBxes);
                    v256.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_115;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_115;
                    }
                    v45 = env;
                    if (Class.class == 0) {
                        // goto LABEL_256;
                    }
                    v272 = NativeSupport.raw(a1, 3, Class.class, 0, v340, v265);
                    v273 = env;
                    NativeSupport.raw(a1, v272, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_115;
                    }
                    v236 = env;
                    v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v272[1] = v277;
                    v272[2] = Long.TYPE;
                    v280 = MethodType.class.method();
                    v45 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_256;
                    }
                    v328 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
                    v328[0] = v256;
                    v328[1] = "\u00cc";
                    v328[2] = v280;
                    v349 = InternalUtil.invokeMethodHandle();
                    v349 = InternalUtil.spreadOf();
                    v334 = NewGlobalRef(v349);
                    v349 = sub_46EF4360ED20(a1, 65922, v334);
                    // label LABEL_46:
                    v45 = env;
                    v46 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v46[0] = self.w;
                    v52 = Long.valueOf();
                    v46[1] = v52;
                    v53 = Long.valueOf();
                    v46[2] = v53;
                    v57 = InternalUtil.invokeSpread();
                    // label LABEL_57:
                    v59 = v57 instanceof Boolean;
                    if (v59 != 0) {
                        if (Boolean.class == 0) {
                            // goto LABEL_143;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_143;
                        }
                        if (v57 != 0) {
                            v346 = (int)(v57.booleanValue());
                            v347 = v346;
                            if (v346 != 0) {
                                if (((int)v346) != 0) {
                                    v346 = 1;
                                    // goto LABEL_209;
                                }
                                // label LABEL_208:
                                v346 = 0;
                            }
                            // label LABEL_209:
                            v346 = Boolean.valueOf(v346);
                            return null;
                            // goto LABEL_143;
                        }
        }
                    v155 = env;
                    if (ClassCastException.class == 0) {
                        v156 = NativeSupport.raw(a1);
                        // label LABEL_144:
                        v103 = env;
                        if ((NativeSupport.raw(a1, v156, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(65924, v349))) == 0) {
                                v159 = Object.lookup();
                                return null;
                                v161 = new Class[3];
                                v161[0] = MethodHandles.Lookup.class;
                                v161[1] = String.class;
                                v161[2] = MethodType.class;
                                v168 = MethodType.methodType();
                                return null;
                                v159.findStatic();
                                return null;
                                v173 = new Class[3];
                                v173[0] = Object.class;
                                v173[1] = Long.TYPE;
                                v173[2] = Long.TYPE;
                                v182 = MethodType.methodType();
                                v184 = new Object[3];
                                v184[0] = v159;
                                v184[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                v184[2] = v182;
                                v349 = InternalUtil.invokeMethodHandle();
                                v349 = InternalUtil.spreadOf();
                                v190 = NewGlobalRef(v349);
                                // label LABEL_303:
                                v349 = sub_46EF4360ED20(a1, 65924, v190);
                                // goto LABEL_261;
                            }
                            // goto LABEL_261;
                        }
                        // label LABEL_273:
                        v251 = env;
                        // goto LABEL_274;
                        // label LABEL_272:
                        NativeSupport.raw(a1);
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_143:
                    v156 = NativeSupport.exceptionOccurred();
                    // goto LABEL_144;
                    // goto LABEL_115;
                    // label LABEL_256:
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_257;
                    // goto LABEL_115;
                    // label LABEL_307:
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_257;
                    // label LABEL_304:
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_257;
                    // goto LABEL_120;
                }
        }
            v214 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_120;
            // label LABEL_219:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_200;
            // goto LABEL_198;
        }
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        if (lookup == 0) {
            // goto LABEL_120;
        }
        v121 = Object.lookup();
        // goto LABEL_120;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_120;
        }
        v200 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (R4.class == 0) {
            // goto LABEL_120;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_120;
        }
        v204 = env;
        if (self.findStatic == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v339 = NativeSupport.raw(a1, aBxes);
        v351 = v121.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        v26 = env;
        if (Class.class == 0) {
            // label LABEL_198:
            // goto LABEL_199;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0, v339, v200);
        v210 = env;
        NativeSupport.raw(a1, v209, 0, Object.class);
        v214 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_219;
        }
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v209[1] = v216;
        v209[2] = Long.TYPE;
        v219 = MethodType.methodType();
        v26 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_199:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v222 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
        v222[0] = v121;
        v222[1] = "\u00cc";
        v222[2] = v219;
        if (InternalUtil.class == 0) {
            // goto LABEL_120;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_120;
        }
        v349 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_120;
        }
        v349 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        v228 = NewGlobalRef(v349);
        v349 = sub_46EF4360ED20(a1, 65920, v228);
        // goto LABEL_23;
        // label LABEL_120:
        v122 = NativeSupport.exceptionOccurred();
        // label LABEL_200:
        v230 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_205:
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            if ((v122 instanceof Pl) == 0) {
                // goto LABEL_273;
            }
            // label LABEL_259:
            // goto LABEL_260;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(65921, v349))) != 0) {
            // label LABEL_99:
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_256;
            }
            v105 = NativeSupport.raw(a1, 3, Object.class, 0);
            v105[0] = v122;
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_115;
            }
            v111 = Long.valueOf();
            v105[1] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v112 = Long.valueOf();
            v105[2] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_115;
            }
            v116 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (v116 != 0) {
                Throw();
                // goto LABEL_115;
            }
            v236 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_115;
            // goto LABEL_307;
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        if (lookup == 0) {
            // goto LABEL_115;
        }
        v118 = Object.lookup();
        // goto LABEL_115;
        v45 = env;
        if (Class.class == 0) {
            // goto LABEL_256;
        }
        v124 = NativeSupport.raw(a1, 3, Class.class, 0);
        v45 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_256;
        }
        NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
        v45 = env;
        if (String.class == 0) {
            // goto LABEL_256;
        }
        NativeSupport.raw(a1, v124, 1, String.class);
        v45 = env;
        if (MethodType.class == 0) {
            // goto LABEL_256;
        }
        NativeSupport.raw(a1, v124, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_115;
        }
        v131 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v133 = env;
        if (self.findStatic == 0) {
            // goto LABEL_304;
        }
        v336 = NativeSupport.raw(a1, aBxes);
        v118.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_205;
        }
        v138 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0, v336, v131);
        v138 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v139, 0, Object.class);
        v144 = env;
        if (Long.TYPE == 0) {
            v150 = NativeSupport.raw(a1);
            // goto LABEL_230;
        }
        v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[1] = v146;
        v139[2] = Long.TYPE;
        v149 = MethodType.methodType();
        v138 = env;
        v242 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
        v242[0] = v118;
        v242[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v242[2] = v149;
        v349 = InternalUtil.invokeMethodHandle();
        v349 = InternalUtil.spreadOf();
        v248 = NewGlobalRef(v349);
        v349 = sub_46EF4360ED20(a1, 65921, v248);
        // goto LABEL_99;
        // goto LABEL_139;
        // label LABEL_229:
        v150 = NativeSupport.raw(a1);
        // goto LABEL_230;
        // label LABEL_139:
        v150 = NativeSupport.exceptionOccurred();
        // label LABEL_230:
        if ((v150 instanceof Pl) == 0) {
            v251 = env;
            // label LABEL_274:
            NativeSupport.raw(a1, v150);
            return null;
        }
        // label LABEL_260:
        if (((int)(NativeSupport.raw(65923, v349))) == 0) {
            v296 = Object.lookup();
            return null;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v305 = MethodType.methodType();
            return null;
            v296.findStatic();
            return null;
            v310 = new Class[3];
            v310[0] = Object.class;
            v310[1] = Long.TYPE;
            v310[2] = Long.TYPE;
            v319 = MethodType.methodType();
            v321 = new Object[3];
            v321[0] = v296;
            v321[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v321[2] = v319;
            v349 = InternalUtil.invokeMethodHandle();
            v349 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v349);
            // goto LABEL_303;
        }
        // label LABEL_261:
        v284 = new Object[3];
        v284[0] = v150;
        v289 = Long.valueOf();
        v284[1] = v289;
        v290 = Long.valueOf();
        v284[2] = v290;
        v294 = InternalUtil.invokeSpread();
        if (v294 != 0) {
            v251 = env;
            // goto LABEL_274;
        }
    }

    public static void N(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int B() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int P() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fa94000  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fa94010  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5562;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (R4.c == 0) {
            // goto LABEL_206;
        }
        v158 = R4.c.get(v9);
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
        if (R4.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= R4.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(R4.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(R4.b, v40, 2);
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
        if (R4.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = R4.d.get(v158);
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
            if (((int)(NativeSupport.raw(65925, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 65925, v119);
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
            if (((int)(NativeSupport.raw(65926, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 65926, v125);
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
                        if (((int)(NativeSupport.raw(65929, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x340052002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 65929, v155);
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
            if (R4.class == 0) {
                // goto LABEL_185;
            }
            if (R4.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (R4.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, R4.class, R4.d);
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
        if (R4.c == 0) {
            // goto LABEL_206;
        }
        v158 = R4.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3fa96480  ((IJIIJ)I)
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

    // native EA: 0x46ef3fa96580  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = R4.a(v73);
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

    // native EA: 0x46ef3fa97180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (R4.class == 0) {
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
        if (((int)(NativeSupport.raw(65930, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 65930, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(65932, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 65932, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(65934, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 65934, v86);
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

    // native EA: 0x46ef3fa983f0  ((JJ)I)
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
        if (R4.class == 0) {
            // goto LABEL_138;
        }
        if (R4.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (R4.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= R4.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (R4.f[0] != 0) {
            // goto LABEL_7;
        }
        if (R4.class == 0) {
            // goto LABEL_138;
        }
        if (R4.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (R4.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= R4.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((R4.e[0] != 0) && ((R4.e[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = R4.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (R4.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = R4.e[0].toCharArray();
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
                        if (R4.class == 0) {
                            break;
                        }
                        if (R4.f == 0) {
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
                        if (R4.f == 0) {
                            // goto LABEL_135;
                        }
                        R4.f[(int)v6] = v50;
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

    // native EA: 0x46ef3fa992b0  (()V)
    // lift confidence: low
    private static void b() {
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
            long v108;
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
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            Object[] v249 = new Object[3];
            Object[] v251 = new Object[4];
            Object[] v253 = new Object[4];
            Object[] v255 = new Object[5];
            Object[] v258 = new Object[5];
            Object[] v261 = new Object[5];
            Object[] v264 = new Object[6];
            Object[] v277 = new Object[8];
            Object[] v280 = new Object[8];
            Object[] v283 = new Object[8];
            Object[] v286 = new Object[4];
            Object[] v287 = new Object[8];
            Object[] v289 = new Object[6];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[11];

        if (((int)(NativeSupport.raw(65931, v197))) != 0) {
            if (R4.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x22005A0079005A);
            v197 = v35.intern();
            v37 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(env, 65931, v37);
            if (R4.e != 0) {
                // label LABEL_7:
                R4.e[0] = v197;
                if (((int)(NativeSupport.raw(65933, v196))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v196 = v39.intern();
                    v41 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 65933, v41);
                }
                R4.e[1] = v196;
                if (((int)(NativeSupport.raw(65935, v195))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x2F0052007C000E);
                    v195 = v42.intern();
                    v44 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 65935, v44);
                }
                R4.e[2] = v195;
                if (((int)(NativeSupport.raw(65936, v194))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x13001C004D0050);
                    v194 = v45.intern();
                    v47 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 65936, v47);
                }
                R4.e[3] = v194;
                if (((int)(NativeSupport.raw(65937, v193))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&3473504);
                    v193 = v48.intern();
                    v50 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 65937, v50);
                }
                R4.e[4] = v193;
                if (((int)(NativeSupport.raw(65938, v192))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v192 = v51.intern();
                    v53 = NewGlobalRef(v192);
                    v192 = sub_46EF4360ED20(env, 65938, v53);
                }
                R4.e[5] = v192;
                if (((int)(NativeSupport.raw(65939, v191))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x6C0007004B0079);
                    v191 = v54.intern();
                    v56 = NewGlobalRef(v191);
                    v191 = sub_46EF4360ED20(env, 65939, v56);
                }
                R4.e[6] = v191;
                if (((int)(NativeSupport.raw(65940, v190))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0xB005600490024);
                    v190 = v57.intern();
                    v59 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(env, 65940, v59);
                }
                R4.e[7] = v190;
                R4.e[8] = Integer.TYPE;
                if (((int)(NativeSupport.raw(65941, v189))) != 0) {
                    if (R4.f != 0) {
                        // goto LABEL_38;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v189 = v60.intern();
                    v62 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 65941, v62);
                    if (R4.f != 0) {
                        // label LABEL_38:
                        R4.f[8] = v189;
                        if (((int)(NativeSupport.raw(65942, v188))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0xB007B0025003E);
                            v188 = v63.intern();
                            v65 = NewGlobalRef(v188);
                            v188 = sub_46EF4360ED20(env, 65942, v65);
                        }
                        R4.e[9] = v188;
                        if (((int)(NativeSupport.raw(65943, v187))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0xF005400140064);
                            v187 = v66.intern();
                            v68 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(env, 65943, v68);
                        }
                        R4.e[10] = v187;
                        if (((int)(NativeSupport.raw(65944, v186))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x10015007C000D);
                            v186 = v69.intern();
                            v71 = NewGlobalRef(v186);
                            v186 = sub_46EF4360ED20(env, 65944, v71);
                        }
                        R4.e[11] = v186;
                        R4.e[12] = Void.TYPE;
                        if (((int)(NativeSupport.raw(65945, v185))) != 0) {
                            if (R4.f != 0) {
                                // label LABEL_57:
                                R4.f[12] = v185;
                                if (((int)(NativeSupport.raw(65946, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x31003600750075);
                                    v184 = v75.intern();
                                    v77 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 65946, v77);
                                }
                                R4.e[13] = v184;
                                if (((int)(NativeSupport.raw(65947, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x500170010001F);
                                    v183 = v78.intern();
                                    v80 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 65947, v80);
                                }
                                R4.e[14] = v183;
                                if (((int)(NativeSupport.raw(65948, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x6B004C007F0017);
                                    v182 = v81.intern();
                                    v83 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 65948, v83);
                                }
                                R4.e[15] = v182;
                                R4.e[16] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(65949, v181))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v181 = v92.intern();
                                    v94 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 65949, v94);
                                }
                                if (R4.f != 0) {
                                    R4.f[16] = v181;
                                    if (((int)(NativeSupport.raw(65950, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x650032007B0044);
                                        v180 = v96.intern();
                                        v98 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 65950, v98);
                                    }
                                    R4.e[17] = v180;
                                    if (((int)(NativeSupport.raw(65951, v179))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x1D001100290071);
                                        v179 = v100.intern();
                                        v102 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 65951, v102);
                                    }
                                    R4.e[18] = v179;
                                    if (((int)(NativeSupport.raw(65952, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x400540011000A);
                                        v178 = v104.intern();
                                        v106 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 65952, v106);
                                    }
                                    R4.e[19] = v178;
                                    if (((int)(NativeSupport.raw(65953, v177))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v177 = v108.intern();
                                        v110 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 65953, v110);
                                    }
                                    R4.e[20] = v177;
                                    if (((int)(NativeSupport.raw(65954, v176))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v176 = v112.intern();
                                        v114 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 65954, v114);
                                    }
                                    R4.e[21] = v176;
                                    if (((int)(NativeSupport.raw(65955, v175))) != 0) {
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
                                        v116 = NativeSupport.newString(stack);
                                        v175 = v116.intern();
                                        v118 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 65955, v118);
                                    }
                                    R4.e[22] = v175;
                                    if (((int)(NativeSupport.raw(65956, v174))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v174 = v120.intern();
                                        v122 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 65956, v122);
                                    }
                                    R4.e[23] = v174;
                                    if (((int)(NativeSupport.raw(65957, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v173 = v124.intern();
                                        v126 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 65957, v126);
                                    }
                                    R4.e[24] = v173;
                                    if (((int)(NativeSupport.raw(65960, v172))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v172 = v128.intern();
                                        v130 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 65960, v130);
                                    }
                                    R4.e[25] = v172;
                                    if (((int)(NativeSupport.raw(65961, v171))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v171 = v132.intern();
                                        v134 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 65961, v134);
                                    }
                                    R4.e[26] = v171;
                                    if (((int)(NativeSupport.raw(65964, v170))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v170 = v136.intern();
                                        v138 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 65964, v138);
                                    }
                                    R4.e[27] = v170;
                                    if (((int)(NativeSupport.raw(65966, v169))) != 0) {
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
                                        v140 = NativeSupport.newString(stack);
                                        v169 = v140.intern();
                                        v142 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 65966, v142);
                                    }
                                    R4.e[28] = v169;
                                    if (((int)(NativeSupport.raw(65967, v168))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v168 = v144.intern();
                                        v146 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 65967, v146);
                                    }
                                    R4.e[29] = v168;
                                    if (((int)(NativeSupport.raw(65969, v167))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v167 = v148.intern();
                                        v150 = NewGlobalRef(v167);
                                        v167 = sub_46EF4360ED20(env, 65969, v150);
                                    }
                                    R4.e[30] = v167;
                                    if (((int)(NativeSupport.raw(65970, v166))) != 0) {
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
                                        v152 = NativeSupport.newString(&0x78007B004A0059);
                                        v166 = v152.intern();
                                        v154 = NewGlobalRef(v166);
                                        v166 = sub_46EF4360ED20(env, 65970, v154);
                                    }
                                    R4.e[31] = v166;
                                    if (((int)(NativeSupport.raw(65971, v165))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v165 = v156.intern();
                                        v158 = NewGlobalRef(v165);
                                        v165 = sub_46EF4360ED20(env, 65971, v158);
                                    }
                                    R4.e[32] = v165;
                                    if (((int)(NativeSupport.raw(65972, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v164 = v160.intern();
                                        v162 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 65972, v162);
                                    }
                                    R4.e[33] = v164;
                                    return;
                                }
                                // label LABEL_154:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v185 = v72.intern();
                            v74 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 65945, v74);
                            if (R4.f != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_154;
                    }
                }
                // goto LABEL_154;
            }
        }
        // goto LABEL_154;
    }

    // native EA: 0x46ef3fa9cad0  ((JJ)Ljava/lang/Class;)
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

        v53 = R4.a(arg0);
        v54 = v53;
        if (R4.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= R4.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((R4.e[0] == 0) || (v15 = R4.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((R4.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (R4.class == 0) {
            // goto LABEL_41;
        }
        if (R4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (R4.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, R4.class, R4.f);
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
        if (R4.class == 0) {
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
        if (R4.class == 0) {
            // goto LABEL_41;
        }
        if (R4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, R4.class, R4.e);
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

    // native EA: 0x46ef3fa9d2b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fa9d730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.a == 0) {
            // goto LABEL_4;
        }
        v30 = R4.a(arg0);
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
                if (R4.class == 0) {
                    // goto LABEL_4;
                }
                if (R4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = R4.b(v30);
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

    // native EA: 0x46ef3fa9db10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.a == 0) {
            // goto LABEL_4;
        }
        v150 = R4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R4.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (R4.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= R4.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (R4.e[0] != 0) {
            v16 = R4.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (R4.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (R4.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < R4.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (R4.f[0] != 0) {
                        v150 = R4.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (R4.f[0] != 0) {
                            v150 = R4.f[0].substring(v151);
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
                            if (R4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (R4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = R4.b(v150);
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
                            if (R4.f[0] != 0) {
                                v150 = R4.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (R4.f[0] != 0) {
                                    v150 = R4.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (R4.f[0] != 0) {
                                        v150 = R4.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = R4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (R4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = R4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (R4.e == 0) {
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
                                                if (R4.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                R4.e[(int)v151] = v124;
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
                                                        if (R4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (R4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = R4.b(v150);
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
                                            if (R4.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = R4.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(65959, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 65959, v94);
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
                                                if (((int)(NativeSupport.raw(65962, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 65962, v148);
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
                                            if (R4.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = R4.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = R4.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (R4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (R4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = R4.b(&0x1611208A86DD0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = R4.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (R4.class == 0) {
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
        v108 = R4.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (R4.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = R4.e[0].getKey();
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

    // native EA: 0x46ef3fa9faf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3faa0270  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.a == 0) {
            // goto LABEL_4;
        }
        v37 = R4.a(arg0);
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
                if (R4.class == 0) {
                    // goto LABEL_4;
                }
                if (R4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = R4.b(v37);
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

    // native EA: 0x46ef3faa06d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.a == 0) {
            // goto LABEL_4;
        }
        v315 = R4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R4.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (R4.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= R4.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((R4.e[0] == 0) || (v16 = R4.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = R4.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (R4.e[0] != 0) {
                v315 = R4.e[0].getKey();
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
        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.b == 0) {
            // goto LABEL_4;
        }
        v315 = R4.b(v315);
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
                if (R4.class == 0) {
                    // goto LABEL_4;
                }
                if (R4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = R4.b(v315);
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
        if (R4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (R4.a == 0) {
                // goto LABEL_4;
            }
            v315 = R4.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(65958, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 65958, v105);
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
                v315 = R4.b(&0x1611208A86DD0);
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
                            if (R4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (R4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = R4.b(v315);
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
                        if (R4.e == 0) {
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
                        if (R4.e == 0) {
                            // goto LABEL_289;
                        }
                        R4.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(65963, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 65963, v172);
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
                        if (((int)(NativeSupport.raw(65965, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 65965, v197);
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
                        if (R4.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = R4.e[0].getName();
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
                        if (R4.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = R4.e[0].getName();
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
                                if (((int)(NativeSupport.raw(65968, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 65968, v223);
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
                        if (R4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (R4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = R4.b(&0x1611208A86DD0);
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
            if (R4.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3faa3bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 216)) > 0x24) || (, !(_bittest64(&0x1000000801, (int)(v139 + 40))))) {
            if (((int)v139) != 80) {
                if (R4.class == 0) {
                    // goto LABEL_19;
                }
                if (R4.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (R4.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, R4.class, R4.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (R4.e == 0) {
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
                v139 = NativeSupport.raw(a1, R4.class, R4.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (R4.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, R4.class, R4.a, arg4);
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
                                    if (v139 == 112) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 204) {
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
        if (R4.class == 0) {
            // goto LABEL_19;
        }
        if (R4.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, R4.class, R4.c, arg4);
        v20 = env;
        if (R4.e == 0) {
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
        v139 = NativeSupport.raw(a1, R4.class, R4.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (R4.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, R4.class, R4.a, arg4);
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
                            case 80:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 216:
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
        if (((int)(NativeSupport.raw(65976, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 65976, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(65978, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 65978, v111);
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
        if (((int)(NativeSupport.raw(65980, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 65980, v114);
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

    // native EA: 0x46ef3faa5a00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = R4.a(arg0);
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

    // native EA: 0x46ef3faa6080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (R4.class == 0) {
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
        if (R4.class == 0) {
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
        if (((int)(NativeSupport.raw(65973, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 65973, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(65974, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 65974, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(65975, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 65975, v79);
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
            super.<init>(v86, R4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3faa7230  (()V)
    // lift confidence: low
    private static void _f312d30c38de99004bf482b785b22f28() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v109;
            int v112;
            long v119;
            long v124;
            long v126;
            long v127;
            long v129;
            long v135;
            long v136;
            long v138;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            int v159;
            int v167;
            int v173;
            int v175;
            int v177;
            long v179;
            int v180;
            long v182;
            int v183;
            long v185;
            int v186;
            long v188;
            int v189;
            int v191;
            int v195;
            long v196;
            int v197;
            long v198;
            int v199;
            long v200;
            int v201;
            long v202;
            int v203;
            long v204;
            int v205;
            long v206;
            int v207;
            long v208;
            int v209;
            long v210;
            int v211;
            long v218;
            long v223;
            long v225;
            long v228;
            long v229;
            long v231;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            int v251;
            int v252;
            long v261;
            long v269;
            long v270;
            long v271;
            long v272;
            long v275;
            long v286;
            long v288;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v325;
            Object[] v326 = new Object[2];
            Object[] v328 = new Object[2];
            Object[] v330 = new Object[4];
            Object[] v332 = new Object[4];
            Object[] v333 = new Object[91];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v269 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v269 == 0) {
            // goto LABEL_276;
        }
        v269 = v269.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.fA == 0) {
            // goto LABEL_4;
        }
        v269 = odd.fA(v269);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.a == 0) {
            // goto LABEL_4;
        }
        R4.a = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = R4.a ^ 0x60A670D6A731;
        v269 = (int)(((R4.a ^ 0x60A670D6A731) >> 32) >>> 32);
        v269 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v269 = new Object[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (R4.e == 0) {
            // goto LABEL_4;
        }
        R4.e = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v269 = new String[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (R4.f == 0) {
            // goto LABEL_4;
        }
        R4.f = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R4.b == 0) {
            // goto LABEL_4;
        }
        R4.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v271.m256i_i64[0] = v25;
        v271.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v271.m256i_i64[0] == 0) {
            // goto LABEL_276;
        }
        super.<init>(v271.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (R4.class == 0) {
            // goto LABEL_4;
        }
        if (R4.d == 0) {
            // goto LABEL_4;
        }
        R4.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v271.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(65977, v290))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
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
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v290 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v290 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 65977, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(65979, v296))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v296);
            v45 = sub_46EF4360ED20(a1, 65979, v104);
        }
        v269 = Cipher.getInstance(v45);
        v270 = (int)(((int)(v269 >>> 32)) >>> 32);
        v270 = 2;
        if (((int)(NativeSupport.raw(65981, v295))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v295);
            v50 = sub_46EF4360ED20(a1, 65981, v107);
        }
        v271.m256i_i64[0] = v50;
        v271.m256i_i64[0] = SecretKeyFactory.getInstance(v271);
        v271.m256i_i32[2] = 8;
        v54 = new byte[8];
        v271.m256i_i64[1] = v54;
        if (v54 != 0) {
            v271.m256i_i64[2] = v54;
            v271.m256i_i32[6] = 0;
            v56 = HIBYTE(R4.a);
            v272 = (int)(((int)(v56 >>> 32)) >>> 32);
            v272 = (byte)v56;
            if ((v271.m256i_i32[6] >= v54.length) || (v271.m256i_i32[6] < 0)) {
                // label LABEL_264:
                // goto LABEL_277;
            }
            NativeSupport.setByteArrayRegion(v54, v271.m256i_u32[6], 1, v272);
            do {
                v271.m256i_i64[2] = v271.m256i_i64[1];
                v271.m256i_i32[6] = 1;
                v272 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v271.m256i_i64[1] == 0) {
                    // goto LABEL_276;
                }
                v112 = v271.m256i_i64[1].length;
                if ((v271.m256i_i32[6] >= v112) || (v271.m256i_i32[6] < 0)) {
                    // goto LABEL_264;
                }
                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                if (0 < 0xFF) {
                    v109 = 0 + 1;
                } else {
                    v325 = *v271.m256i_i8;
                    *v271.m256i_i8 = v325;
                }
                v271.m256i_i32[4] = ++v59;
                v271.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v271.m256i_i64[2] = new DESKeySpec();
            if (v271.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v271.m256i_u64[2]) = *(v271.m256i_u64[1]);
            v271.m256i_i64[1] = v271.m256i_i64[3];
            v271.m256i_i64[2] = v271.m256i_i64[3];
            v271.m256i_i64[3] = v271.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v271.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v271.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v271.m256i_i64[0] == 0) {
                // goto LABEL_276;
            }
            v271.m256i_i64[0] = v271.m256i_i64[0].generateSecret(v271.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v119 = new IvParameterSpec();
            v271.m256i_i64[1] = v119;
            if (v119 == 0) {
                // goto LABEL_4;
            }
            v271.m256i_i64[2] = v119;
            v271.m256i_i32[6] = 8;
            v271.m256i_i64[3] = new byte[8];
            if (v271.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v271.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v271.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v269 == 0) {
                // label LABEL_276:
                // label LABEL_277:
                // goto LABEL_4;
            }
            v269.init(v270);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v269 = 43;
            v124 = new long[43];
            if (v124 == 0) {
                // goto LABEL_4;
            }
            v269 = 0;
            if (((int)(NativeSupport.raw(65988, v294))) != 0) {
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
                v127 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v294 = v127.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v129 = NewGlobalRef(v294);
                v126 = sub_46EF4360ED20(a1, 65988, v129);
            }
            v269 = sub_46EF4360F510(a1, v126);
            v270 = 0;
            v271.m256i_i32[0] = 8;
            // label LABEL_137:
            v275 = v269;
            v288 = 8;
            if (v126 == 0) {
                // goto LABEL_276;
            }
            v269 = v126.substring(v270);
            if (((int)(NativeSupport.raw(65998, v293))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v136 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v293 = v136.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v138 = NewGlobalRef(v293);
                v135 = sub_46EF4360ED20(a1, 65998, v138);
            }
            if (v269 != 0) {
                v269 = v269.getBytes(v135);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v270 = 0;
                v271.m256i_i64[0] = v269;
                v271.m256i_i32[2] = 0;
                if (v269 != 0) {
                    if ((v271.m256i_i32[2] < v269.length) && (v271.m256i_i32[2] >= 0)) {
                        v142 = GetPrimitiveArrayCritical(v269, 0);
                        v271.m256i_i32[0] = *(v142 + v271.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v269, v142, 2);
                        v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                        v271.m256i_i64[1] = v269;
                        v271.m256i_i32[4] = 1;
                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                            v144 = GetPrimitiveArrayCritical(v269, 0);
                            v271.m256i_i32[2] = *(v144 + v271.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v269, v144, 2);
                            v271.m256i_i64[2] = 2;
                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                            v271.m256i_i64[1] = v269;
                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                v146 = GetPrimitiveArrayCritical(v269, 0);
                                v271.m256i_i32[2] = *(v146 + v271.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v269, v146, 2);
                                v271.m256i_i64[2] = 3;
                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                v271.m256i_i64[1] = v269;
                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                    v148 = GetPrimitiveArrayCritical(v269, 0);
                                    v271.m256i_i32[2] = *(v148 + v271.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v269, v148, 2);
                                    v271.m256i_i64[2] = 4;
                                    v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                    v271.m256i_i64[1] = v269;
                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                        v150 = GetPrimitiveArrayCritical(v269, 0);
                                        v271.m256i_i32[2] = *(v150 + v271.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v269, v150, 2);
                                        v271.m256i_i64[2] = 5;
                                        v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                        v271.m256i_i64[1] = v269;
                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                            v152 = GetPrimitiveArrayCritical(v269, 0);
                                            v271.m256i_i32[2] = *(v152 + v271.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v269, v152, 2);
                                            v271.m256i_i64[2] = 6;
                                            v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                            v271.m256i_i64[1] = v269;
                                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                v154 = GetPrimitiveArrayCritical(v269, 0);
                                                v271.m256i_i32[2] = *(v154 + v271.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v269, v154, 2);
                                                v271.m256i_i64[2] = 7;
                                                v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                v271.m256i_i64[1] = v269;
                                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                    v156 = GetPrimitiveArrayCritical(v269, 0);
                                                    v271.m256i_i32[2] = *(v156 + v271.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v269, v156, 2);
                                                    v271.m256i_i64[0] = v271.m256i_u8[8];
                                                    v271.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                    v271.m256i_i64[0] = v271.m256i_i64[2];
                                                    v271.m256i_i32[2] = 8;
                                                    v158 = new byte[8];
                                                    v271.m256i_i64[1] = v158;
                                                    if (v158 != 0) {
                                                        v159 = 0 + 1;
                                                        while (1) {
                                                            v286 = v288;
                                                            v275 = v275;
                                                            v271.m256i_i64[2] = v158;
                                                            v271.m256i_i32[6] = 0;
                                                            v272 = (int)(SHIBYTE(v271.m256i_i64[1]));
                                                            v173 = jni_558(a1);
                                                            if (v271.m256i_i32[6] >= v173) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v158, v271.m256i_u32[6], 1, v272);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 1;
                                                            v272 = (int)(SBYTE6(v271.m256i_i64[1]));
                                                            v175 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v175) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 2;
                                                            v272 = (int)(SBYTE5(v271.m256i_i64[1]));
                                                            v177 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v177) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 3;
                                                            v179 = (int)(v271.m256i_i64[1] >>> 32);
                                                            v179 = SBYTE4(v271.m256i_i64[1]);
                                                            v180 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v180) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v179);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 4;
                                                            v182 = v271.m256i_i64[1] >> 24;
                                                            v182 = SBYTE3(v271.m256i_i64[1]);
                                                            v183 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v183) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v182);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 5;
                                                            v185 = v271.m256i_i64[1] >> 16;
                                                            v185 = SBYTE2(v271.m256i_i64[1]);
                                                            v186 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v186) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v185);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 6;
                                                            v188 = v271.m256i_i64[1] >> 8;
                                                            v188 = SBYTE1(v271.m256i_i64[1]);
                                                            v189 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v189) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v188);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 7;
                                                            v272 = (int)(((int)(v271.m256i_i64[1] >>> 32)) >>> 32);
                                                            v272 = (byte)v271.m256i_i64[1];
                                                            v191 = v271.m256i_i64[1].length;
                                                            if ((v271.m256i_i32[6] >= v191) || (v271.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                            v271.m256i_i64[1] = v269;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v271.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v271.m256i_i64[1] = v271.m256i_i64[1].doFinal(v271.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v271.m256i_i32[4] = 0;
                                                            if (v271.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v195 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[4] >= v195) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v196 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[2] = *(v196 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v196, 2);
                                                            v271.m256i_i64[1] = ((long)v271.m256i_u32[2]) << 56;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v271.m256i_i32[6] = 1;
                                                            v197 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v197) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v198 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v198 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v198, 2);
                                                            v271.m256i_i64[3] = 2;
                                                            v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 48;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v199 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v199) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v200 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v200 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v200, 2);
                                                            v271.m256i_i64[3] = 3;
                                                            v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 40;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v201 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v201) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v202 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v202 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v202, 2);
                                                            v271.m256i_i64[3] = 4;
                                                            v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 32;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v203 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v203) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v204 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v204, 2);
                                                            v271.m256i_i64[3] = 5;
                                                            v271.m256i_i64[1] = (int)(v271.m256i_i32[4] << 24);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v205 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v205) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v206 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v206, 2);
                                                            v271.m256i_i64[3] = 6;
                                                            v271.m256i_i64[1] = v271.m256i_u8[16] << 16;
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v207 = v271.m256i_i64[1].length;
                                                            if (v271.m256i_i32[6] >= v207) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v208 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v208, 2);
                                                            v271.m256i_i64[3] = 7;
                                                            v271.m256i_i64[1] = (int)(v271.m256i_i16[8] << 8);
                                                            v271.m256i_i64[2] = v271.m256i_i64[1];
                                                            v209 = v271.m256i_i64[1].length;
                                                            if ((v271.m256i_i32[6] >= v209) || (v271.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v210 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                            v271.m256i_i32[4] = *(v210 + v271.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v210, 2);
                                                            v271.m256i_i64[3] = 255;
                                                            v271.m256i_i64[1] = v271.m256i_u8[16];
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v211 = 0 + 1;
                                                            }
                                                            if (v271.m256i_i32[2] != 0) {
                                                                if (v124 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v270) >= v124.length) || ((v270 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v124, (int)v270, 1, v271.m256i_i64[0]);
                                                                v269 = v286;
                                                                v270 = v275;
                                                                if (((int)v286) < ((int)v275)) {
                                                                    if (v211 == 255) {
                                                                    } else {
                                                                        v251 = v211 + 1;
                                                                    }
                                                                    v270 = v286;
                                                                    v252 = v286 + 8;
                                                                    v271.m256i_i32[0] = v286 + 8;
                                                                    // goto LABEL_137;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(65999, v292))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v223 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v292 = v223.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v225 = NewGlobalRef(v292);
                                                                    v218 = sub_46EF4360ED20(a1, 65999, v225);
                                                                }
                                                                v269 = sub_46EF4360F510(a1, v218);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v269 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v218) >= v269.length) || ((v218 & 0x80000000) != 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v124, (int)v218, 1, v271.m256i_i64[0]);
                                                                v269 = v286;
                                                                v270 = v275;
                                                                if (((int)v286) >= ((int)v275)) {
                                                                    R4.b = v124;
                                                                    v261 = new ConcurrentHashMap();
                                                                    if (v261 != 0) {
                                                                        if (v261 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        R4.c = v261;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v211 == 255) {
                                                                    // goto LABEL_228;
                                                                }
                                                                ++v211;
                                                            }
                                                            // label LABEL_228:
                                                            v286 = 0;
                                                            v275 = v275;
                                                            v270 = v286;
                                                            v167 = v286 + 8;
                                                            v271.m256i_i32[0] = v286 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v126 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v269 = v126.substring(v270);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(66000, v291))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v229 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v291 = v229.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v231 = NewGlobalRef(v291);
                                                                v228 = sub_46EF4360ED20(a1, 66000, v231);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v269 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v269 = v269.getBytes(v228);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v270 = v159;
                                                            v271.m256i_i64[0] = v269;
                                                            v271.m256i_i32[2] = 0;
                                                            if (v269 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            if (v271.m256i_i32[2] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[2] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v234 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[0] = *(v234 + v271.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v269, v234, 2);
                                                            v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                                            v271.m256i_i64[1] = v269;
                                                            v271.m256i_i32[4] = 1;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v236 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v236 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v236, 2);
                                                            v271.m256i_i64[2] = 2;
                                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                                            v271.m256i_i64[1] = v269;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v238 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v238 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v238, 2);
                                                            v271.m256i_i64[2] = 3;
                                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                                            v271.m256i_i64[1] = v269;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v240 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v240 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v240, 2);
                                                            v271.m256i_i64[2] = 4;
                                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                                            v271.m256i_i64[1] = v269;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v242 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v242 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v242, 2);
                                                            v271.m256i_i64[2] = 5;
                                                            v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                            v271.m256i_i64[1] = v269;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v244 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v244 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v244, 2);
                                                            v271.m256i_i64[2] = 6;
                                                            v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                            v271.m256i_i64[1] = v269;
                                                            if (v271.m256i_i32[4] >= v269.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v271.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v246 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v246 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v246, 2);
                                                            v271.m256i_i64[2] = 7;
                                                            v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                            v271.m256i_i64[1] = v269;
                                                            if ((v271.m256i_i32[4] >= v269.length) || (v271.m256i_i32[4] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v248 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v248, 2);
                                                            *v271.m256i_i8 = v271.m256i_u8[8] | ((int)v271.m256i_u64[0]);
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            v271.m256i_i32[2] = 8;
                                                            v271.m256i_i64[1] = new byte[8];
                                                            v159 = v159 + 1;
                                                            if (v271.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_264;
                }
            }
            // goto LABEL_276;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
