package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Dz
public class Dz {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Dz() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38292550  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String u(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v59;
            long v63;
            long v67;
            long v71;
            long v77;
            long v79;
            long v80;
            long v87;
            long v89;
            long v93;
            long v97;
            long v98;
            long v102;
            long v104;
            long v106;
            long v112;
            long v114;
            long v118;
            long v122;
            long v126;
            long v132;
            long v135;
            long v145;
            long v152;
            long v154;
            long v157;
            long v163;
            long v165;
            long v169;
            long v171;
            long v172;
            long v177;
            long v181;
            long v185;
            long v189;
            long v192;
            long v194;
            long v201;
            long v207;
            long v211;
            long v212;
            long v216;
            long v218;
            long v220;
            long v226;
            long v228;
            long v232;
            long v236;
            long v240;
            long v248;
            long v250;
            long v257;
            long v265;
            long v273;
            long v275;
            long v281;
            long v283;
            long v284;
            long v287;
            long v289;
            long v296;
            long v301;
            long v307;
            long v310;
            long v312;
            long v318;
            long v320;
            long v322;
            long v329;
            long v334;
            long v339;
            long v343;
            long v345;
            long v351;
            long v353;
            long v355;
            long v362;
            long v367;
            long v371;
            long v375;
            long v377;
            long v379;
            long v385;
            long v387;
            long v389;
            long v391;
            long v397;
            long v403;
            long v407;
            long v411;
            long v413;
            long v415;
            long v421;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            long v438;
            long v439;
            long v444;
            long v445;
            long v446;
            long v448;
            long v449;
            long v450;

        v446 = 0;
        if (arg0 == 0) {
            // label LABEL_239:
            // goto LABEL_242;
        }
        if (arg0.length <= 0) {
        } else {
            v7 = arg0[0] instanceof Long;
            if (v7 != 0) {
                if (arg0[0] != 0) {
                    v445 = arg0[0].longValue();
                    v14 = Dz.a ^ v445;
                    if (((int)(NativeSupport.raw(85011, v448))) == 0) {
                        v248 = Object.lookup();
                        return null;
                        v250 = new Class[3];
                        v250[0] = MethodHandles.Lookup.class;
                        v250[1] = String.class;
                        v250[2] = MethodType.class;
                        v257 = MethodType.methodType();
                        v248.findStatic();
                        v265 = new Class[2];
                        v265[0] = Long.TYPE;
                        v265[1] = Long.TYPE;
                        v273 = MethodType.methodType();
                        v275 = new Object[3];
                        v275[0] = v248;
                        v275[1] = aBxes;
                        v275[2] = v273;
                        v448 = InternalUtil.invokeMethodHandle();
                        v448 = InternalUtil.spreadOf();
                        v281 = NewGlobalRef(v448);
                        v448 = sub_46EF4360ED20(a1, 85011, v281);
                    }
                    v16 = new Object[2];
                    v21 = Long.valueOf();
                    v16[0] = v21;
                    v22 = Long.valueOf();
                    v16[1] = v22;
                    v26 = InternalUtil.invokeSpread();
                    v444 = v26.intValue();
                    if (((int)(NativeSupport.raw(85013, v448))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_275;
                        }
                        if (lookup == 0) {
                            // goto LABEL_275;
                        }
                        v283 = Object.lookup();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v289 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v79 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
                        v79 = env;
                        if (String.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v289, 1, String.class);
                        v79 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v289, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_275;
                        }
                        v296 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        // goto LABEL_275;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_275;
                        }
                        v89 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_361;
                        }
                        v435 = NativeSupport.raw(a1, aBxes);
                        v449 = v283.findStatic();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v301 = NativeSupport.raw(a1, 2, Class.class, 0, v435, v296);
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        v97 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_362;
                        }
                        v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v301[0] = v307;
                        v301[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_275;
                        }
                        v310 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v79 = env;
                        if (Object.class == 0) {
                            // goto LABEL_360;
                        }
                        v312 = NativeSupport.raw(a1, 3, Object.class, 0, v301);
                        v312[0] = v283;
                        v312[1] = "Z";
                        v312[2] = v310;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v318 = NewGlobalRef(v448);
                        v448 = sub_46EF4360ED20(a1, 85013, v318);
                    }
                    v30 = env;
                    if (Object.class == 0) {
                        // goto LABEL_395;
                    }
                    v31 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v37 = Long.valueOf();
                    v31[0] = v37;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v38 = Long.valueOf();
                    v31[1] = v38;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_365;
                    }
                    v42 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (((int)(NativeSupport.raw(85015, v448))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_275;
                        }
                        if (lookup == 0) {
                            // goto LABEL_275;
                        }
                        v320 = Object.lookup();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v322 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v79 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v322, 0, MethodHandles.Lookup.class);
                        v79 = env;
                        if (String.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v322, 1, String.class);
                        v79 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v322, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_275;
                        }
                        v329 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        // goto LABEL_275;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_275;
                        }
                        v89 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_361;
                        }
                        v436 = NativeSupport.raw(a1, aBxes);
                        v320.findStatic();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v334 = NativeSupport.raw(a1, 3, Class.class, 0, v436, v329);
                        v79 = env;
                        if (Object.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v334, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        v97 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_362;
                        }
                        v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v334[1] = v339;
                        v334[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_275;
                        }
                        v343 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v79 = env;
                        if (Object.class == 0) {
                            // goto LABEL_360;
                        }
                        v345 = NativeSupport.raw(a1, 3, Object.class, 0, v334);
                        v345[0] = v320;
                        v345[1] = "n";
                        v345[2] = v343;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v351 = NewGlobalRef(v448);
                        v448 = sub_46EF4360ED20(a1, 85015, v351);
                    }
                    v30 = env;
                    if (Object.class == 0) {
                        // goto LABEL_395;
                    }
                    v44 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
                    v44[0] = v42;
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v50 = Long.valueOf();
                    v44[1] = v50;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v51 = Long.valueOf();
                    v44[2] = v51;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_365;
                    }
                    v55 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v445 = v444;
                    if (v444 == 0) {
                        // goto LABEL_161;
                    }
                    if (v55 == 0) {
                        return null;
                    }
                    v444 = 30313;
                    v445 = v14 ^ 0x60A22FB30C9F4965;
                    if (((int)(NativeSupport.raw(85018, v448))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_275;
                        }
                        if (lookup == 0) {
                            // goto LABEL_275;
                        }
                        v353 = Object.lookup();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v355 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v79 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
                        v79 = env;
                        if (String.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v355, 1, String.class);
                        v79 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, v355, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_275;
                        }
                        v362 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        // goto LABEL_275;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_275;
                        }
                        v89 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_361;
                        }
                        v438 = NativeSupport.raw(a1, "a");
                        v449 = v353.findStatic();
                        // goto LABEL_275;
                        v79 = env;
                        if (Class.class == 0) {
                            // goto LABEL_360;
                        }
                        v367 = NativeSupport.raw(a1, 2, Class.class, 0, v438, v362);
                        if (Integer.class == 0) {
                            // goto LABEL_275;
                        }
                        v97 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_362;
                        }
                        v371 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v367[0] = v371;
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        v97 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_362;
                        }
                        v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v367[1] = v375;
                        if (MethodType.class == 0) {
                            // goto LABEL_275;
                        }
                        v377 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v79 = env;
                        if (Object.class == 0) {
                            // goto LABEL_360;
                        }
                        v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
                        v379[0] = v353;
                        v379[1] = "y";
                        v379[2] = v377;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_275;
                        }
                        v448 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v385 = NewGlobalRef(v448);
                        v448 = sub_46EF4360ED20(a1, 85018, v385);
                    }
                    v30 = env;
                    if (Object.class == 0) {
                        // goto LABEL_395;
                    }
                    v59 = NativeSupport.raw(a1, 2, Object.class, 0, v44);
                    if (Integer.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v63 = Integer.valueOf();
                    v59[0] = v63;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v67 = Long.valueOf();
                    v59[1] = v67;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_365;
                    }
                    v71 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (System.class == 0) {
                        // goto LABEL_365;
                    }
                    if (System.class == 0) {
                        // goto LABEL_365;
                    }
                    v30 = env;
                    if (System.getProperty == 0) {
                        // goto LABEL_395;
                    }
                    v444 = NativeSupport.raw(a1, System.class, System.getProperty, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (String.class == 0) {
                        // goto LABEL_365;
                    }
                    if (self.toLowerCase == 0) {
                        // goto LABEL_365;
                    }
                    if (v444 == 0) {
                        // goto LABEL_363;
                    }
                    v444 = v444.toLowerCase();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v445 = 18411;
                    v446 = v14 ^ 0x3DEA568CAEAEF8E4;
                    if (((int)(NativeSupport.raw(85022, v448))) != 0) {
                        // goto LABEL_103;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_275;
                    }
                    if (lookup == 0) {
                        // goto LABEL_275;
                    }
                    v77 = Object.lookup();
                    // goto LABEL_275;
                    v79 = env;
                    if (Class.class == 0) {
                        // goto LABEL_360;
                    }
                    v80 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v79 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
                    v79 = env;
                    if (String.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v80, 1, String.class);
                    v79 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v80, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_275;
                    }
                    v87 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    // goto LABEL_275;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_275;
                    }
                    v89 = env;
                    v432 = NativeSupport.raw(a1, "a");
                    v449 = v77.findStatic();
                    // goto LABEL_275;
                    v79 = env;
                    if (Class.class == 0) {
                        // goto LABEL_360;
                    }
                    v93 = NativeSupport.raw(a1, 2, Class.class, 0, v432, v87);
                    if (Integer.class == 0) {
                        // goto LABEL_275;
                    }
                    v97 = env;
                    v98 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v93[0] = v98;
                    if (Long.class == 0) {
                        // goto LABEL_275;
                    }
                    v97 = env;
                    v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v93[1] = v102;
                    if (MethodType.class == 0) {
                        // goto LABEL_275;
                    }
                    v104 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v79 = env;
                    if (Object.class == 0) {
                        // goto LABEL_360;
                    }
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0, v93);
                    v106[0] = v77;
                    v106[1] = "y";
                    v106[2] = v104;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_275;
                    }
                    v448 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_275;
                    }
                    v448 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v112 = NewGlobalRef(v448);
                    v448 = sub_46EF4360ED20(a1, 85022, v112);
                    // label LABEL_103:
                    v30 = env;
                    if (Object.class == 0) {
                        // goto LABEL_395;
                    }
                    v114 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v118 = Integer.valueOf();
                    v114[0] = v118;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_365;
                    }
                    v122 = Long.valueOf();
                    v114[1] = v122;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_365;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_365;
                    }
                    v126 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (System.class == 0) {
                        // goto LABEL_365;
                    }
                    if (System.class == 0) {
                        // goto LABEL_365;
                    }
                    v30 = env;
                    if (System.getProperty == 0) {
                        // goto LABEL_395;
                    }
                    v445 = NativeSupport.raw(a1, System.class, System.getProperty, v126);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (String.class == 0) {
                        // goto LABEL_365;
                    }
                    if (self.toLowerCase == 0) {
                        // goto LABEL_365;
                    }
                    if (v445 == 0) {
                        // goto LABEL_363;
                    }
                    v445 = v445.toLowerCase();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (((int)(NativeSupport.raw(85023, v448))) != 0) {
                        // label LABEL_154:
                        v30 = env;
                        if (Object.class == 0) {
                            // goto LABEL_395;
                        }
                        v165 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v165[0] = v444;
                        v165[1] = v445;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_365;
                        }
                        v169 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        // label LABEL_161:
                        v171 = env;
                        if (C0E.class == 0) {
                            // goto LABEL_407;
                        }
                        v172 = NativeSupport.raw(a1, C0E.class);
                        if (v172 == 0) {
                            // goto LABEL_365;
                        }
                        if (C0E.class == 0) {
                            // goto LABEL_365;
                        }
                        if (C0E.class == 0) {
                            // goto LABEL_365;
                        }
                        if (self. >= init>) {
                            // goto LABEL_365;
                        }
                        if (v172 == 0) {
                            // goto LABEL_363;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v445 = 6209;
                        v446 = v14 ^ 0x274313E393F6A74F;
                        if (((int)(NativeSupport.raw(85027, v448))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_365;
                            }
                            if (lookup == 0) {
                                // goto LABEL_365;
                            }
                            v389 = Object.lookup();
                            // goto LABEL_365;
                            v30 = env;
                            if (Class.class == 0) {
                                // goto LABEL_395;
                            }
                            v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v30 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_395;
                            }
                            NativeSupport.raw(a1, v391, 0, MethodHandles.Lookup.class);
                            v30 = env;
                            if (String.class == 0) {
                                // goto LABEL_395;
                            }
                            NativeSupport.raw(a1, v391, 1, String.class);
                            v30 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_395;
                            }
                            NativeSupport.raw(a1, v391, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_365;
                            }
                            v397 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            // goto LABEL_365;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_365;
                            }
                            v171 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_407;
                            }
                            v439 = NativeSupport.raw(a1, "a");
                            v450 = v389.findStatic();
                            // goto LABEL_365;
                            v30 = env;
                            if (Class.class == 0) {
                                // goto LABEL_395;
                            }
                            v403 = NativeSupport.raw(a1, 2, Class.class, 0, v439, v397);
                            if (Integer.class == 0) {
                                // goto LABEL_365;
                            }
                            v211 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_408;
                            }
                            v407 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v403[0] = v407;
                            if (Long.class == 0) {
                                // goto LABEL_365;
                            }
                            v211 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_408;
                            }
                            v411 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v403[1] = v411;
                            if (MethodType.class == 0) {
                                // goto LABEL_365;
                            }
                            v413 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            v30 = env;
                            if (Object.class == 0) {
                                // goto LABEL_395;
                            }
                            v415 = NativeSupport.raw(a1, 3, Object.class, 0, v403);
                            v415[0] = v389;
                            v415[1] = "y";
                            v415[2] = v413;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_365;
                            }
                            v448 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_365;
                            }
                            v448 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            v421 = NewGlobalRef(v448);
                            v448 = sub_46EF4360ED20(a1, 85027, v421);
                        }
                        v30 = env;
                        if (Object.class == 0) {
                            // goto LABEL_395;
                        }
                        v177 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_365;
                        }
                        v181 = Integer.valueOf();
                        v177[0] = v181;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_365;
                        }
                        v185 = Long.valueOf();
                        v177[1] = v185;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_365;
                        }
                        v189 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (C0E.class == 0) {
                            // goto LABEL_365;
                        }
                        if (self.R == 0) {
                            // goto LABEL_365;
                        }
                        if (v172 == 0) {
                            // goto LABEL_363;
                        }
                        v172.R(v189);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v445 = 9626;
                        v446 = v14 ^ 0x5A58CFD4F17E9A97;
                        if (((int)(NativeSupport.raw(85034, v448))) != 0) {
                            // label LABEL_217:
                            v30 = env;
                            v228 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Integer.class == 0) {
                                // goto LABEL_365;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_365;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_365;
                            }
                            v232 = Integer.valueOf();
                            v228[0] = v232;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_365;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_365;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_365;
                            }
                            v236 = Long.valueOf();
                            v228[1] = v236;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_365;
                            }
                            v240 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (C0E.class == 0) {
                                // goto LABEL_365;
                            }
                            if (self.R == 0) {
                                // goto LABEL_365;
                            }
                            if (v172 != 0) {
                                v172.R(v240);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                if (self.toString == 0) {
                                    // goto LABEL_365;
                                }
                                if (v172 != 0) {
                                    v444 = v172.toString();
                                    return null;
                                    // goto LABEL_365;
                                }
                            }
                            // label LABEL_363:
                            v211 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_365;
                            // goto LABEL_408;
                            // label LABEL_395:
                            v387 = NativeSupport.raw(a1);
                            // goto LABEL_396;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_365;
                        }
                        if (lookup == 0) {
                            // goto LABEL_365;
                        }
                        v192 = Object.lookup();
                        // goto LABEL_365;
                        v30 = env;
                        if (Class.class == 0) {
                            // goto LABEL_395;
                        }
                        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v30 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_395;
                        }
                        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
                        v30 = env;
                        if (String.class == 0) {
                            // goto LABEL_395;
                        }
                        NativeSupport.raw(a1, v194, 1, String.class);
                        v30 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_395;
                        }
                        NativeSupport.raw(a1, v194, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_365;
                        }
                        v201 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        // goto LABEL_365;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_365;
                        }
                        v171 = env;
                        v434 = NativeSupport.raw(a1, "a");
                        v192.findStatic();
                        // goto LABEL_365;
                        v30 = env;
                        if (Class.class == 0) {
                            // goto LABEL_395;
                        }
                        v207 = NativeSupport.raw(a1, 2, Class.class, 0, v434, v201);
                        v211 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_408;
                        }
                        v212 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v207[0] = v212;
                        v211 = env;
                        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v207[1] = v216;
                        if (MethodType.class == 0) {
                            // goto LABEL_365;
                        }
                        v218 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v30 = env;
                        if (Object.class == 0) {
                            // goto LABEL_395;
                        }
                        v220 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                        v220[0] = v192;
                        v220[1] = "y";
                        v220[2] = v218;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_365;
                        }
                        v448 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_365;
                        }
                        v448 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v226 = NewGlobalRef(v448);
                        v448 = sub_46EF4360ED20(a1, 85034, v226);
                        // goto LABEL_217;
                        // label LABEL_408:
                        v387 = NativeSupport.raw(a1);
                        // label LABEL_396:
                        v287 = env;
                        if ((NativeSupport.raw(a1, v387, Exception.class)) != 0) {
                            // goto LABEL_399;
                        }
                        // goto LABEL_406;
                        // goto LABEL_405;
                        // label LABEL_365:
                        v387 = NativeSupport.exceptionOccurred();
                        // goto LABEL_396;
                        // label LABEL_407:
                        v387 = NativeSupport.raw(a1);
                        // goto LABEL_396;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_365;
                    }
                    if (lookup == 0) {
                        // goto LABEL_365;
                    }
                    v132 = Object.lookup();
                    v89 = env;
                    v449 = NativeSupport.raw(a1, "\u0001 \u0001");
                    // goto LABEL_365;
                    v30 = env;
                    if (Class.class == 0) {
                        // goto LABEL_395;
                    }
                    v135 = NativeSupport.raw(a1, 5, Class.class, 0);
                    v30 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_395;
                    }
                    NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                    v30 = env;
                    if (String.class == 0) {
                        // goto LABEL_395;
                    }
                    NativeSupport.raw(a1, v135, 1, String.class);
                    v79 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v135, 2, MethodType.class);
                    v79 = env;
                    if (String.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v135, 3, String.class);
                    v79 = env;
                    if (Object[].class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, v135, 4, Object[].class);
                    if (MethodType.class == 0) {
                        // goto LABEL_275;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_275;
                    }
                    v145 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    // goto LABEL_275;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_275;
                    }
                    v89 = env;
                    v433 = NativeSupport.raw(a1, "makeConcatWithConstants");
                    v132.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (String.class == 0) {
                        // goto LABEL_275;
                    }
                    v79 = env;
                    v152 = NativeSupport.raw(a1, 2, Class.class, 0, v433, v145);
                    v152[0] = String.class;
                    v152[1] = String.class;
                    v154 = MethodType.methodType();
                    v79 = env;
                    v157 = NativeSupport.raw(a1, 4, Object.class, 0, v152);
                    v157[0] = v132;
                    v157[1] = "makeConcatWithConstants";
                    v157[2] = v154;
                    v157[3] = v449;
                    v448 = InternalUtil.invokeMethodHandle();
                    v448 = InternalUtil.spreadOf();
                    v163 = NewGlobalRef(v448);
                    v448 = sub_46EF4360ED20(a1, 85023, v163);
                    // goto LABEL_154;
                    // goto LABEL_275;
                    // goto LABEL_360;
                    // label LABEL_275:
                    v284 = NativeSupport.exceptionOccurred();
                    // goto LABEL_276;
                    // label LABEL_360:
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_276;
                    // goto LABEL_361;
                    // label LABEL_362:
                    v284 = NativeSupport.raw(a1);
                    // label LABEL_276:
                    v287 = env;
                    if ((NativeSupport.raw(a1, v284, Exception.class)) != 0) {
                        // label LABEL_399:
                        H9.p(&Dz.e);
                        return null;
                    }
                    // label LABEL_406:
                    Throw(v284);
                    return null;
                    // label LABEL_405:
                    NativeSupport.raw(a1);
                    // goto LABEL_406;
                    // label LABEL_361:
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_276;
                }
                // goto LABEL_239;
            }
        }
        // label LABEL_242:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3828fec0  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef3828fed0  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String a(byte[] arg0) {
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack));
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

    // native EA: 0x46ef382907c0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x211F;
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
        if (Dz.class == 0) {
            // goto LABEL_186;
        }
        if (Dz.c == 0) {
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
        if (Dz.c == 0) {
            // goto LABEL_183;
        }
        v129 = Dz.c.get(v9);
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
        if (Dz.class == 0) {
            // goto LABEL_23;
        }
        if (Dz.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Dz.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Dz.class, Dz.d);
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
        if (((int)(NativeSupport.raw(85010, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 85010, v84);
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
        if (((int)(NativeSupport.raw(85012, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 85012, v108);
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
                    v129 = NativeSupport.raw(a1, Dz.class, Dz.d);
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
                                    if (Dz.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Dz.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(85016, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 85016, v112);
                                    }
                                    if (Dz.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Dz.b[0].getBytes(v106);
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
                                    v129 = Dz.a(v129);
                                    if (Dz.c == 0) {
                                        break;
                                    }
                                    v129 = Dz.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(85014, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x7A0044002F0061);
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
                v30 = sub_46EF4360ED20(a1, 85014, v58);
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

    // native EA: 0x46ef38297740  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef38297810  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Dz.a(v67);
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

    // native EA: 0x46ef38298350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Dz.class == 0) {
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
        if (Dz.class == 0) {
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
        if (((int)(NativeSupport.raw(85019, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 85019, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(85020, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 85020, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(85021, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 85021, v82);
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
            super.<init>(v89, Dz.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef38299500  ((JJ)I)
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
        if (Dz.class == 0) {
            // goto LABEL_138;
        }
        if (Dz.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dz.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Dz.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Dz.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Dz.class == 0) {
            // goto LABEL_138;
        }
        if (Dz.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dz.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Dz.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Dz.f[0] != 0) && ((Dz.f[0] instanceof String) != 0)) {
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
                    v62 = ((-33) + ((v5 >> 35) & 0x7F)) + ((((-33) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Dz.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Dz.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Dz.f[0].toCharArray();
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
                        if (Dz.class == 0) {
                            break;
                        }
                        if (Dz.g == 0) {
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
                        if (Dz.g == 0) {
                            // goto LABEL_135;
                        }
                        Dz.g[(int)v6] = v50;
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

    // native EA: 0x46ef3829a3c0  (()V)
    // lift confidence: low
    private static void a() {
            long v24;
            long v26;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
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
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            Object[] v90 = new Object[4];
            Object[] v93 = new Object[4];
            Object[] v95 = new Object[5];
            Object[] v98 = new Object[5];
            Object[] v100 = new Object[8];
            Object[] v103 = new Object[4];
            Object[] v104 = new Object[4];
            Object[] v105 = new Object[11];

        if (((int)(NativeSupport.raw(85024, v73))) != 0) {
            if (Dz.f == 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            v24 = NativeSupport.newString(&0x2B002700430070);
            v73 = v24.intern();
            v26 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 85024, v26);
            if (Dz.f == 0) {
                // goto LABEL_52;
            }
        }
        Dz.f[0] = v73;
        if (((int)(NativeSupport.raw(85025, v72))) != 0) {
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(&0x350043001C0026);
            v72 = v28.intern();
            v30 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 85025, v30);
        }
        Dz.f[1] = v72;
        if (((int)(NativeSupport.raw(85026, v71))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x5E001E0045007C);
            v71 = v31.intern();
            v33 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 85026, v33);
        }
        Dz.f[2] = v71;
        if (((int)(NativeSupport.raw(85028, v70))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v70 = v34.intern();
            v36 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 85028, v36);
        }
        Dz.f[3] = v70;
        if (((int)(NativeSupport.raw(85029, v69))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v69 = v37.intern();
            v39 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 85029, v39);
        }
        Dz.f[4] = v69;
        if (((int)(NativeSupport.raw(85030, v68))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x3F000B00400042);
            v68 = v40.intern();
            v42 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 85030, v42);
        }
        Dz.f[5] = v68;
        Dz.f[6] = Integer.TYPE;
        if (((int)(NativeSupport.raw(85031, v67))) != 0) {
            if (Dz.g != 0) {
                // goto LABEL_32;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v67 = v43.intern();
            v45 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 85031, v45);
            if (Dz.g != 0) {
                // label LABEL_32:
                Dz.g[6] = v67;
                if (((int)(NativeSupport.raw(85032, v66))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v66 = v46.intern();
                    v48 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 85032, v48);
                }
                Dz.f[7] = v66;
                if (((int)(NativeSupport.raw(85033, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v65 = v49.intern();
                    v51 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 85033, v51);
                }
                Dz.f[8] = v65;
                if (((int)(NativeSupport.raw(85035, v64))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v64 = v52.intern();
                    v54 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 85035, v54);
                }
                Dz.f[9] = v64;
                if (((int)(NativeSupport.raw(85036, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v63 = v55.intern();
                    v57 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 85036, v57);
                }
                Dz.f[10] = v63;
                if (((int)(NativeSupport.raw(85037, v62))) != 0) {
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
                    v58 = NativeSupport.newString(stack);
                    v62 = v58.intern();
                    v60 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 85037, v60);
                }
                Dz.f[11] = v62;
                return;
            }
        }
        // label LABEL_52:
    }

    // native EA: 0x46ef3829b780  ((JJ)Ljava/lang/Class;)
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

        v53 = Dz.a(arg0);
        v54 = v53;
        if (Dz.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Dz.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Dz.f[0] == 0) || (v15 = Dz.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Dz.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Dz.class == 0) {
            // goto LABEL_41;
        }
        if (Dz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Dz.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Dz.class, Dz.g);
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
        if (Dz.class == 0) {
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
        if (Dz.class == 0) {
            // goto LABEL_41;
        }
        if (Dz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Dz.class, Dz.f);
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

    // native EA: 0x46ef3829bf60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3829c3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        v30 = Dz.a(arg0);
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
                if (Dz.class == 0) {
                    // goto LABEL_4;
                }
                if (Dz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Dz.b(v30);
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

    // native EA: 0x46ef3829c7c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        v150 = Dz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Dz.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Dz.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.f[0] != 0) {
            v16 = Dz.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Dz.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Dz.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Dz.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Dz.g[0] != 0) {
                        v150 = Dz.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Dz.g[0] != 0) {
                            v150 = Dz.g[0].substring(v151);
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
                            if (Dz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Dz.b(v150);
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
                            if (Dz.g[0] != 0) {
                                v150 = Dz.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Dz.g[0] != 0) {
                                    v150 = Dz.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Dz.g[0] != 0) {
                                        v150 = Dz.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Dz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Dz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Dz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Dz.f == 0) {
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
                                                if (Dz.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Dz.f[(int)v151] = v124;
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
                                                        if (Dz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Dz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Dz.b(v150);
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
                                            if (Dz.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dz.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85038, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85038, v94);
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
                                                if (((int)(NativeSupport.raw(85039, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85039, v148);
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
                                            if (Dz.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dz.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Dz.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Dz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Dz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Dz.b(&0x1DDB333EDB6AA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Dz.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Dz.class == 0) {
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
        v108 = Dz.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Dz.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Dz.f[0].getKey();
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

    // native EA: 0x46ef3829e7a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3829ef20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        v37 = Dz.a(arg0);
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
                if (Dz.class == 0) {
                    // goto LABEL_4;
                }
                if (Dz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Dz.b(v37);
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

    // native EA: 0x46ef3829f380  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        v315 = Dz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Dz.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Dz.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Dz.f[0] == 0) || (v16 = Dz.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Dz.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Dz.f[0] != 0) {
                v315 = Dz.f[0].getKey();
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
        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.b == 0) {
            // goto LABEL_4;
        }
        v315 = Dz.b(v315);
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
                if (Dz.class == 0) {
                    // goto LABEL_4;
                }
                if (Dz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Dz.b(v315);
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
        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Dz.a == 0) {
                // goto LABEL_4;
            }
            v315 = Dz.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(85040, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85040, v105);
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
                v315 = Dz.b(&0x1DDB333EDB6AA);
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
                            if (Dz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Dz.b(v315);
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
                        if (Dz.f == 0) {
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
                        if (Dz.f == 0) {
                            // goto LABEL_289;
                        }
                        Dz.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85041, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85041, v172);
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
                        if (((int)(NativeSupport.raw(85042, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85042, v197);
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
                        if (Dz.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dz.f[0].getName();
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
                        if (Dz.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dz.f[0].getName();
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
                                if (((int)(NativeSupport.raw(85046, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85046, v223);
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
                        if (Dz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Dz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Dz.b(&0x1DDB333EDB6AA);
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
            if (Dz.class == 0) {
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

    // native EA: 0x46ef382a28a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 86)) > 0x13) || (, !(_bittest(&524305, (int)(v139 - 86))))) {
            if (((int)v139) != 240) {
                if (Dz.class == 0) {
                    // goto LABEL_19;
                }
                if (Dz.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Dz.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Dz.class, Dz.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Dz.f == 0) {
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
                v139 = NativeSupport.raw(a1, Dz.class, Dz.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Dz.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Dz.class, Dz.a, arg4);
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
                                    if (v139 == 98) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 110) {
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
        if (Dz.class == 0) {
            // goto LABEL_19;
        }
        if (Dz.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Dz.class, Dz.c, arg4);
        v20 = env;
        if (Dz.f == 0) {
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
        v139 = NativeSupport.raw(a1, Dz.class, Dz.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Dz.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Dz.class, Dz.a, arg4);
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
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 90:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 86:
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
        if (((int)(NativeSupport.raw(85043, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 85043, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85044, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 85044, v111);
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
        if (((int)(NativeSupport.raw(85045, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 85045, v114);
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

    // native EA: 0x46ef382a46b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Dz.a(arg0);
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

    // native EA: 0x46ef382a4d30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Dz.class == 0) {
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
        if (Dz.class == 0) {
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
        if (((int)(NativeSupport.raw(85047, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 85047, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(85048, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 85048, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(85049, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 85049, v79);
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
            super.<init>(v86, Dz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef382a5ee0  (()V)
    // lift confidence: low
    private static void _1450b644b82db51e0af2e1f127c4a504() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v78;
            int v82;
            int v84;
            int v85;
            int v86;
            int v90;
            long v91;
            long v101;
            long v102;
            long v103;
            long v105;
            long v107;
            long v109;
            long v114;
            long v115;
            int v116;
            int v119;
            long v120;
            int v121;
            int v124;
            int v128;
            int v129;
            int v130;
            long v131;
            long v133;
            int v135;
            long v136;
            int v139;
            int v141;
            int v142;
            long v148;
            long v153;
            long v154;
            long v156;
            long v160;
            long v161;
            long v162;
            long v164;
            long v168;
            long v171;
            int v172;
            int v173;
            long v180;
            long v190;
            long v196;
            long v204;
            long v207;
            long v210;
            long v213;
            long v219;
            int v220;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v245;
            long v248;
            long v249;
            byte v256;
            byte v257;
            byte v258;
            long v263;
            long v267;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v306;
            int v307;
            long v309;
            int v310;
            Object[] v311 = new Object[2];
            Object[] v313 = new Object[4];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[10];
            Object[] v319 = new Object[14];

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
            // goto LABEL_260;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vu == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        Dz.a = odd.vu(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Dz.f == 0) {
            // goto LABEL_4;
        }
        Dz.f = new Object[(int)12];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Dz.g == 0) {
            // goto LABEL_4;
        }
        Dz.g = new String[(int)12];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        Dz.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_260;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.class == 0) {
            // goto LABEL_4;
        }
        if (Dz.d == 0) {
            // goto LABEL_4;
        }
        Dz.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Dz.a ^ 0x296ABAAC021C;
        if (((int)(NativeSupport.raw(85053, v275))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v275 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v275);
            v31 = sub_46EF4360ED20(env, 85053, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(85054, v274))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v274 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v274);
            v36 = sub_46EF4360ED20(env, 85054, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(Dz.a);
            v245 = (int)(((int)(v42 >>> 32)) >>> 32);
            v267 = (byte)v42;
            v245 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_263:
                // label LABEL_261:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v245);
            while (1) {
                v245 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_263;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v245);
                if (0 >= 0xFF) {
                    v309 = Cipher.getInstance(v31);
                    v310 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v310;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v309 == 0) {
                            break;
                        }
                        v309.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)4];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(85056, v273))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v273 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v273);
                                v74 = sub_46EF4360ED20(env, 85056, v77);
                            }
                            v78 = sub_46EF4360F510(env, v74);
                            // label LABEL_95:
                            v248 = v56;
                            v90 = (-1) + 1;
                            v91 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v91 = (24 + (-1)) + 1;
                            if (v74 == 0) {
                                break;
                            }
                            while (1) {
                                v263 = v248;
                                v101 = v74.substring((-1) + 1, v91);
                                if (((int)(NativeSupport.raw(85058, v271))) != 0) {
                                } else {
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
                                    v271 = v103.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v105 = NewGlobalRef(v271);
                                    v102 = sub_46EF4360ED20(env, 85058, v105);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v101 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v107 = v101.getBytes(v102);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v109 = v35.doFinal(v107);
                                if (Dz.class == 0) {
                                    break;
                                }
                                if (Dz.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((Dz.a(v35.doFinal(v107))) == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v115 = Dz.a(v35.doFinal(v107)).intern();
                                if (((int)v263) >= 0xFF) {
                                    v114 = -1;
                                } else {
                                    v116 = v263 + 1;
                                }
                                if (((int)v114) != 0) {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v119 = v90 + 24;
                                    if ((v90 + 24) < v78) {
                                        v139 = v90 + 24;
                                        if (v74 == 0) {
                                            // goto LABEL_260;
                                        }
                                        v141 = 0 + 1;
                                        v142 = v74.charAt(v119);
                                        v82 = v116 + 1;
                                        v84 = v74.charAt(v119);
                                        v85 = 0 + 1;
                                        if (v116 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(85057, v272))) != 0) {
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
                                        v131 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v272 = v131.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v133 = NewGlobalRef(v272);
                                        v120 = sub_46EF4360ED20(env, 85057, v133);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v129 = sub_46EF4360F510(env, v120);
                                } else {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v121 = v90 + 24;
                                    if ((v90 + 24) >= v78) {
                                        if (Dz.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Dz.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        Dz.b = v72;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v148 = new ConcurrentHashMap();
                                        if (v148 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v148 == 0) {
                                            // goto LABEL_260;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Dz.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Dz.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        Dz.c = v148;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(85059, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v154 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v270 = v154.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v156 = NewGlobalRef(v270);
                                            v153 = sub_46EF4360ED20(env, 85059, v156);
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
                                        v160 = Cipher.getInstance(v153);
                                        if (((int)(NativeSupport.raw(85060, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v162 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v269 = v162.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v164 = NewGlobalRef(v269);
                                            v161 = sub_46EF4360ED20(env, 85060, v164);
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
                                        v168 = new byte[8];
                                        if (v168 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v245 = __PAIR64__((int)(v42 >>> 32), v267);
                                        if ((((int)0) >= v168.length) || (((int)0) < 0)) {
                                            // goto LABEL_263;
                                        }
                                        NativeSupport.setByteArrayRegion(v168, (int)0, 1, v245);
                                        while (1) {
                                            v249 = 1;
                                            v180 = ((long)(v30 << 8)) >> 56;
                                            v245 = (int)(((int)(v180 >>> 32)) >>> 32);
                                            v245 = (byte)v180;
                                            if (v168 == 0) {
                                                // goto LABEL_260;
                                            }
                                            if ((((int)1) >= v168.length) || (((int)1) < 0)) {
                                                // goto LABEL_263;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)1, 1, v245);
                                            if (v116 >= 0xFF) {
                                                v306 = Cipher.getInstance(v153);
                                                v307 = SecretKeyFactory.getInstance(v161);
                                                SecretKeyFactory.getInstance(v161) = v307;
                                            } else {
                                                ++v173;
                                            }
                                            v172 = v249 + 1;
                                            v171 = 8 + 8;
                                            v263 = 0;
                                            if (v171 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v168 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                super.<init>(v168);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v161)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v190 = new IvParameterSpec();
                                                if (v190 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v190 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                super.<init>(new byte[8]);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.init == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v306 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v306.init(2, SecretKeyFactory.getInstance(v161).generateSecret(v168), v190);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v196 = new byte[8];
                                                if (v196 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v258 = (int)(SHIBYTE(0x9560C2210A57201E));
                                                NativeSupport.setByteArrayRegion(v196, (int)0, 1, v258, Cipher.class);
                                                if (((int)1) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v257 = (int)(SBYTE6(0x9560C2210A57201E));
                                                NativeSupport.setByteArrayRegion(v196, (int)1, 1, v257);
                                                if (((int)2) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v256 = (int)(SBYTE5(0x9560C2210A57201E));
                                                NativeSupport.setByteArrayRegion(v196, (int)2, 1, v256);
                                                v204 = (int)(0x9560C2210A57201E >>> 32);
                                                v204 = SBYTE4(0x9560C2210A57201E);
                                                if (((int)3) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)3, 1, v204);
                                                v207 = 0x9560C2210A57201E >> 24;
                                                v207 = SBYTE3(0x9560C2210A57201E);
                                                if (((int)4) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)4, 1, v207);
                                                v210 = 0x9560C2210A57201E >> 16;
                                                v210 = SBYTE2(0x9560C2210A57201E);
                                                if (((int)5) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)5, 1, v210);
                                                v213 = 0x9560C2210A57201E >> 8;
                                                v213 = SBYTE1(0x9560C2210A57201E);
                                                if (((int)6) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)6, 1, v213);
                                                if ((((int)7) >= v196.length) || (((int)7) < 0)) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)7, 1, &0x9560C2210A57201E);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v160 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v219 = v160.doFinal(v196);
                                                if ((v160.doFinal(v196)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v220 = v160.doFinal(v196).length;
                                                if ((((int)0) < v220) && (((int)0) >= 0)) {
                                                    v221 = GetPrimitiveArrayCritical(v219, 0);
                                                    ReleasePrimitiveArrayCritical(v219, v221, 2);
                                                    if ((((int)1) < v219.length) && (((int)1) >= 0)) {
                                                        v223 = GetPrimitiveArrayCritical(v219, 0);
                                                        ReleasePrimitiveArrayCritical(v219, v223, 2);
                                                        if ((((int)2) < v219.length) && (((int)2) >= 0)) {
                                                            v225 = GetPrimitiveArrayCritical(v219, 0);
                                                            ReleasePrimitiveArrayCritical(v219, v225, 2);
                                                            if ((((int)3) < v219.length) && (((int)3) >= 0)) {
                                                                v227 = GetPrimitiveArrayCritical(v219, 0);
                                                                ReleasePrimitiveArrayCritical(v219, v227, 2);
                                                                if ((((int)4) < v219.length) && (((int)4) >= 0)) {
                                                                    v229 = GetPrimitiveArrayCritical(v219, 0);
                                                                    ReleasePrimitiveArrayCritical(v219, v229, 2);
                                                                    if ((((int)5) < v219.length) && (((int)5) >= 0)) {
                                                                        v231 = GetPrimitiveArrayCritical(v219, 0);
                                                                        ReleasePrimitiveArrayCritical(v219, v231, 2);
                                                                        if ((((int)6) < v219.length) && (((int)6) >= 0)) {
                                                                            v233 = GetPrimitiveArrayCritical(v219, 0);
                                                                            ReleasePrimitiveArrayCritical(v219, v233, 2);
                                                                            if ((((int)7) < v219.length) && (((int)7) >= 0)) {
                                                                                v235 = GetPrimitiveArrayCritical(v219, 0);
                                                                                ReleasePrimitiveArrayCritical(v219, v235, 2);
                                                                                if (((int)(v263 - 255)) <= 0xFFFFFEFF) {
                                                                                }
                                                                                Dz.e = 0x9560C2210A57201E;
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_263;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v35 == 0) {
                                        // goto LABEL_260;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v124 = v35.charAt(v121);
                                    if (v116 == 255) {
                                    } else {
                                        v130 = v116 + 1;
                                        v128 = v35.charAt(v121);
                                    }
                                }
                                v248 = v130;
                                v135 = 0x9560C2210A57201E + 1;
                                v136 = (int)(((int)((0x9560C2210A57201E + 1) >>> 32)) >>> 32);
                                v136 = (v128 + 0x9560C2210A57201E) + 1;
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                v86 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_260:
            // goto LABEL_261;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
