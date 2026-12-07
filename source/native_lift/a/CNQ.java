package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNQ
public class CNQ {

    private static double g; // D
    private static double w; // D
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CNQ() {
        // non-native constructor; body in original jar
    }

    public static boolean R(mz arg0, double arg1, mz arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37967160  ((La/CEs;La/lz;)Z)
    // lift confidence: low
    public static boolean b(CEs arg0, lz arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v64;
            long v66;
            long v69;
            long v77;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v101;
            long v104;
            long v109;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v132;
            long v138;
            long v140;
            long v144;
            long v146;
            long v152;
            long v156;
            long v158;
            long v164;
            long v167;
            long v173;
            long v176;
            long v181;
            long v185;
            long v187;
            long v193;
            long v195;
            long v196;
            long v200;
            long v202;
            long v217;
            long v222;
            long v227;
            long v231;
            long v233;
            long v238;
            long v241;
            long v243;
            long v244;
            long v250;
            long v251;
            long v255;
            long v257;
            long v258;
            long v260;
            long v262;
            long v269;
            long v271;
            long v276;
            long v277;
            long v282;
            long v284;
            long v288;
            long v289;
            long v291;
            long v292;
            long v294;
            long v300;
            byte v302;
            long v308;
            long v309;
            long v313;
            byte v315;
            long v317;
            long v319;
            long v320;
            long v326;
            long v328;
            long v332;
            long v337;
            long v339;
            long v342;
            long v344;
            long v350;
            long v352;
            long v358;
            long v359;
            long v364;
            long v365;
            long v367;
            long v369;
            long v375;
            long v382;
            long v389;
            long v392;
            long v394;
            long v401;
            long v404;
            long v410;
            long v411;
            long v415;
            long v473;
            long v476;
            long v478;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;

        if (((int)(NativeSupport.raw(87945, v485))) == 0) {
            v66 = Object.lookup();
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v77 = MethodType.methodType();
            v487 = v66.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v66;
            v92[1] = "W";
            v92[2] = v90;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 87945, v98);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87946, v485))) == 0) {
            v486 = Object.lookup();
            return false;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v109 = MethodType.methodType();
            return false;
            v488 = v486.findStatic();
            return false;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v486;
            v125[1] = "\u00e6";
            v125[2] = v123;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 87946, v129);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87948, v485))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v486 = Object.lookup();
            // goto LABEL_107;
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v35 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v35 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v35 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_107;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v140 = env;
            if (self.findStatic == 0) {
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, "a");
            v488 = v486.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (Double.class == 0) {
                // goto LABEL_107;
            }
            v144 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_247;
            }
            v489 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v146, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_247;
            }
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v146[1] = v152;
            v146[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v158 = NativeSupport.raw(a1, 3, Object.class, 0, v146, v138);
            v158[0] = v486;
            v158[1] = "\u00e6";
            v158[2] = v156;
            if (InternalUtil.class == 0) {
                // goto LABEL_107;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_107;
            }
            v485 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_107;
            }
            v485 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v164 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 87948, v164);
        }
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v36 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v36[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v42 = Long.valueOf();
        v36[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v43 = Long.valueOf();
        v36[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Double.class == 0) {
            // goto LABEL_107;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_107;
        }
        v47.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (((int)(NativeSupport.raw(87950, v485))) != 0) {
            // goto LABEL_40;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v486 = Object.lookup();
        // goto LABEL_107;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v167, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v167, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v173 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        // goto LABEL_107;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v140 = env;
        if (self.findStatic == 0) {
            // goto LABEL_243;
        }
        v473 = NativeSupport.raw(a1, "a");
        v488 = v486.findStatic();
        // goto LABEL_107;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v176 = NativeSupport.raw(a1, 3, Class.class, 0, v473, v173, MethodHandles.Lookup.class);
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v176, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v144 = env;
        v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v176[1] = v181;
        v176[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        v185 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v35 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
        v187[0] = v486;
        v187[1] = "\u00e6";
        v187[2] = v185;
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_107;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_107;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v193 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 87950, v193);
        // label LABEL_40:
        v35 = env;
        v50 = NativeSupport.raw(a1, 3, Object.class, 0);
        v50[0] = arg1;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v56 = Long.valueOf();
        v50[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v57 = Long.valueOf();
        v50[2] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v61 = InternalUtil.invokeSpread();
        v63 = env;
        if (NativeSupport.hasException()) {
            v64 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_107;
        }
        if (((int)(NativeSupport.raw(87952, v485))) != 0) {
            // goto LABEL_164;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v486 = Object.lookup();
        // goto LABEL_107;
        v35 = env;
        v487 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        NativeSupport.raw(a1, v487, 0, MethodHandles.Lookup.class);
        v35 = env;
        NativeSupport.raw(a1, v487, 1, String.class);
        v35 = env;
        NativeSupport.raw(a1, v487, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v487 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (CNQ.class == 0) {
            // goto LABEL_107;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v140 = env;
        NativeSupport.raw(a1, "a");
        v487 = v486.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Boolean.class == 0) {
            // goto LABEL_107;
        }
        v144 = env;
        v490 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v202 = env;
        if (Class.class == 0) {
            // goto LABEL_314;
        }
        v217 = NativeSupport.raw(a1, 5, Class.class, 0);
        v202 = env;
        if (Object.class == 0) {
            // goto LABEL_314;
        }
        NativeSupport.raw(a1, v217, 0, Object.class);
        if (Double.class == 0) {
            // goto LABEL_107;
        }
        v144 = env;
        v222 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v217[1] = v222;
        v202 = env;
        if (Object.class == 0) {
            // goto LABEL_314;
        }
        NativeSupport.raw(a1, v217, 2, Object.class);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v144 = env;
        v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v217[3] = v227;
        v217[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        v231 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v202 = env;
        v233 = NativeSupport.raw(a1, 3, Object.class, 0, v217, v487);
        v233[0] = v486;
        v233[1] = "W";
        v233[2] = v231;
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_107;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_107;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v238 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 87952, v238);
        // label LABEL_164:
        v35 = env;
        v195 = NativeSupport.raw(a1, 5, Object.class, 0, v50);
        v196 = env;
        NativeSupport.raw(a1, v195, 0, v33);
        v200 = Double.valueOf();
        v195[1] = v200;
        v202 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_169:
            v64 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        NativeSupport.raw(a1, v195, 2, v61);
        v308 = Long.valueOf();
        v195[3] = v308;
        v309 = Long.valueOf();
        v195[4] = v309;
        v313 = InternalUtil.invokeSpread();
        v315 = v313.booleanValue();
        if ((v21 != 0) || (v315 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(87955, v485))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_345;
            }
            if (lookup == 0) {
                // goto LABEL_345;
            }
            v317 = Object.lookup();
            // goto LABEL_345;
            v319 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v320 = NativeSupport.raw(a1, 3, Class.class, 0);
            v319 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
            v319 = env;
            if (String.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v320, 1, String.class);
            v319 = env;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v320, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_345;
            }
            v326 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            // goto LABEL_345;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            v328 = env;
            if (self.findStatic == 0) {
                // goto LABEL_346;
            }
            v478 = NativeSupport.raw(a1, "a");
            v487 = v317.findStatic();
            // goto LABEL_345;
            v319 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v332 = NativeSupport.raw(a1, 3, Class.class, 0, v478, v326, MethodHandles.Lookup.class);
            v319 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v332, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_345;
            }
            v337 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_347;
            }
            v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v332[1] = v339;
            v332[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_345;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            v319 = env;
            v344 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
            v344[0] = v317;
            v344[1] = "\u00e6";
            v344[2] = v342;
            if (InternalUtil.class == 0) {
                // goto LABEL_345;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_345;
            }
            v485 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_345;
            }
            v485 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_345;
            }
            v350 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 87955, v350);
        }
        v243 = env;
        if (Object.class == 0) {
            // goto LABEL_367;
        }
        v352 = NativeSupport.raw(a1, 3, Object.class, 0);
        v352[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_220;
        }
        v358 = Long.valueOf();
        v352[1] = v358;
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        v359 = Long.valueOf();
        v352[2] = v359;
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_220;
        }
        v487 = InternalUtil.invokeSpread();
        v364 = env;
        if (NativeSupport.hasException()) {
            v365 = NativeSupport.raw(a1);
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_345;
        }
        if (((int)(NativeSupport.raw(87958, v485))) != 0) {
            // goto LABEL_353;
        }
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        if (lookup == 0) {
            // goto LABEL_220;
        }
        v367 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        // goto LABEL_220;
        v243 = env;
        if (Class.class == 0) {
            // goto LABEL_367;
        }
        v369 = NativeSupport.raw(a1, 3, Class.class, 0);
        v243 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v369, 0, MethodHandles.Lookup.class);
        v243 = env;
        if (String.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v369, 1, String.class);
        v243 = env;
        if (MethodType.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v369, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_220;
        }
        v375 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        // goto LABEL_220;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_220;
        }
        v328 = env;
        NativeSupport.raw(a1, "a");
        v488 = v367.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        if (Boolean.class == 0) {
            // goto LABEL_345;
        }
        v337 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_347;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v319 = env;
        v382 = NativeSupport.raw(a1, 6, Class.class, 0);
        v319 = env;
        NativeSupport.raw(a1, v382, 0, Object.class);
        v382[1] = Object.class;
        v382[2] = Object.class;
        v382[3] = Object.class;
        v337 = env;
        v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v382[4] = v389;
        v382[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_345;
        }
        v392 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        v319 = env;
        v394 = NativeSupport.raw(a1, 3, Object.class, 0, v382, v375);
        v394[0] = v367;
        v394[1] = "W";
        v394[2] = v392;
        if (InternalUtil.class == 0) {
            // goto LABEL_345;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_345;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_345;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_345;
        }
        v401 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 87958, v401);
        // label LABEL_353:
        v243 = env;
        v404 = NativeSupport.raw(a1, 6, Object.class, 0, v352);
        v404[0] = v487;
        v404[1] = arg0;
        v404[2] = v33;
        v404[3] = arg1;
        v410 = Long.valueOf();
        v404[4] = v410;
        v411 = Long.valueOf();
        v404[5] = v411;
        v415 = InternalUtil.invokeSpread();
        v415.booleanValue();
        return false;
        // goto LABEL_220;
        // goto LABEL_367;
        // goto LABEL_348;
        // label LABEL_347:
        v365 = NativeSupport.raw(a1);
        // goto LABEL_349;
        // label LABEL_345:
        v365 = NativeSupport.exceptionOccurred();
        // goto LABEL_349;
        // goto LABEL_348;
        // label LABEL_346:
        v365 = NativeSupport.raw(a1);
        // goto LABEL_349;
        // label LABEL_107:
        v64 = NativeSupport.exceptionOccurred();
        // goto LABEL_203;
        // goto LABEL_202;
        // label LABEL_314:
        // goto LABEL_169;
        // goto LABEL_247;
        // label LABEL_243:
        v64 = NativeSupport.raw(a1);
        // goto LABEL_203;
        // label LABEL_202:
        v64 = NativeSupport.raw(a1);
        // goto LABEL_203;
        // label LABEL_247:
        v64 = NativeSupport.raw(a1);
        // label LABEL_203:
        v241 = env;
        if (Pl.class == 0) {
            // goto LABEL_383;
        }
        if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
            // goto LABEL_384;
        }
        if (((int)(NativeSupport.raw(87953, v485))) != 0) {
            // label LABEL_206:
            v243 = env;
            v244 = NativeSupport.raw(a1, 3, Object.class, 0);
            v244[0] = v64;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_220;
            }
            v250 = Long.valueOf();
            v244[1] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v251 = Long.valueOf();
            v244[2] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_220;
            }
            v255 = InternalUtil.invokeSpread();
            v257 = env;
            if (NativeSupport.hasException()) {
                v258 = NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_220;
            }
            if (v255 != 0) {
                Throw(v255);
                // goto LABEL_220;
            }
            v291 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_220;
            v258 = NativeSupport.raw(a1);
            // label LABEL_368:
            v241 = env;
            v302 = NativeSupport.raw(a1, v258, Pl.class);
            // label LABEL_370:
            if (v302 != 0) {
                // goto LABEL_371;
            }
            // goto LABEL_384;
            // label LABEL_383:
            NativeSupport.raw(a1);
            // goto LABEL_384;
            // label LABEL_367:
            v258 = NativeSupport.raw(a1);
            // goto LABEL_368;
        }
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        if (lookup == 0) {
            // goto LABEL_220;
        }
        v260 = Object.lookup();
        // goto LABEL_220;
        v243 = env;
        if (Class.class == 0) {
            // goto LABEL_367;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0);
        v243 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
        v243 = env;
        if (String.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v262, 1, String.class);
        v243 = env;
        if (MethodType.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v262, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_220;
        }
        v269 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        // goto LABEL_220;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_220;
        }
        v271 = env;
        if (self.findStatic == 0) {
            v258 = NativeSupport.raw(a1);
            // goto LABEL_368;
        }
        v476 = NativeSupport.raw(a1, "a");
        v260.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_220:
            v258 = NativeSupport.exceptionOccurred();
            // goto LABEL_368;
        }
        if (Pl.class == 0) {
            v292 = NativeSupport.exceptionOccurred();
            // goto LABEL_382;
        }
        v276 = env;
        v277 = NativeSupport.raw(a1, 3, Class.class, 0, v476, v269, MethodHandles.Lookup.class);
        v276 = env;
        NativeSupport.raw(a1, v277, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        v282 = env;
        if (Long.TYPE == 0) {
            v289 = NativeSupport.raw(a1);
            // goto LABEL_259;
        }
        v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v277[1] = v284;
        v277[2] = Long.TYPE;
        // label LABEL_239:
        // label LABEL_259:
        v302 = v289 instanceof Pl;
        // goto LABEL_370;
        v276 = env;
        v294 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
        v294[0] = v260;
        v294[1] = "W";
        v294[2] = v288;
        v485 = InternalUtil.invokeMethodHandle();
        v485 = InternalUtil.spreadOf();
        v300 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 87953, v300);
        // goto LABEL_206;
        // goto LABEL_239;
        v289 = NativeSupport.raw(a1);
        // goto LABEL_259;
    }

    public static boolean S(il arg0, CEs arg1, mz arg2, lz arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3796c7f0  ((La/il;La/CEs;La/mz;La/lz;)La/lz;)
    // lift confidence: low
    public static lz B(il arg0, CEs arg1, mz arg2, lz arg3) {
        // assembly fallback; JNI calls observed: ExceptionCheck x465, ExceptionClear x37, ExceptionOccurred x97, GetStaticLongField x1, GetStaticObjectField x102, IsInstanceOf x30, IsSameObject x5, NewGlobalRef x46, NewObjectArray x184, NewStringUTF x92, SetObjectArrayElement x572, Throw x9, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef37986770  ((La/CEs;La/wX;)La/zj;)
    // lift confidence: low
    public static zj y(CEs arg0, wX arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x178, ExceptionClear x10, ExceptionOccurred x16, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x8, IsSameObject x1, NewGlobalRef x17, NewObjectArray x69, NewStringUTF x34, SetObjectArrayElement x214, Throw x2, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static boolean F(CEs arg0, mz arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef379905e0  ((La/CEs;La/mz;La/mz;La/wX;)Z)
    // lift confidence: low
    public static boolean T(CEs arg0, mz arg1, mz arg2, wX arg3) {
            long v13;
            long v18;
            long v19;
            long v23;
            byte v24;
            long v26;
            long v31;
            long v32;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v54;
            long v59;
            long v60;
            long v62;
            long v65;
            long v73;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v98;
            long v101;
            long v106;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v131;
            long v133;
            long v136;
            long v141;
            long v150;
            long v159;
            long v161;
            long v165;
            long v167;
            long v169;
            long v172;
            long v177;
            long v183;
            long v195;
            long v197;
            long v201;
            long v205;
            long v208;
            long v213;
            long v214;
            long v218;
            long v220;
            long v226;
            long v231;
            long v239;
            long v241;
            long v245;
            long v247;
            long v252;
            long v253;
            long v257;
            long v259;
            long v265;
            long v270;
            long v278;
            long v280;
            long v284;
            long v286;
            long v291;
            long v292;
            long v296;
            long v298;
            long v304;
            long v309;
            long v319;
            long v321;
            long v325;
            long v330;
            long v335;
            long v336;
            long v340;
            long v342;
            long v349;
            long v354;
            long v364;
            long v366;
            long v370;
            long v374;
            long v379;
            long v380;
            long v384;
            long v386;
            long v388;
            long v389;
            long v396;
            long v398;
            long v402;
            long v407;
            long v409;
            long v412;
            long v414;
            long v420;
            long v422;
            long v423;
            long v429;
            long v430;
            long v432;
            long v435;
            long v438;
            long v440;
            long v443;
            long v447;
            long v452;
            long v457;
            long v460;
            long v462;
            long v468;
            long v470;
            long v476;
            long v477;
            long v481;
            long v483;
            long v485;
            long v487;
            long v490;
            long v496;
            long v499;
            long v502;
            long v511;
            long v513;
            long v517;
            long v518;
            long v521;
            long v523;
            byte v527;
            long v531;
            long v533;
            long v534;
            long v537;
            long v541;
            long v543;
            long v549;
            long v550;
            long v555;
            long v557;
            long v560;
            long v562;
            long v568;
            long v570;
            long v572;
            long v573;
            long v580;
            long v582;
            long v586;
            long v591;
            long v593;
            long v596;
            long v598;
            long v604;
            long v606;
            long v612;
            long v613;
            long v618;
            long v619;
            long v620;
            long v621;
            byte v623;
            long v624;
            long v626;
            long v632;
            long v633;
            long v637;
            long v639;
            long v641;
            long v643;
            long v646;
            long v650;
            long v658;
            long v665;
            long v668;
            long v670;
            long v676;
            long v679;
            long v685;
            long v686;
            long v690;
            long v693;
            long v740;
            long v743;
            long v745;
            long v752;
            long v757;
            long v766;
            long v768;
            long v774;
            long v776;
            long v781;
            long v782;
            long v786;
            long v806;
            long v809;
            long v813;
            long v814;
            long v823;
            long v824;
            long v825;
            long v826;
            long v827;
            long v829;
            long v830;

        if (((int)(NativeSupport.raw(87991, v823))) == 0) {
            v62 = Object.lookup();
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v826 = v62.findStatic();
            return false;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v62;
            v88[1] = "W";
            v88[2] = v86;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 87991, v94);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v24 = NativeSupport.raw(87993, v823);
        if (v24 == 0) {
            v96 = Object.lookup();
            return false;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            v96.findStatic();
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v96;
            v125[1] = "\u00e6";
            v125[2] = v123;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 87993, v129);
        }
        v26 = new Object[3];
        v26[0] = arg0;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v826 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87995, v823))) == 0) {
            v131 = Object.lookup();
            return false;
            v133 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v141 = MethodType.methodType();
            v825 = v131.findStatic();
            v150 = new Class[3];
            v150[0] = Object.class;
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v131;
            v161[1] = "\u00e6";
            v161[2] = v159;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 87995, v165);
        }
        v37 = new Object[3];
        v37[0] = arg0;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        v47.doubleValue();
        if (((int)(NativeSupport.raw(87996, v823))) == 0) {
            v167 = Object.lookup();
            return false;
            v169 = new Class[3];
            v172 = env;
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v177 = MethodType.methodType();
            v825 = v167.findStatic();
            return false;
            v183 = new Class[4];
            v183[0] = Object.class;
            v183[1] = Double.TYPE;
            v183[2] = Long.TYPE;
            v183[3] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v167;
            v197[1] = "\u00e6";
            v197[2] = v195;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v201 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 87996, v201);
        }
        v50 = new Object[4];
        v50[0] = arg2;
        v54 = Double.valueOf();
        v50[1] = v54;
        v59 = Long.valueOf();
        v50[2] = v59;
        v60 = Long.valueOf();
        v50[3] = v60;
        v205 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87998, v823))) == 0) {
            v485 = Object.lookup();
            v487 = new Class[3];
            v490 = env;
            NativeSupport.raw(a1, v487, 0, MethodHandles.Lookup.class);
            v487[1] = String.class;
            v487[2] = MethodType.class;
            v496 = MethodType.methodType();
            v825 = v485.findStatic();
            v499 = new Class[4];
            v499[0] = Object.class;
            v502 = env;
            NativeSupport.raw(a1, v499, 1, Object.class);
            v499[2] = Long.TYPE;
            v499[3] = Long.TYPE;
            v511 = MethodType.methodType();
            v513 = new Object[3];
            v513[0] = v485;
            v513[1] = "\u00e6";
            v513[2] = v511;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v517 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 87998, v517);
        }
        v208 = new Object[4];
        v208[0] = arg1;
        v208[1] = v205;
        v213 = Long.valueOf();
        v208[2] = v213;
        v214 = Long.valueOf();
        v208[3] = v214;
        v825 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88001, v823))) == 0) {
            v218 = Object.lookup();
            return false;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v226 = MethodType.methodType();
            return false;
            v827 = v218.findStatic();
            return false;
            v231 = new Class[2];
            v231[0] = Long.TYPE;
            v231[1] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v218;
            v241[1] = "\u00a5";
            v241[2] = v239;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v245 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88001, v245);
        }
        v247 = new Object[2];
        v252 = Long.valueOf();
        v247[0] = v252;
        v253 = Long.valueOf();
        v247[1] = v253;
        v827 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88002, v823))) == 0) {
            v257 = Object.lookup();
            return false;
            v259 = new Class[3];
            v259[0] = MethodHandles.Lookup.class;
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v265 = MethodType.methodType();
            return false;
            v829 = v257.findStatic();
            return false;
            v270 = new Class[2];
            v270[0] = Long.TYPE;
            v270[1] = Long.TYPE;
            v278 = MethodType.methodType();
            v280 = new Object[3];
            v280[0] = v257;
            v280[1] = "\u00a5";
            v280[2] = v278;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88002, v284);
        }
        v286 = new Object[2];
        v291 = Long.valueOf();
        v286[0] = v291;
        v292 = Long.valueOf();
        v286[1] = v292;
        v829 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88003, v823))) == 0) {
            v296 = Object.lookup();
            return false;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v304 = MethodType.methodType();
            return false;
            v830 = v296.findStatic();
            v309 = new Class[7];
            v309[0] = Object.class;
            v309[1] = Object.class;
            v309[2] = Object.class;
            v309[3] = Object.class;
            v309[4] = Object.class;
            v309[5] = Long.TYPE;
            v309[6] = Long.TYPE;
            v319 = MethodType.methodType();
            v321 = new Object[3];
            v321[0] = v296;
            v321[1] = "W";
            v321[2] = v319;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v325 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88003, v325);
        }
        v330 = new Object[7];
        v330[0] = arg1;
        v330[1] = v825;
        v330[2] = v827;
        v330[3] = v829;
        v330[4] = arg0;
        v335 = Long.valueOf();
        v330[5] = v335;
        v336 = Long.valueOf();
        v330[6] = v336;
        v825 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88004, v823))) == 0) {
            v340 = Object.lookup();
            return false;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            return false;
            v827 = v340.findStatic();
            return false;
            v354 = new Class[4];
            v354[0] = Object.class;
            v354[1] = Object.class;
            v354[2] = Long.TYPE;
            v354[3] = Long.TYPE;
            v364 = MethodType.methodType();
            v366 = new Object[3];
            v366[0] = v340;
            v366[1] = "\u00e6";
            v366[2] = v364;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88004, v370);
        }
        v374 = new Object[4];
        v374[0] = v826;
        v374[1] = v825;
        v379 = Long.valueOf();
        v374[2] = v379;
        v380 = Long.valueOf();
        v374[3] = v380;
        v384 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            // goto LABEL_467;
        }
        if (((int)(NativeSupport.raw(88005, v823))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            if (lookup == 0) {
                // goto LABEL_431;
            }
            v386 = Object.lookup();
            // goto LABEL_431;
            v388 = env;
            if (Class.class == 0) {
                // goto LABEL_425;
            }
            v389 = NativeSupport.raw(a1, 3, Class.class, 0);
            v388 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_425;
            }
            NativeSupport.raw(a1, v389, 0, MethodHandles.Lookup.class);
            v388 = env;
            if (String.class == 0) {
                // goto LABEL_425;
            }
            NativeSupport.raw(a1, v389, 1, String.class);
            v388 = env;
            if (MethodType.class == 0) {
                // goto LABEL_425;
            }
            NativeSupport.raw(a1, v389, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_431;
            }
            v396 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            // goto LABEL_431;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_431;
            }
            v398 = env;
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v806 = NativeSupport.raw(a1, "a");
            v824 = v386.findStatic();
            // goto LABEL_431;
            v388 = env;
            if (Class.class == 0) {
                // goto LABEL_425;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0, v806, v396, MethodHandles.Lookup.class);
            v388 = env;
            if (Object.class == 0) {
                // goto LABEL_425;
            }
            NativeSupport.raw(a1, v402, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_431;
            }
            v407 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_433;
            }
            v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v402[1] = v409;
            v402[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_431;
            }
            v412 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            v388 = env;
            if (Object.class == 0) {
                // goto LABEL_425;
            }
            v414 = NativeSupport.raw(a1, 3, Object.class, 0, v402);
            v414[0] = v386;
            v414[1] = "\u00e6";
            v414[2] = v412;
            if (InternalUtil.class == 0) {
                // goto LABEL_431;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_431;
            }
            v823 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_431;
            }
            v823 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            v420 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88005, v420);
        }
        v422 = env;
        if (Object.class == 0) {
            // goto LABEL_426;
        }
        v423 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
        v423[0] = v384;
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_427;
        }
        v429 = Long.valueOf();
        v423[1] = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        v430 = Long.valueOf();
        v423[2] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        // label LABEL_427:
        v518 = NativeSupport.exceptionOccurred();
        // label LABEL_428:
        v521 = env;
        if ((NativeSupport.raw(a1, v518, Pl.class)) == 0) {
            v523 = env;
            // label LABEL_514:
            v623 = NativeSupport.raw(a1, v518, Pl.class);
            // goto LABEL_629;
        }
        // label LABEL_436:
        if (((int)(NativeSupport.raw(88013, v823))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_625;
            }
            if (lookup == 0) {
                // goto LABEL_625;
            }
            v531 = Object.lookup();
            // goto LABEL_625;
            v533 = env;
            if (Class.class == 0) {
                // goto LABEL_573;
            }
            v534 = NativeSupport.raw(a1, 3, Class.class, 0);
            v533 = env;
            // label LABEL_573:
            v620 = NativeSupport.raw(a1);
            // goto LABEL_627;
            NativeSupport.raw(a1, v534, 2, v537);
            if (methodType == 0) {
                // goto LABEL_625;
            }
            v541 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            // goto LABEL_625;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_625;
            }
            v543 = env;
            if (self.findStatic == 0) {
                v620 = NativeSupport.raw(a1);
                // goto LABEL_627;
            }
            v813 = NativeSupport.raw(a1, "a");
            v826 = v531.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            if (Pl.class == 0) {
                v621 = NativeSupport.exceptionOccurred();
                // label LABEL_669:
                v786 = env;
                // label LABEL_672:
                NativeSupport.raw(a1, v621);
                return false;
            }
            v549 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v550 = NativeSupport.raw(a1, 3, Class.class, 0, v813, v541, MethodHandles.Lookup.class);
            v549 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v550, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_464;
            }
            v555 = env;
            if (Long.TYPE == 0) {
                v568 = NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            v557 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v550[1] = v557;
            v550[2] = Long.TYPE;
            // label LABEL_464:
            v568 = NativeSupport.exceptionOccurred();
            // label LABEL_513:
            v523 = env;
            // goto LABEL_514;
            v549 = env;
            if (Object.class == 0) {
                // label LABEL_512:
                v568 = NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            v562 = NativeSupport.raw(a1, 3, Object.class, 0, v550);
            v562[0] = v531;
            v562[1] = "W";
            v562[2] = v560;
            if (InternalUtil.class == 0) {
                // goto LABEL_464;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_464;
            }
            v823 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_464;
            }
            v823 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v624 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88013, v624);
        }
        v533 = env;
        v626 = NativeSupport.raw(a1, 3, Object.class, 0);
        v626[0] = v518;
        v632 = Long.valueOf();
        v626[1] = v632;
        v633 = Long.valueOf();
        v626[2] = v633;
        v637 = InternalUtil.invokeSpread();
        v639 = env;
        if (NativeSupport.hasException()) {
            v620 = NativeSupport.raw(a1);
            // goto LABEL_627;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v637 != 0) {
                Throw(v637);
            } else {
                v740 = env;
                if (NullPointerException.class == 0) {
                    v620 = NativeSupport.raw(a1);
                    // label LABEL_627:
                    v693 = env;
                    v623 = NativeSupport.raw(a1, v620, Pl.class);
                    // label LABEL_629:
                    if (v623 != 0) {
                        // goto LABEL_630;
                    }
                    // goto LABEL_671;
                    // label LABEL_670:
                    NativeSupport.raw(a1);
                    // goto LABEL_671;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_625:
        v620 = NativeSupport.exceptionOccurred();
        // goto LABEL_627;
        // goto LABEL_573;
        // label LABEL_465:
        NativeSupport.raw(a1);
        // goto LABEL_671;
        v824 = v432.method();
        v435 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_396:
            v483 = NativeSupport.raw(a1);
            // goto LABEL_434;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_431;
        }
        if (((int)(NativeSupport.raw(88010, v823))) != 0) {
            // label LABEL_386:
            v422 = env;
            v470 = NativeSupport.raw(a1, 2, Object.class, 0, v423);
            v476 = Long.valueOf();
            v470[0] = v476;
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            v477 = Long.valueOf();
            v470[1] = v477;
            if (NativeSupport.hasException()) {
                // goto LABEL_431;
            }
            v481 = InternalUtil.invokeSpread();
            v435 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_396;
            }
            v527 = NativeSupport.raw(a1);
            v407 = env;
            if (v527 != 0) {
                // goto LABEL_433;
            }
            if ((NativeSupport.raw(a1, v824, v481)) == 0) {
                return false;
            }
            // label LABEL_467:
            if (((int)(NativeSupport.raw(88018, v823))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_571;
                }
                if (lookup == 0) {
                    // goto LABEL_571;
                }
                v570 = Object.lookup();
                // goto LABEL_571;
                v572 = env;
                if (Class.class == 0) {
                    // goto LABEL_572;
                }
                v573 = NativeSupport.raw(a1, 3, Class.class, 0);
                v572 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_572;
                }
                NativeSupport.raw(a1, v573, 0, MethodHandles.Lookup.class);
                v572 = env;
                if (String.class == 0) {
                    // goto LABEL_572;
                }
                NativeSupport.raw(a1, v573, 1, String.class);
                v572 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_572;
                }
                NativeSupport.raw(a1, v573, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_571;
                }
                v580 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_571;
                }
                // goto LABEL_571;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_571;
                }
                v582 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_577;
                }
                v814 = NativeSupport.raw(a1, "a");
                v824 = v570.findStatic();
                // goto LABEL_571;
                v572 = env;
                if (Class.class == 0) {
                    // goto LABEL_572;
                }
                v586 = NativeSupport.raw(a1, 3, Class.class, 0, v814, v580, MethodHandles.Lookup.class);
                v572 = env;
                if (Object.class == 0) {
                    // goto LABEL_572;
                }
                NativeSupport.raw(a1, v586, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_571;
                }
                v591 = env;
                v593 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v586[1] = v593;
                v586[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_571;
                }
                v596 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_571;
                }
                v572 = env;
                if (Object.class == 0) {
                    // goto LABEL_572;
                }
                v598 = NativeSupport.raw(a1, 3, Object.class, 0, v586);
                v598[0] = v570;
                v598[1] = "\u00e6";
                v598[2] = v596;
                if (InternalUtil.class == 0) {
                    // goto LABEL_571;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_571;
                }
                v823 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_571;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_571;
                }
                v823 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_571;
                }
                v604 = NewGlobalRef(v823);
                v823 = sub_46EF4360ED20(a1, 88018, v604);
            }
            v572 = env;
            if (Object.class == 0) {
                // goto LABEL_572;
            }
            v606 = NativeSupport.raw(a1, 3, Object.class, 0);
            v606[0] = v826;
            if (Long.class == 0) {
                // goto LABEL_571;
            }
            if (Long.class == 0) {
                // goto LABEL_571;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_571;
            }
            v612 = Long.valueOf();
            v606[1] = v612;
            if (NativeSupport.hasException()) {
                // goto LABEL_571;
            }
            v613 = Long.valueOf();
            v606[2] = v613;
            if (NativeSupport.hasException()) {
                // goto LABEL_571;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_571;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_571;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_571;
            }
            v826 = InternalUtil.invokeSpread();
            v618 = env;
            if (NativeSupport.hasException()) {
                v619 = NativeSupport.raw(a1);
                // goto LABEL_579;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_571;
            }
            if (((int)(NativeSupport.raw(88021, v823))) != 0) {
                // label LABEL_558:
                v572 = env;
                v679 = NativeSupport.raw(a1, 4, Object.class, 0, v606);
                v679[0] = v826;
                v679[1] = arg3;
                v685 = Long.valueOf();
                v679[2] = v685;
                v686 = Long.valueOf();
                v679[3] = v686;
                v690 = InternalUtil.invokeSpread();
                v690.booleanValue();
                return false;
                // goto LABEL_571;
                // goto LABEL_572;
            }
            // label LABEL_571:
            v619 = NativeSupport.exceptionOccurred();
            // goto LABEL_579;
            v572 = env;
            if (Class.class == 0) {
                // goto LABEL_572;
            }
            v643 = NativeSupport.raw(a1, 3, Class.class, 0);
            v572 = env;
            // label LABEL_572:
            v619 = NativeSupport.raw(a1);
            // goto LABEL_579;
            NativeSupport.raw(a1, v643, 2, v646);
            if (methodType == 0) {
                // goto LABEL_571;
            }
            v650 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_571;
            }
            // goto LABEL_571;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_571;
            }
            v582 = env;
            NativeSupport.raw(a1, "a");
            v824 = v641.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_571;
            }
            if (Boolean.class == 0) {
                // goto LABEL_571;
            }
            v591 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v572 = env;
            if (Class.class == 0) {
                // goto LABEL_572;
            }
            v658 = NativeSupport.raw(a1, 4, Class.class, 0);
            v572 = env;
            if (Object.class == 0) {
                // goto LABEL_572;
            }
            NativeSupport.raw(a1, v658, 0, Object.class);
            v658[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_571;
            }
            v591 = env;
            v665 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v658[2] = v665;
            v658[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_571;
            }
            v668 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_571;
            }
            v572 = env;
            v670 = NativeSupport.raw(a1, 3, Object.class, 0, v658, v650);
            v670[0] = v641;
            v670[1] = "\u00e6";
            v670[2] = v668;
            v823 = InternalUtil.invokeMethodHandle();
            v823 = InternalUtil.spreadOf();
            v676 = NewGlobalRef(v823);
            v823 = sub_46EF4360ED20(a1, 88021, v676);
            // goto LABEL_558;
            // goto LABEL_571;
            // goto LABEL_572;
            // goto LABEL_578;
            // label LABEL_577:
            v619 = NativeSupport.raw(a1);
            // goto LABEL_579;
            // label LABEL_431:
            v483 = NativeSupport.exceptionOccurred();
            // goto LABEL_434;
            // goto LABEL_427;
            // label LABEL_426:
            v518 = NativeSupport.raw(a1);
            // goto LABEL_428;
        }
        if (Object.class == 0) {
            // goto LABEL_431;
        }
        if (lookup == 0) {
            // goto LABEL_431;
        }
        v438 = Object.lookup();
        // goto LABEL_431;
        v388 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v440 = NativeSupport.raw(a1, 3, Class.class, 0);
        v388 = env;
        // label LABEL_425:
        v483 = NativeSupport.raw(a1);
        // goto LABEL_434;
        NativeSupport.raw(a1, v440, 2, v443);
        if (methodType == 0) {
            // goto LABEL_431;
        }
        v447 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        // goto LABEL_431;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_431;
        }
        v398 = env;
        v809 = NativeSupport.raw(a1, "a");
        v825 = v438.findStatic();
        // goto LABEL_431;
        v388 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v452 = NativeSupport.raw(a1, 2, Class.class, 0, v809, v447, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_431;
        }
        v407 = env;
        v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v452[0] = v457;
        v452[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_431;
        }
        v460 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        v388 = env;
        v462 = NativeSupport.raw(a1, 3, Object.class, 0, v452);
        v462[0] = v438;
        v462[1] = "\u00a5";
        v462[2] = v460;
        if (InternalUtil.class == 0) {
            // goto LABEL_431;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_431;
        }
        v823 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_431;
        }
        v823 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_431;
        }
        v468 = NewGlobalRef(v823);
        v823 = sub_46EF4360ED20(a1, 88010, v468);
        // goto LABEL_386;
        // goto LABEL_425;
        // label LABEL_433:
        v483 = NativeSupport.raw(a1);
        // label LABEL_434:
        v521 = env;
        if ((NativeSupport.raw(a1, v483, Pl.class)) == 0) {
            if ((v483 instanceof Pl) != 0) {
                // label LABEL_630:
                if (((int)(NativeSupport.raw(88017, v823))) == 0) {
                    v743 = Object.lookup();
                    return false;
                    v745 = new Class[3];
                    v745[0] = MethodHandles.Lookup.class;
                    v745[1] = String.class;
                    v745[2] = MethodType.class;
                    v752 = MethodType.methodType();
                    return false;
                    v826 = v743.findStatic();
                    return false;
                    v757 = new Class[3];
                    v757[0] = Object.class;
                    v757[1] = Long.TYPE;
                    v757[2] = Long.TYPE;
                    v766 = MethodType.methodType();
                    v768 = new Object[3];
                    v768[0] = v743;
                    v768[1] = "W";
                    v768[2] = v766;
                    v823 = InternalUtil.invokeMethodHandle();
                    v823 = InternalUtil.spreadOf();
                    v774 = NewGlobalRef(v823);
                    v823 = sub_46EF4360ED20(a1, 88017, v774);
                }
                v776 = new Object[3];
                v776[0] = v483;
                v781 = Long.valueOf();
                v776[1] = v781;
                v782 = Long.valueOf();
                v776[2] = v782;
                v621 = InternalUtil.invokeSpread();
                if (v621 != 0) {
                    // goto LABEL_669;
                }
                // label LABEL_621:
                return false;
            }
            // label LABEL_671:
            v786 = env;
            // goto LABEL_672;
        }
        // goto LABEL_436;
        // goto LABEL_465;
        // label LABEL_424:
        v483 = NativeSupport.raw(a1);
        // goto LABEL_434;
    }

    // native EA: 0x46ef37999410  (([Ljava/lang/Object;)La/mz;)
    // lift confidence: low
    private static mz u(Object[] arg0) {
            long v5;
            byte v12;
            long v15;
            long v21;
            double v22;
            long v25;
            long v30;
            long v31;
            long v35;
            int v37;
            long v39;
            long v44;
            long v45;
            long v49;
            int v51;
            long v53;
            long v59;
            long v60;
            long v64;
            int v66;
            long v72;
            long v74;
            long v77;
            long v82;
            long v91;
            long v94;
            long v102;
            long v104;
            long v110;
            long v113;
            long v116;
            long v121;
            long v127;
            long v130;
            long v139;
            long v141;
            long v145;
            long v148;
            long v151;
            long v156;
            long v162;
            long v165;
            long v174;
            long v176;
            long v180;
            long v187;
            long v189;
            long v190;
            double v195;
            double v196;
            double v197;

        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_60;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        if ((v5 instanceof wX) == 0) {
            // label LABEL_8:
            // goto LABEL_60;
        }
        v195 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_59;
        }
        v15 = arg0[1].longValue();
        v21 = new mz();
        if (v21 != 0) {
            v22 = v15 ^ CNQ.a;
            v196 = 1.2034526175932606e178;
            if (((int)(NativeSupport.raw(88007, v187))) == 0) {
                v72 = Object.lookup();
                return null;
                v74 = new Class[3];
                v77 = env;
                NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v82 = MethodType.methodType();
                v72.findStatic();
                v91 = new Class[3];
                v94 = env;
                NativeSupport.raw(a1, v91, 0, Object.class);
                v91[1] = Long.TYPE;
                v91[2] = Long.TYPE;
                v102 = MethodType.methodType();
                v104 = new Object[3];
                v104[0] = v72;
                v104[1] = "\u00e6";
                v104[2] = v102;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v110 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 88007, v110);
            }
            v25 = new Object[3];
            v25[0] = v5;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.intValue();
            v195 = ((double)v37) + 0.5;
            v197 = 1.3739300908349927e178;
            if (((int)(NativeSupport.raw(88008, v187))) == 0) {
                v190 = Object.lookup();
                return null;
                v113 = new Class[3];
                v116 = env;
                NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
                v113[1] = String.class;
                v113[2] = MethodType.class;
                v121 = MethodType.methodType();
                return null;
                v189 = v190.findStatic();
                v127 = new Class[3];
                v130 = env;
                NativeSupport.raw(a1, v127, 0, Object.class);
                v127[1] = Long.TYPE;
                v127[2] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v190;
                v141[1] = "\u00e6";
                v141[2] = v139;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 88008, v145);
            }
            v39 = new Object[3];
            v39[0] = v5;
            v44 = Long.valueOf();
            v39[1] = v44;
            v45 = Long.valueOf();
            v39[2] = v45;
            v49 = InternalUtil.invokeSpread();
            v51 = v49.intValue();
            v196 = ((double)v51) + 0.8888888888888888;
            if (((int)(NativeSupport.raw(88011, v187))) == 0) {
                v190 = Object.lookup();
                return null;
                v148 = new Class[3];
                v151 = env;
                NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
                v148[1] = String.class;
                v148[2] = MethodType.class;
                v156 = MethodType.methodType();
                return null;
                v189 = v190.findStatic();
                v162 = new Class[3];
                v165 = env;
                NativeSupport.raw(a1, v162, 0, Object.class);
                v162[1] = Long.TYPE;
                v162[2] = Long.TYPE;
                v174 = MethodType.methodType();
                v176 = new Object[3];
                v176[0] = v190;
                v176[1] = "\u00e6";
                v176[2] = v174;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 88011, v180);
            }
            v53 = new Object[3];
            v53[0] = v5;
            v59 = Long.valueOf();
            v53[1] = v59;
            v60 = Long.valueOf();
            v53[2] = v60;
            v64 = InternalUtil.invokeSpread();
            v66 = v64.intValue();
            v197 = ((double)v66) + 0.5;
            super.<init>(v195);
        }
    }

    public static boolean F(CEs arg0, mz arg1, lz arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean V(bf arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3799b460  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3799b470  ((JJ)I)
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
        if (CNQ.class == 0) {
            // goto LABEL_138;
        }
        if (CNQ.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNQ.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNQ.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNQ.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CNQ.class == 0) {
            // goto LABEL_138;
        }
        if (CNQ.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNQ.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNQ.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNQ.b[0] != 0) && ((CNQ.b[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNQ.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNQ.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNQ.b[0].toCharArray();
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
                        if (CNQ.class == 0) {
                            break;
                        }
                        if (CNQ.c == 0) {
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
                        if (CNQ.c == 0) {
                            // goto LABEL_135;
                        }
                        CNQ.c[(int)v6] = v50;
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

    // native EA: 0x46ef3799c330  (()V)
    // lift confidence: low
    private static void a() {
            long v36;
            long v38;
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v83;
            long v85;
            long v86;
            long v88;
            long v89;
            long v91;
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
            long v312;
            Object[] v389 = new Object[4];
            Object[] v392 = new Object[4];
            Object[] v394 = new Object[4];
            Object[] v396 = new Object[5];
            Object[] v399 = new Object[5];
            Object[] v402 = new Object[5];
            Object[] v405 = new Object[5];
            Object[] v408 = new Object[5];
            Object[] v421 = new Object[8];
            Object[] v444 = new Object[8];
            Object[] v447 = new Object[8];
            Object[] v450 = new Object[4];
            Object[] v451 = new Object[4];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[6];
            Object[] v454 = new Object[6];
            Object[] v455 = new Object[6];
            Object[] v456 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[16];
            Object[] v472 = new Object[11];
            Object[] v474 = new Object[8];
            Object[] v475 = new Object[14];
            Object[] v477 = new Object[19];
            Object[] v480 = new Object[10];
            Object[] v481 = new Object[19];

        if (((int)(NativeSupport.raw(88029, v312))) != 0) {
            if (CNQ.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(&0x15007B00090011);
            v312 = v40.intern();
            v42 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(env, 88029, v42);
            if (CNQ.b != 0) {
                // label LABEL_7:
                CNQ.b[0] = v312;
                if (((int)(NativeSupport.raw(88031, v311))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x44006F004F0072);
                    v311 = v44.intern();
                    v46 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(env, 88031, v46);
                }
                CNQ.b[1] = v311;
                if (((int)(NativeSupport.raw(88032, v310))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x410035005F0045);
                    v310 = v47.intern();
                    v49 = NewGlobalRef(v310);
                    v310 = sub_46EF4360ED20(env, 88032, v49);
                }
                CNQ.b[2] = v310;
                if (((int)(NativeSupport.raw(88033, v309))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x3A0026005E0065);
                    v309 = v50.intern();
                    v52 = NewGlobalRef(v309);
                    v309 = sub_46EF4360ED20(env, 88033, v52);
                }
                CNQ.b[3] = v309;
                if (((int)(NativeSupport.raw(88034, v308))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x34005D007B006E);
                    v308 = v53.intern();
                    v55 = NewGlobalRef(v308);
                    v308 = sub_46EF4360ED20(env, 88034, v55);
                }
                CNQ.b[4] = v308;
                if (((int)(NativeSupport.raw(88035, v307))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x1F006B0004007F);
                    v307 = v56.intern();
                    v58 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(env, 88035, v58);
                }
                CNQ.b[5] = v307;
                if (((int)(NativeSupport.raw(88036, v306))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x50003300100006);
                    v306 = v59.intern();
                    v61 = NewGlobalRef(v306);
                    v306 = sub_46EF4360ED20(env, 88036, v61);
                }
                CNQ.b[6] = v306;
                if (((int)(NativeSupport.raw(88037, v305))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0xE0044000D000B);
                    v305 = v62.intern();
                    v64 = NewGlobalRef(v305);
                    v305 = sub_46EF4360ED20(env, 88037, v64);
                }
                CNQ.b[7] = v305;
                if (((int)(NativeSupport.raw(88038, v304))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x39001A00540079);
                    v304 = v65.intern();
                    v67 = NewGlobalRef(v304);
                    v304 = sub_46EF4360ED20(env, 88038, v67);
                }
                CNQ.b[8] = v304;
                if (((int)(NativeSupport.raw(88040, v303))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x1F00120048002E);
                    v303 = v68.intern();
                    v70 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(env, 88040, v70);
                }
                CNQ.b[9] = v303;
                CNQ.b[10] = Double.TYPE;
                if (((int)(NativeSupport.raw(88041, v302))) != 0) {
                    if (CNQ.c != 0) {
                        // label LABEL_44:
                        CNQ.c[10] = v302;
                        if (((int)(NativeSupport.raw(88042, v301))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x5E003900170035);
                            v301 = v74.intern();
                            v76 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(env, 88042, v76);
                        }
                        CNQ.b[11] = v301;
                        if (((int)(NativeSupport.raw(88043, v300))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x49005E000D0011);
                            v300 = v77.intern();
                            v79 = NewGlobalRef(v300);
                            v300 = sub_46EF4360ED20(env, 88043, v79);
                        }
                        CNQ.b[12] = v300;
                        if (((int)(NativeSupport.raw(88044, v299))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(stack);
                            v299 = v80.intern();
                            v82 = NewGlobalRef(v299);
                            v299 = sub_46EF4360ED20(env, 88044, v82);
                        }
                        CNQ.b[13] = v299;
                        if (((int)(NativeSupport.raw(88046, v298))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&0x2A0061006A002E);
                            v298 = v83.intern();
                            v85 = NewGlobalRef(v298);
                            v298 = sub_46EF4360ED20(env, 88046, v85);
                        }
                        CNQ.b[14] = v298;
                        if (((int)(NativeSupport.raw(88047, v297))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v297 = v86.intern();
                            v88 = NewGlobalRef(v297);
                            v297 = sub_46EF4360ED20(env, 88047, v88);
                        }
                        CNQ.b[15] = v297;
                        CNQ.b[16] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(88049, v296))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v296 = v36.intern();
                            v38 = NewGlobalRef(v296);
                            v296 = sub_46EF4360ED20(env, 88049, v38);
                        }
                        if (CNQ.c != 0) {
                            CNQ.c[16] = v296;
                            if (((int)(NativeSupport.raw(88051, v295))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x2B006700530048);
                                v295 = v89.intern();
                                v91 = NewGlobalRef(v295);
                                v295 = sub_46EF4360ED20(env, 88051, v91);
                            }
                            CNQ.b[17] = v295;
                            CNQ.b[18] = Integer.TYPE;
                            if (((int)(NativeSupport.raw(88053, v294))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v100 = NativeSupport.newString(stack);
                                v294 = v100.intern();
                                v102 = NewGlobalRef(v294);
                                v294 = sub_46EF4360ED20(env, 88053, v102);
                            }
                            if (CNQ.c != 0) {
                                CNQ.c[18] = v294;
                                if (((int)(NativeSupport.raw(88055, v293))) != 0) {
                                } else {
                                    __rdtsc();
                                    v104 = NativeSupport.newString(&0x78001D001E002E);
                                    v293 = v104.intern();
                                    v106 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 88055, v106);
                                }
                                CNQ.b[19] = v293;
                                if (((int)(NativeSupport.raw(88056, v292))) != 0) {
                                } else {
                                    __rdtsc();
                                    v108 = NativeSupport.newString(&0x2F0038006D0067);
                                    v292 = v108.intern();
                                    v110 = NewGlobalRef(v292);
                                    v292 = sub_46EF4360ED20(env, 88056, v110);
                                }
                                CNQ.b[20] = v292;
                                if (((int)(NativeSupport.raw(88058, v291))) != 0) {
                                } else {
                                    __rdtsc();
                                    v112 = NativeSupport.newString(&0x7D00320027006A);
                                    v291 = v112.intern();
                                    v114 = NewGlobalRef(v291);
                                    v291 = sub_46EF4360ED20(env, 88058, v114);
                                }
                                CNQ.b[21] = v291;
                                if (((int)(NativeSupport.raw(88059, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v116 = NativeSupport.newString(stack);
                                    v290 = v116.intern();
                                    v118 = NewGlobalRef(v290);
                                    v290 = sub_46EF4360ED20(env, 88059, v118);
                                }
                                CNQ.b[22] = v290;
                                if (((int)(NativeSupport.raw(88060, v289))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v120 = NativeSupport.newString(stack);
                                    v289 = v120.intern();
                                    v122 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 88060, v122);
                                }
                                CNQ.b[23] = v289;
                                if (((int)(NativeSupport.raw(88061, v288))) != 0) {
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
                                    v124 = NativeSupport.newString(stack);
                                    v288 = v124.intern();
                                    v126 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 88061, v126);
                                }
                                CNQ.b[24] = v288;
                                if (((int)(NativeSupport.raw(88063, v287))) != 0) {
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
                                    v128 = NativeSupport.newString(stack);
                                    v287 = v128.intern();
                                    v130 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 88063, v130);
                                }
                                CNQ.b[25] = v287;
                                if (((int)(NativeSupport.raw(88065, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v132 = NativeSupport.newString(stack);
                                    v286 = v132.intern();
                                    v134 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 88065, v134);
                                }
                                CNQ.b[26] = v286;
                                if (((int)(NativeSupport.raw(88067, v285))) != 0) {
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
                                    v136 = NativeSupport.newString(stack);
                                    v285 = v136.intern();
                                    v138 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 88067, v138);
                                }
                                CNQ.b[27] = v285;
                                if (((int)(NativeSupport.raw(88069, v284))) != 0) {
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
                                    v284 = v140.intern();
                                    v142 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 88069, v142);
                                }
                                CNQ.b[28] = v284;
                                if (((int)(NativeSupport.raw(88071, v283))) != 0) {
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
                                    v144 = NativeSupport.newString(&0x1003A001C005E);
                                    v283 = v144.intern();
                                    v146 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 88071, v146);
                                }
                                CNQ.b[29] = v283;
                                if (((int)(NativeSupport.raw(88072, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v148 = NativeSupport.newString(stack);
                                    v282 = v148.intern();
                                    v150 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 88072, v150);
                                }
                                CNQ.b[30] = v282;
                                if (((int)(NativeSupport.raw(88073, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v281 = v152.intern();
                                    v154 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 88073, v154);
                                }
                                CNQ.b[31] = v281;
                                if (((int)(NativeSupport.raw(88074, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v280 = v156.intern();
                                    v158 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 88074, v158);
                                }
                                CNQ.b[32] = v280;
                                if (((int)(NativeSupport.raw(88075, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v160 = NativeSupport.newString(stack);
                                    v279 = v160.intern();
                                    v162 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 88075, v162);
                                }
                                CNQ.b[33] = v279;
                                if (((int)(NativeSupport.raw(88077, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v164 = NativeSupport.newString(stack);
                                    v278 = v164.intern();
                                    v166 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 88077, v166);
                                }
                                CNQ.b[34] = v278;
                                if (((int)(NativeSupport.raw(88078, v277))) != 0) {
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
                                    v168 = NativeSupport.newString(&0x200036003A0065);
                                    v277 = v168.intern();
                                    v170 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 88078, v170);
                                }
                                CNQ.b[35] = v277;
                                if (((int)(NativeSupport.raw(88079, v276))) != 0) {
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
                                    v172 = NativeSupport.newString(stack);
                                    v276 = v172.intern();
                                    v174 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 88079, v174);
                                }
                                CNQ.b[36] = v276;
                                if (((int)(NativeSupport.raw(88080, v275))) != 0) {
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
                                    v176 = NativeSupport.newString(stack);
                                    v275 = v176.intern();
                                    v178 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 88080, v178);
                                }
                                CNQ.b[37] = v275;
                                if (((int)(NativeSupport.raw(88081, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v180 = NativeSupport.newString(stack);
                                    v274 = v180.intern();
                                    v182 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 88081, v182);
                                }
                                CNQ.b[38] = v274;
                                if (((int)(NativeSupport.raw(88082, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v273 = v184.intern();
                                    v186 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 88082, v186);
                                }
                                CNQ.b[39] = v273;
                                if (((int)(NativeSupport.raw(88083, v272))) != 0) {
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
                                    v188 = NativeSupport.newString(&0xD006F004A0049);
                                    v272 = v188.intern();
                                    v190 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 88083, v190);
                                }
                                CNQ.b[40] = v272;
                                if (((int)(NativeSupport.raw(88084, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v192 = NativeSupport.newString(stack);
                                    v271 = v192.intern();
                                    v194 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 88084, v194);
                                }
                                CNQ.b[41] = v271;
                                if (((int)(NativeSupport.raw(88086, v270))) != 0) {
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
                                    v196 = NativeSupport.newString(stack);
                                    v270 = v196.intern();
                                    v198 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 88086, v198);
                                }
                                CNQ.b[42] = v270;
                                if (((int)(NativeSupport.raw(88089, v269))) != 0) {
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
                                    v200 = NativeSupport.newString(stack);
                                    v269 = v200.intern();
                                    v202 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 88089, v202);
                                }
                                CNQ.b[43] = v269;
                                if (((int)(NativeSupport.raw(88092, v268))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v204 = NativeSupport.newString(stack);
                                    v268 = v204.intern();
                                    v206 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 88092, v206);
                                }
                                CNQ.b[44] = v268;
                                if (((int)(NativeSupport.raw(88093, v267))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v208 = NativeSupport.newString(stack);
                                    v267 = v208.intern();
                                    v210 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 88093, v210);
                                }
                                CNQ.b[45] = v267;
                                if (((int)(NativeSupport.raw(88094, v266))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v212 = NativeSupport.newString(stack);
                                    v266 = v212.intern();
                                    v214 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 88094, v214);
                                }
                                CNQ.b[46] = v266;
                                if (((int)(NativeSupport.raw(88095, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v216 = NativeSupport.newString(stack);
                                    v265 = v216.intern();
                                    v218 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 88095, v218);
                                }
                                CNQ.b[47] = v265;
                                if (((int)(NativeSupport.raw(88099, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v220 = NativeSupport.newString(stack);
                                    v264 = v220.intern();
                                    v222 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 88099, v222);
                                }
                                CNQ.b[48] = v264;
                                if (((int)(NativeSupport.raw(88101, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v224 = NativeSupport.newString(stack);
                                    v263 = v224.intern();
                                    v226 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 88101, v226);
                                }
                                CNQ.b[49] = v263;
                                if (((int)(NativeSupport.raw(88102, v262))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v228 = NativeSupport.newString(stack);
                                    v262 = v228.intern();
                                    v230 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 88102, v230);
                                }
                                CNQ.b[50] = v262;
                                if (((int)(NativeSupport.raw(88103, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v232 = NativeSupport.newString(stack);
                                    v261 = v232.intern();
                                    v234 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 88103, v234);
                                }
                                CNQ.b[51] = v261;
                                if (((int)(NativeSupport.raw(88104, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v236 = NativeSupport.newString(stack);
                                    v260 = v236.intern();
                                    v238 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 88104, v238);
                                }
                                CNQ.b[52] = v260;
                                if (((int)(NativeSupport.raw(88105, v259))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v240 = NativeSupport.newString(stack);
                                    v259 = v240.intern();
                                    v242 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 88105, v242);
                                }
                                CNQ.b[53] = v259;
                                if (((int)(NativeSupport.raw(88106, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v244 = NativeSupport.newString(stack);
                                    v258 = v244.intern();
                                    v246 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 88106, v246);
                                }
                                CNQ.b[54] = v258;
                                if (((int)(NativeSupport.raw(88107, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v248 = NativeSupport.newString(stack);
                                    v257 = v248.intern();
                                    v250 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 88107, v250);
                                }
                                CNQ.b[55] = v257;
                                if (((int)(NativeSupport.raw(88108, v256))) != 0) {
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
                                    v252 = NativeSupport.newString(stack);
                                    v256 = v252.intern();
                                    v254 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 88108, v254);
                                }
                                CNQ.b[56] = v256;
                                return;
                            }
        }
                        // label LABEL_168:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v302 = v71.intern();
                    v73 = NewGlobalRef(v302);
                    v302 = sub_46EF4360ED20(env, 88041, v73);
                    if (CNQ.c != 0) {
                        // goto LABEL_44;
                    }
                }
                // goto LABEL_168;
            }
        }
        // goto LABEL_168;
    }

    // native EA: 0x46ef379a24c0  ((JJ)Ljava/lang/Class;)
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

        v53 = CNQ.a(arg0);
        v54 = v53;
        if (CNQ.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNQ.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNQ.b[0] == 0) || (v15 = CNQ.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNQ.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNQ.class == 0) {
            // goto LABEL_41;
        }
        if (CNQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNQ.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNQ.class, CNQ.c);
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
        if (CNQ.class == 0) {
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
        if (CNQ.class == 0) {
            // goto LABEL_41;
        }
        if (CNQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNQ.class, CNQ.b);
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

    // native EA: 0x46ef379a2ca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef379a3120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNQ.a(arg0);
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
                if (CNQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CNQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNQ.b(v30);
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

    // native EA: 0x46ef379a3500  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNQ.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNQ.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNQ.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.b[0] != 0) {
            v16 = CNQ.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNQ.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNQ.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNQ.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNQ.c[0] != 0) {
                        v150 = CNQ.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNQ.c[0] != 0) {
                            v150 = CNQ.c[0].substring(v151);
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
                            if (CNQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNQ.b(v150);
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
                            if (CNQ.c[0] != 0) {
                                v150 = CNQ.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNQ.c[0] != 0) {
                                    v150 = CNQ.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNQ.c[0] != 0) {
                                        v150 = CNQ.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNQ.b == 0) {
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
                                                if (CNQ.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNQ.b[(int)v151] = v124;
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
                                                        if (CNQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNQ.b(v150);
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
                                            if (CNQ.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNQ.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88052, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88052, v94);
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
                                                if (((int)(NativeSupport.raw(88054, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88054, v148);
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
                                            if (CNQ.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNQ.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNQ.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNQ.b(&0x3E15E6F10C6E9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNQ.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNQ.class == 0) {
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
        v108 = CNQ.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNQ.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNQ.b[0].getKey();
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

    // native EA: 0x46ef379a5510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef379a5c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNQ.a(arg0);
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
                if (CNQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CNQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNQ.b(v37);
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

    // native EA: 0x46ef379a60f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNQ.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNQ.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNQ.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNQ.b[0] == 0) || (v16 = CNQ.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNQ.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNQ.b[0] != 0) {
                v315 = CNQ.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        if (CNQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNQ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (CNQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CNQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNQ.b(v315);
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
        if (CNQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNQ.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88076, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88076, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CNQ.b(&0x3E15E6F10C6E9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (CNQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNQ.b(v315);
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
                        if (CNQ.b == 0) {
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
                        if (CNQ.b == 0) {
                            // goto LABEL_289;
                        }
                        CNQ.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88085, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88085, v172);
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
                        if (((int)(NativeSupport.raw(88091, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88091, v197);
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
                        if (CNQ.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNQ.b[0].getName();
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
                        if (CNQ.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNQ.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(88097, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88097, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (CNQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNQ.b(&0x3E15E6F10C6E9);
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
            if (CNQ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef379a9610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v15;
            long v19;
            long v20;
            long v24;
            long v27;
            long v34;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v53;
            long v66;
            byte v70;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v105;
            long v108;
            long v110;
            long v111;
            long v113;
            long v119;
            long v123;
            long v129;
            long v133;
            long v138;
            long v139;
            long v140;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;

        v139 = 0;
        v138 = arg2.charAt(v139);
        if (((int)v138) <= 201) {
            if ((((int)v138) != 66) && (((int)v138) != 165)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 202)) {
            // label LABEL_11:
            if (CNQ.class == 0) {
                // goto LABEL_22;
            }
            if (CNQ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CNQ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CNQ.class, CNQ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CNQ.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CNQ.class, CNQ.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CNQ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CNQ.class, CNQ.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            if (v138 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_17;
                // label LABEL_200:
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_198;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_17;
            }
            v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v53 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_17;
                }
                if (self.getValue == 0) {
                    // goto LABEL_17;
                }
                if (v138 == 0) {
                    // goto LABEL_197;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_17;
                }
                if (Class.class == 0) {
                    // goto LABEL_17;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_17;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_17;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getType();
                    switch (v138) {
                        case 66:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 165:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 245:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        default:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                    }
                    v138 = arg0.findStaticSetter(v138);
                    // goto LABEL_179;
                    // goto LABEL_17;
                    // goto LABEL_197;
                    // label LABEL_17:
                    v20 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v27 = env;
                    if (Exception.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_227:
                    v105 = env;
                    // label LABEL_228:
                    NativeSupport.raw(a1, v20);
                    return null;
                }
        }
            // goto LABEL_198;
        }
        // label LABEL_18:
        if (CNQ.class == 0) {
            // goto LABEL_22;
        }
        if (CNQ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CNQ.class, CNQ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CNQ.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CNQ.class, CNQ.b);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v46 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v27 = env;
            if (Exception.class == 0) {
                // goto LABEL_226;
            }
            if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                // goto LABEL_27;
            }
            // goto LABEL_227;
        }
        v66 = env;
        if (CNQ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CNQ.class, CNQ.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v46 != 0) {
            if ((((int)v139) >= v46.length) || (((int)v139) < 0)) {
                // goto LABEL_220;
            }
            v138 = v46[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_51;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getValue == 0) {
                    // goto LABEL_51;
                }
                if (v138 == 0) {
                    // goto LABEL_219;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (Class.class == 0) {
                    // goto LABEL_51;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_51;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_51;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_51;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (v138 == 87) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 230) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_51;
                                }
                                v138 = arg0.findSpecial(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                // label LABEL_179:
                                if (arg3 != 0) {
                                    v139 = arg3.parameterCount();
                                    v139 = v139 - 2;
                                    v140 = 2;
                                    v119 = new Class[(int)v140];
                                    if (v119 != 0) {
                                        v142 = 0;
                                        v123 = env;
                                        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v119[(int)v142] = v143;
                                        v142 = 1;
                                        v119[(int)v142] = Long.TYPE;
                                        v129 = env;
                                        if (dropArguments == 0) {
                                            v133 = NativeSupport.raw(a1);
                                            // goto LABEL_207;
                                        }
                                        v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                                        return null;
                                        // goto LABEL_206;
                                        // label LABEL_210:
                                        v133 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                } else {
                                    v123 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_210;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_206:
                                v133 = NativeSupport.exceptionOccurred();
                                // label LABEL_207:
                                v27 = env;
                                if (Exception.class == 0) {
                                    // goto LABEL_226;
                                }
                                if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                    // goto LABEL_27;
                                }
                                // goto LABEL_227;
                                // goto LABEL_219;
                                // label LABEL_109:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_223;
                            }
                        }
                    }
                    // goto LABEL_219;
                }
        }
            // goto LABEL_220;
        }
        // label LABEL_219:
        // label LABEL_220:
        v45 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_51;
        // label LABEL_222:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_48:
        v24 = NativeSupport.raw(a1);
        // label LABEL_23:
        v27 = env;
        if (Exception.class == 0) {
            // label LABEL_226:
            NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_227;
        }
        // label LABEL_26:
        // label LABEL_27:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_159;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(88087, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 88087, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88088, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 88088, v110);
                }
                // goto LABEL_132;
            }
        }
        if (v93 == 0) {
            // goto LABEL_159;
        }
        v139 = v93.toString();
        // label LABEL_132:
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(88090, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 88090, v113);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_159;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_228;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef379ab430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNQ.a(arg0);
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

    // native EA: 0x46ef379abab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CNQ.class == 0) {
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
        if (CNQ.class == 0) {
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
        if (((int)(NativeSupport.raw(88096, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88096, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88098, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88098, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88100, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88100, v79);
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
            super.<init>(v86, CNQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef379acc70  (()V)
    // lift confidence: high
    private static void _96daa5a65ed7fb1746eda4249168a11a() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            CNQ.a = odd.gl(v5.lookupClass());
            CNQ.b = new Object[(int)57];
            CNQ.c = new String[(int)57];
            CNQ.a();
        }
    }

}
