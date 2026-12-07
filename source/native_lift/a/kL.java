package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kL
public class kL {

    private static String r; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public kL() {
        // non-native constructor; body in original jar
    }

    public static CEi a(wX arg0, CNZ arg1, sG arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3baff0b0  ((La/CNZ;La/sG;)Ljava/lang/String;)
    // lift confidence: low
    private static String p(CNZ arg0, sG arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v56;
            long v60;
            long v64;
            long v65;
            long v71;
            long v73;
            long v80;
            long v85;
            long v95;
            long v97;
            long v103;
            long v105;
            long v109;
            long v113;
            long v117;
            long v119;
            long v121;
            long v124;
            long v132;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v159;
            long v165;
            long v169;
            long v176;
            long v177;
            long v181;
            long v183;
            long v189;
            long v192;
            long v194;
            long v199;
            long v200;
            long v204;
            long v205;
            long v208;
            long v210;
            long v217;
            long v222;
            long v231;
            long v233;
            long v239;
            long v241;
            long v246;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v266;
            long v275;
            long v277;
            long v283;
            long v287;
            long v289;
            long v294;
            long v295;
            long v299;
            long v304;
            long v306;
            long v313;
            long v318;
            long v321;
            long v330;
            long v332;
            long v336;
            long v339;
            long v341;
            long v348;
            long v353;
            long v356;
            long v364;
            long v366;
            long v372;
            long v374;
            long v375;
            long v379;
            long v383;
            long v387;
            long v389;
            long v391;
            long v398;
            long v403;
            long v408;
            long v414;
            long v416;
            long v422;
            long v424;
            long v425;
            long v427;
            long v434;
            long v436;
            long v440;
            long v444;
            long v445;
            long v449;
            long v451;
            long v453;
            long v459;
            long v463;
            long v468;
            long v469;
            long v473;
            long v475;
            long v477;
            long v484;
            long v489;
            long v498;
            long v500;
            long v506;
            long v507;
            long v509;
            long v510;
            long v512;
            long v514;
            long v517;
            long v527;
            long v534;
            long v536;
            long v539;
            long v543;
            long v545;
            long v549;
            long v556;
            long v567;
            long v573;
            long v574;
            long v575;
            long v576;
            long v579;
            long v580;
            long v582;
            long v583;
            long v584;

        v11 = kL.a ^ 0x48A3A60B8007;
        if (((int)(NativeSupport.raw(32233, v573))) == 0) {
            v121 = Object.lookup();
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            v580 = v121.findStatic();
            return null;
            v137 = new Class[2];
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v121;
            v148[1] = "\u00ee";
            v148[2] = v146;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 32233, v154);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // goto LABEL_203;
        }
        if (((int)(NativeSupport.raw(32235, v573))) != 0) {
            // goto LABEL_17;
        }
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        if (lookup == 0) {
            // goto LABEL_133;
        }
        v156 = Object.lookup();
        // goto LABEL_133;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_158;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v159, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v159, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_133;
        }
        v165 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (kL.class == 0) {
            // goto LABEL_133;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v169 = env;
        if (self.findStatic == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v556 = NativeSupport.raw(a1, aBxes);
        v580 = v156.findStatic();
        // goto LABEL_133;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_158;
        }
        v584 = NativeSupport.raw(a1, 2, Class.class, 0, v556, v165, MethodHandles.Lookup.class, v573);
        if (Long.class == 0) {
            // label LABEL_133:
            v157 = NativeSupport.exceptionOccurred();
            // goto LABEL_159;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            v157 = NativeSupport.raw(a1);
            // label LABEL_159:
            v192 = env;
            if ((NativeSupport.raw(a1, v157, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32237, v573))) == 0) {
                    v208 = Object.lookup();
                    return null;
                    v210 = new Class[3];
                    v210[0] = MethodHandles.Lookup.class;
                    v210[1] = String.class;
                    v210[2] = MethodType.class;
                    v217 = MethodType.methodType();
                    return null;
                    v208.findStatic();
                    return null;
                    v222 = new Class[3];
                    v222[0] = Object.class;
                    v222[1] = Long.TYPE;
                    v222[2] = Long.TYPE;
                    v231 = MethodType.methodType();
                    v233 = new Object[3];
                    v233[0] = v208;
                    v233[1] = "\u00ee";
                    v233[2] = v231;
                    v573 = InternalUtil.invokeMethodHandle();
                    v573 = InternalUtil.spreadOf();
                    v239 = NewGlobalRef(v573);
                    v573 = sub_46EF4360ED20(a1, 32237, v239);
                }
                v194 = new Object[3];
                v194[0] = v157;
                v199 = Long.valueOf();
                v194[1] = v199;
                v200 = Long.valueOf();
                v194[2] = v200;
                v204 = InternalUtil.invokeSpread();
                if (v204 == 0) {
                    // goto LABEL_284;
                }
                // label LABEL_172:
                v205 = env;
                // label LABEL_407:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_406:
            v205 = env;
            // goto LABEL_407;
            // label LABEL_405:
            NativeSupport.raw(a1);
            // goto LABEL_406;
        }
        v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v584[0] = v177;
        v584[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_133;
        }
        v181 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_158;
        }
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v584);
        v183[0] = v156;
        v183[1] = "n";
        v183[2] = v181;
        if (InternalUtil.class == 0) {
            // goto LABEL_133;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_133;
        }
        v573 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_133;
        }
        v573 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        v189 = NewGlobalRef(v573);
        v573 = sub_46EF4360ED20(a1, 32235, v189);
        // label LABEL_17:
        v26 = env;
        if (Object.class == 0) {
            // label LABEL_158:
            v157 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v13);
        if (Long.class == 0) {
            // goto LABEL_133;
        }
        if (Long.class == 0) {
            // goto LABEL_133;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_133;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_133;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_133;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_133;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (v204 == v38) {
            if (((int)(NativeSupport.raw(32238, v573))) == 0) {
                v339 = Object.lookup();
                return null;
                v341 = new Class[3];
                v341[0] = MethodHandles.Lookup.class;
                v341[1] = String.class;
                v341[2] = MethodType.class;
                v348 = MethodType.methodType();
                return null;
                v339.findStatic();
                return null;
                v353 = new Class[3];
                v356 = env;
                NativeSupport.raw(a1, v353, 0, Object.class);
                v353[1] = Long.TYPE;
                v353[2] = Long.TYPE;
                v364 = MethodType.methodType();
                v366 = new Object[3];
                v366[0] = v339;
                v366[1] = "\u00ee";
                v366[2] = v364;
                v573 = InternalUtil.invokeMethodHandle();
                v573 = InternalUtil.spreadOf();
                v372 = NewGlobalRef(v573);
                v573 = sub_46EF4360ED20(a1, 32238, v372);
            }
            v40 = new Object[3];
            v40[0] = arg1;
            v45 = Long.valueOf();
            v40[1] = v45;
            v46 = Long.valueOf();
            v40[2] = v46;
            v50 = InternalUtil.invokeSpread();
            if (v50 != 0) {
                v575 = 11490;
                v576 = kL.a ^ 0x1DD1E314F541BBF5;
                if (((int)(NativeSupport.raw(32245, v573))) == 0) {
                    v389 = Object.lookup();
                    return null;
                    v391 = new Class[3];
                    v391[0] = MethodHandles.Lookup.class;
                    v391[1] = String.class;
                    v391[2] = MethodType.class;
                    v398 = MethodType.methodType();
                    return null;
                    v579 = v389.findStatic();
                    return null;
                    v403 = new Class[2];
                    v408 = env;
                    NativeSupport.raw(a1, v403, 0, Integer.TYPE);
                    v403[1] = Long.TYPE;
                    v414 = MethodType.methodType();
                    v416 = new Object[3];
                    v416[0] = v389;
                    v416[1] = "q";
                    v416[2] = v414;
                    v573 = InternalUtil.invokeMethodHandle();
                    v573 = InternalUtil.spreadOf();
                    v422 = NewGlobalRef(v573);
                    v573 = sub_46EF4360ED20(a1, 32245, v422);
                }
                v52 = new Object[2];
                v56 = Integer.valueOf();
                v52[0] = v56;
                v60 = Long.valueOf();
                v52[1] = v60;
                v64 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(32246, v583))) != 0) {
                } else {
                    v507 = NativeSupport.newString(0);
                    v583 = v507.intern();
                    v509 = NewGlobalRef(v583);
                    v65 = sub_46EF4360ED20(a1, 32246, v509);
                }
                if (v50 != 0) {
                    v574 = v50.replace(v64);
                    v574 = kL.h(v574);
                    v575 = 19630;
                    v576 = kL.a ^ 0x6E7ED61450135BBA;
                    if (((int)(NativeSupport.raw(32249, v573))) == 0) {
                        v71 = Object.lookup();
                        return null;
                        v73 = new Class[3];
                        v73[0] = MethodHandles.Lookup.class;
                        v73[1] = String.class;
                        v73[2] = MethodType.class;
                        v80 = MethodType.methodType();
                        return null;
                        v71.findStatic();
                        return null;
                        v85 = new Class[2];
                        v85[0] = Integer.TYPE;
                        v85[1] = Long.TYPE;
                        v95 = MethodType.methodType();
                        v97 = new Object[3];
                        v97[0] = v71;
                        v97[1] = "q";
                        v97[2] = v95;
                        v573 = InternalUtil.invokeMethodHandle();
                        v573 = InternalUtil.spreadOf();
                        v103 = NewGlobalRef(v573);
                        v573 = sub_46EF4360ED20(a1, 32249, v103);
                    }
                    v105 = new Object[2];
                    v109 = Integer.valueOf();
                    v105[0] = v109;
                    v113 = Long.valueOf();
                    v105[1] = v113;
                    v117 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(32250, v582))) != 0) {
                    } else {
                        __rdtsc();
                        v510 = NativeSupport.newString(&41);
                        v582 = v510.intern();
                        v512 = NewGlobalRef(v582);
                        v119 = sub_46EF4360ED20(a1, 32250, v512);
                    }
                    if (((int)(NativeSupport.raw(32251, v573))) == 0) {
                        v514 = Object.lookup();
                        return null;
                        v517 = new Class[5];
                        v517[0] = MethodHandles.Lookup.class;
                        v517[1] = String.class;
                        v517[2] = MethodType.class;
                        v517[3] = String.class;
                        v517[4] = Object[].class;
                        v527 = MethodType.methodType();
                        return null;
                        v514.findStatic();
                        v534 = new Class[3];
                        v534[0] = String.class;
                        v534[1] = String.class;
                        v534[2] = String.class;
                        v536 = MethodType.methodType();
                        v539 = new Object[4];
                        v539[0] = v514;
                        v539[1] = "makeConcatWithConstants";
                        v539[2] = v536;
                        v539[3] = "\u0001\u0001\u0001";
                        v573 = InternalUtil.invokeMethodHandle();
                        v573 = InternalUtil.spreadOf();
                        v543 = NewGlobalRef(v573);
                        v573 = sub_46EF4360ED20(a1, 32251, v543);
                    }
                    v545 = new Object[3];
                    v545[0] = v117;
                    v545[1] = v574;
                    v545[2] = v119;
                    v549 = InternalUtil.invokeSpread();
                    return null;
                }
                // goto LABEL_403;
            }
            v574 = 28868;
            v575 = kL.a ^ 0x27905FC84AFF67D1;
            if (((int)(NativeSupport.raw(32243, v573))) != 0) {
                // label LABEL_315:
                v374 = env;
                v375 = NativeSupport.raw(a1, 2, Object.class, 0, v40);
                v379 = Integer.valueOf();
                v375[0] = v379;
                v383 = Long.valueOf();
                v375[1] = v383;
                v387 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_362;
                // goto LABEL_389;
            }
            // label LABEL_362:
            v425 = NativeSupport.exceptionOccurred();
            // goto LABEL_390;
            v374 = env;
            v427 = NativeSupport.raw(a1, 3, Class.class, 0);
            v374 = env;
            NativeSupport.raw(a1, v427, 0, MethodHandles.Lookup.class);
            v374 = env;
            NativeSupport.raw(a1, v427, 1, String.class);
            v374 = env;
            NativeSupport.raw(a1, v427, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v434 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v436 = env;
            if (self.findStatic != 0) {
                v567 = NativeSupport.raw(a1, "a");
                v424.findStatic();
                // goto LABEL_362;
                v374 = env;
                if (Class.class == 0) {
                    // goto LABEL_389;
                }
                v440 = NativeSupport.raw(a1, 2, Class.class, 0, v567, v434, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_362;
                }
                v444 = env;
                v445 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v440[0] = v445;
                if (Long.class == 0) {
                    // goto LABEL_362;
                }
                v444 = env;
                v449 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v440[1] = v449;
                if (MethodType.class == 0) {
                    // goto LABEL_362;
                }
                v451 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                v374 = env;
                v453 = NativeSupport.raw(a1, 3, Object.class, 0, v440);
                v453[0] = v424;
                v453[1] = "q";
                v453[2] = v451;
                v573 = InternalUtil.invokeMethodHandle();
                v573 = InternalUtil.spreadOf();
                v459 = NewGlobalRef(v573);
                v573 = sub_46EF4360ED20(a1, 32243, v459);
                // goto LABEL_315;
                // goto LABEL_362;
                // goto LABEL_389;
                v425 = NativeSupport.raw(a1);
            } else {
                v425 = NativeSupport.raw(a1);
            }
            // label LABEL_390:
            v192 = env;
            if ((NativeSupport.raw(a1, v425, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32244, v573))) == 0) {
                    v475 = Object.lookup();
                    return null;
                    v477 = new Class[3];
                    v477[0] = MethodHandles.Lookup.class;
                    v477[1] = String.class;
                    v477[2] = MethodType.class;
                    v484 = MethodType.methodType();
                    return null;
                    v475.findStatic();
                    return null;
                    v489 = new Class[3];
                    v489[0] = Object.class;
                    v489[1] = Long.TYPE;
                    v489[2] = Long.TYPE;
                    v498 = MethodType.methodType();
                    v500 = new Object[3];
                    v500[0] = v475;
                    v500[1] = "\u00ee";
                    v500[2] = v498;
                    v573 = InternalUtil.invokeMethodHandle();
                    v573 = InternalUtil.spreadOf();
                    v506 = NewGlobalRef(v573);
                    v573 = sub_46EF4360ED20(a1, 32244, v506);
                }
                v463 = new Object[3];
                v463[0] = v425;
                v468 = Long.valueOf();
                v463[1] = v468;
                v469 = Long.valueOf();
                v463[2] = v469;
                v473 = InternalUtil.invokeSpread();
                if (v473 == 0) {
                    // label LABEL_403:
                    // label LABEL_284:
                    return null;
                }
                // goto LABEL_172;
            }
            // goto LABEL_406;
            // goto LABEL_405;
            // label LABEL_389:
            v425 = NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        // label LABEL_203:
        if (((int)(NativeSupport.raw(32253, v573))) == 0) {
            v249 = Object.lookup();
            return null;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            return null;
            v249.findStatic();
            return null;
            v263 = new Class[3];
            v266 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            v263[1] = Long.TYPE;
            v263[2] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v249;
            v277[1] = "\u00f1";
            v277[2] = v275;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 32253, v283);
        }
        v241 = new Object[3];
        v241[0] = arg0;
        v246 = Long.valueOf();
        v241[1] = v246;
        v247 = Long.valueOf();
        v241[2] = v247;
        v287 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(32254, v573))) == 0) {
            v304 = Object.lookup();
            return null;
            v306 = new Class[3];
            v306[0] = MethodHandles.Lookup.class;
            v306[1] = String.class;
            v306[2] = MethodType.class;
            v313 = MethodType.methodType();
            return null;
            v304.findStatic();
            return null;
            v318 = new Class[3];
            v321 = env;
            NativeSupport.raw(a1, v318, 0, Object.class);
            v318[1] = Long.TYPE;
            v318[2] = Long.TYPE;
            v330 = MethodType.methodType();
            v332 = new Object[3];
            v332[0] = v304;
            v332[1] = "\u00f1";
            v332[2] = v330;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v336 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 32254, v336);
        }
        v289 = new Object[3];
        v289[0] = v287;
        v294 = Long.valueOf();
        v289[1] = v294;
        v295 = Long.valueOf();
        v289[2] = v295;
        v299 = InternalUtil.invokeSpread();
        v574 = kL.h(v299);
    }

    // native EA: 0x46ef3bb055e0  ((Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    private static String h(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v21;
            long v26;
            int v34;
            long v37;
            int v39;
            long v46;
            long v59;
            long v61;
            long v68;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v91;
            long v93;
            long v98;
            long v100;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v117;
            long v119;
            long v122;
            long v124;
            long v131;
            long v136;
            long v145;
            long v147;
            long v153;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v183;
            long v184;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            long v207;
            long v211;
            long v213;
            long v218;
            long v219;
            long v224;
            long v226;
            long v230;
            long v231;
            long v234;
            long v235;
            long v241;
            long v242;
            long v246;
            long v248;
            long v249;
            long v252;
            long v257;
            long v258;
            long v262;
            long v265;
            long v267;
            long v274;
            long v279;
            long v288;
            long v290;
            long v297;
            long v299;
            long v306;
            long v308;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v325;
            long v327;
            long v329;
            long v331;
            long v337;
            long v341;
            long v347;
            long v350;
            long v356;
            long v360;
            long v362;
            long v365;
            long v368;
            long v369;
            long v370;
            long v371;
            long v373;
            long v374;
            long v378;

        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = kL.a ^ 0x344B4CF669F6;
        if (((int)(NativeSupport.raw(32247, v373))) == 0) {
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
            v61[0] = MethodHandles.Lookup.class;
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
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v368 = v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v73 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v82 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "\u00ee";
            v84[2] = v82;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v373 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v373 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v90 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 32247, v90);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(32248, v378))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&95);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v378 = v91.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v93 = NewGlobalRef(v378);
            v21 = sub_46EF4360ED20(a1, 32248, v93);
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.split == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_270;
        }
        v370 = arg0.split(v21);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_4;
        }
        v26 = new StringBuilder();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_270;
        }
        super.<init>(sub_46EF4360F510(a1, arg0));
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v370 == 0) {
            // goto LABEL_270;
        }
        v370 = v370.length;
        if (v370.length <= 0) {
            // label LABEL_111:
            if (StringBuilder.class == 0) {
                // goto LABEL_4;
            }
            if (self.toString == 0) {
                // goto LABEL_4;
            }
            if (v26 != 0) {
                v369 = v26.toString();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_115:
                if (0 != 0) {
                    PopLocalFrame(v369);
                }
                return null;
            }
            // label LABEL_270:
            // label LABEL_271:
            // goto LABEL_4;
        }
        while (1) {
            v374 = 0;
            v370 = 0;
            if (v370 == 0) {
                // goto LABEL_270;
            }
            if ((((int)v370) >= v370.length) || (((int)v370) < 0)) {
                // goto LABEL_271;
            }
            v37 = v370[v370];
            if (v20 == 0) {
                // goto LABEL_115;
            }
            v369 = (int)(sub_46EF4360F560(a1, v37));
            if (NativeSupport.hasException()) {
                v98 = NativeSupport.exceptionOccurred();
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_273;
                }
                if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                    // label LABEL_274:
                    Throw(v98);
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(32252, v373))) != 0) {
                    // label LABEL_121:
                    v102 = env;
                    v103 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v103[0] = v98;
                    v109 = Long.valueOf();
                    v103[1] = v109;
                    v110 = Long.valueOf();
                    v103[2] = v110;
                    v114 = InternalUtil.invokeSpread();
                    if (v114 != 0) {
                        Throw();
                    } else {
                        v327 = env;
                        if (NullPointerException.class == 0) {
                            v117 = NativeSupport.raw(a1);
                            // goto LABEL_194;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_138;
                    // goto LABEL_193;
                }
                // label LABEL_138:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_194:
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_273;
                }
                if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                    // goto LABEL_274;
                }
                // goto LABEL_197;
                v102 = env;
                if (Class.class == 0) {
                    // goto LABEL_193;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v102 = env;
                // label LABEL_193:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_194;
                NativeSupport.raw(a1, v157, 2, v160);
                if (methodType == 0) {
                    // goto LABEL_138;
                }
                v164 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                // goto LABEL_138;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_138;
                }
                v166 = env;
                if (self.findStatic == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                v360 = NativeSupport.raw(a1, aBxes);
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                if (Pl.class == 0) {
                    // goto LABEL_332;
                }
                v171 = env;
                v172 = NativeSupport.raw(a1, 3, Class.class, 0, v360, v164, MethodHandles.Lookup.class);
                v171 = env;
                NativeSupport.raw(a1, v172, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_192;
                }
                v177 = env;
                if (Long.TYPE == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_347;
                }
                v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v172[1] = v179;
                v172[2] = Long.TYPE;
                // label LABEL_192:
                // label LABEL_347:
                if ((v184 instanceof Pl) == 0) {
                    // goto LABEL_371;
                }
                // label LABEL_197:
                if (((int)(NativeSupport.raw(32255, v373))) != 0) {
                    // goto LABEL_198;
                }
                // label LABEL_214:
                v202 = NativeSupport.exceptionOccurred();
                // label LABEL_235:
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_273;
                }
                if ((NativeSupport.raw(a1, v202, Pl.class)) == 0) {
                    // goto LABEL_274;
                }
                // goto LABEL_238;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_234;
                }
                v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                // label LABEL_234:
                v202 = NativeSupport.raw(a1);
                // goto LABEL_235;
                NativeSupport.raw(a1, v204, 2, v207);
                if (methodType == 0) {
                    // goto LABEL_214;
                }
                v211 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                // goto LABEL_214;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_214;
                }
                v213 = env;
                if (self.findStatic == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_235;
                }
                v362 = NativeSupport.raw(a1, aBxes);
                v201.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (Pl.class == 0) {
                    // goto LABEL_332;
                }
                v218 = env;
                v219 = NativeSupport.raw(a1, 3, Class.class, 0, v362, v211, MethodHandles.Lookup.class);
                v218 = env;
                NativeSupport.raw(a1, v219, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                v224 = env;
                if (Long.TYPE == 0) {
                    v231 = NativeSupport.raw(a1);
                    // goto LABEL_358;
                }
                v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v219[1] = v226;
                v219[2] = Long.TYPE;
                // label LABEL_233:
                // label LABEL_358:
                if ((v231 instanceof Pl) == 0) {
                    // goto LABEL_371;
                }
                // label LABEL_238:
                if (((int)(NativeSupport.raw(32256, v373))) != 0) {
                    // goto LABEL_239;
                }
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                if (lookup == 0) {
                    // goto LABEL_254;
                }
                v297 = Object.lookup();
                // goto LABEL_254;
                v234 = env;
                if (Class.class == 0) {
                    // goto LABEL_327;
                }
                v299 = NativeSupport.raw(a1, 3, Class.class, 0);
                v234 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_327;
                }
                NativeSupport.raw(a1, v299, 0, MethodHandles.Lookup.class);
                v234 = env;
                if (String.class == 0) {
                    // goto LABEL_327;
                }
                NativeSupport.raw(a1, v299, 1, String.class);
                v234 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                NativeSupport.raw(a1, v299, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_254;
                }
                v306 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                v308 = env;
                if (self.findStatic == 0) {
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_255;
                }
                v365 = NativeSupport.raw(a1, aBxes);
                v297.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v313 = env;
                v314 = NativeSupport.raw(a1, 3, Class.class, 0, v365, v306, MethodHandles.Lookup.class);
                v313 = env;
                NativeSupport.raw(a1, v314, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_326:
                    v325 = NativeSupport.exceptionOccurred();
                    // goto LABEL_369;
                }
                v319 = env;
                if (Long.TYPE == 0) {
                    v325 = NativeSupport.raw(a1);
                    // goto LABEL_369;
                }
                v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v314[1] = v321;
                v314[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_326;
                }
                v324 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_326;
                }
                v313 = env;
                v350 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                v350[0] = v297;
                v350[1] = "\u00ee";
                v350[2] = v324;
                v373 = InternalUtil.invokeMethodHandle();
                v373 = InternalUtil.spreadOf();
                v356 = NewGlobalRef(v373);
                v373 = sub_46EF4360ED20(a1, 32256, v356);
                // label LABEL_239:
                v234 = env;
                v235 = NativeSupport.raw(a1, 3, Object.class, 0);
                v235[0] = v231;
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_254;
                }
                v241 = Long.valueOf();
                v235[1] = v241;
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v242 = Long.valueOf();
                v235[2] = v242;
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
                v246 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (v246 != 0) {
                    Throw();
                    // label LABEL_254:
                    v249 = NativeSupport.exceptionOccurred();
                    // goto LABEL_255;
                }
                // label LABEL_252:
                v248 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_254;
                v249 = NativeSupport.raw(a1);
                // label LABEL_255:
                v100 = env;
                if ((NativeSupport.raw(a1, v249, Pl.class)) == 0) {
                    // goto LABEL_274;
                }
                // label LABEL_258:
                if (((int)(NativeSupport.raw(32257, v373))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v265 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v267 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v267[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v267[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v267[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v274 = MethodType.methodType();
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
                    v265.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v279 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v279[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v279[1] = Long.TYPE;
                    v279[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v288 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v290 = new Object[3];
                    v290[0] = v265;
                    v290[1] = "\u00ee";
                    v290[2] = v288;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v373 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v373 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v153 = NewGlobalRef(v373);
                    // label LABEL_303:
                    v373 = sub_46EF4360ED20(a1, 32257, v153);
                }
                // goto LABEL_259;
                // label LABEL_273:
                NativeSupport.raw(a1);
                // goto LABEL_274;
                // label LABEL_327:
                v249 = NativeSupport.raw(a1);
                // goto LABEL_255;
                // goto LABEL_326;
                v325 = NativeSupport.raw(a1);
                // label LABEL_369:
                if ((v325 instanceof Pl) != 0) {
                    // goto LABEL_258;
                }
                // label LABEL_371:
                Throw(v325);
                // goto LABEL_4;
                // label LABEL_332:
                v98 = NativeSupport.exceptionOccurred();
                // goto LABEL_274;
                v218 = env;
                v341 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
                v341[0] = v201;
                v341[1] = "\u00ee";
                v341[2] = v230;
                v373 = InternalUtil.invokeMethodHandle();
                v373 = InternalUtil.spreadOf();
                v347 = NewGlobalRef(v373);
                v373 = sub_46EF4360ED20(a1, 32255, v347);
                // label LABEL_198:
                v187 = env;
                v188 = NativeSupport.raw(a1, 3, Object.class, 0);
                v188[0] = v325;
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 != 0) {
                    Throw();
                } else {
                    v329 = env;
                    if (NullPointerException.class == 0) {
                        v202 = NativeSupport.raw(a1);
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_214;
                // goto LABEL_234;
                // goto LABEL_233;
                v231 = NativeSupport.raw(a1);
                // goto LABEL_358;
                v171 = env;
                v331 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
                v331[0] = v116;
                v331[1] = "\u00ee";
                v331[2] = v183;
                v373 = InternalUtil.invokeMethodHandle();
                v373 = InternalUtil.spreadOf();
                v337 = NewGlobalRef(v373);
                v373 = sub_46EF4360ED20(a1, 32252, v337);
                // goto LABEL_121;
                // goto LABEL_192;
                v184 = NativeSupport.raw(a1);
                // goto LABEL_347;
            }
            if (((int)v199) != 0) {
                // goto LABEL_38;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_254;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_254;
            }
            if (Pl.class == 0) {
                // goto LABEL_252;
            }
            v369 = (int)(Pl.class.isEmpty());
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (((int)v369) == 0) {
                break;
            }
            // label LABEL_53:
            v371 = 0;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v37 == 0) {
                // goto LABEL_270;
            }
            v370 = v37.substring(v371);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Locale.class == 0) {
                // goto LABEL_4;
            }
            if (Locale.ROOT == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.toUpperCase == 0) {
                // goto LABEL_4;
            }
            if (v370 == 0) {
                // goto LABEL_270;
            }
            v370 = v370.toUpperCase(&Locale.ROOT);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_4;
            }
            if (self.append == 0) {
                // goto LABEL_4;
            }
            if (Pl.class == 0) {
                // goto LABEL_270;
            }
            v369 = Pl.class.append(v370);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v371 = 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v37 == 0) {
                // goto LABEL_270;
            }
            v370 = v37.substring(v371);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_4;
            }
            if (self.append == 0) {
                // goto LABEL_4;
            }
            if (v369 == 0) {
                // goto LABEL_270;
            }
            v369 = v369.append(v370);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_38:
            if (((int)v219) >= 0xFF) {
            } else {
                v39 = v219 + 1;
            }
            v369 = ++v34;
            v370 = v370.length;
            if (v370.length == 0) {
                // goto LABEL_111;
            }
        }
        if (kL.class == 0) {
            // goto LABEL_141;
        }
        if (kL.class == 0) {
            // goto LABEL_141;
        }
        v46 = env;
        if (kL.e == 0) {
            // goto LABEL_173;
        }
        v370 = NativeSupport.raw(a1, kL.class, kL.e);
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_141;
        }
        if (self.append == 0) {
            // goto LABEL_141;
        }
        v369 = Pl.class.append(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        // goto LABEL_53;
        v46 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_141:
            v119 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_173:
            v119 = NativeSupport.raw(a1);
        }
        v100 = env;
        if (Pl.class == 0) {
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
            // goto LABEL_274;
        }
        if (((int)(NativeSupport.raw(32258, v373))) != 0) {
            // label LABEL_259:
            v252 = new Object[3];
            v252[0] = v119;
            v257 = Long.valueOf();
            v252[1] = v257;
            v258 = Long.valueOf();
            v252[2] = v258;
            v262 = InternalUtil.invokeSpread();
            if (v262 == 0) {
                // goto LABEL_270;
            }
            Throw();
            // goto LABEL_4;
        }
        v122 = Object.lookup();
        v124 = new Class[3];
        v124[0] = MethodHandles.Lookup.class;
        v124[1] = String.class;
        v124[2] = MethodType.class;
        v131 = MethodType.methodType();
        v122.findStatic();
        v136 = new Class[3];
        v136[0] = Object.class;
        v136[1] = Long.TYPE;
        v136[2] = Long.TYPE;
        v145 = MethodType.methodType();
        v147 = new Object[3];
        v147[0] = v122;
        v147[1] = "\u00ee";
        v147[2] = v145;
        v373 = InternalUtil.invokeMethodHandle();
        v373 = InternalUtil.spreadOf();
        v153 = NewGlobalRef(v373);
        // goto LABEL_303;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    private static Pl a(Pl arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(byte[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static void a() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3bb098a0  ((JJ)Ljava/lang/Class;)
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

        v53 = kL.a(arg0);
        v54 = v53;
        if (kL.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kL.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kL.f[0] == 0) || (v15 = kL.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kL.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kL.class == 0) {
            // goto LABEL_41;
        }
        if (kL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kL.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kL.class, kL.g);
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
        if (kL.class == 0) {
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
        if (kL.class == 0) {
            // goto LABEL_41;
        }
        if (kL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kL.class, kL.f);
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

    private static Field a(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bb0a080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        v30 = kL.a(arg0);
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
                if (kL.class == 0) {
                    // goto LABEL_4;
                }
                if (kL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kL.b(v30);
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

    // native EA: 0x46ef3bb0a460  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        v150 = kL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kL.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kL.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kL.f[0] != 0) {
            v16 = kL.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kL.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kL.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kL.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kL.g[0] != 0) {
                        v150 = kL.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kL.g[0] != 0) {
                            v150 = kL.g[0].substring(v151);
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
                            if (kL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kL.b(v150);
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
                            if (kL.g[0] != 0) {
                                v150 = kL.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kL.g[0] != 0) {
                                    v150 = kL.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kL.g[0] != 0) {
                                        v150 = kL.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kL.f == 0) {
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
                                                if (kL.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kL.f[(int)v151] = v124;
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
                                                        if (kL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kL.b(v150);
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
                                            if (kL.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kL.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32259, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 32259, v94);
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
                                                if (((int)(NativeSupport.raw(32260, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 32260, v148);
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
                                            if (kL.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kL.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kL.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kL.b(&0x3510676DAB376);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kL.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kL.class == 0) {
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
        v108 = kL.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kL.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kL.f[0].getKey();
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

    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bb0c470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        v37 = kL.a(arg0);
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
                if (kL.class == 0) {
                    // goto LABEL_4;
                }
                if (kL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kL.b(v37);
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

    // native EA: 0x46ef3bb0c8d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        v315 = kL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kL.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kL.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kL.f[0] == 0) || (v16 = kL.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kL.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kL.f[0] != 0) {
                v315 = kL.f[0].getKey();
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
        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.b == 0) {
            // goto LABEL_4;
        }
        v315 = kL.b(v315);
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
                if (kL.class == 0) {
                    // goto LABEL_4;
                }
                if (kL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kL.b(v315);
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
        if (kL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kL.a == 0) {
                // goto LABEL_4;
            }
            v315 = kL.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(32264, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32264, v105);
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
                v315 = kL.b(&0x3510676DAB376);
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
                            if (kL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kL.b(v315);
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
                        if (kL.f == 0) {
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
                        if (kL.f == 0) {
                            // goto LABEL_289;
                        }
                        kL.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32265, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32265, v172);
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
                        if (((int)(NativeSupport.raw(32266, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32266, v197);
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
                        if (kL.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kL.f[0].getName();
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
                        if (kL.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kL.f[0].getName();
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
                                if (((int)(NativeSupport.raw(32267, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32267, v223);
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
                        if (kL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kL.b(&0x3510676DAB376);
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
            if (kL.class == 0) {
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

    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bb0ff50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kL.class == 0) {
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
        if (kL.class == 0) {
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
        if (((int)(NativeSupport.raw(32261, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32261, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32262, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32262, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32263, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32263, v79);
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
            super.<init>(v86, kL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bb11130  (()V)
    // lift confidence: low
    private static void _2450436427ce3c321740d32d96e53c83() {
            long v22;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v76;
            int v79;
            int v81;
            int v82;
            int v86;
            long v87;
            int v92;
            long v98;
            long v99;
            long v100;
            long v102;
            long v104;
            long v106;
            long v111;
            long v112;
            int v113;
            long v116;
            int v119;
            int v122;
            int v123;
            int v124;
            long v125;
            long v127;
            int v130;
            long v131;
            int v134;
            int v136;
            int v137;
            long v143;
            long v149;
            long v151;
            long v157;
            long v164;
            long v174;
            long v176;
            long v182;
            long v184;
            long v188;
            long v192;
            long v196;
            long v200;
            long v201;
            long v203;
            long v207;
            long v208;
            long v209;
            long v211;
            long v215;
            long v218;
            int v219;
            int v220;
            long v227;
            long v237;
            long v243;
            long v251;
            long v254;
            long v257;
            long v260;
            long v266;
            int v267;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v294;
            long v297;
            byte v305;
            byte v306;
            byte v307;
            long v312;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v357;
            int v358;
            long v360;
            int v361;
            Object[] v362 = new Object[2];
            Object[] v364 = new Object[4];
            Object[] v366 = new Object[6];
            Object[] v368 = new Object[12];
            Object[] v370 = new Object[16];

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
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Sg == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        kL.a = odd.Sg(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (kL.f == 0) {
            // goto LABEL_4;
        }
        kL.f = new Object[(int)23];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (kL.g == 0) {
            // goto LABEL_4;
        }
        kL.g = new String[(int)23];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        kL.a();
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
            // goto LABEL_303;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.class == 0) {
            // goto LABEL_4;
        }
        if (kL.d == 0) {
            // goto LABEL_4;
        }
        kL.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = kL.a ^ 0x1AEC40D41C22;
        if (((int)(NativeSupport.raw(32268, v326))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v326 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v326);
            v30 = sub_46EF4360ED20(env, 32268, v49);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(32269, v325))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v325 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v325);
            v35 = sub_46EF4360ED20(env, 32269, v52);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v317 = HIBYTE(kL.a);
            v319 = SHIBYTE(kL.a);
            v294 = (int)(SHIBYTE(kL.a));
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_306:
                // label LABEL_304:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v294);
            while (1) {
                v294 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_306;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v294);
                if (0 >= 0xFF) {
                    v360 = Cipher.getInstance(v30);
                    v361 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v361;
                } else {
                    v54 = 0 + 1;
                }
                if (8 == 64) {
                    if (v39 == 0) {
                        break;
                    }
                    super.<init>(v39);
                    if ((SecretKeyFactory.getInstance(v35)) == 0) {
                        break;
                    }
                    v63 = new IvParameterSpec();
                    if (v63 != 0) {
                        if (v63 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v360 == 0) {
                            break;
                        }
                        v360.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v63);
                        v70 = new String[(int)4];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(32270, v324))) != 0) {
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
                                v73 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v324 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v324);
                                v72 = sub_46EF4360ED20(env, 32270, v75);
                            }
                            v76 = sub_46EF4360F510(env, v72);
                            // label LABEL_95:
                            v312 = 0;
                            v86 = (-1) + 1;
                            v87 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v87 = (16 + (-1)) + 1;
                            if (v72 == 0) {
                                break;
                            }
                            while (1) {
                                v312 = v54;
                                v98 = v72.substring((-1) + 1, v87);
                                if (((int)(NativeSupport.raw(32275, v322))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v322 = v100.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v102 = NewGlobalRef(v322);
                                    v99 = sub_46EF4360ED20(env, 32275, v102);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v98 == 0) {
                                    // goto LABEL_303;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v104 = v98.getBytes(v99);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v34 == 0) {
                                    // goto LABEL_303;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v106 = v34.doFinal(v104);
                                if (kL.class == 0) {
                                    break;
                                }
                                if (kL.a == 0) {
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
                                if ((kL.a(v34.doFinal(v104))) == 0) {
                                    // goto LABEL_303;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v112 = kL.a(v34.doFinal(v104)).intern();
                                if (((int)v312) >= 0xFF) {
                                    v111 = -1;
                                } else {
                                    v113 = v312 + 1;
                                }
                                if (((int)v111) != 0) {
                                    if (v70 == 0) {
                                        // goto LABEL_303;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v86 + 16) < v76) {
                                        v134 = v86 + 16;
                                        if (v72 == 0) {
                                            // goto LABEL_303;
                                        }
                                        v136 = v312 + 1;
                                        v137 = v72.charAt(v86 + 16);
                                        v79 = v113 + 1;
                                        v81 = v72.charAt(v86 + 16);
                                        v82 = v312 + 1;
                                        if (v113 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(32271, v323))) != 0) {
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
                                        v125 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v323 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v323);
                                        v116 = sub_46EF4360ED20(env, 32271, v127);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v123 = sub_46EF4360F510(env, v116);
                                } else {
                                    if (v70 == 0) {
                                        // goto LABEL_303;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v86 + 16) >= v76) {
                                        if (kL.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (kL.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        kL.b = v70;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v143 = new ConcurrentHashMap();
                                        if (v143 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v143 == 0) {
                                            // goto LABEL_303;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (kL.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (kL.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        kL.c = v143;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(32273, v318))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v149 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v151 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v151[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v151[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v151[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v157 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_4;
                                            }
                                            v149.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v164 = new Class[2];
                                            if (Integer.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Integer.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v164[0] = Integer.TYPE;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v164[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v174 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v176 = new Object[3];
                                            v176[0] = v149;
                                            v176[1] = "q";
                                            v176[2] = v174;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v318 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v318 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v182 = NewGlobalRef(v318);
                                            v318 = sub_46EF4360ED20(env, 32273, v182);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v184 = new Object[2];
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v188 = Integer.valueOf();
                                        v184[0] = v188;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v192 = Long.valueOf();
                                        v184[1] = v192;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_4;
                                        }
                                        v196 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (kL.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (kL.r == 0) {
                                            // goto LABEL_4;
                                        }
                                        kL.r = v196;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(32276, v321))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v201 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v321 = v201.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v203 = NewGlobalRef(v321);
                                            v200 = sub_46EF4360ED20(env, 32276, v203);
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
                                        v207 = Cipher.getInstance(v200);
                                        if (((int)(NativeSupport.raw(32277, v320))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v209 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v320 = v209.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v211 = NewGlobalRef(v320);
                                            v208 = sub_46EF4360ED20(env, 32277, v211);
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
                                        v215 = new byte[8];
                                        if (v215 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v294 = __PAIR64__((int)(v317 >>> 32), v319);
                                        if ((((int)0) >= v215.length) || (((int)0) < 0)) {
                                            // goto LABEL_306;
                                        }
                                        NativeSupport.setByteArrayRegion(v215, (int)0, 1, v294);
                                        while (1) {
                                            v297 = 1;
                                            v227 = ((long)(v29 << 8)) >> 56;
                                            v294 = (int)(((int)(v227 >>> 32)) >>> 32);
                                            v294 = (byte)v227;
                                            if (v215 == 0) {
                                                // goto LABEL_303;
                                            }
                                            if ((((int)1) >= v215.length) || (((int)1) < 0)) {
                                                // goto LABEL_306;
                                            }
                                            NativeSupport.setByteArrayRegion(v215, (int)1, 1, v294);
                                            if (v113 >= 0xFF) {
                                                v357 = Cipher.getInstance(v200);
                                                v358 = SecretKeyFactory.getInstance(v208);
                                                SecretKeyFactory.getInstance(v208) = v358;
                                            } else {
                                                ++v220;
                                            }
                                            v219 = v297 + 1;
                                            v218 = 8 + 8;
                                            v312 = 0;
                                            if (v218 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v215 == 0) {
                                                    // goto LABEL_303;
                                                }
                                                super.<init>(v215);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v208)) == 0) {
                                                    // goto LABEL_303;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v237 = new IvParameterSpec();
                                                if (v237 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v237 == 0) {
                                                    // goto LABEL_303;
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
                                                if (v357 == 0) {
                                                    // goto LABEL_303;
                                                }
                                                v357.init(2, SecretKeyFactory.getInstance(v208).generateSecret(v215), v237);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v243 = new byte[8];
                                                if (v243 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                v307 = (int)(SHIBYTE(0x731D30CB9B0799E));
                                                NativeSupport.setByteArrayRegion(v243, (int)0, 1, v307);
                                                if (((int)1) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                v306 = (int)(SBYTE6(0x731D30CB9B0799E));
                                                NativeSupport.setByteArrayRegion(v243, (int)1, 1, v306);
                                                if (((int)2) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                v305 = (int)(SBYTE5(0x731D30CB9B0799E));
                                                NativeSupport.setByteArrayRegion(v243, (int)2, 1, v305);
                                                v251 = (int)(0x731D30CB9B0799E >>> 32);
                                                v251 = SBYTE4(0x731D30CB9B0799E);
                                                if (((int)3) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                NativeSupport.setByteArrayRegion(v243, (int)3, 1, v251);
                                                v254 = 0x731D30CB9B0799E >> 24;
                                                v254 = SBYTE3(0x731D30CB9B0799E);
                                                if (((int)4) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                NativeSupport.setByteArrayRegion(v243, (int)4, 1, v254);
                                                v257 = 0x731D30CB9B0799E >> 16;
                                                v257 = SBYTE2(0x731D30CB9B0799E);
                                                if (((int)5) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                NativeSupport.setByteArrayRegion(v243, (int)5, 1, v257);
                                                v260 = 0x731D30CB9B0799E >> 8;
                                                v260 = SBYTE1(0x731D30CB9B0799E);
                                                if (((int)6) >= v243.length) {
                                                    // goto LABEL_306;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_306;
                                                }
                                                NativeSupport.setByteArrayRegion(v243, (int)6, 1, v260);
                                                if ((((int)7) >= v243.length) || (((int)7) < 0)) {
                                                    // goto LABEL_306;
                                                }
                                                NativeSupport.setByteArrayRegion(v243, (int)7, 1, &0x731D30CB9B0799E);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v207 == 0) {
                                                    // goto LABEL_303;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v266 = v207.doFinal(v243);
                                                if ((v207.doFinal(v243)) == 0) {
                                                    // goto LABEL_303;
                                                }
                                                v267 = v207.doFinal(v243).length;
                                                if ((((int)0) < v267) && (((int)0) >= 0)) {
                                                    v268 = GetPrimitiveArrayCritical(v266, 0);
                                                    ReleasePrimitiveArrayCritical(v266, v268, 2);
                                                    if ((((int)1) < v266.length) && (((int)1) >= 0)) {
                                                        v270 = GetPrimitiveArrayCritical(v266, 0);
                                                        ReleasePrimitiveArrayCritical(v266, v270, 2);
                                                        if ((((int)2) < v266.length) && (((int)2) >= 0)) {
                                                            v272 = GetPrimitiveArrayCritical(v266, 0);
                                                            ReleasePrimitiveArrayCritical(v266, v272, 2);
                                                            if ((((int)3) < v266.length) && (((int)3) >= 0)) {
                                                                v274 = GetPrimitiveArrayCritical(v266, 0);
                                                                ReleasePrimitiveArrayCritical(v266, v274, 2);
                                                                if ((((int)4) < v266.length) && (((int)4) >= 0)) {
                                                                    v276 = GetPrimitiveArrayCritical(v266, 0);
                                                                    ReleasePrimitiveArrayCritical(v266, v276, 2);
                                                                    if ((((int)5) < v266.length) && (((int)5) >= 0)) {
                                                                        v278 = GetPrimitiveArrayCritical(v266, 0);
                                                                        ReleasePrimitiveArrayCritical(v266, v278, 2);
                                                                        if ((((int)6) < v266.length) && (((int)6) >= 0)) {
                                                                            v280 = GetPrimitiveArrayCritical(v266, 0);
                                                                            ReleasePrimitiveArrayCritical(v266, v280, 2);
                                                                            if ((((int)7) < v266.length) && (((int)7) >= 0)) {
                                                                                v282 = GetPrimitiveArrayCritical(v266, 0);
                                                                                ReleasePrimitiveArrayCritical(v266, v282, 2);
                                                                                if (((int)(v312 - 255)) <= 0xFFFFFEFF) {
                                                                                }
                                                                                kL.e = 0x731D30CB9B0799E;
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_306;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v34 == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v119 = v34.charAt(v86 + 16);
                                    if (v113 == 255) {
                                    } else {
                                        v124 = v113 + 1;
                                        v122 = v34.charAt(v86 + 16);
                                    }
                                }
                                v130 = 0x731D30CB9B0799E + 1;
                                v131 = (int)(((int)(v130 >>> 32)) >>> 32);
                                v131 = v122 + v130;
                                if (v34 == 0) {
                                    // goto LABEL_303;
                                }
                                v92 = v312 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_303:
            // goto LABEL_304;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
