package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/F2
public class F2 {

    private SI G; // La/SI;
    private TU Q; // La/TU;
    private double d; // D
    private boolean B; // Z
    private boolean T; // Z
    private E3 r; // La/E3;
    private gA z; // La/gA;
    private Predicate i; // Ljava/util/function/Predicate;
    private Predicate H; // Ljava/util/function/Predicate;
    private static int[] b; // [I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public F2(SI arg0, long arg1) {
        // non-native constructor; body in original jar
    }

    public static F2 X() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef388495a0  ((La/SI;)La/F2;)
    // lift confidence: low
    public static F2 o(SI arg0) {
            long v10;

        v10 = new F2();
        if (v10 != 0) {
            super.<init>(arg0, F2.a ^ 0x7E64C877FBEC);
        }
            return v10 = new F2();
    }

    // native EA: 0x46ef38849700  (()La/lh;)
    // lift confidence: low
    public static lh K() {
            long v6;
            long v7;
            long v12;
            long v13;
            long v17;
            long v19;
            long v21;
            long v23;
            long v25;
            long v32;
            long v34;
            long v38;
            long v42;
            long v44;
            long v47;
            long v49;
            long v50;
            long v55;
            long v58;
            long v63;
            long v64;
            long v68;
            long v71;
            long v76;
            long v77;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v96;
            long v101;
            long v102;
            long v107;
            long v109;
            long v115;
            long v124;
            long v133;
            long v135;
            long v139;
            long v142;
            long v147;
            long v148;
            long v151;
            long v154;
            long v156;
            long v162;
            long v166;
            long v179;
            long v181;
            long v185;
            long v188;
            long v192;
            long v197;
            long v198;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v231;
            long v234;
            long v239;
            long v240;
            long v245;
            long v247;
            long v253;
            long v258;
            long v263;
            long v267;
            long v269;
            long v275;
            long v332;
            long v334;
            long v341;
            long v344;
            long v350;
            long v353;
            long v355;
            long v361;
            long v364;
            long v367;
            long v372;
            long v383;
            long v385;
            long v386;
            long v389;
            long v392;
            long v395;
            long v401;
            long v405;
            long v408;
            long v417;
            long v419;
            long v423;
            long v425;
            long v434;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;

        if (((int)(NativeSupport.raw(83277, v446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_20;
            }
            if (lookup == 0) {
                // goto LABEL_20;
            }
            v23 = Object.lookup();
            // goto LABEL_20;
            v6 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v25 = NativeSupport.raw(a1, 3, Class.class, 0);
            v6 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v25, 0, MethodHandles.Lookup.class);
            v6 = env;
            if (String.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v25, 1, String.class);
            v6 = env;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v25, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_20;
            }
            v32 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            // goto LABEL_20;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_20;
            }
            v34 = env;
            if (self.findStatic == 0) {
                // goto LABEL_282;
            }
            v425 = NativeSupport.raw(a1, aBxes);
            v447 = v23.findStatic();
            // goto LABEL_20;
            v6 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v38 = NativeSupport.raw(a1, 2, Class.class, 0, v425, v32, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_20;
            }
            v42 = env;
            v44 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v38[0] = v44;
            v38[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_20;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v6 = env;
            if (Object.class == 0) {
                // label LABEL_235:
                v21 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            v49 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
            v49[0] = v23;
            v50 = &aBxes[2];
            v49[1] = v50;
            v49[2] = v47;
            if (InternalUtil.class == 0) {
                // goto LABEL_20;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_20;
            }
            v446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_20;
            }
            v446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v55 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83277, v55);
        }
        v6 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        v7 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_20;
        }
        if (Long.class == 0) {
            // goto LABEL_20;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_20;
        }
        v12 = Long.valueOf();
        v7[0] = v12;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v13 = Long.valueOf();
        v7[1] = v13;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_20;
        }
        v17 = InternalUtil.invokeSpread();
        v19 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_16:
            v21 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_20;
        }
        if (((int)(NativeSupport.raw(83280, v446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_20;
            }
            if (lookup == 0) {
                // goto LABEL_20;
            }
            v245 = Object.lookup();
            // goto LABEL_20;
            v6 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v6 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
            v6 = env;
            if (String.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v247, 1, String.class);
            v6 = env;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v247, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_20;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            // goto LABEL_20;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_20;
            }
            v34 = env;
            v434 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            // goto LABEL_20;
            v6 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v258 = NativeSupport.raw(a1, 3, Class.class, 0, v434, v253, MethodHandles.Lookup.class, v446);
            v6 = env;
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v258, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_20;
            }
            v42 = env;
            v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v263;
            v258[2] = Long.TYPE;
            v267 = MethodType.methodType();
            v6 = env;
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            v269 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
            v269[0] = v245;
            v269[1] = "\u00e0";
            v269[2] = v267;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83280, v275);
            // goto LABEL_47;
            // label LABEL_20:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_236;
            // goto LABEL_285;
            // label LABEL_282:
            v21 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        // label LABEL_47:
        v6 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        v58 = NativeSupport.raw(a1, 3, Object.class, 0, v7);
        v58[0] = v17;
        if (Long.class == 0) {
            // goto LABEL_20;
        }
        if (Long.class == 0) {
            // goto LABEL_20;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_20;
        }
        v63 = Long.valueOf();
        v58[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v64 = Long.valueOf();
        v58[2] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_20;
        }
        v68 = InternalUtil.invokeSpread();
        v19 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_20;
        }
        if (v68 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(83287, v446))) == 0) {
            v332 = Object.lookup();
            return null;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return null;
            v447 = v332.findStatic();
            v344 = new Class[2];
            v350 = GetStaticObjectField(Long.class);
            v344[0] = v350;
            v344[1] = Long.TYPE;
            v353 = MethodType.methodType();
            v355 = new Object[3];
            v355[0] = v332;
            v355[1] = "\u00f8";
            v355[2] = v353;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v361 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83287, v361);
        }
        v71 = new Object[2];
        v76 = Long.valueOf();
        v71[0] = v76;
        v77 = Long.valueOf();
        v71[1] = v77;
        v81 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83290, v446))) == 0) {
            v447 = Object.lookup();
            return null;
            v364 = new Class[3];
            v367 = env;
            NativeSupport.raw(a1, v364, 0, MethodHandles.Lookup.class);
            v364[1] = String.class;
            v364[2] = MethodType.class;
            v372 = MethodType.methodType();
            return null;
            v449 = v447.findStatic();
            v450 = new Class[2];
            v450[0] = Long.TYPE;
            v450[1] = Long.TYPE;
            v383 = MethodType.methodType();
            v385 = new Object[3];
            v385[0] = v447;
            v386 = &aBxes[2];
            v385[1] = v386;
            v385[2] = v383;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v389 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83290, v389);
        }
        v83 = new Object[2];
        v88 = Long.valueOf();
        v83[0] = v88;
        v89 = Long.valueOf();
        v83[1] = v89;
        v93 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83293, v446))) == 0) {
            v447 = Object.lookup();
            return null;
            v392 = new Class[3];
            v395 = env;
            NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
            v392[1] = String.class;
            v392[2] = MethodType.class;
            v401 = MethodType.methodType();
            v448 = v447.findStatic();
            v405 = new Class[3];
            v408 = env;
            NativeSupport.raw(a1, v405, 0, Object.class);
            v405[1] = Long.TYPE;
            v405[2] = Long.TYPE;
            v417 = MethodType.methodType();
            v419 = new Object[3];
            v419[0] = v447;
            v419[1] = "\u00e0";
            v419[2] = v417;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v423 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83293, v423);
        }
        v96 = new Object[3];
        v96[0] = v93;
        v101 = Long.valueOf();
        v96[1] = v101;
        v102 = Long.valueOf();
        v96[2] = v102;
        v447 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83297, v446))) == 0) {
            v107 = Object.lookup();
            return null;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v115 = MethodType.methodType();
            return null;
            v448 = v107.findStatic();
            v124 = new Class[3];
            v124[0] = Object.class;
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v107;
            v135[1] = "\u00e0";
            v135[2] = v133;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83297, v139);
        }
        v142 = new Object[3];
        v142[0] = v447;
        v147 = Long.valueOf();
        v142[1] = v147;
        v148 = Long.valueOf();
        v142[2] = v148;
        v151 = InternalUtil.invokeSpread();
        v151.doubleValue();
        if (((int)(NativeSupport.raw(83301, v446))) == 0) {
            v154 = Object.lookup();
            return null;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v162 = MethodType.methodType();
            return null;
            v448 = v154.findStatic();
            v166 = new Class[4];
            v166[0] = Object.class;
            v166[1] = Double.TYPE;
            v166[2] = Long.TYPE;
            v166[3] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v154;
            v181[1] = "\u00e0";
            v181[2] = v179;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83301, v185);
        }
        v188 = new Object[4];
        v188[0] = v81;
        v192 = Double.valueOf();
        v188[1] = v192;
        v197 = Long.valueOf();
        v188[2] = v197;
        v198 = Long.valueOf();
        v188[3] = v198;
        v448 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83304, v446))) == 0) {
            v202 = Object.lookup();
            return null;
            v204 = new Class[3];
            v204[0] = MethodHandles.Lookup.class;
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v211 = MethodType.methodType();
            return null;
            v449 = v202.findStatic();
            return null;
            v216 = new Class[3];
            v216[0] = Object.class;
            v216[1] = Long.TYPE;
            v216[2] = Long.TYPE;
            v225 = MethodType.methodType();
            v227 = new Object[3];
            v227[0] = v202;
            v227[1] = "\u00e0";
            v227[2] = v225;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 83304, v231);
        }
        v234 = new Object[3];
        v234[0] = v448;
        v239 = Long.valueOf();
        v234[1] = v239;
        v240 = Long.valueOf();
        v234[2] = v240;
        InternalUtil.invokeSpread();
    }

    private static lz G(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static boolean Y(wX arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean Q(wX arg0, double arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3884e630  ((La/W5;D)Z)
    // lift confidence: low
    public static boolean P(W5 arg0, double arg1) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v63;
            long v68;
            long v69;
            long v73;
            long v75;
            long v81;
            long v89;
            long v98;
            long v100;
            long v101;
            long v104;
            long v107;
            long v108;
            long v113;
            long v114;
            long v117;
            long v120;
            long v122;
            long v128;
            long v136;
            long v145;
            long v147;
            long v148;
            long v151;
            long v153;
            long v158;
            long v159;
            long v162;
            long v165;
            long v167;
            long v173;
            long v181;
            long v190;
            long v192;
            long v193;
            long v196;
            long v198;
            long v203;
            long v204;
            long v207;
            long v210;
            long v212;
            long v218;
            long v223;
            long v240;
            long v242;
            long v246;
            long v248;
            long v249;
            long v254;
            long v256;
            long v257;
            long v262;
            long v263;
            long v267;
            long v269;
            long v275;
            long v281;
            long v291;
            long v293;
            long v297;
            long v300;
            long v306;
            long v307;
            long v311;
            long v314;
            long v316;
            long v323;
            long v328;
            long v334;
            long v337;
            long v339;
            long v340;
            long v345;
            long v347;
            long v349;
            long v352;
            long v357;
            long v363;
            long v366;
            long v374;
            long v376;
            long v380;
            long v382;
            long v384;
            long v390;
            long v395;
            long v401;
            long v404;
            long v406;
            long v412;
            long v415;
            long v418;
            long v423;
            long v426;
            long v429;
            long v437;
            long v439;
            long v443;
            long v447;
            long v450;
            long v456;
            long v460;
            long v463;
            long v472;
            long v474;
            long v478;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;

        return false;
        if (((int)(NativeSupport.raw(83282, v499))) == 0) {
            v314 = Object.lookup();
            return false;
            v316 = new Class[3];
            v316[0] = MethodHandles.Lookup.class;
            v316[1] = String.class;
            v316[2] = MethodType.class;
            v323 = MethodType.methodType();
            return false;
            v500 = v314.findStatic();
            return false;
            v328 = new Class[2];
            v334 = GetStaticObjectField(Long.class);
            v328[0] = v334;
            v328[1] = Long.TYPE;
            v337 = MethodType.methodType();
            v339 = new Object[3];
            v339[0] = v314;
            v340 = &aBxes[2];
            v339[1] = v340;
            v339[2] = v337;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v345 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83282, v345);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83283, v499))) == 0) {
            v347 = Object.lookup();
            return false;
            v349 = new Class[3];
            v352 = env;
            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
            v349[1] = String.class;
            v349[2] = MethodType.class;
            v357 = MethodType.methodType();
            v347.findStatic();
            return false;
            v363 = new Class[3];
            v366 = env;
            NativeSupport.raw(a1, v363, 0, Object.class);
            v363[1] = Long.TYPE;
            v363[2] = Long.TYPE;
            v374 = MethodType.methodType();
            v376 = new Object[3];
            v376[0] = v347;
            v376[1] = "\u00e0";
            v376[2] = v374;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v380 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83283, v380);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83288, v499))) == 0) {
            v382 = Object.lookup();
            return false;
            v384 = new Class[3];
            v384[0] = MethodHandles.Lookup.class;
            v384[1] = String.class;
            v384[2] = MethodType.class;
            v390 = MethodType.methodType();
            return false;
            v501 = v382.findStatic();
            return false;
            v395 = new Class[2];
            v401 = GetStaticObjectField(Long.class);
            v395[0] = v401;
            v395[1] = Long.TYPE;
            v404 = MethodType.methodType();
            v406 = new Object[3];
            v406[0] = v382;
            v406[1] = "\u00f8";
            v406[2] = v404;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v412 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83288, v412);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83291, v499))) == 0) {
            v500 = Object.lookup();
            return false;
            v415 = new Class[3];
            v418 = env;
            NativeSupport.raw(a1, v415, 0, MethodHandles.Lookup.class);
            v415[1] = String.class;
            v415[2] = MethodType.class;
            v423 = MethodType.methodType();
            return false;
            v502 = v500.findStatic();
            return false;
            v426 = new Class[3];
            v429 = env;
            NativeSupport.raw(a1, v426, 0, Object.class);
            v426[1] = Long.TYPE;
            v426[2] = Long.TYPE;
            v437 = MethodType.methodType();
            v439 = new Object[3];
            v439[0] = v500;
            v439[1] = "\u00e0";
            v439[2] = v437;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v443 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83291, v443);
        }
        v48 = new Object[3];
        v48[0] = v32;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (v45 == 0) {
            // goto LABEL_375;
        }
        v60 = v45.y();
        if (((int)(NativeSupport.raw(83294, v499))) == 0) {
            v500 = Object.lookup();
            return false;
            v447 = new Class[3];
            v450 = env;
            NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
            v447[1] = String.class;
            v447[2] = MethodType.class;
            v456 = MethodType.methodType();
            v501 = v500.findStatic();
            v460 = new Class[3];
            v463 = env;
            NativeSupport.raw(a1, v460, 0, Object.class);
            v460[1] = Long.TYPE;
            v460[2] = Long.TYPE;
            v472 = MethodType.methodType();
            v474 = new Object[3];
            v474[0] = v500;
            v474[1] = "\u00e0";
            v474[2] = v472;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v478 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83294, v478);
        }
        v63 = new Object[3];
        v63[0] = v60;
        v68 = Long.valueOf();
        v63[1] = v68;
        v69 = Long.valueOf();
        v63[2] = v69;
        v501 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83296, v499))) == 0) {
            v73 = Object.lookup();
            return false;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v81 = MethodType.methodType();
            return false;
            v502 = v73.findStatic();
            v89 = new Class[3];
            v89[0] = Object.class;
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v73;
            v101 = &aWd[1];
            v100[1] = v101;
            v100[2] = v98;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83296, v104);
        }
        v107 = new Object[3];
        v108 = env;
        NativeSupport.raw(a1, v107, 0, v501);
        v113 = Long.valueOf();
        v107[1] = v113;
        v114 = Long.valueOf();
        v107[2] = v114;
        v117 = InternalUtil.invokeSpread();
        v117.doubleValue();
        if (((int)(NativeSupport.raw(83298, v499))) == 0) {
            v120 = Object.lookup();
            return false;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v128 = MethodType.methodType();
            return false;
            v502 = v120.findStatic();
            v136 = new Class[3];
            v136[0] = Object.class;
            v136[1] = Long.TYPE;
            v136[2] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v120;
            v148 = &aWd[1];
            v147[1] = v148;
            v147[2] = v145;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83298, v151);
        }
        v153 = new Object[3];
        v153[0] = v501;
        v158 = Long.valueOf();
        v153[1] = v158;
        v159 = Long.valueOf();
        v153[2] = v159;
        v162 = InternalUtil.invokeSpread();
        v162.doubleValue();
        if (((int)(NativeSupport.raw(83300, v499))) == 0) {
            v165 = Object.lookup();
            return false;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v173 = MethodType.methodType();
            return false;
            v502 = v165.findStatic();
            v181 = new Class[3];
            v181[0] = Object.class;
            v181[1] = Long.TYPE;
            v181[2] = Long.TYPE;
            v190 = MethodType.methodType();
            v192 = new Object[3];
            v192[0] = v165;
            v193 = &aWd[1];
            v192[1] = v193;
            v192[2] = v190;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83300, v196);
        }
        v198 = new Object[3];
        v198[0] = v501;
        v203 = Long.valueOf();
        v198[1] = v203;
        v204 = Long.valueOf();
        v198[2] = v204;
        v207 = InternalUtil.invokeSpread();
        v207.doubleValue();
        if (((int)(NativeSupport.raw(83303, v499))) == 0) {
            v210 = Object.lookup();
            return false;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v218 = MethodType.methodType();
            return false;
            v501 = v210.findStatic();
            return false;
            v223 = new Class[6];
            v223[0] = Object.class;
            v223[1] = Double.TYPE;
            v223[2] = Double.TYPE;
            v223[3] = Double.TYPE;
            v223[4] = Long.TYPE;
            v223[5] = Long.TYPE;
            v240 = MethodType.methodType();
            v242 = new Object[3];
            v242[0] = v210;
            v242[1] = "\u00e0";
            v242[2] = v240;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83303, v246);
        }
        v248 = new Object[6];
        v249 = env;
        NativeSupport.raw(a1, v248, 0, v58);
        v254 = Double.valueOf();
        v248[1] = v254;
        v256 = Double.valueOf();
        v248[2] = v256;
        v257 = Double.valueOf();
        v248[3] = v257;
        v262 = Long.valueOf();
        v248[4] = v262;
        v263 = Long.valueOf();
        v248[5] = v263;
        v502 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83305, v499))) == 0) {
            v267 = Object.lookup();
            return false;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v275 = MethodType.methodType();
            return false;
            v503 = v267.findStatic();
            return false;
            v281 = new Class[5];
            v281[0] = Object.class;
            v281[1] = Object.class;
            v281[2] = Object.class;
            v281[3] = Long.TYPE;
            v281[4] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v267;
            v293[1] = "\u00e0";
            v293[2] = v291;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 83305, v297);
        }
        v300 = new Object[5];
        v300[0] = arg0;
        v300[1] = v58;
        v300[2] = v502;
        v306 = Long.valueOf();
        v300[3] = v306;
        v307 = Long.valueOf();
        v300[4] = v307;
        v311 = InternalUtil.invokeSpread();
        if (v311 != 0) {
            v311.isPresent();
            return false;
        }
        // label LABEL_375:
    }

    // native EA: 0x46ef38854060  ((La/lz;)Z)
    // lift confidence: low
    public static boolean L(lz arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, ExceptionCheck x347, ExceptionClear x35, ExceptionOccurred x72, GetStaticLongField x1, GetStaticObjectField x70, IsInstanceOf x32, IsSameObject x2, NewGlobalRef x34, NewObjectArray x136, NewStringUTF x68, SetObjectArrayElement x394, Throw x7, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    public static lz M(y_ arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static mz B(mz arg0, mz arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public F2 F(TU arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public F2 n(double arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38867550  ((Z)La/F2;)
    // lift confidence: high
    public F2 A(boolean arg0) {
            return self.B = arg0;
    }

    public F2 W() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public F2 Y(gA arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public F2 g(E3 arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38867650  ((Ljava/util/function/Predicate;)La/F2;)
    // lift confidence: low
    public F2 q(Predicate arg0) {
            long v10;
            long v11;
            long v14;
            long v18;
            long v23;
            long v24;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_35;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
        }
        if (F2.class == 0) {
            // goto LABEL_16;
        }
        if (self.i == 0) {
            // goto LABEL_16;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (Predicate.class == 0) {
            // goto LABEL_16;
        }
        if (self.and == 0) {
            // goto LABEL_16;
        }
        if (self.i != 0) {
            v24 = self.i.and(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            // goto LABEL_11;
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_11:
            self.i = v24;
            return null;
            // label LABEL_16:
            v11 = NativeSupport.exceptionOccurred();
            // goto LABEL_17;
        } else {
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_16;
        }
        // label LABEL_35:
        v11 = NativeSupport.raw(a1);
        // label LABEL_17:
        v14 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        if ((NativeSupport.raw(a1, v11, Pl.class)) == 0) {
            // label LABEL_25:
            v18 = env;
            // goto LABEL_26;
        }
        v23 = F2.a(v11);
        if (v23 != 0) {
            v18 = env;
            // label LABEL_26:
            NativeSupport.raw(a1);
            return null;
        }
    }

    public F2 F(Predicate arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38867a40  (()La/SI;)
    // lift confidence: medium
    public SI A() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v113;
            long v115;
            long v122;
            long v127;
            long v130;
            long v138;
            long v140;
            long v146;
            long v155;
            long v156;

        if (((int)(NativeSupport.raw(83306, v155))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v156 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "\u00f8";
            v70[2] = v68;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 83306, v76);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83307, v155))) == 0) {
            v78 = Object.lookup();
            return null;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v78.findStatic();
            return null;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v78;
            v107[1] = "\u00e0";
            v107[2] = v105;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 83307, v111);
        }
        v20 = new Object[3];
        v20[0] = self;
        v26 = Long.valueOf();
        v20[1] = v26;
        v27 = Long.valueOf();
        v20[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83311, v155))) == 0) {
            v113 = Object.lookup();
            return null;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v113.findStatic();
            return null;
            v127 = new Class[3];
            v130 = env;
            NativeSupport.raw(a1, v127, 0, Object.class);
            v127[1] = Long.TYPE;
            v127[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v113;
            v140[1] = "\u00e0";
            v140[2] = v138;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 83311, v146);
        }
        v34 = new Object[3];
        v34[0] = v31;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef388693e0  ((Ljava/lang/Class;)La/SI;)
    // lift confidence: low
    public SI S(Class arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            boolean v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v52;
            long v57;
            long v58;
            long v62;
            long v66;
            long v69;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v109;
            long v114;
            long v117;
            long v125;
            long v127;
            long v131;
            long v133;
            long v134;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v169;
            long v175;
            long v179;
            long v182;
            long v187;
            long v190;
            long v193;
            long v195;
            long v201;
            long v202;
            long v204;
            long v207;
            long v208;
            long v214;
            long v215;
            long v219;
            byte v220;
            long v222;
            long v223;
            long v225;
            long v228;
            long v232;
            long v234;
            long v239;
            long v240;
            long v245;
            long v247;
            long v250;
            long v251;
            long v253;
            long v255;
            long v260;
            long v261;
            long v265;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v298;
            long v305;
            long v307;
            long v313;
            long v322;
            long v324;
            long v328;
            long v329;
            long v334;

        v9 = F2.a ^ 0x715715D603E4;
        if (((int)(NativeSupport.raw(83308, v328))) == 0) {
            v66 = Object.lookup();
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v77 = MethodType.methodType();
            v334 = v66.findStatic();
            return null;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v66;
            v93[1] = "\u00f8";
            v93[2] = v91;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 83308, v99);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83310, v328))) == 0) {
            v101 = Object.lookup();
            return null;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v109 = MethodType.methodType();
            return null;
            v101.findStatic();
            return null;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v101;
            v127[1] = "\u00e0";
            v127[2] = v125;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 83310, v131);
        }
        v23 = new Object[3];
        v23[0] = self;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            return null;
        }
        v35 = v21 == 0;
        if (v35) {
            // label LABEL_45:
            if (((int)(NativeSupport.raw(83324, v328))) == 0) {
                v136 = Object.lookup();
                return null;
                v138 = new Class[3];
                v138[0] = MethodHandles.Lookup.class;
                v138[1] = String.class;
                v138[2] = MethodType.class;
                v145 = MethodType.methodType();
                return null;
                v136.findStatic();
                return null;
                v150 = new Class[3];
                v150[0] = Object.class;
                v150[1] = Long.TYPE;
                v150[2] = Long.TYPE;
                v159 = MethodType.methodType();
                v161 = new Object[3];
                v161[0] = v136;
                v161[1] = "\u00e0";
                v161[2] = v159;
                v328 = InternalUtil.invokeMethodHandle();
                v328 = InternalUtil.spreadOf();
                v167 = NewGlobalRef(v328);
                v328 = sub_46EF4360ED20(a1, 83324, v167);
            }
            v52 = new Object[3];
            v52[0] = v33;
            v57 = Long.valueOf();
            v52[1] = v57;
            v58 = Long.valueOf();
            v52[2] = v58;
            v62 = InternalUtil.invokeSpread();
            v329 = arg0.cast(v62);
            if ((SI.class == 0) || ((v329 instanceof SI) != 0)) {
                return null;
            }
            // label LABEL_264:
            return null;
            // label LABEL_263:
            // goto LABEL_264;
        }
        if (((int)(NativeSupport.raw(83315, v328))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v133 = Object.lookup();
            // goto LABEL_118;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_172;
            }
            v169 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, v169, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, v169, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (F2.class == 0) {
                // goto LABEL_118;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v179 = env;
            if (self.findStatic == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v322 = NativeSupport.raw(a1, aBxes);
            v334 = v133.findStatic();
            // goto LABEL_118;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_172;
            }
            v182 = NativeSupport.raw(a1, 3, Class.class, 0, v322, v175, MethodHandles.Lookup.class);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_172;
            }
            NativeSupport.raw(a1, v182, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_118:
                v134 = NativeSupport.exceptionOccurred();
                // goto LABEL_173;
            }
            v187 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_271;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v182[1] = v190;
            v182[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v193 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v37 = env;
            if (Object.class == 0) {
                // label LABEL_172:
                v134 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v195 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
            v195[0] = v133;
            v195[1] = "\u00e0";
            v195[2] = v193;
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_118;
            }
            v328 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_118;
            }
            v328 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v201 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 83315, v201);
        }
        v37 = env;
        v38 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v38[0] = v62;
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Class.class == 0) {
            // goto LABEL_118;
        }
        if (self.isInstance == 0) {
            // goto LABEL_118;
        }
        if (v329 != 0) {
            v329 = v329.isInstance(v49);
            if (((int)v329) == 0) {
                return null;
            }
            // goto LABEL_45;
            // goto LABEL_118;
        }
        v187 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_118;
        // label LABEL_271:
        v134 = NativeSupport.raw(a1);
        // label LABEL_173:
        v204 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
                v220 = v134 instanceof Pl;
                // label LABEL_218:
                if (v220 != 0) {
                    // label LABEL_220:
                    if (((int)(NativeSupport.raw(83322, v328))) == 0) {
                        v267 = Object.lookup();
                        return null;
                        v269 = new Class[3];
                        v269[0] = MethodHandles.Lookup.class;
                        v269[1] = String.class;
                        v269[2] = MethodType.class;
                        v276 = MethodType.methodType();
                        return null;
                        v267.findStatic();
                        return null;
                        v281 = new Class[3];
                        v281[0] = Object.class;
                        v281[1] = Long.TYPE;
                        v281[2] = Long.TYPE;
                        v290 = MethodType.methodType();
                        v292 = new Object[3];
                        v292[0] = v267;
                        v292[1] = "\u00f8";
                        v292[2] = v290;
                        v328 = InternalUtil.invokeMethodHandle();
                        v328 = InternalUtil.spreadOf();
                        v298 = NewGlobalRef(v328);
                        v328 = sub_46EF4360ED20(a1, 83322, v298);
                    }
                    v255 = new Object[3];
                    v255[0] = v134;
                    v260 = Long.valueOf();
                    v255[1] = v260;
                    v261 = Long.valueOf();
                    v255[2] = v261;
                    v265 = InternalUtil.invokeSpread();
                    if (v265 != 0) {
                        Throw();
                        return null;
                    }
                    // goto LABEL_263;
                }
                // label LABEL_261:
                Throw(v134);
                return null;
            }
            if (((int)(NativeSupport.raw(83319, v328))) != 0) {
                // label LABEL_176:
                v207 = env;
                v208 = NativeSupport.raw(a1, 3, Object.class, 0);
                v208[0] = v134;
                v214 = Long.valueOf();
                v208[1] = v214;
                v215 = Long.valueOf();
                v208[2] = v215;
                v219 = InternalUtil.invokeSpread();
                if (v219 != 0) {
                    Throw();
                } else {
                    v305 = env;
                    if (NullPointerException.class == 0) {
                        v223 = NativeSupport.raw(a1);
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_195;
                // goto LABEL_215;
            }
            // label LABEL_195:
            v223 = NativeSupport.exceptionOccurred();
            // label LABEL_216:
            v253 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_261;
            }
            v220 = NativeSupport.raw(a1, v223, Pl.class);
            // goto LABEL_218;
            v207 = env;
            if (Class.class == 0) {
                // goto LABEL_215;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0);
            v207 = env;
            // label LABEL_215:
            v223 = NativeSupport.raw(a1);
            // goto LABEL_216;
            NativeSupport.raw(a1, v225, 2, v228);
            if (methodType == 0) {
                // goto LABEL_195;
            }
            v232 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            // goto LABEL_195;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v234 = env;
            if (self.findStatic == 0) {
                v223 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            v324 = NativeSupport.raw(a1, aBxes);
            v222.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v239 = env;
            v240 = NativeSupport.raw(a1, 3, Class.class, 0, v324, v232, MethodHandles.Lookup.class);
            v239 = env;
            NativeSupport.raw(a1, v240, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_214;
            }
            v245 = env;
            if (Long.TYPE == 0) {
                v251 = NativeSupport.raw(a1);
                // goto LABEL_284;
            }
            v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v240[1] = v247;
            v240[2] = Long.TYPE;
            // label LABEL_214:
            // label LABEL_284:
            if ((v251 instanceof Pl) == 0) {
                Throw(v251);
                return null;
            }
            // goto LABEL_220;
            v239 = env;
            v307 = NativeSupport.raw(a1, 3, Object.class, 0, v240);
            v307[0] = v222;
            v307[1] = "\u00f8";
            v307[2] = v250;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v313 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 83319, v313);
            // goto LABEL_176;
            // goto LABEL_214;
            v251 = NativeSupport.raw(a1);
            // goto LABEL_284;
            v202 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_261;
        // goto LABEL_172;
    }

    public lh W() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3886cc40  (()La/lh;)
    // lift confidence: low
    public lh z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v29;
            long v33;
            long v37;
            long v38;
            long v43;
            long v44;
            long v48;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v67;
            long v69;
            long v76;
            long v84;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v115;
            long v116;
            long v121;
            long v123;
            long v130;
            long v135;
            long v141;
            long v144;
            long v146;
            long v152;
            long v159;
            long v161;
            long v170;
            long v177;
            long v179;
            long v186;
            long v191;
            long v194;
            long v201;
            long v207;
            long v213;
            long v216;
            long v222;
            long v225;
            long v226;
            long v231;
            long v237;
            long v239;
            long v243;
            long v244;
            long v249;
            long v250;
            long v254;
            long v256;
            long v262;
            long v263;
            long v265;
            long v270;
            long v271;
            long v272;
            long v274;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            long v290;
            long v291;
            long v293;
            long v300;
            long v302;
            long v308;
            long v309;
            long v314;
            long v316;
            long v319;
            long v321;
            long v327;
            long v330;
            long v335;
            long v336;
            long v340;
            long v343;
            long v345;
            long v352;
            long v357;
            long v366;
            long v368;
            long v374;
            long v376;
            long v377;
            long v379;
            long v386;
            long v388;
            long v394;
            long v396;
            long v401;
            long v404;
            long v406;
            long v412;
            long v414;
            long v417;
            long v419;
            long v422;
            long v424;
            long v432;
            long v434;
            long v435;
            long v437;
            long v438;
            long v439;
            long v440;
            long v442;
            long v443;

        v8 = F2.a ^ 0xBE42DA023F5;
        if (((int)(NativeSupport.raw(83316, v432))) == 0) {
            v121 = Object.lookup();
            return null;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            v437 = v121.findStatic();
            return null;
            v135 = new Class[2];
            v141 = GetStaticObjectField(Long.class);
            v135[0] = v141;
            v135[1] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v121;
            v146[1] = "\u00f8";
            v146[2] = v144;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83316, v152);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83318, v432))) == 0) {
            v439 = Object.lookup();
            v159 = env;
            v437 = NativeSupport.raw(a1, Boolean.class);
            v161 = new Class[1];
            v161[0] = Object.class;
            v443 = MethodType.methodType();
            v170 = new Class[2];
            v170[0] = Long.TYPE;
            v177 = env;
            NativeSupport.raw(a1, v170, 1);
            v179 = MethodType.methodType();
            v440 = MethodHandleNatives.linkMethodHandleConstant();
            v186 = new Class[1];
            v186[0] = SI.class;
            v442 = MethodType.methodType();
            v191 = new Class[6];
            v194 = env;
            NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v191[3] = MethodType.class;
            v191[4] = MethodHandle.class;
            v191[5] = MethodType.class;
            v201 = MethodType.methodType();
            v438 = v439.findStatic();
            return null;
            v207 = new Class[2];
            v207[0] = F2.class;
            v207[1] = Long.TYPE;
            v213 = MethodType.methodType();
            v216 = new Object[6];
            v216[0] = v439;
            v216[1] = "test";
            v216[2] = v213;
            v216[3] = v443;
            v216[4] = v440;
            v216[5] = v442;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83318, v222);
        }
        v25 = new Object[2];
        v25[0] = self;
        v29 = Long.valueOf();
        v25[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (self.i == 0) {
            // goto LABEL_298;
        }
        v435 = self.i.and(v33);
        if (self == 0) {
        }
        self.i = v435;
        if (((int)(NativeSupport.raw(83321, v432))) != 0) {
            // label LABEL_35:
            v37 = env;
            v38 = NativeSupport.raw(a1, 3, Object.class, 0);
            v38[0] = self;
            v43 = Long.valueOf();
            v38[1] = v43;
            v44 = Long.valueOf();
            v38[2] = v44;
            v48 = InternalUtil.invokeSpread();
            // goto LABEL_45;
            v270 = env;
            if (NullPointerException.class == 0) {
                v271 = NativeSupport.raw(a1);
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_45:
            self.i = self.i;
            if (v20 != 0) {
                return null;
            }
            if (((int)(NativeSupport.raw(83323, v432))) != 0) {
                // label LABEL_50:
                v52 = env;
                v53 = NativeSupport.raw(a1, 2, Object.class, 0);
                v59 = Long.valueOf();
                v53[0] = v59;
                v60 = Long.valueOf();
                v53[1] = v60;
                v64 = InternalUtil.invokeSpread();
                v434 = (int)(v64.booleanValue());
                v434 = v434 == 0;
                if (((int)(NativeSupport.raw(83333, v432))) == 0) {
                    v67 = Object.lookup();
                    return null;
                    v69 = new Class[3];
                    v69[0] = MethodHandles.Lookup.class;
                    v69[1] = String.class;
                    v69[2] = MethodType.class;
                    v76 = MethodType.methodType();
                    return null;
                    v67.findStatic();
                    v84 = new Class[3];
                    v84[0] = Boolean.TYPE;
                    v84[1] = Long.TYPE;
                    v84[2] = Long.TYPE;
                    v96 = MethodType.methodType();
                    v98 = new Object[3];
                    v98[0] = v67;
                    v98[1] = "\u00f8";
                    v98[2] = v96;
                    v432 = InternalUtil.invokeMethodHandle();
                    v432 = InternalUtil.spreadOf();
                    v104 = NewGlobalRef(v432);
                    v432 = sub_46EF4360ED20(a1, 83333, v104);
                }
                v106 = new Object[3];
                v110 = Boolean.valueOf();
                v106[0] = v110;
                v115 = Long.valueOf();
                v106[1] = v115;
                v116 = Long.valueOf();
                v106[2] = v116;
                InternalUtil.invokeSpread();
                return null;
                // goto LABEL_333;
                // label LABEL_360:
                v377 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            v376 = Object.lookup();
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v379 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v379, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v379, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v379, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_333;
            }
            v386 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_333;
            }
            v388 = env;
            if (self.findStatic == 0) {
                v377 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, aBxes);
            v439 = v376.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (Boolean.class == 0) {
                // goto LABEL_333;
            }
            v394 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_377;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v396 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            v394 = env;
            if (Long.TYPE == 0) {
                // label LABEL_377:
                v377 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            v401 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[0] = v401;
            v396[1] = Long.TYPE;
            v404 = MethodType.methodType();
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            v406 = NativeSupport.raw(a1, 3, Object.class, 0, v396, v386);
            v406[0] = v376;
            v406[1] = "\u00f8";
            v406[2] = v404;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v412 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83323, v412);
            // goto LABEL_50;
            // label LABEL_333:
            v377 = NativeSupport.exceptionOccurred();
            // label LABEL_361:
            v414 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            if ((NativeSupport.raw(a1, v377, Pl.class)) == 0) {
                if ((v377 instanceof Pl) == 0) {
                    // goto LABEL_301;
                }
                // goto LABEL_285;
            }
            // label LABEL_236:
            if (((int)(NativeSupport.raw(83326, v432))) != 0) {
                // goto LABEL_237;
            }
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            if (lookup == 0) {
                // goto LABEL_254;
            }
            v290 = Object.lookup();
            // goto LABEL_254;
            v276 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v293 = NativeSupport.raw(a1, 3, Class.class, 0);
            v276 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v293, 0, MethodHandles.Lookup.class);
            v276 = env;
            if (String.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v293, 1, String.class);
            v276 = env;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v293, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_254;
            }
            v300 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            // goto LABEL_254;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_254;
            }
            v302 = env;
            if (self.findStatic == 0) {
                v291 = NativeSupport.raw(a1);
                // goto LABEL_283;
            }
            v424 = NativeSupport.raw(a1, aBxes);
            v439 = v290.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v308 = env;
            v309 = NativeSupport.raw(a1, 3, Class.class, 0, v424, v300);
            v308 = env;
            NativeSupport.raw(a1, v309, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_281;
            }
            v314 = env;
            if (Long.TYPE == 0) {
                v327 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            v316 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v309[1] = v316;
            v309[2] = Long.TYPE;
            // label LABEL_281:
            // goto LABEL_373;
            v308 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0, v309);
            v321[0] = v290;
            v321[1] = "\u00f8";
            v321[2] = v319;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v419 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83326, v419);
            // label LABEL_237:
            v276 = env;
            v277 = NativeSupport.raw(a1, 3, Object.class, 0);
            v277[0] = v377;
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_254;
            }
            v283 = Long.valueOf();
            v277[1] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v284 = Long.valueOf();
            v277[2] = v284;
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_254;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_254;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_254;
            }
            v288 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (v288 != 0) {
                Throw();
                // label LABEL_254:
                v291 = NativeSupport.exceptionOccurred();
                // goto LABEL_283;
            }
            v417 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_254;
            v291 = NativeSupport.raw(a1);
            // label LABEL_283:
            v274 = env;
            if ((NativeSupport.raw(a1, v291, Pl.class)) != 0) {
                // label LABEL_285:
                // goto LABEL_286;
            }
            // label LABEL_301:
            v265 = env;
            // goto LABEL_227;
            // label LABEL_300:
            NativeSupport.raw(a1);
            // goto LABEL_301;
            // label LABEL_282:
            v291 = NativeSupport.raw(a1);
            // goto LABEL_283;
            // goto LABEL_281;
            v327 = NativeSupport.raw(a1);
            // label LABEL_373:
            if ((v327 instanceof Pl) != 0) {
                // label LABEL_286:
                if (((int)(NativeSupport.raw(83331, v432))) == 0) {
                    v343 = Object.lookup();
                    return null;
                    v345 = new Class[3];
                    v345[0] = MethodHandles.Lookup.class;
                    v345[1] = String.class;
                    v345[2] = MethodType.class;
                    v352 = MethodType.methodType();
                    return null;
                    v343.findStatic();
                    return null;
                    v357 = new Class[3];
                    v357[0] = Object.class;
                    v357[1] = Long.TYPE;
                    v357[2] = Long.TYPE;
                    v366 = MethodType.methodType();
                    v368 = new Object[3];
                    v368[0] = v343;
                    v368[1] = "\u00f8";
                    v368[2] = v366;
                    v432 = InternalUtil.invokeMethodHandle();
                    v432 = InternalUtil.spreadOf();
                    v374 = NewGlobalRef(v432);
                    v432 = sub_46EF4360ED20(a1, 83331, v374);
                }
                v330 = new Object[3];
                v330[0] = v327;
                v335 = Long.valueOf();
                v330[1] = v335;
                v336 = Long.valueOf();
                v330[2] = v336;
                v340 = InternalUtil.invokeSpread();
                if (v340 != 0) {
                    v265 = env;
                    // goto LABEL_227;
                }
                // label LABEL_298:
                return null;
            }
            // label LABEL_226:
            v265 = env;
            // label LABEL_227:
            NativeSupport.raw(a1, v327);
            return null;
            v272 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            // goto LABEL_301;
            v271 = NativeSupport.exceptionOccurred();
            // label LABEL_234:
            v274 = env;
            if (Pl.class == 0) {
                // goto LABEL_300;
            }
            if ((NativeSupport.raw(a1, v271, Pl.class)) == 0) {
                // goto LABEL_301;
            }
            // goto LABEL_236;
            // goto LABEL_218;
            // label LABEL_219:
            v263 = NativeSupport.raw(a1);
            // goto LABEL_220;
        }
        v225 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v231 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v231, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v231, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v231, 2, MethodType.class);
        v237 = MethodType.methodType();
        v239 = env;
        if (self.findStatic == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v422 = NativeSupport.raw(a1, aBxes);
        v225.findStatic();
        v243 = env;
        if (Class.class == 0) {
            // goto LABEL_256;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0, v422, v237);
        v243 = env;
        if (Object.class == 0) {
            // goto LABEL_256;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_191;
        }
        v249 = env;
        if (Long.TYPE == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[1] = v250;
        v244[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_191;
        }
        v254 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        v243 = env;
        if (Object.class == 0) {
            // label LABEL_256:
            v226 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
        v256[0] = v225;
        v256[1] = "\u00e0";
        v256[2] = v254;
        v432 = InternalUtil.invokeMethodHandle();
        v432 = InternalUtil.spreadOf();
        v262 = NewGlobalRef(v432);
        v432 = sub_46EF4360ED20(a1, 83321, v262);
        // goto LABEL_35;
        // label LABEL_191:
        v226 = NativeSupport.exceptionOccurred();
        // label LABEL_192:
        // goto LABEL_221;
        // label LABEL_218:
        v263 = NativeSupport.exceptionOccurred();
        // label LABEL_220:
        // label LABEL_221:
        if (self == 0) {
        }
        self.i = self.i;
        if (v263 == 0) {
            // goto LABEL_298;
        }
        // goto LABEL_226;
    }

    public lz X() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef388717e0  (([Ljava/lang/Object;)La/SI;)
    // lift confidence: low
    private SI t(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v30;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v71;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v88;
            long v90;
            long v92;
            long v99;
            long v101;
            long v106;
            long v107;
            long v112;
            long v114;
            long v118;
            long v119;
            long v122;
            long v128;
            long v129;
            long v133;
            long v134;
            long v139;
            long v141;
            long v148;
            long v153;
            long v156;
            long v164;
            long v166;
            long v172;
            long v174;
            long v179;
            long v180;
            long v184;
            long v187;
            long v192;
            long v193;
            long v199;
            long v201;
            long v208;
            long v213;
            long v221;
            long v223;
            long v224;
            long v229;
            long v232;
            long v234;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v262;
            long v264;
            long v270;
            long v274;
            long v283;
            long v284;

        if (arg0 == 0) {
            // goto LABEL_118;
        }
        if (arg0.length <= 0) {
            // goto LABEL_119;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_119;
        }
        if (arg0[0] == 0) {
            // label LABEL_118:
            // label LABEL_119:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(83328, v283))) == 0) {
            v35 = Object.lookup();
            return null;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v284 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00f8";
            v60[2] = v58;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 83328, v66);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
        }
        if (F2.class == 0) {
            // label LABEL_63:
            v68 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        v27 = env;
        if (self.G == 0) {
            // label LABEL_64:
            v68 = NativeSupport.raw(a1);
            // label LABEL_65:
            v71 = env;
            if (Pl.class == 0) {
                // goto LABEL_122;
            }
            if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                // goto LABEL_123;
            }
            if (((int)(NativeSupport.raw(83329, v283))) != 0) {
                // label LABEL_68:
                v73 = env;
                v74 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
                v74[0] = v68;
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_82;
                }
                v80 = Long.valueOf();
                v74[1] = v80;
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                v81 = Long.valueOf();
                v74[2] = v81;
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_82;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_82;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_82;
                }
                v85 = InternalUtil.invokeSpread();
                v87 = env;
                if (NativeSupport.hasException()) {
                    v88 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_82;
                }
                if (v85 != 0) {
                    Throw(v85);
                    // goto LABEL_82;
                }
                v30 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_82;
                // goto LABEL_209;
                // label LABEL_103:
                v88 = NativeSupport.raw(a1);
                // goto LABEL_104;
            }
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            if (lookup == 0) {
                // goto LABEL_82;
            }
            v90 = Object.lookup();
            // goto LABEL_82;
            v73 = env;
            if (Class.class == 0) {
                // goto LABEL_103;
            }
            v92 = NativeSupport.raw(a1, 3, Class.class, 0);
            v73 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
            v73 = env;
            if (String.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, v92, 1, String.class);
            v73 = env;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, v92, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_82;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            v101 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                // goto LABEL_104;
            }
            v274 = NativeSupport.raw(a1, aBxes);
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (Pl.class == 0) {
                v133 = NativeSupport.exceptionOccurred();
                // goto LABEL_117;
            }
            v106 = env;
            v107 = NativeSupport.raw(a1, 3, Class.class, 0, v274, v99, MethodHandles.Lookup.class, v283);
            v106 = env;
            NativeSupport.raw(a1, v107, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_102:
                v119 = NativeSupport.exceptionOccurred();
                // goto LABEL_247;
            }
            v112 = env;
            if (Long.TYPE == 0) {
                v119 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[1] = v114;
            v107[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v106 = env;
            v264 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
            v264[0] = v90;
            v264[1] = "\u00f8";
            v264[2] = v118;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 83329, v270);
            // goto LABEL_68;
            // goto LABEL_102;
            v119 = NativeSupport.raw(a1);
            // label LABEL_247:
            if ((v119 instanceof Pl) != 0) {
                // goto LABEL_106;
            }
            // goto LABEL_123;
        }
        v28 = NativeSupport.raw(a1, self, self.G);
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (v25 == 0) {
            return null;
        }
        if (v28 != 0) {
            // label LABEL_29:
            v30 = env;
            NativeSupport.raw(a1, self, self.G);
            return null;
            // goto LABEL_82;
            // goto LABEL_209;
            // label LABEL_82:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
            v30 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_29;
            // label LABEL_209:
            v88 = NativeSupport.raw(a1);
            // label LABEL_104:
            v71 = env;
            if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                // label LABEL_106:
                if (((int)(NativeSupport.raw(83334, v283))) == 0) {
                    v139 = Object.lookup();
                    return null;
                    v141 = new Class[3];
                    v141[0] = MethodHandles.Lookup.class;
                    v141[1] = String.class;
                    v141[2] = MethodType.class;
                    v148 = MethodType.methodType();
                    return null;
                    v139.findStatic();
                    return null;
                    v153 = new Class[3];
                    v156 = env;
                    NativeSupport.raw(a1, v153, 0, Object.class);
                    v153[1] = Long.TYPE;
                    v153[2] = Long.TYPE;
                    v164 = MethodType.methodType();
                    v166 = new Object[3];
                    v166[0] = v139;
                    v166[1] = "\u00f8";
                    v166[2] = v164;
                    v283 = InternalUtil.invokeMethodHandle();
                    v283 = InternalUtil.spreadOf();
                    v172 = NewGlobalRef(v283);
                    v283 = sub_46EF4360ED20(a1, 83334, v172);
                }
                v122 = new Object[3];
                v122[0] = v88;
                v128 = Long.valueOf();
                v122[1] = v128;
                v129 = Long.valueOf();
                v122[2] = v129;
                v133 = InternalUtil.invokeSpread();
                if (v133 != 0) {
                    // label LABEL_117:
                    v134 = env;
                    // label LABEL_124:
                    NativeSupport.raw(a1, v133);
                    return null;
                }
                // goto LABEL_118;
                return null;
            }
            // label LABEL_123:
            v134 = env;
            // goto LABEL_124;
            // label LABEL_122:
            NativeSupport.raw(a1);
            // goto LABEL_123;
        }
        if (((int)(NativeSupport.raw(83337, v283))) == 0) {
            v199 = Object.lookup();
            return null;
            v201 = new Class[3];
            v201[0] = MethodHandles.Lookup.class;
            v201[1] = String.class;
            v201[2] = MethodType.class;
            v208 = MethodType.methodType();
            return null;
            v284 = v199.findStatic();
            return null;
            v213 = new Class[2];
            v213[0] = Long.TYPE;
            v213[1] = Long.TYPE;
            v221 = MethodType.methodType();
            v223 = new Object[3];
            v223[0] = v199;
            v224 = &aBxes[2];
            v223[1] = v224;
            v223[2] = v221;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 83337, v229);
        }
        v174 = new Object[2];
        v179 = Long.valueOf();
        v174[0] = v179;
        v180 = Long.valueOf();
        v174[1] = v180;
        v184 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83338, v283))) == 0) {
            v232 = Object.lookup();
            return null;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v240 = MethodType.methodType();
            return null;
            v232.findStatic();
            return null;
            v245 = new Class[3];
            v248 = env;
            NativeSupport.raw(a1, v245, 0, Object.class);
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v256 = MethodType.methodType();
            v258 = new Object[3];
            v258[0] = v232;
            v258[1] = "\u00e0";
            v258[2] = v256;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 83338, v262);
        }
        v187 = new Object[3];
        v187[0] = v184;
        v192 = Long.valueOf();
        v187[1] = v192;
        v193 = Long.valueOf();
        v187[2] = v193;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38874790  (([Ljava/lang/Object;)La/TU;)
    // lift confidence: low
    private TU O(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v36;
            long v39;
            long v45;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v98;
            long v103;
            long v104;
            long v108;
            long v110;
            long v198;
            long v200;
            long v207;
            long v212;
            long v220;
            long v222;
            long v228;
            long v248;
            long v249;

        if (arg0 == 0) {
            // goto LABEL_142;
        }
        if (arg0.length <= 0) {
            // goto LABEL_143;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_143;
        }
        if (arg0[0] == 0) {
            // goto LABEL_142;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(83335, v248))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v45 = MethodType.methodType();
            v249 = v34.findStatic();
            return null;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00f8";
            v59[2] = v57;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 83335, v65);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
        }
        if (F2.class == 0) {
            // label LABEL_63:
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.Q);
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (v28 != 0) {
            // label LABEL_28:
            // label LABEL_32:
            return null;
            return null;
        }
        if (((int)(NativeSupport.raw(83345, v248))) == 0) {
            v198 = Object.lookup();
            return null;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v207 = MethodType.methodType();
            return null;
            v249 = v198.findStatic();
            return null;
            v212 = new Class[2];
            v212[0] = Long.TYPE;
            v212[1] = Long.TYPE;
            v220 = MethodType.methodType();
            v222 = new Object[3];
            v222[0] = v198;
            v222[1] = "\u00f8";
            v222[2] = v220;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v228 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 83345, v228);
        }
        v98 = new Object[2];
        v103 = Long.valueOf();
        v98[0] = v103;
        v104 = Long.valueOf();
        v98[1] = v104;
        v108 = InternalUtil.invokeSpread();
        if (v108 == 0) {
            // goto LABEL_142;
        }
        v110 = v108.Y();
        TU.x();
        // goto LABEL_32;
    }

    // native EA: 0x46ef38876ff0  ((JLa/SI;)Z)
    // lift confidence: low
    private boolean lambda$findLivingEntityHit$0(long arg0, SI arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v31;
            long v34;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v65;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v88;
            long v89;
            long v92;
            long v94;
            long v96;
            long v103;
            long v108;
            long v117;
            long v119;
            long v125;
            byte v128;
            long v130;
            long v131;
            long v133;
            long v136;
            long v140;
            long v142;
            long v147;
            long v148;
            long v153;
            long v155;
            long v159;
            long v160;
            long v163;
            long v168;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v210;
            long v212;
            long v218;
            long v224;
            long v228;
            long v229;
            long v233;

        v11 = F2.a ^ arg0;
        if (((int)(NativeSupport.raw(83343, v228))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v233 = v31.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v31;
            v58[1] = "\u00f8";
            v58[2] = v56;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 83343, v64);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // label LABEL_20:
            if ((arg1 instanceof zr) == 0) {
                // goto LABEL_74;
            }
            if (self == 0) {
                v88 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_187;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_80:
                    v89 = NativeSupport.exceptionOccurred();
                    // goto LABEL_81;
                }
            }
            if (F2.class == 0) {
                // goto LABEL_80;
            }
            if (self.H == 0) {
                // goto LABEL_80;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Predicate.class == 0) {
                // goto LABEL_80;
            }
            if (self.test == 0) {
                // goto LABEL_80;
            }
            if (self.H != 0) {
                v229 = self.H.test(arg1);
                return false;
                // goto LABEL_80;
            }
            v88 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_80;
            // label LABEL_187:
            v89 = NativeSupport.raw(a1);
            // label LABEL_81:
            v92 = env;
            if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(83355, v228))) != 0) {
                    // goto LABEL_142;
                }
                v94 = Object.lookup();
                return false;
                v96 = new Class[3];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v103 = MethodType.methodType();
                return false;
                v94.findStatic();
                return false;
                v108 = new Class[3];
                v108[0] = Object.class;
                v108[1] = Long.TYPE;
                v108[2] = Long.TYPE;
                v117 = MethodType.methodType();
                v119 = new Object[3];
                v119[0] = v94;
                v119[1] = "\u00f8";
                v119[2] = v117;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v125 = NewGlobalRef(v228);
                // goto LABEL_184;
            }
            // label LABEL_154:
            v174 = env;
            // goto LABEL_155;
            // label LABEL_153:
            NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        if ((v89 == 0) || ((v89 instanceof zr) == 0)) {
            return false;
        }
        // goto LABEL_20;
        v65 = NativeSupport.exceptionOccurred();
        v67 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                v128 = v65 instanceof Pl;
                // label LABEL_139:
                if (v128 == 0) {
                    // goto LABEL_154;
                }
                // label LABEL_141:
                if (((int)(NativeSupport.raw(83351, v228))) == 0) {
                    v177 = Object.lookup();
                    return false;
                    v179 = new Class[3];
                    v179[0] = MethodHandles.Lookup.class;
                    v179[1] = String.class;
                    v179[2] = MethodType.class;
                    v186 = MethodType.methodType();
                    return false;
                    v177.findStatic();
                    return false;
                    v191 = new Class[3];
                    v191[0] = Object.class;
                    v191[1] = Long.TYPE;
                    v191[2] = Long.TYPE;
                    v200 = MethodType.methodType();
                    v202 = new Object[3];
                    v202[0] = v177;
                    v202[1] = "\u00f8";
                    v202[2] = v200;
                    v228 = InternalUtil.invokeMethodHandle();
                    v228 = InternalUtil.spreadOf();
                    v125 = NewGlobalRef(v228);
                    // label LABEL_184:
                    v228 = sub_46EF4360ED20(a1, 83351, v125);
                }
                // label LABEL_142:
                v163 = new Object[3];
                v163[0] = v65;
                v168 = Long.valueOf();
                v163[1] = v168;
                v169 = Long.valueOf();
                v163[2] = v169;
                v173 = InternalUtil.invokeSpread();
                if (v173 != 0) {
                    v174 = env;
                    // label LABEL_155:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_74:
                return false;
            }
            if (((int)(NativeSupport.raw(83347, v228))) != 0) {
                // label LABEL_60:
                v70 = env;
                v71 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                v71[0] = v65;
                v77 = Long.valueOf();
                v71[1] = v77;
                v78 = Long.valueOf();
                v71[2] = v78;
                v82 = InternalUtil.invokeSpread();
                if (v82 != 0) {
                    Throw();
                } else {
                    v210 = env;
                    if (NullPointerException.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        // goto LABEL_137;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_116;
                // goto LABEL_136;
            }
            // label LABEL_116:
            v131 = NativeSupport.exceptionOccurred();
            // label LABEL_137:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_153;
            }
            v128 = NativeSupport.raw(a1, v131, Pl.class);
            // goto LABEL_139;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            // label LABEL_136:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_137;
            NativeSupport.raw(a1, v133, 2, v136);
            if (methodType == 0) {
                // goto LABEL_116;
            }
            v140 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v142 = env;
            if (self.findStatic == 0) {
                v131 = NativeSupport.raw(a1);
                // goto LABEL_137;
            }
            v224 = NativeSupport.raw(a1, aBxes);
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v147 = env;
            v148 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v140, MethodHandles.Lookup.class, v228);
            v147 = env;
            NativeSupport.raw(a1, v148, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            v153 = env;
            if (Long.TYPE == 0) {
                v160 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v148[1] = v155;
            v148[2] = Long.TYPE;
            // label LABEL_135:
            // label LABEL_203:
            if ((v160 instanceof Pl) == 0) {
                v174 = env;
                // goto LABEL_155;
            }
            // goto LABEL_141;
            v147 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
            v212[0] = v130;
            v212[1] = "\u00f8";
            v212[2] = v159;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 83347, v218);
            // goto LABEL_60;
            // goto LABEL_135;
            v160 = NativeSupport.raw(a1);
            // goto LABEL_203;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_154;
    }

    private boolean lambda$findEntityHit$0(short arg0, long arg1, SI arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static lz lambda$findBlockHit$1(long arg0, y_ arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static lz lambda$findBlockHit$0(long arg0, wX arg1, y_ arg2, wX arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef388795a0  ((La/zr;)Z)
    // lift confidence: medium
    private static boolean lambda$new$1(zr arg0) {
        return true;
    }

    // native EA: 0x46ef388795b0  ((La/SI;)Z)
    // lift confidence: medium
    private static boolean lambda$new$0(SI arg0) {
        return true;
    }

    public static void f(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] s() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef388795c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef388795d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5689;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (F2.e == 0) {
            // goto LABEL_206;
        }
        v158 = F2.e.get(v9);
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
        if (F2.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= F2.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(F2.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(F2.c, v40, 2);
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
        if (F2.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = F2.f.get(v158);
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
            if (((int)(NativeSupport.raw(83362, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 83362, v119);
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
            if (((int)(NativeSupport.raw(83364, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 83364, v125);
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
                        if (((int)(NativeSupport.raw(83367, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x320046002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 83367, v155);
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
            if (F2.class == 0) {
                // goto LABEL_185;
            }
            if (F2.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (F2.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, F2.class, F2.f);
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
        if (F2.e == 0) {
            // goto LABEL_206;
        }
        v158 = F2.e.putIfAbsent(v9);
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

    // native EA: 0x46ef3887b8e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3887b9e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = F2.a(v73);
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

    // native EA: 0x46ef3887c5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (F2.class == 0) {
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
        if (((int)(NativeSupport.raw(83368, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 83368, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(83370, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 83370, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(83371, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 83371, v86);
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

    // native EA: 0x46ef3887d850  ((JJ)I)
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
        if (F2.class == 0) {
            // goto LABEL_138;
        }
        if (F2.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (F2.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= F2.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (F2.h[0] != 0) {
            // goto LABEL_7;
        }
        if (F2.class == 0) {
            // goto LABEL_138;
        }
        if (F2.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (F2.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= F2.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((F2.g[0] != 0) && ((F2.g[0] instanceof String) != 0)) {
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
                    v62 = ((-11) + ((v5 >> 35) & 0x7F)) + ((((-11) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = F2.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (F2.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = F2.g[0].toCharArray();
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
                        if (F2.class == 0) {
                            break;
                        }
                        if (F2.h == 0) {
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
                        if (F2.h == 0) {
                            // goto LABEL_135;
                        }
                        F2.h[(int)v6] = v50;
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

    // native EA: 0x46ef3887e710  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x224, GetStaticObjectField x7, NewGlobalRef x107, NewString x107, SetObjectArrayElement x110, ThrowNew x4
        return;
    }

    // native EA: 0x46ef38889bf0  ((JJ)Ljava/lang/Class;)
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

        v53 = F2.a(arg0);
        v54 = v53;
        if (F2.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= F2.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((F2.g[0] == 0) || (v15 = F2.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((F2.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (F2.class == 0) {
            // goto LABEL_41;
        }
        if (F2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (F2.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, F2.class, F2.h);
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
        if (F2.class == 0) {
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
        if (F2.class == 0) {
            // goto LABEL_41;
        }
        if (F2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, F2.class, F2.g);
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

    // native EA: 0x46ef3888a3d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3888a850  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (F2.class == 0) {
            // goto LABEL_4;
        }
        if (F2.a == 0) {
            // goto LABEL_4;
        }
        v30 = F2.a(arg0);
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
                if (F2.class == 0) {
                    // goto LABEL_4;
                }
                if (F2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = F2.b(v30);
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

    // native EA: 0x46ef3888ac30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (F2.class == 0) {
            // goto LABEL_4;
        }
        if (F2.a == 0) {
            // goto LABEL_4;
        }
        v150 = F2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F2.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (F2.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= F2.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (F2.g[0] != 0) {
            v16 = F2.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (F2.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (F2.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < F2.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (F2.h[0] != 0) {
                        v150 = F2.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (F2.h[0] != 0) {
                            v150 = F2.h[0].substring(v151);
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
                            if (F2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (F2.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = F2.b(v150);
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
                            if (F2.h[0] != 0) {
                                v150 = F2.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (F2.h[0] != 0) {
                                    v150 = F2.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (F2.h[0] != 0) {
                                        v150 = F2.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = F2.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (F2.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = F2.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (F2.g == 0) {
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
                                                if (F2.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                F2.g[(int)v151] = v124;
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
                                                        if (F2.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (F2.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = F2.b(v150);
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
                                            if (F2.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = F2.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(83393, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 83393, v94);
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
                                                if (((int)(NativeSupport.raw(83397, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 83397, v148);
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
                                            if (F2.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = F2.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = F2.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (F2.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (F2.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = F2.b(&0x8157039918C08);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = F2.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (F2.class == 0) {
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
        v108 = F2.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (F2.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = F2.g[0].getKey();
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

    // native EA: 0x46ef3888cc10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3888d390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (F2.class == 0) {
            // goto LABEL_4;
        }
        if (F2.a == 0) {
            // goto LABEL_4;
        }
        v37 = F2.a(arg0);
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
                if (F2.class == 0) {
                    // goto LABEL_4;
                }
                if (F2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = F2.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3888d7f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 239) {
            if ((((int)v138) != 68) && (((int)v138) != 101)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 246) || (((int)v138) == 240)) {
            // label LABEL_11:
            if (F2.class == 0) {
                // goto LABEL_22;
            }
            if (F2.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (F2.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, F2.class, F2.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (F2.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, F2.class, F2.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (F2.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, F2.class, F2.a, arg4);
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
                        case 246:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 101:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 68:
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
        if (F2.class == 0) {
            // goto LABEL_22;
        }
        if (F2.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, F2.class, F2.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (F2.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, F2.class, F2.g);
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
        if (F2.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, F2.class, F2.a, arg4);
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
                                if (v138 == 248) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 224) {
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
        if (((int)(NativeSupport.raw(83420, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 83420, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(83421, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 83421, v110);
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
        if (((int)(NativeSupport.raw(83422, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 83422, v113);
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

    // native EA: 0x46ef3888f610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = F2.a(arg0);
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

    // native EA: 0x46ef3888fc90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (F2.class == 0) {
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
        if (F2.class == 0) {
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
        if (((int)(NativeSupport.raw(83412, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 83412, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(83414, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 83414, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(83416, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 83416, v79);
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
            super.<init>(v86, F2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38890e40  (()V)
    // lift confidence: low
    private static void _34788e12dd88229c530826e7174acb38() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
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
            long v221;
            long v222;
            long v223;
            long v224;
            long v239;
            long v240;
            long v242;
            long v243;
            long v244;
            long v245;
            int v267;
            Object[] v268 = new Object[2];
            Object[] v270 = new Object[4];
            Object[] v272 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v221 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v221 == 0) {
            // goto LABEL_224;
        }
        v221 = v221.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.sk == 0) {
            // goto LABEL_4;
        }
        v221 = odd.sk(v221);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F2.class == 0) {
            // goto LABEL_4;
        }
        if (F2.a == 0) {
            // goto LABEL_4;
        }
        F2.a = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = F2.a ^ 0x637B56A2443C;
        v221 = (int)(((F2.a ^ 0x637B56A2443C) >> 32) >>> 32);
        v221 = 107;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v221 = new Object[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (F2.g == 0) {
            // goto LABEL_4;
        }
        F2.g = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v221 = 107;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v221 = new String[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (F2.h == 0) {
            // goto LABEL_4;
        }
        F2.h = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F2.a == 0) {
            // goto LABEL_4;
        }
        F2.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v221 = 1;
        v221 = new int[1];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v25;
        v223.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v223.m256i_i64[0] == 0) {
            // goto LABEL_224;
        }
        super.<init>(v223.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F2.class == 0) {
            // goto LABEL_4;
        }
        if (F2.f == 0) {
            // goto LABEL_4;
        }
        F2.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(83423, v240))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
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
            v88[0] = v59;
            v88[1] = "\u00f8";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 83423, v94);
        }
        v31 = new Object[3];
        v31[0] = v221;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83424, v245))) != 0) {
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
            v245 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v245);
            v41 = sub_46EF4360ED20(a1, 83424, v97);
        }
        v221 = Cipher.getInstance(v41);
        v222 = (int)(((int)(v221 >>> 32)) >>> 32);
        v222 = 2;
        if (((int)(NativeSupport.raw(83425, v244))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v244 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v244);
            v46 = sub_46EF4360ED20(a1, 83425, v100);
        }
        v223.m256i_i64[0] = v46;
        v223.m256i_i64[0] = SecretKeyFactory.getInstance(v223);
        v223.m256i_i32[2] = 8;
        v50 = new byte[8];
        v223.m256i_i64[1] = v50;
        if (v50 != 0) {
            v223.m256i_i64[2] = v50;
            v223.m256i_i32[6] = 0;
            v52 = HIBYTE(F2.a);
            v224 = (int)(((int)(v52 >>> 32)) >>> 32);
            v224 = (byte)v52;
            if ((v223.m256i_i32[6] >= v50.length) || (v223.m256i_i32[6] < 0)) {
                // label LABEL_212:
                // goto LABEL_225;
            }
            NativeSupport.setByteArrayRegion(v50, v223.m256i_u32[6], 1, v224);
            while (1) {
                v223.m256i_i64[2] = v223.m256i_i64[1];
                v223.m256i_i32[6] = 1;
                v224 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v223.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v223.m256i_i64[1].length;
                if ((v223.m256i_i32[6] >= v105) || (v223.m256i_i32[6] < 0)) {
                    // goto LABEL_212;
                }
                NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                if (0 >= 0xFF) {
                    v267 = *v223.m256i_i8;
                    *v223.m256i_i8 = v267;
                } else {
                    v102 = 0 + 1;
                }
                v223.m256i_i32[4] = ++v55;
                v223.m256i_i32[6] = 8;
                if (8 == 64) {
                    v223.m256i_i64[2] = new DESKeySpec();
                    if (v223.m256i_i64[2] != 0) {
                        *(v223.m256i_u64[2]) = *(v223.m256i_u64[1]);
                        v223.m256i_i64[1] = v223.m256i_i64[3];
                        v223.m256i_i64[2] = v223.m256i_i64[3];
                        v223.m256i_i64[3] = v223.m256i_i64[2];
                        if (v223.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v223.m256i_u64[3]);
                        if (v223.m256i_i64[0] == 0) {
                            break;
                        }
                        v223.m256i_i64[0] = v223.m256i_i64[0].generateSecret(v223.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v223.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v223.m256i_i64[2] = v112;
                            v223.m256i_i32[6] = 8;
                            v223.m256i_i64[3] = new byte[8];
                            if (v223.m256i_i64[3] != 0) {
                                if (v223.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v223.m256i_u64[3]);
                                if (v221 == 0) {
                                    break;
                                }
                                v221.init(v222);
                                v221 = 2;
                                v117 = new long[2];
                                if (v117 != 0) {
                                    v221 = 0;
                                    if (((int)(NativeSupport.raw(83426, v243))) != 0) {
                                    } else {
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
                                        v243 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v243);
                                        v119 = sub_46EF4360ED20(a1, 83426, v122);
                                    }
                                    v221 = sub_46EF4360F510(a1, v119);
                                    v222 = 0;
                                    v223.m256i_i32[0] = 8;
                                    while (1) {
                                        v239 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_224;
                                        }
                                        v221 = v119.substring(v222);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(83427, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v130 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v242 = v130.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v132 = NewGlobalRef(v242);
                                            v129 = sub_46EF4360ED20(a1, 83427, v132);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v221 == 0) {
                                            // goto LABEL_224;
                                        }
                                        v221 = v221.getBytes(v129);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v222 = v239;
                                        v223.m256i_i64[0] = v221;
                                        v223.m256i_i32[2] = 0;
                                        if (v221 == 0) {
                                            // goto LABEL_224;
                                        }
                                        if (v223.m256i_i32[2] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[2] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[0] = *(v136 + v223.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v221, v136, 2);
                                        v223.m256i_i64[0] = ((long)v223.m256i_u32[0]) << 56;
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i32[4] = 1;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v138 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v138, 2);
                                        v223.m256i_i64[2] = 2;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 48;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v140 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v140, 2);
                                        v223.m256i_i64[2] = 3;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 40;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v142 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v142, 2);
                                        v223.m256i_i64[2] = 4;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 32;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v144 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v144, 2);
                                        v223.m256i_i64[2] = 5;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i32[2] << 24);
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v146 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v146, 2);
                                        v223.m256i_i64[2] = 6;
                                        v223.m256i_i64[0] = v223.m256i_u8[8] << 16;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v148 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v148, 2);
                                        v223.m256i_i64[2] = 7;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i16[4] << 8);
                                        v223.m256i_i64[1] = v221;
                                        if ((v223.m256i_i32[4] >= v221.length) || (v223.m256i_i32[4] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v150 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v150, 2);
                                        v223.m256i_i64[0] = v223.m256i_u8[8];
                                        v223.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v223.m256i_i32[2] = 8;
                                        v152 = new byte[8];
                                        v223.m256i_i64[1] = v152;
                                        if (v152 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v223.m256i_i64[2] = v152;
                                        v223.m256i_i32[6] = 0;
                                        v224 = (int)(SHIBYTE(v223.m256i_u64[1]));
                                        if (v223.m256i_i32[6] >= v152.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v152, v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v224 = (int)(SBYTE6(v223.m256i_u64[1]));
                                        v156 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v156) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 2;
                                        v224 = (int)(SBYTE5(v223.m256i_u64[1]));
                                        v158 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v158) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 3;
                                        v160 = (int)(v223.m256i_u64[1] >>> 32);
                                        v160 = SBYTE4(v223.m256i_u64[1]);
                                        v161 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v161) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v160);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 4;
                                        v163 = v223.m256i_u64[1] >> 24;
                                        v163 = SBYTE3(v223.m256i_u64[1]);
                                        v164 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v164) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v163);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 5;
                                        v166 = v223.m256i_u64[1] >> 16;
                                        v166 = SBYTE2(v223.m256i_u64[1]);
                                        v167 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v167) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v166);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 6;
                                        v169 = v223.m256i_u64[1] >> 8;
                                        v169 = SBYTE1(v223.m256i_u64[1]);
                                        v170 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v170) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v169);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 7;
                                        v224 = (int)(((int)(v223.m256i_u64[1] >>> 32)) >>> 32);
                                        v224 = (byte)v223.m256i_u64[1];
                                        v172 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v172) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_224;
                                        }
                                        v223.m256i_i64[1] = v223.m256i_i64[1].doFinal(v223.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v223.m256i_i32[4] = 0;
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_224;
                                        }
                                        v176 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[4] >= v176) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v177 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[2] = *(v177 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v177, 2);
                                        v223.m256i_i64[1] = ((long)v223.m256i_u32[2]) << 56;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v178 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v178) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v179 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v179 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v179, 2);
                                        v223.m256i_i64[3] = 2;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 48;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v180 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v180) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v181 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v181, 2);
                                        v223.m256i_i64[3] = 3;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 40;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v182 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v182) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v183 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v183, 2);
                                        v223.m256i_i64[3] = 4;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 32;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v184 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v184) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v185 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v185, 2);
                                        v223.m256i_i64[3] = 5;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i32[4] << 24);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v186 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v186) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v187 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v187, 2);
                                        v223.m256i_i64[3] = 6;
                                        v223.m256i_i64[1] = v223.m256i_u8[16] << 16;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v188 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v188) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v189 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v189, 2);
                                        v223.m256i_i64[3] = 7;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i16[8] << 8);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v190 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v190) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v191 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v191, 2);
                                        v223.m256i_i64[3] = 255;
                                        v223.m256i_i64[1] = v223.m256i_u8[16];
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v192 = v102 + 1;
                                        if ((v102 + 1) < 0x100) {
        }
                                        if (v117 == 0) {
                                            // goto LABEL_224;
                                        }
                                        if ((((int)v222) >= v117.length) || ((v222 & 0x80000000) != 0)) {
                                            // goto LABEL_212;
                                        }
                                        SetLongArrayRegion(v117, (int)v222, 1, v223.m256i_i64[0]);
                                        v221 = 8;
                                        v222 = v221;
                                        if (8 >= v221) {
                                            F2.c = v117;
                                            v213 = new ConcurrentHashMap();
                                            if (v213 != 0) {
                                                if (v213 == 0) {
                                                    // goto LABEL_224;
                                                }
                                                super.<init>();
                                                F2.e = v213;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v202 = 0 + 1;
                                        }
                                        v222 = 8;
                                        v204 = 8 + 8;
                                        v223.m256i_i32[0] = 8 + 8;
                                        v124 = v239 + 1;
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
            // label LABEL_224:
            // label LABEL_225:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
