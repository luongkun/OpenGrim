package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/NI
public class NI implements FE {

    private static int k; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public NI() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d2195e0  ((La/sG;)Z)
    // lift confidence: low
    public boolean y(sG arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v26;
            long v30;
            long v32;
            long v34;
            long v36;
            long v37;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v75;
            long v78;
            long v79;
            long v85;
            long v89;
            long v92;
            long v96;
            long v97;
            long v98;
            long v102;
            long v104;
            long v106;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            byte v126;
            long v128;
            long v129;
            long v133;
            long v134;
            long v135;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v156;
            long v157;
            byte v161;
            long v163;
            long v170;
            long v172;
            long v177;
            long v178;
            long v183;
            long v185;
            long v189;
            long v190;
            long v192;
            long v194;
            long v196;
            long v203;
            long v208;
            long v211;
            long v219;
            long v221;
            long v227;
            long v231;
            long v234;
            long v240;
            long v246;
            long v249;
            long v254;
            long v258;
            long v260;
            long v266;
            long v268;
            long v274;
            long v277;
            long v281;
            long v282;
            long v285;
            long v288;
            long v290;
            long v293;
            long v297;
            long v298;
            long v299;
            long v303;
            long v305;
            long v307;
            long v313;
            long v317;
            long v322;
            long v325;
            long v328;
            long v331;
            long v338;
            long v341;
            long v346;
            long v350;
            long v352;
            long v358;
            long v361;
            long v367;
            long v368;
            long v372;
            byte v374;
            long v376;
            long v377;
            long v381;
            long v385;
            long v389;
            long v391;
            long v392;
            long v394;
            long v396;
            long v402;
            long v406;
            long v409;
            long v413;
            long v414;
            long v415;
            long v419;
            long v421;
            long v423;
            long v429;
            long v432;
            long v438;
            long v439;
            long v443;
            long v446;
            long v448;
            long v451;
            long v454;
            long v464;
            long v467;
            long v472;
            long v476;
            long v478;
            long v484;
            long v498;
            long v499;
            long v503;
            long v505;
            long v512;
            long v517;
            long v520;
            long v528;
            long v530;
            long v639;
            long v641;
            long v646;
            long v651;
            long v663;
            long v664;
            long v665;
            long v666;
            long v667;
            long v669;

        if (((int)(NativeSupport.raw(73576, v663))) == 0) {
            v39 = Object.lookup();
            return false;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v664 = v39.findStatic();
            return false;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "\u00ca";
            v64[2] = v62;
            v663 = InternalUtil.invokeMethodHandle();
            v663 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73576, v70);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // label LABEL_326:
            if (((int)(NativeSupport.raw(73592, v663))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_344;
                }
                if (lookup == 0) {
                    // goto LABEL_344;
                }
                v394 = Object.lookup();
                // goto LABEL_344;
                v376 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v396 = NativeSupport.raw(a1, 3, Class.class, 0);
                v376 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v396, 0, MethodHandles.Lookup.class);
                v376 = env;
                if (String.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v396, 1, String.class);
                v376 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v396, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_344;
                }
                v402 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                if (NI.class == 0) {
                    // goto LABEL_344;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_344;
                }
                v406 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_462;
                }
                v651 = NativeSupport.raw(a1, "a");
                v665 = v394.findStatic();
                // goto LABEL_344;
                v376 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v409 = NativeSupport.raw(a1, 2, Class.class, 0, v651, v402);
                if (Integer.class == 0) {
                    // goto LABEL_344;
                }
                v413 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_463;
                }
                v414 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v415 = env;
                NativeSupport.raw(a1, v409, 0, v414);
                if (Long.class == 0) {
                    // goto LABEL_344;
                }
                v413 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_463:
                    v392 = NativeSupport.raw(a1);
                    // label LABEL_417:
                    v192 = env;
                    if ((NativeSupport.raw(a1, v392, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(73594, v663))) != 0) {
                            // goto LABEL_420;
                        }
                        v503 = Object.lookup();
                        return false;
                        v505 = new Class[3];
                        v505[0] = MethodHandles.Lookup.class;
                        v505[1] = String.class;
                        v505[2] = MethodType.class;
                        v512 = MethodType.methodType();
                        return false;
                        v503.findStatic();
                        return false;
                        v517 = new Class[3];
                        v520 = env;
                        NativeSupport.raw(a1, v517, 0, Object.class);
                        v517[1] = Long.TYPE;
                        v517[2] = Long.TYPE;
                        v528 = MethodType.methodType();
                        v530 = new Object[3];
                        v530[0] = v503;
                        v530[1] = "\u00ca";
                        v530[2] = v528;
                        v663 = InternalUtil.invokeMethodHandle();
                        v663 = InternalUtil.spreadOf();
                        v227 = NewGlobalRef(v663);
                        // goto LABEL_459;
                    }
                    // goto LABEL_546;
                    // goto LABEL_545;
                }
                v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v409[1] = v419;
                if (MethodType.class == 0) {
                    // goto LABEL_344;
                }
                v421 = MethodType.class.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                v376 = env;
                if (Object.class == 0) {
                    // goto LABEL_416;
                }
                v423 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
                v423[0] = v394;
                v423[1] = "f";
                v423[2] = v421;
                if (InternalUtil.class == 0) {
                    // goto LABEL_344;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_344;
                }
                v663 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_344;
                }
                v663 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_344;
                }
                v429 = NewGlobalRef(v663);
                v663 = sub_46EF4360ED20(a1, 73592, v429);
            }
            v376 = env;
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            v377 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_344;
            }
            if (Integer.class == 0) {
                // goto LABEL_344;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_344;
            }
            v381 = Integer.valueOf();
            v377[0] = v381;
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_344;
            }
            v385 = Long.valueOf();
            v377[1] = v385;
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_344;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_344;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_344;
            }
            v389 = InternalUtil.invokeSpread();
            v391 = env;
            if (NativeSupport.hasException()) {
                v392 = NativeSupport.raw(a1);
                // goto LABEL_417;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_344;
            }
            if (((int)(NativeSupport.raw(73593, v663))) != 0) {
                // label LABEL_373:
                v376 = env;
                v432 = NativeSupport.raw(a1, 4, Object.class, 0, v377);
                v432[0] = arg0;
                v432[1] = v389;
                v438 = Long.valueOf();
                v432[2] = v438;
                v439 = Long.valueOf();
                v432[3] = v439;
                v443 = InternalUtil.invokeSpread();
                v443.booleanValue();
                return false;
                // goto LABEL_344;
                // goto LABEL_416;
            }
            // label LABEL_344:
            v392 = NativeSupport.exceptionOccurred();
            // goto LABEL_417;
            v376 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v448 = NativeSupport.raw(a1, 3, Class.class, 0);
            v376 = env;
            // label LABEL_416:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_417;
            NativeSupport.raw(a1, v517, 2, v451);
            if (methodType == 0) {
                // goto LABEL_344;
            }
            v454 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (NI.class == 0) {
                // goto LABEL_344;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            v406 = env;
            NativeSupport.raw(a1, "c");
            v665 = v446.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            if (Boolean.class == 0) {
                // goto LABEL_344;
            }
            v413 = env;
            v666 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v376 = env;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v464 = NativeSupport.raw(a1, 4, Class.class, 0);
            v376 = env;
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, v464, 0, Object.class);
            v467 = env;
            NativeSupport.raw(a1, v464, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            v413 = env;
            v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v464[2] = v472;
            v464[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v476 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v376 = env;
            v478 = NativeSupport.raw(a1, 3, Object.class, 0, v464, v454);
            v478[0] = v446;
            v478[1] = "L";
            v478[2] = v476;
            v663 = InternalUtil.invokeMethodHandle();
            v663 = InternalUtil.spreadOf();
            v484 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73593, v484);
            // goto LABEL_373;
            // goto LABEL_344;
            // goto LABEL_416;
            // goto LABEL_463;
            // label LABEL_462:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_417;
        }
        if (((int)(NativeSupport.raw(73577, v663))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_60;
            }
            if (lookup == 0) {
                // goto LABEL_60;
            }
            v72 = Object.lookup();
            // goto LABEL_60;
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v79 = NativeSupport.raw(a1, 3, Class.class, 0);
            v78 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v78 = env;
            if (String.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v79, 1, String.class);
            v78 = env;
            if (MethodType.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v79, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_60;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (NI.class == 0) {
                // goto LABEL_60;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_60;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_224;
            }
            v639 = NativeSupport.raw(a1, "a");
            v665 = v72.findStatic();
            // goto LABEL_60;
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v92 = NativeSupport.raw(a1, 2, Class.class, 0, v639, v85);
            if (Integer.class == 0) {
                // goto LABEL_60;
            }
            v96 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_226;
            }
            v97 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v98 = env;
            NativeSupport.raw(a1, v92, 0, v97);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v96 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_226;
            }
            v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[1] = v102;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v78 = env;
            if (Object.class == 0) {
                // goto LABEL_223;
            }
            v106 = NativeSupport.raw(a1, 3, Object.class, 0, v92);
            v106[0] = v72;
            v106[1] = "f";
            v106[2] = v104;
            if (InternalUtil.class == 0) {
                // goto LABEL_60;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_60;
            }
            v663 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_60;
            }
            v663 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v112 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73577, v112);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Integer.class == 0) {
            // goto LABEL_114;
        }
        if (Integer.class == 0) {
            // goto LABEL_114;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_114;
        }
        v26 = Integer.valueOf();
        v22[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_114;
        }
        if (Long.class == 0) {
            // goto LABEL_114;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_114;
        }
        v30 = Long.valueOf();
        v22[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // label LABEL_114:
        v135 = NativeSupport.exceptionOccurred();
        // goto LABEL_116;
        v34 = v32.method();
        v36 = env;
        if (NativeSupport.hasException()) {
            v37 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(73578, v663))) != 0) {
            // label LABEL_93:
            v21 = env;
            v114 = NativeSupport.raw(a1, 4, Object.class, 0, v22);
            v114[0] = arg0;
            v114[1] = v34;
            v119 = Long.valueOf();
            v114[2] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v120 = Long.valueOf();
            v114[3] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v124 = InternalUtil.invokeSpread();
            v126 = v124.booleanValue();
            if (v126 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(73584, v663))) != 0) {
                // goto LABEL_108;
            }
            v664 = Object.lookup();
            v281 = env;
            if (Class.class == 0) {
                // goto LABEL_271;
            }
            v282 = NativeSupport.raw(a1, 3, Class.class, 0);
            v281 = env;
            // label LABEL_271:
            v277 = NativeSupport.raw(a1);
            // label LABEL_241:
            v75 = env;
            if (Pl.class == 0) {
                // goto LABEL_479;
            }
            if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                if ((v277 instanceof Pl) == 0) {
                    // goto LABEL_546;
                }
                // goto LABEL_516;
            }
            // goto LABEL_467;
            NativeSupport.raw(a1, v665, 2, v285);
            v288 = Object.methodType();
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            v290 = env;
            if (self.findStatic == 0) {
                // goto LABEL_548;
            }
            v646 = NativeSupport.raw(a1, "a");
            v664 = v664.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (String.class == 0) {
                // goto LABEL_113;
            }
            v128 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v293 = NativeSupport.raw(a1, 2, Class.class, 0, v646, v288);
            if (Integer.class == 0) {
                // goto LABEL_113;
            }
            v297 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_552;
            }
            v298 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v299 = env;
            NativeSupport.raw(a1, v293, 0, v298);
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            v297 = env;
            v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v293[1] = v303;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            v305 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v128 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            v307 = NativeSupport.raw(a1, 3, Object.class, 0, v293);
            v307[0] = v664;
            v307[1] = "f";
            v307[2] = v305;
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_113;
            }
            v663 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_113;
            }
            v663 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v313 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73584, v313);
            // label LABEL_108:
            v128 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            v129 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_113;
            }
            if (Integer.class == 0) {
                // goto LABEL_113;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_113;
            }
            v133 = Integer.valueOf();
            v129[0] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_113;
            }
            v317 = Long.valueOf();
            v129[1] = v317;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_113;
            }
            v664 = InternalUtil.invokeSpread();
            v322 = env;
            if (NativeSupport.hasException()) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_465;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_113;
            }
            if (((int)(NativeSupport.raw(73586, v663))) != 0) {
                // goto LABEL_312;
            }
            if (Object.class == 0) {
                // goto LABEL_113;
            }
            if (lookup == 0) {
                // goto LABEL_113;
            }
            v665 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (CallSite.class == 0) {
                // goto LABEL_113;
            }
            v128 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v128 = env;
            // label LABEL_464:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_465;
            NativeSupport.raw(a1, v325, 2, v328);
            if (methodType == 0) {
                // goto LABEL_113;
            }
            v331 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (NI.class == 0) {
                // goto LABEL_113;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            v290 = env;
            NativeSupport.raw(a1, "c");
            v666 = v665.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (Boolean.class == 0) {
                // goto LABEL_113;
            }
            v297 = env;
            v669 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v128 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v338 = NativeSupport.raw(a1, 4, Class.class, 0);
            v128 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v338, 0, Object.class);
            v341 = env;
            NativeSupport.raw(a1, v338, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            v297 = env;
            v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v338[2] = v346;
            v338[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            v350 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v128 = env;
            v352 = NativeSupport.raw(a1, 3, Object.class, 0, v338, v331);
            v352[0] = v665;
            v352[1] = "L";
            v352[2] = v350;
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_113;
            }
            v663 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_113;
            }
            v663 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v358 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73586, v358);
            // label LABEL_312:
            v128 = env;
            v361 = NativeSupport.raw(a1, 4, Object.class, 0, v129);
            v361[0] = arg0;
            v361[1] = v664;
            v367 = Long.valueOf();
            v361[2] = v367;
            v368 = Long.valueOf();
            v361[3] = v368;
            v372 = InternalUtil.invokeSpread();
            v374 = v372.booleanValue();
            if (v374 == 0) {
                return false;
            }
            // goto LABEL_326;
            // label LABEL_113:
            v134 = NativeSupport.exceptionOccurred();
            // goto LABEL_465;
            // goto LABEL_464;
            // goto LABEL_464;
            // goto LABEL_552;
            // label LABEL_548:
            v134 = NativeSupport.raw(a1);
            // goto LABEL_465;
            v277 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
            // goto LABEL_60;
            // goto LABEL_114;
            // label LABEL_60:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_61;
            // goto LABEL_114;
            // label LABEL_115:
            v135 = NativeSupport.raw(a1);
            // label LABEL_116:
            v75 = env;
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                v157 = env;
                // label LABEL_135:
                v161 = NativeSupport.raw(a1, v135, Pl.class);
                // goto LABEL_158;
            }
            // label LABEL_118:
            if (((int)(NativeSupport.raw(73580, v663))) != 0) {
                // goto LABEL_119;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v156 = Object.lookup();
            // goto LABEL_133;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v139 = env;
            if (String.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v139 = env;
            if (MethodType.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v172 = env;
            if (self.findStatic == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v641 = NativeSupport.raw(a1, "c");
            v156.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_133:
                v154 = NativeSupport.exceptionOccurred();
                // goto LABEL_156;
            }
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v170);
            v177 = env;
            NativeSupport.raw(a1, v178, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_154;
            }
            v183 = env;
            if (Long.TYPE == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[1] = v185;
            v178[2] = Long.TYPE;
            // label LABEL_154:
            // label LABEL_236:
            v157 = env;
            // goto LABEL_135;
            v177 = env;
            v268 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v268[0] = v156;
            v268[1] = "\u00ca";
            v268[2] = v189;
            v663 = InternalUtil.invokeMethodHandle();
            v663 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v663);
            v663 = sub_46EF4360ED20(a1, 73580, v274);
            // label LABEL_119:
            v139 = env;
            v140 = NativeSupport.raw(a1, 3, Object.class, 0);
            v140[0] = v190;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_133;
            }
            v146 = Long.valueOf();
            v140[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v147 = Long.valueOf();
            v140[2] = v147;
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
            v151 = InternalUtil.invokeSpread();
            v153 = env;
            if (NativeSupport.hasException()) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_133;
            }
            if (v151 != 0) {
                Throw(v151);
                // goto LABEL_133;
            }
            v231 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_133;
            v154 = NativeSupport.raw(a1);
            // label LABEL_156:
            v192 = env;
            v161 = NativeSupport.raw(a1, v154, Pl.class);
            // label LABEL_158:
            if (v161 != 0) {
                // label LABEL_159:
                if (((int)(NativeSupport.raw(73582, v663))) != 0) {
                    // goto LABEL_420;
                }
                v194 = Object.lookup();
                return false;
                v196 = new Class[3];
                v196[0] = MethodHandles.Lookup.class;
                v196[1] = String.class;
                v196[2] = MethodType.class;
                v203 = MethodType.methodType();
                return false;
                v194.findStatic();
                return false;
                v208 = new Class[3];
                v211 = env;
                NativeSupport.raw(a1, v208, 0, Object.class);
                v208[1] = Long.TYPE;
                v208[2] = Long.TYPE;
                v219 = MethodType.methodType();
                v221 = new Object[3];
                v221[0] = v194;
                v221[1] = "\u00ca";
                v221[2] = v219;
                v663 = InternalUtil.invokeMethodHandle();
                v663 = InternalUtil.spreadOf();
                v227 = NewGlobalRef(v663);
                // goto LABEL_459;
            }
            // label LABEL_546:
            v499 = env;
            // goto LABEL_547;
            // label LABEL_545:
            NativeSupport.raw(a1);
            // goto LABEL_546;
            // label LABEL_155:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_156;
            // goto LABEL_154;
            v190 = NativeSupport.raw(a1);
            // goto LABEL_236;
            // label LABEL_511:
            v498 = NativeSupport.exceptionOccurred();
            // label LABEL_430:
            v499 = env;
            // label LABEL_547:
            NativeSupport.raw(a1, v498);
            return false;
            // label LABEL_479:
            NativeSupport.raw(a1);
            // goto LABEL_546;
        }
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        if (lookup == 0) {
            // goto LABEL_60;
        }
        v664 = Object.lookup();
        // goto LABEL_60;
        v78 = env;
        if (Class.class == 0) {
            // goto LABEL_223;
        }
        v234 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
        v78 = env;
        if (String.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v234, 1, String.class);
        v78 = env;
        if (MethodType.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v234, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v240 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // goto LABEL_60;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v89 = env;
        NativeSupport.raw(a1, "c");
        v666 = v664.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        v96 = env;
        v667 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v78 = env;
        v246 = NativeSupport.raw(a1, 4, Class.class, 0);
        v78 = env;
        NativeSupport.raw(a1, v246, 0, Object.class);
        v249 = env;
        NativeSupport.raw(a1, v246, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        v96 = env;
        v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v246[2] = v254;
        v246[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_60;
        }
        v258 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v78 = env;
        v260 = NativeSupport.raw(a1, 3, Object.class, 0, v246, v240);
        v260[0] = v664;
        v260[1] = "L";
        v260[2] = v258;
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_60;
        }
        v663 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_60;
        }
        v663 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v266 = NewGlobalRef(v663);
        v663 = sub_46EF4360ED20(a1, 73578, v266);
        // goto LABEL_93;
        // goto LABEL_223;
        // goto LABEL_226;
        // label LABEL_223:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_61;
        // label LABEL_226:
        v37 = NativeSupport.raw(a1);
        // label LABEL_61:
        v75 = env;
        if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
            if ((v37 instanceof Pl) == 0) {
                // goto LABEL_546;
            }
            // goto LABEL_159;
        }
        // goto LABEL_118;
        // goto LABEL_479;
        // label LABEL_224:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d220530  ((Ljava/lang/String;La/sG;)La/Nh;)
    // lift confidence: low
    public Nh x(String arg0, sG arg1) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x565, ExceptionClear x1191, ExceptionOccurred x580, GetStaticLongField x2, GetStaticObjectField x145, IsInstanceOf x696, NewGlobalRef x54, NewObjectArray x218, NewStringUTF x108, PopLocalFrame x3, SetObjectArrayElement x665, Throw x589, ThrowNew x26
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3d256d30  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List W(Object[] arg0) {
            long v4;
            byte v7;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v49;
            int v50;
            int i;
            long v53;
            long v55;
            long v62;
            long v70;
            long v79;
            long v81;
            long v87;
            long v89;
            long v94;
            long v95;
            long v99;
            long v102;
            long v104;
            long v105;
            long v108;
            long v112;
            long v114;
            long v118;
            long v122;
            long v124;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v217;
            long v222;
            long v225;
            long v227;
            long v233;
            long v235;
            long v239;
            long v245;
            long v246;
            long v250;
            long v252;
            long v254;
            long v261;
            long v266;
            long v273;
            long v276;
            long v278;
            long v284;
            long v286;
            long v292;
            long v293;
            long v297;
            int v299;
            long v305;
            long v307;
            long v314;
            long v322;
            long v325;
            long v334;
            long v336;
            long v342;
            long v344;
            long v346;
            long v353;
            long v359;
            long v365;
            long v368;
            long v370;
            long v376;
            long v377;
            long v379;
            long v380;
            long v384;
            long v389;
            long v390;
            long v394;
            long v397;
            long v399;
            long v406;
            long v411;
            long v420;
            long v422;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v450;
            long v451;
            long v452;
            int v454;
            long v457;

        v446 = 0;
        if (arg0 == 0) {
            // label LABEL_374:
            // label LABEL_375:
            // goto LABEL_377;
        }
        if (arg0.length <= 0) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_264:
            // goto LABEL_375;
        }
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (self.longValue == 0) {
            // goto LABEL_377;
        }
        if (arg0[0] == 0) {
            // goto LABEL_374;
        }
        v445 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v446 = 1;
        if (arg0 == 0) {
            // goto LABEL_374;
        }
        if ((((int)v446) >= arg0.length) || (((int)v446) < 0)) {
            // label LABEL_262:
            // goto LABEL_375;
        }
        v445 = arg0[v446];
        if (CuJ.class == 0) {
            // goto LABEL_377;
        }
        if ((v445 instanceof CuJ) == 0) {
            // goto LABEL_264;
        }
        if (NI.class == 0) {
            // goto LABEL_377;
        }
        if (NI.a == 0) {
            // goto LABEL_377;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v452 = NI.a ^ v445;
        if (ArrayList.class == 0) {
            // goto LABEL_377;
        }
        v19 = new ArrayList();
        if (v19 == 0) {
            // goto LABEL_377;
        }
        if (((int)(NativeSupport.raw(73579, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            if (lookup == 0) {
                // goto LABEL_377;
            }
            v305 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v307 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v307[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_377;
            }
            v307[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v307[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_377;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            v305.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Integer.class == 0) {
                // goto LABEL_377;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_377;
            }
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v322 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v325 = env;
            NativeSupport.raw(a1, v322, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_377;
            }
            v322[1] = Long.TYPE;
            v322[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v336 = new Object[3];
            v336[0] = v305;
            v336[1] = "L";
            v336[2] = v334;
            if (InternalUtil.class == 0) {
                // goto LABEL_377;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v342 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73579, v342);
        }
        if (Object.class == 0) {
            // goto LABEL_377;
        }
        v21 = new Object[3];
        v21[0] = v445;
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_377;
        }
        v26 = Long.valueOf();
        v21[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v27 = Long.valueOf();
        v21[2] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_377;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        if (self.intValue == 0) {
            // goto LABEL_377;
        }
        v446 = v31.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_377;
        }
        if (self. >= init>) {
            // goto LABEL_377;
        }
        if (v19 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v446);
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (((int)(NativeSupport.raw(73581, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            if (lookup == 0) {
                // goto LABEL_377;
            }
            v344 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v346 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v346[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_377;
            }
            v346[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v346[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_377;
            }
            v353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (NI.class == 0) {
                // goto LABEL_377;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            v450 = v344.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v359 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_377;
            }
            v365 = GetStaticObjectField(Long.class);
            v359[0] = v365;
            v359[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v368 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v370 = new Object[3];
            v370[0] = v344;
            v370[1] = "\u00ca";
            v370[2] = v368;
            if (InternalUtil.class == 0) {
                // goto LABEL_377;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v376 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73581, v376);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        // [for] for ( i = 0; ; i = v299 )                     {                       v457 = v4;                       v454 = i;                       v451 = v49;                       v450 = v36;                    
        v444 = 0;
        if (((int)(NativeSupport.raw(73583, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            if (lookup == 0) {
                // goto LABEL_377;
            }
            v53 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v55 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v55[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_377;
            }
            v55[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v55[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_377;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            v53.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Integer.class == 0) {
                // goto LABEL_377;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_377;
            }
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v70 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v70[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_377;
            }
            v70[1] = Long.TYPE;
            v70[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "L";
            v81[2] = v79;
            if (InternalUtil.class == 0) {
                // goto LABEL_377;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v87 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73583, v87);
        }
        if (Object.class == 0) {
            // goto LABEL_377;
        }
        v89 = new Object[3];
        v89[0] = v445;
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_377;
        }
        v94 = Long.valueOf();
        v89[1] = v94;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v95 = Long.valueOf();
        v89[2] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_377;
        }
        v99 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        if (self.intValue == 0) {
            // goto LABEL_377;
        }
        v445 = v99.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (((int)v444) >= ((int)v445)) {
            // label LABEL_325:
            if (0 != 0) {
                PopLocalFrame(v19);
            }
            return null;
        }
        if (v48 == 0) {
            // goto LABEL_325;
        }
        if (((int)(NativeSupport.raw(73585, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            if (lookup == 0) {
                // goto LABEL_358;
            }
            v102 = Object.lookup();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v105 = NativeSupport.raw(a1, 3, Class.class, 0);
            v104 = env;
            // label LABEL_339:
            v380 = NativeSupport.raw(a1);
            // goto LABEL_359;
            NativeSupport.raw(a1, v105, 2, v108);
            if (methodType == 0) {
                // goto LABEL_358;
            }
            v112 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            // goto LABEL_358;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_336;
            }
            v430 = NativeSupport.raw(a1, "c");
            v102.findStatic();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v118 = NativeSupport.raw(a1, 2, Class.class, 0, v430, v112, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_358;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v127 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
            v129[0] = v102;
            v129[1] = "\u00ca";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_358;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v135 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73585, v135);
        }
        v137 = env;
        if (Object.class == 0) {
            v377 = NativeSupport.raw(a1);
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        v138 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        if (Long.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        if (Long.valueOf == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        v144 = Long.valueOf();
        v138[0] = v144;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v145 = Long.valueOf();
        v138[1] = v145;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        if (InternalUtil.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        if (InternalUtil.invokeSpread == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        v149 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (((int)(NativeSupport.raw(73587, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            if (lookup == 0) {
                // goto LABEL_358;
            }
            v151 = Object.lookup();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v104 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v104 = env;
            if (String.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v153, 1, String.class);
            v104 = env;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_358;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            // goto LABEL_358;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_336;
            }
            v432 = NativeSupport.raw(a1, "c");
            v151.findStatic();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v165 = NativeSupport.raw(a1, 3, Class.class, 0, v432, v160, MethodHandles.Lookup.class);
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_358;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v171;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
            v176[0] = v151;
            v176[1] = "L";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_358;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v182 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73587, v182);
        }
        v184 = env;
        if (Object.class == 0) {
            v377 = NativeSupport.raw(a1);
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // label LABEL_353:
            if ((NativeSupport.raw(a1, v377, Pl.class)) != 0) {
                // goto LABEL_362;
            }
            // label LABEL_381:
            Throw(v377);
            // goto LABEL_377;
        }
        v185 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
        v185[0] = v149;
        if (Long.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            // goto LABEL_353;
            // label LABEL_380:
            NativeSupport.raw(a1);
            // goto LABEL_381;
        }
        if (Long.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            // goto LABEL_353;
            // goto LABEL_380;
        }
        if (Long.valueOf == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            // goto LABEL_353;
            // goto LABEL_380;
        }
        v191 = Long.valueOf();
        v185[1] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v192 = Long.valueOf();
        v185[2] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            v377 = NativeSupport.exceptionOccurred();
            v379 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_353;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_358;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_358;
        }
        v196 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v447 = 0;
        if (((int)(NativeSupport.raw(73589, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            if (lookup == 0) {
                // goto LABEL_358;
            }
            v198 = Object.lookup();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v104 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v104 = env;
            if (String.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v104 = env;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_358;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            // goto LABEL_358;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_336;
            }
            v434 = NativeSupport.raw(a1, "c");
            v198.findStatic();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v212 = NativeSupport.raw(a1, 4, Class.class, 0, v434, v207, MethodHandles.Lookup.class);
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v212, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_358;
            }
            v122 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_355;
            }
            v217 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v212[1] = v217;
            if (Long.class == 0) {
                // goto LABEL_358;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v212[2] = v222;
            v212[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v225 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v227 = NativeSupport.raw(a1, 3, Object.class, 0, v212);
            v227[0] = v198;
            v227[1] = "L";
            v227[2] = v225;
            if (InternalUtil.class == 0) {
                // goto LABEL_358;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v233 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73589, v233);
        }
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        v235 = NativeSupport.raw(a1, 4, Object.class, 0, v185);
        v235[0] = v445;
        if (Integer.class == 0) {
            // goto LABEL_358;
        }
        if (Integer.class == 0) {
            // goto LABEL_358;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_358;
        }
        v239 = Integer.valueOf();
        v235[1] = v239;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (Long.class == 0) {
            // goto LABEL_358;
        }
        if (Long.class == 0) {
            // goto LABEL_358;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_358;
        }
        v245 = Long.valueOf();
        v235[2] = v245;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v246 = Long.valueOf();
        v235[3] = v246;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_358;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_358;
        }
        v250 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (((int)(NativeSupport.raw(73591, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            if (lookup == 0) {
                // goto LABEL_358;
            }
            v252 = Object.lookup();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v104 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
            v104 = env;
            if (String.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v254, 1, String.class);
            v104 = env;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v254, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_358;
            }
            v261 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            // goto LABEL_358;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // label LABEL_336:
                v380 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            v436 = NativeSupport.raw(a1, "c");
            v252.findStatic();
            // goto LABEL_358;
            v104 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v266 = NativeSupport.raw(a1, 4, Class.class, 0, v436, v261, MethodHandles.Lookup.class);
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v266, 0, Object.class);
            v266[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_358;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v266[2] = v273;
            v266[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v276 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v278 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
            v278[0] = v252;
            v278[1] = "L";
            v278[2] = v276;
            if (InternalUtil.class == 0) {
                // goto LABEL_358;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_358;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v284 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73591, v284);
        }
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        v286 = NativeSupport.raw(a1, 4, Object.class, 0, v235);
        v286[0] = v196;
        v286[1] = v250;
        if (Long.class == 0) {
            // goto LABEL_358;
        }
        if (Long.class == 0) {
            // goto LABEL_358;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_358;
        }
        v292 = Long.valueOf();
        v286[2] = v292;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v293 = Long.valueOf();
        v286[3] = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_358;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_358;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_358;
        }
        v297 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (List.class == 0) {
            // goto LABEL_358;
        }
        if (self.add == 0) {
            // goto LABEL_358;
        }
        if (v377 == 0) {
            break;
        }
        v444 = v377.add(v297);
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (i >= 0xFF) {
        } else {
            v299 = i + 1;
        }
        v50 = 0 + 1;
        v122 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_358:
            v380 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_355:
            v380 = NativeSupport.raw(a1);
        }
        // label LABEL_359:
        v379 = env;
        if (Pl.class == 0) {
            // goto LABEL_380;
        }
        if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
            // goto LABEL_381;
        }
        // label LABEL_362:
        if (((int)(NativeSupport.raw(73595, v443))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            if (lookup == 0) {
                // goto LABEL_377;
            }
            v397 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v399 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v399[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_377;
            }
            v399[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v399[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_377;
            }
            v406 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            v397.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (Class.class == 0) {
                // goto LABEL_377;
            }
            v411 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v411[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_377;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_377;
            }
            v411[1] = Long.TYPE;
            v411[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_377;
            }
            v420 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            v422 = new Object[3];
            v422[0] = v397;
            v422[1] = "\u00ca";
            v422[2] = v420;
            if (InternalUtil.class == 0) {
                // goto LABEL_377;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_377;
            }
            v443 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v428 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 73595, v428);
        }
        v384 = new Object[3];
        v384[0] = v380;
        v389 = Long.valueOf();
        v384[1] = v389;
        v390 = Long.valueOf();
        v384[2] = v390;
        v394 = InternalUtil.invokeSpread();
        if (v394 == 0) {
            // goto LABEL_374;
        }
        Throw();
        // label LABEL_377:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d25c0a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d25c0b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d25c840  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6F67;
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
        if (NI.class == 0) {
            // goto LABEL_186;
        }
        if (NI.c == 0) {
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
        if (NI.c == 0) {
            // goto LABEL_183;
        }
        v129 = NI.c.get(v9);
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
        if (NI.class == 0) {
            // goto LABEL_23;
        }
        if (NI.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (NI.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, NI.class, NI.d);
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
        if (((int)(NativeSupport.raw(73600, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 73600, v84);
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
        if (((int)(NativeSupport.raw(73602, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 73602, v108);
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
                    v129 = NativeSupport.raw(a1, NI.class, NI.d);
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
                                    if (NI.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= NI.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(73607, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 73607, v112);
                                    }
                                    if (NI.b[0] == 0) {
                                        break;
                                    }
                                    v129 = NI.b[0].getBytes(v106);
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
                                    v129 = NI.a(v129);
                                    if (NI.c == 0) {
                                        break;
                                    }
                                    v129 = NI.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(73605, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x49004E002F0061);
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
                v30 = sub_46EF4360ED20(a1, 73605, v58);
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

    // native EA: 0x46ef3d25e540  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3d25e640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = NI.a(v67);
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

    // native EA: 0x46ef3d25f180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (NI.class == 0) {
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
        if (NI.class == 0) {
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
        if (((int)(NativeSupport.raw(73608, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 73608, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(73610, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 73610, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(73611, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 73611, v82);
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
            super.<init>(v89, NI.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3d260330  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x10B5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (NI.f == 0) {
            // goto LABEL_206;
        }
        v158 = NI.f.get(v9);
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
        if (NI.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= NI.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(NI.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(NI.e, v40, 2);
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
        if (NI.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = NI.g.get(v158);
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
            if (((int)(NativeSupport.raw(73615, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 73615, v119);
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
            if (((int)(NativeSupport.raw(73617, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 73617, v125);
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
                        if (((int)(NativeSupport.raw(73623, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x49004E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 73623, v155);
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
            if (NI.class == 0) {
                // goto LABEL_185;
            }
            if (NI.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (NI.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, NI.class, NI.g);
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
        if (NI.f == 0) {
            // goto LABEL_206;
        }
        v158 = NI.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3d262610  ((IJIIJ)I)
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

    // native EA: 0x46ef3d2626e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = NI.b(v73);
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

    // native EA: 0x46ef3d2632e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (NI.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(73619, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73619, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73620, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73620, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73621, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73621, v86);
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

    // native EA: 0x46ef3d264550  ((JJ)I)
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
        if (NI.class == 0) {
            // goto LABEL_138;
        }
        if (NI.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NI.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= NI.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (NI.j[0] != 0) {
            // goto LABEL_7;
        }
        if (NI.class == 0) {
            // goto LABEL_138;
        }
        if (NI.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NI.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= NI.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((NI.i[0] != 0) && ((NI.i[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = NI.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (NI.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = NI.i[0].toCharArray();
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
                        if (NI.class == 0) {
                            break;
                        }
                        if (NI.j == 0) {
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
                        if (NI.j == 0) {
                            // goto LABEL_135;
                        }
                        NI.j[(int)v6] = v50;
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

    // native EA: 0x46ef3d265410  (()V)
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
            long v166;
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
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            Object[] v253 = new Object[3];
            Object[] v255 = new Object[4];
            Object[] v257 = new Object[4];
            Object[] v259 = new Object[8];
            Object[] v262 = new Object[8];
            Object[] v265 = new Object[8];
            Object[] v268 = new Object[4];
            Object[] v269 = new Object[4];
            Object[] v270 = new Object[8];
            Object[] v272 = new Object[8];
            Object[] v274 = new Object[8];
            Object[] v276 = new Object[8];
            Object[] v278 = new Object[6];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v283 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[11];
            Object[] v289 = new Object[11];

        if (((int)(NativeSupport.raw(73627, v202))) != 0) {
            if (NI.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x2D00160002006A);
            v202 = v43.intern();
            v45 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(env, 73627, v45);
            if (NI.i != 0) {
                // label LABEL_7:
                NI.i[0] = v202;
                if (((int)(NativeSupport.raw(73628, v201))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v201 = v47.intern();
                    v49 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 73628, v49);
                }
                NI.i[1] = v201;
                NI.i[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(73630, v200))) != 0) {
                    if (NI.j != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v200 = v50.intern();
                    v52 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 73630, v52);
                    if (NI.j != 0) {
                        // label LABEL_20:
                        NI.j[2] = v200;
                        if (((int)(NativeSupport.raw(73633, v199))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x20005E0028001D);
                            v199 = v53.intern();
                            v55 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 73633, v55);
                        }
                        NI.i[3] = v199;
                        if (((int)(NativeSupport.raw(73634, v198))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x460031003E0012);
                            v198 = v56.intern();
                            v58 = NewGlobalRef(v198);
                            v198 = sub_46EF4360ED20(env, 73634, v58);
                        }
                        NI.i[4] = v198;
                        if (((int)(NativeSupport.raw(73635, v197))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x43003C00200068);
                            v197 = v59.intern();
                            v61 = NewGlobalRef(v197);
                            v197 = sub_46EF4360ED20(env, 73635, v61);
                        }
                        NI.i[5] = v197;
                        if (((int)(NativeSupport.raw(73636, v196))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x4001D001B0045);
                            v196 = v62.intern();
                            v64 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(env, 73636, v64);
                        }
                        NI.i[6] = v196;
                        NI.i[7] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(73637, v195))) != 0) {
                            if (NI.j != 0) {
                                // label LABEL_42:
                                NI.j[7] = v195;
                                if (((int)(NativeSupport.raw(73639, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x3F003700140039);
                                    v194 = v68.intern();
                                    v70 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 73639, v70);
                                }
                                NI.i[8] = v194;
                                if (((int)(NativeSupport.raw(73641, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0xE00020017004C);
                                    v193 = v71.intern();
                                    v73 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 73641, v73);
                                }
                                NI.i[9] = v193;
                                if (((int)(NativeSupport.raw(73642, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x3C001A001B005D);
                                    v192 = v74.intern();
                                    v76 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 73642, v76);
                                }
                                NI.i[10] = v192;
                                if (((int)(NativeSupport.raw(73644, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x2C000E00590079);
                                    v191 = v77.intern();
                                    v79 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 73644, v79);
                                }
                                NI.i[11] = v191;
                                NI.i[12] = Void.TYPE;
                                if (((int)(NativeSupport.raw(73645, v190))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v190 = v39.intern();
                                    v41 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 73645, v41);
                                }
                                if (NI.j != 0) {
                                    NI.j[12] = v190;
                                    if (((int)(NativeSupport.raw(73646, v189))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x54000E0031003F);
                                        v189 = v80.intern();
                                        v82 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 73646, v82);
                                    }
                                    NI.i[13] = v189;
                                    if (((int)(NativeSupport.raw(73648, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x43003F003B0013);
                                        v188 = v84.intern();
                                        v86 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 73648, v86);
                                    }
                                    NI.i[14] = v188;
                                    if (((int)(NativeSupport.raw(73649, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x5D004A001E0012);
                                        v187 = v88.intern();
                                        v90 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 73649, v90);
                                    }
                                    NI.i[15] = v187;
                                    if (((int)(NativeSupport.raw(73650, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v186 = v92.intern();
                                        v94 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 73650, v94);
                                    }
                                    NI.i[16] = v186;
                                    if (((int)(NativeSupport.raw(73651, v185))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v185 = v96.intern();
                                        v98 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 73651, v98);
                                    }
                                    NI.i[17] = v185;
                                    if (((int)(NativeSupport.raw(73653, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v184 = v100.intern();
                                        v102 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 73653, v102);
                                    }
                                    NI.i[18] = v184;
                                    if (((int)(NativeSupport.raw(73655, v183))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v183 = v104.intern();
                                        v106 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 73655, v106);
                                    }
                                    NI.i[19] = v183;
                                    if (((int)(NativeSupport.raw(73657, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v182 = v108.intern();
                                        v110 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 73657, v110);
                                    }
                                    NI.i[20] = v182;
                                    if (((int)(NativeSupport.raw(73659, v181))) != 0) {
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
                                        v181 = v112.intern();
                                        v114 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 73659, v114);
                                    }
                                    NI.i[21] = v181;
                                    if (((int)(NativeSupport.raw(73662, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v180 = v116.intern();
                                        v118 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 73662, v118);
                                    }
                                    NI.i[22] = v180;
                                    if (((int)(NativeSupport.raw(73664, v179))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v179 = v120.intern();
                                        v122 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 73664, v122);
                                    }
                                    NI.i[23] = v179;
                                    if (((int)(NativeSupport.raw(73666, v178))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v178 = v124.intern();
                                        v126 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 73666, v126);
                                    }
                                    NI.i[24] = v178;
                                    if (((int)(NativeSupport.raw(73668, v177))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v177 = v128.intern();
                                        v130 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 73668, v130);
                                    }
                                    NI.i[25] = v177;
                                    if (((int)(NativeSupport.raw(73671, v176))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v176 = v132.intern();
                                        v134 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 73671, v134);
                                    }
                                    NI.i[26] = v176;
                                    if (((int)(NativeSupport.raw(73673, v175))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v175 = v136.intern();
                                        v138 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 73673, v138);
                                    }
                                    NI.i[27] = v175;
                                    if (((int)(NativeSupport.raw(73675, v174))) != 0) {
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
                                        v174 = v140.intern();
                                        v142 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 73675, v142);
                                    }
                                    NI.i[28] = v174;
                                    if (((int)(NativeSupport.raw(73677, v173))) != 0) {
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
                                        v173 = v144.intern();
                                        v146 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 73677, v146);
                                    }
                                    NI.i[29] = v173;
                                    if (((int)(NativeSupport.raw(73678, v172))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v172 = v148.intern();
                                        v150 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 73678, v150);
                                    }
                                    NI.i[30] = v172;
                                    if (((int)(NativeSupport.raw(73681, v171))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v171 = v152.intern();
                                        v154 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 73681, v154);
                                    }
                                    NI.i[31] = v171;
                                    if (((int)(NativeSupport.raw(73684, v170))) != 0) {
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
                                        v156 = NativeSupport.newString(stack);
                                        v170 = v156.intern();
                                        v158 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 73684, v158);
                                    }
                                    NI.i[32] = v170;
                                    if (((int)(NativeSupport.raw(73688, v169))) != 0) {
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
                                        v160 = NativeSupport.newString(stack);
                                        v169 = v160.intern();
                                        v162 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 73688, v162);
                                    }
                                    NI.i[33] = v169;
                                    if (((int)(NativeSupport.raw(73690, v168))) != 0) {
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
                                        v164 = NativeSupport.newString(stack);
                                        v168 = v164.intern();
                                        v166 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 73690, v166);
                                    }
                                    NI.i[34] = v168;
                                    return;
                                }
                                // label LABEL_126:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v195 = v65.intern();
                            v67 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 73637, v67);
                            if (NI.j != 0) {
                                // goto LABEL_42;
                            }
                        }
                        // goto LABEL_126;
                    }
                }
                // goto LABEL_126;
            }
        }
        // goto LABEL_126;
    }

    // native EA: 0x46ef3d269010  ((JJ)Ljava/lang/Class;)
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

        v53 = NI.a(arg0);
        v54 = v53;
        if (NI.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= NI.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((NI.i[0] == 0) || (v15 = NI.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((NI.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (NI.class == 0) {
            // goto LABEL_41;
        }
        if (NI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (NI.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, NI.class, NI.j);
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
        if (NI.class == 0) {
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
        if (NI.class == 0) {
            // goto LABEL_41;
        }
        if (NI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, NI.class, NI.i);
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

    // native EA: 0x46ef3d2697f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d269c70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        v30 = NI.a(arg0);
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
                if (NI.class == 0) {
                    // goto LABEL_4;
                }
                if (NI.b == 0) {
                    // goto LABEL_4;
                }
                v30 = NI.b(v30);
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

    // native EA: 0x46ef3d26a050  ((JJ)Ljava/lang/reflect/Field;)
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

        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        v150 = NI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (NI.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= NI.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (NI.i[0] != 0) {
            v16 = NI.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (NI.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (NI.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < NI.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NI.j[0] != 0) {
                        v150 = NI.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (NI.j[0] != 0) {
                            v150 = NI.j[0].substring(v151);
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
                            if (NI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NI.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = NI.b(v150);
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
                            if (NI.j[0] != 0) {
                                v150 = NI.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (NI.j[0] != 0) {
                                    v150 = NI.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (NI.j[0] != 0) {
                                        v150 = NI.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = NI.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (NI.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = NI.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (NI.i == 0) {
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
                                                if (NI.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                NI.i[(int)v151] = v124;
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
                                                        if (NI.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NI.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = NI.b(v150);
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
                                            if (NI.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NI.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73661, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73661, v94);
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
                                                if (((int)(NativeSupport.raw(73663, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73663, v148);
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
                                            if (NI.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NI.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = NI.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (NI.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NI.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = NI.b(&0x4139E6C98CA39);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = NI.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (NI.class == 0) {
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
        v108 = NI.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (NI.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = NI.i[0].getKey();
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

    // native EA: 0x46ef3d26c030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d26c7b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        v37 = NI.a(arg0);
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
                if (NI.class == 0) {
                    // goto LABEL_4;
                }
                if (NI.b == 0) {
                    // goto LABEL_4;
                }
                v37 = NI.b(v37);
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

    // native EA: 0x46ef3d26cc10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        v315 = NI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (NI.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= NI.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((NI.i[0] == 0) || (v16 = NI.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = NI.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (NI.i[0] != 0) {
                v315 = NI.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.b == 0) {
            // goto LABEL_4;
        }
        v315 = NI.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (NI.class == 0) {
                    // goto LABEL_4;
                }
                if (NI.b == 0) {
                    // goto LABEL_4;
                }
                v315 = NI.b(v315);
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
        if (NI.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (NI.a == 0) {
                // goto LABEL_4;
            }
            v315 = NI.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(73680, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73680, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = NI.b(&0x4139E6C98CA39);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (NI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NI.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = NI.b(v315);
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
                        if (NI.i == 0) {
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
                        if (NI.i == 0) {
                            // goto LABEL_289;
                        }
                        NI.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73683, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73683, v172);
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
                        if (((int)(NativeSupport.raw(73687, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73687, v197);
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
                        if (NI.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NI.i[0].getName();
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
                        if (NI.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NI.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(73691, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73691, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (NI.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NI.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = NI.b(&0x4139E6C98CA39);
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
            if (NI.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d270130  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 198)) > 0x30) || (, !(_bittest64(&0x1001000000001, (int)(v139 + 58))))) {
            if (((int)v139) != 71) {
                if (NI.class == 0) {
                    // goto LABEL_19;
                }
                if (NI.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (NI.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, NI.class, NI.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (NI.i == 0) {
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
                v139 = NativeSupport.raw(a1, NI.class, NI.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (NI.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, NI.class, NI.a, arg4);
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
                                    if (v139 == 202) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 76) {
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
        if (NI.class == 0) {
            // goto LABEL_19;
        }
        if (NI.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, NI.class, NI.c, arg4);
        v20 = env;
        if (NI.i == 0) {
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
        v139 = NativeSupport.raw(a1, NI.class, NI.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (NI.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, NI.class, NI.a, arg4);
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
                            case 246:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 71:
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
        if (((int)(NativeSupport.raw(73705, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 73705, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73706, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 73706, v111);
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
        if (((int)(NativeSupport.raw(73707, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 73707, v114);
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

    // native EA: 0x46ef3d271f40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = NI.a(arg0);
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

    // native EA: 0x46ef3d2725c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (NI.class == 0) {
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
        if (NI.class == 0) {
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
        if (((int)(NativeSupport.raw(73696, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73696, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73698, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73698, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73699, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73699, v79);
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
            super.<init>(v86, NI.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d273770  (()V)
    // lift confidence: low
    private static void _fbeab7cb0d141038f8cf6f59f5aa1c8e() {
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
            int v80;
            int v82;
            int v83;
            int v87;
            long v88;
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
            long v117;
            int v118;
            int v121;
            int v124;
            int v125;
            long v126;
            long v128;
            int v130;
            long v131;
            int v134;
            int v136;
            int v137;
            long v144;
            long v151;
            long v156;
            long v157;
            long v159;
            long v163;
            long v164;
            long v165;
            long v167;
            long v171;
            long v175;
            int v176;
            long v183;
            int v188;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            int v207;
            int v216;
            long v221;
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
            long v243;
            long v244;
            long v262;
            long v265;
            long v268;
            long v271;
            long v277;
            int v278;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            int v294;
            long v304;
            int v305;
            int v312;
            int v313;
            long v314;
            long v316;
            long v318;
            long v319;
            long v321;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v339;
            int v346;
            long v355;
            long v361;
            long v363;
            long v369;
            long v377;
            long v384;
            long v386;
            long v392;
            long v394;
            long v398;
            long v402;
            long v406;
            long v411;
            long v412;
            long v414;
            long v418;
            long v419;
            long v420;
            long v422;
            long v426;
            long v430;
            int v439;
            int v449;
            long v459;
            long v465;
            long v473;
            long v476;
            long v479;
            long v482;
            long v488;
            int v489;
            long v490;
            long v492;
            long v494;
            long v496;
            long v498;
            long v500;
            long v502;
            long v504;
            long v516;
            long v519;
            long v520;
            long v522;
            long v524;
            int v525;
            long v526;
            long v527;
            byte v533;
            byte v534;
            byte v535;
            Object[] v550 = new Object[3];
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v599;
            long v600;
            long v624;
            int v625;
            long v649;
            int v650;
            long v652;
            int v653;
            Object[] v654 = new Object[2];
            Object[] v656 = new Object[2];
            Object[] v658 = new Object[2];
            Object[] v660 = new Object[4];
            Object[] v662 = new Object[4];
            Object[] v664 = new Object[4];
            Object[] v665 = new Object[8];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[6];
            Object[] v669 = new Object[12];
            Object[] v671 = new Object[19];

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
            // goto LABEL_508;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Rk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        NI.a = odd.Rk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (NI.i == 0) {
            // goto LABEL_4;
        }
        NI.i = new Object[(int)35];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (NI.j == 0) {
            // goto LABEL_4;
        }
        NI.j = new String[(int)35];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        NI.a();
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
            // goto LABEL_508;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.class == 0) {
            // goto LABEL_4;
        }
        if (NI.d == 0) {
            // goto LABEL_4;
        }
        NI.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NI.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = NI.a ^ 0x723AAC30AFDA;
        if (((int)(NativeSupport.raw(73721, v567))) != 0) {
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
            v567 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v567);
            v30 = sub_46EF4360ED20(env, 73721, v49);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(73723, v566))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v566 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v566);
            v35 = sub_46EF4360ED20(env, 73723, v52);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v552 = HIBYTE(NI.a);
            v551 = SHIBYTE(NI.a);
            v516 = (int)(SHIBYTE(NI.a));
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_511:
                // label LABEL_509:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v516);
            while (1) {
                v516 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_511;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v516);
                if (0 >= 0xFF) {
                    v652 = Cipher.getInstance(v30);
                    v653 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v653;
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
                        if (v652 == 0) {
                            break;
                        }
                        v652.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v63);
                        v70 = new String[(int)5];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(73724, v565))) != 0) {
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
                                v565 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v565);
                                v72 = sub_46EF4360ED20(env, 73724, v75);
                            }
                            v76 = sub_46EF4360F510(env, v72);
                            // label LABEL_95:
                            v519 = v54;
                            v87 = (-1) + 1;
                            v88 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v88 = (16 + (-1)) + 1;
                            if (v72 == 0) {
                                break;
                            }
                            while (1) {
                                v520 = v519;
                                v526 = 0;
                                v522 = v76;
                                v527 = 16;
                                v98 = v72.substring((-1) + 1, v88);
                                if (((int)(NativeSupport.raw(73733, v563))) != 0) {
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
                                    v563 = v100.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v102 = NewGlobalRef(v563);
                                    v99 = sub_46EF4360ED20(env, 73733, v102);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v98 == 0) {
                                    // goto LABEL_508;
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
                                    // goto LABEL_508;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v106 = v34.doFinal(v104);
                                if (NI.class == 0) {
                                    break;
                                }
                                if (NI.a == 0) {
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
                                if ((NI.a(v34.doFinal(v104))) == 0) {
                                    // goto LABEL_508;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v112 = NI.a(v34.doFinal(v104)).intern();
                                if (((int)v520) >= 0xFF) {
                                    v111 = -1;
                                } else {
                                    v113 = v520 + 1;
                                }
                                if (((int)v111) != 0) {
                                    if (v70 == 0) {
                                        // goto LABEL_508;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v87 + ((int)v527)) < ((int)v522)) {
                                        v134 = v87 + v527;
                                        if (v72 == 0) {
                                            // goto LABEL_508;
                                        }
                                        v136 = v526 + 1;
                                        v137 = v72.charAt(v87 + v527);
                                        v80 = v113 + 1;
                                        v82 = v72.charAt(v87 + v527);
                                        v83 = v526 + 1;
                                        if (v113 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(73730, v564))) != 0) {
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
                                        v126 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v564 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v564);
                                        v117 = sub_46EF4360ED20(env, 73730, v128);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v124 = sub_46EF4360F510(env, v117);
                                } else {
                                    if (v70 == 0) {
                                        // goto LABEL_508;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v118 = v87 + v527;
                                    if ((v87 + ((int)v527)) >= ((int)v522)) {
                                        if (NI.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NI.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        NI.b = v70;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144 = new ConcurrentHashMap();
                                        if (v144 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v144 == 0) {
                                            // goto LABEL_508;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (NI.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NI.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        NI.c = v144;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v151 = new HashMap();
                                        if (v151 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v151 == 0) {
                                            // goto LABEL_508;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (NI.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (NI.g == 0) {
                                            // goto LABEL_4;
                                        }
                                        NI.g = v151;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(73734, v562))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v157 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v562 = v157.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v159 = NewGlobalRef(v562);
                                            v156 = sub_46EF4360ED20(env, 73734, v159);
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
                                        v163 = Cipher.getInstance(v156);
                                        if (((int)(NativeSupport.raw(73735, v561))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v165 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v561 = v165.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v167 = NewGlobalRef(v561);
                                            v164 = sub_46EF4360ED20(env, 73735, v167);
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
                                        v171 = new byte[8];
                                        if (v171 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v516 = __PAIR64__((int)(v552 >>> 32), v551);
                                        if ((((int)0) >= v171.length) || (((int)0) < 0)) {
                                            // goto LABEL_511;
                                        }
                                        NativeSupport.setByteArrayRegion(v171, (int)0, 1, v516);
                                        while (1) {
                                            v522 = 1;
                                            v183 = ((long)(v29 << 8)) >> 56;
                                            v516 = (int)(((int)(v183 >>> 32)) >>> 32);
                                            v516 = (byte)v183;
                                            if (v171 == 0) {
                                                // goto LABEL_508;
                                            }
                                            if ((((int)1) >= v171.length) || (((int)1) < 0)) {
                                                // goto LABEL_511;
                                            }
                                            NativeSupport.setByteArrayRegion(v171, (int)1, 1, v516);
                                            if (v113 >= 0xFF) {
                                                v649 = Cipher.getInstance(v156);
                                                v650 = SecretKeyFactory.getInstance(v164);
                                                SecretKeyFactory.getInstance(v164) = v650;
                                            } else {
                                                v188 = v113 + 1;
                                            }
                                            v176 = v522 + 1;
                                            v175 = 8 + 8;
                                            v524 = v188;
                                            if (v175 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v171 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                super.<init>(v171);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v164)) == 0) {
                                                    // goto LABEL_508;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v196 = new IvParameterSpec();
                                                if (v196 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v196 == 0) {
                                                    // goto LABEL_508;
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
                                                if (v649 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                v649.init(2, SecretKeyFactory.getInstance(v164).generateSecret(v171), v196);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v201 = new long[5];
                                                if (v201 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(73736, v560))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v204 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = v204.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v206 = NewGlobalRef(v560);
                                                    v203 = sub_46EF4360ED20(env, 73736, v206);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v207 = sub_46EF4360F510(env, v203);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_235:
                                                v519 = v207;
                                                v522 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v203 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(73737, v559))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v559 = v222.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = NewGlobalRef(v559);
                                                    v221 = sub_46EF4360ED20(env, 73737, v224);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v203.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v226 = v203.substring(0, 8).getBytes(v221);
                                                    if (v226 != 0) {
                                                        if ((((int)0) < v226.length) && (((int)0) >= 0)) {
                                                            v228 = GetPrimitiveArrayCritical(v226, 0);
                                                            ReleasePrimitiveArrayCritical(v226, v228, 2);
                                                            if ((((int)1) < v226.length) && (((int)1) >= 0)) {
                                                                v230 = GetPrimitiveArrayCritical(v226, 0);
                                                                ReleasePrimitiveArrayCritical(v226, v230, 2);
                                                                if ((((int)2) < v226.length) && (((int)2) >= 0)) {
                                                                    v232 = GetPrimitiveArrayCritical(v226, 0);
                                                                    ReleasePrimitiveArrayCritical(v226, v232, 2);
                                                                    if ((((int)3) < v226.length) && (((int)3) >= 0)) {
                                                                        v234 = GetPrimitiveArrayCritical(v226, 0);
                                                                        ReleasePrimitiveArrayCritical(v226, v234, 2);
                                                                        if ((((int)4) < v226.length) && (((int)4) >= 0)) {
                                                                            v236 = GetPrimitiveArrayCritical(v226, 0);
                                                                            ReleasePrimitiveArrayCritical(v226, v236, 2);
                                                                            if ((((int)5) < v226.length) && (((int)5) >= 0)) {
                                                                                v238 = GetPrimitiveArrayCritical(v226, 0);
                                                                                ReleasePrimitiveArrayCritical(v226, v238, 2);
                                                                                if ((((int)6) < v226.length) && (((int)6) >= 0)) {
                                                                                    v240 = GetPrimitiveArrayCritical(v226, 0);
                                                                                    ReleasePrimitiveArrayCritical(v226, v240, 2);
                                                                                    if ((((int)7) < v226.length) && (((int)7) >= 0)) {
                                                                                        v242 = GetPrimitiveArrayCritical(v226, 0);
                                                                                        ReleasePrimitiveArrayCritical(v226, v242, 2);
                                                                                        v243 = LOBYTE(*(v242 + ((int)7)));
                                                                                        v244 = new byte[8];
                                                                                        if (v244 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v527 = 0 + 1;
                                                                                        while (1) {
                                                                                            v553 = v527;
                                                                                            v516 = (int)(SHIBYTE(v243));
                                                                                            if (((int)0) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)0, 1, v516);
                                                                                            v516 = (int)(SBYTE6(v243));
                                                                                            if (((int)1) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)1, 1, v516);
                                                                                            v516 = (int)(SBYTE5(v243));
                                                                                            if (((int)2) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)2, 1, v516);
                                                                                            v262 = (int)(v243 >>> 32);
                                                                                            v262 = SBYTE4(v243);
                                                                                            if (((int)3) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)3, 1, v262);
                                                                                            v265 = v243 >> 24;
                                                                                            v265 = SBYTE3(v243);
                                                                                            if (((int)4) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)4, 1, v265);
                                                                                            v268 = v243 >> 16;
                                                                                            v268 = SBYTE2(v243);
                                                                                            if (((int)5) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)5, 1, v268);
                                                                                            v271 = v243 >> 8;
                                                                                            v271 = SBYTE1(v243);
                                                                                            if (((int)6) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)6, 1, v271);
                                                                                            v516 = (int)(((int)(v243 >>> 32)) >>> 32);
                                                                                            v516 = (byte)v243;
                                                                                            if ((((int)7) >= v244.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)7, 1, v516);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v163 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v277 = v163.doFinal(v244);
                                                                                            if ((v163.doFinal(v244)) == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            v278 = v163.doFinal(v244).length;
                                                                                            if (((int)0) >= v278) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v279 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v279, 2);
                                                                                            if (((int)1) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v281 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v281, 2);
                                                                                            if (((int)2) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v283 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v283, 2);
                                                                                            if (((int)3) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v285 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v285, 2);
                                                                                            if (((int)4) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v287 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v287, 2);
                                                                                            if (((int)5) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v289 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v289, 2);
                                                                                            if (((int)6) >= v277.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v291 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v291, 2);
                                                                                            if ((((int)7) >= v277.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v293 = GetPrimitiveArrayCritical(v277, 0);
                                                                                            ReleasePrimitiveArrayCritical(v277, v293, 2);
                                                                                            if (v524 >= 0xFF) {
                                                                                            } else {
                                                                                                v294 = v524 + 1;
                                                                                            }
                                                                                            v526 = v294;
                                                                                            if (((int)(LOBYTE(*(v242 + ((int)7))))) != 0) {
                                                                                                if (v201 == 0) {
                                                                                                    // goto LABEL_508;
                                                                                                }
                                                                                                if ((((int)0) >= v201.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_511;
                                                                                                }
                                                                                                v600 = LOBYTE(*(v242 + ((int)7)));
                                                                                                SetLongArrayRegion(v201, (int)0, 1, v600);
                                                                                                if (v522 < ((int)v519)) {
                                                                                                    if (((int)v526) == 255) {
                                                                                                    } else {
                                                                                                        v346 = v526 + 1;
                                                                                                    }
                                                                                                    v216 = v522 + 8;
                                                                                                    // goto LABEL_235;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(73738, v558))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v314 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v558 = v314.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v316 = NewGlobalRef(v558);
                                                                                                    v304 = sub_46EF4360ED20(env, 73738, v316);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312 = sub_46EF4360F510(env, v304);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(env, v304)) == 0) {
                                                                                                    // goto LABEL_508;
                                                                                                }
                                                                                                v305 = sub_46EF4360F510(env, v304).length;
                                                                                                if ((((int)v304) >= v305) || (((int)v304) < 0)) {
                                                                                                    // goto LABEL_511;
                                                                                                }
                                                                                                v599 = v522 + 8;
                                                                                                SetLongArrayRegion(v201, (int)v304, 1, v599);
                                                                                                if (v522 >= ((int)v519)) {
                                                                                                    if (NI.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NI.e == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    NI.e = v201;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v355 = new ConcurrentHashMap();
                                                                                                    if (v355 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v355 == 0) {
                                                                                                        // goto LABEL_508;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NI.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NI.f == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    NI.f = v355;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(73742, v554))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v361 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v363 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v363[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v363[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v363[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v369 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.findStatic == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v361.findStatic();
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
                                                                                                        v377 = new Class[2];
                                                                                                        v377[0] = Integer.TYPE;
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v377[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v384 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v386 = new Object[3];
                                                                                                        v386[0] = v361;
                                                                                                        v386[1] = "r";
                                                                                                        v386[2] = v384;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v554 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v554 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v392 = NewGlobalRef(v554);
                                                                                                        v554 = sub_46EF4360ED20(env, 73742, v392);
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v394 = new Object[2];
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v398 = Integer.valueOf();
                                                                                                    v394[0] = v398;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v402 = Long.valueOf();
                                                                                                    v394[1] = v402;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v406 = InternalUtil.invokeSpread();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intValue == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NI.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (NI.k == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    NI.k = (int)(v406.intValue());
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(73743, v556))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v412 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v556 = v412.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v414 = NewGlobalRef(v556);
                                                                                                        v411 = sub_46EF4360ED20(env, 73743, v414);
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
                                                                                                    v418 = Cipher.getInstance(v411);
                                                                                                    if (((int)(NativeSupport.raw(73745, v555))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v420 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v555 = v420.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v422 = NewGlobalRef(v555);
                                                                                                        v419 = sub_46EF4360ED20(env, 73745, v422);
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
                                                                                                    v426 = new byte[8];
                                                                                                    if (v426 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v516 = __PAIR64__((int)(v552 >>> 32), v551);
                                                                                                    if ((((int)0) >= v426.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_511;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v426, (int)0, 1, v516);
                                                                                                    v552 = v526;
                                                                                                    while (1) {
                                                                                                        v516 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                                                        if (v426 == 0) {
                                                                                                            // goto LABEL_508;
                                                                                                        }
                                                                                                        if ((((int)1) >= v426.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_511;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v426, (int)1, 1, v516);
                                                                                                        if (v552 >= 0xFF) {
                                                                                                            v624 = Cipher.getInstance(v411);
                                                                                                            v625 = SecretKeyFactory.getInstance(v419);
                                                                                                            SecretKeyFactory.getInstance(v419) = v625;
                                                                                                        } else {
                                                                                                            v449 = v552 + 1;
                                                                                                        }
                                                                                                        v439 = ((int)1) + 1;
                                                                                                        v430 = 8 + 8;
                                                                                                        v552 = v449;
                                                                                                        if (v430 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v426 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            super.<init>(v426);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v419)) == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v459 = new IvParameterSpec();
                                                                                                            if (v459 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v459 == 0) {
                                                                                                                // goto LABEL_508;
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
                                                                                                            if (v624 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            v624.init(2, SecretKeyFactory.getInstance(v419).generateSecret(v426), v459);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v465 = new byte[8];
                                                                                                            if (v465 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v535 = (int)(SHIBYTE(0x5D15DFE67E8DA6BD));
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)0, 1, v535);
                                                                                                            if (((int)1) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v534 = (int)(SBYTE6(0x5D15DFE67E8DA6BD));
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)1, 1, v534);
                                                                                                            if (((int)2) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v533 = (int)(SBYTE5(0x5D15DFE67E8DA6BD));
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)2, 1, v533);
                                                                                                            v473 = (int)(0x5D15DFE67E8DA6BD >>> 32);
                                                                                                            v473 = SBYTE4(0x5D15DFE67E8DA6BD);
                                                                                                            if (((int)3) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)3, 1, v473);
                                                                                                            v476 = 0x5D15DFE67E8DA6BD >> 24;
                                                                                                            v476 = SBYTE3(0x5D15DFE67E8DA6BD);
                                                                                                            if (((int)4) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)4, 1, v476);
                                                                                                            v479 = 0x5D15DFE67E8DA6BD >> 16;
                                                                                                            v479 = SBYTE2(0x5D15DFE67E8DA6BD);
                                                                                                            if (((int)5) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)5, 1, v479);
                                                                                                            v482 = 0x5D15DFE67E8DA6BD >> 8;
                                                                                                            v482 = SBYTE1(0x5D15DFE67E8DA6BD);
                                                                                                            if (((int)6) >= v465.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)6, 1, v482);
                                                                                                            if ((((int)7) >= v465.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v465, (int)7, 1, &0x5D15DFE67E8DA6BD);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v418 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v488 = v418.doFinal(v465);
                                                                                                            if ((v418.doFinal(v465)) == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            v489 = v418.doFinal(v465).length;
                                                                                                            if ((((int)0) < v489) && (((int)0) >= 0)) {
                                                                                                                v490 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v488, v490, 2);
                                                                                                                if ((((int)1) < v488.length) && (((int)1) >= 0)) {
                                                                                                                    v492 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v488, v492, 2);
                                                                                                                    if ((((int)2) < v488.length) && (((int)2) >= 0)) {
                                                                                                                        v494 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v488, v494, 2);
                                                                                                                        if ((((int)3) < v488.length) && (((int)3) >= 0)) {
                                                                                                                            v496 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v488, v496, 2);
                                                                                                                            if ((((int)4) < v488.length) && (((int)4) >= 0)) {
                                                                                                                                v498 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v488, v498, 2);
                                                                                                                                if ((((int)5) < v488.length) && (((int)5) >= 0)) {
                                                                                                                                    v500 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v488, v500, 2);
                                                                                                                                    if ((((int)6) < v488.length) && (((int)6) >= 0)) {
                                                                                                                                        v502 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v488, v502, 2);
                                                                                                                                        if ((((int)7) < v488.length) && (((int)7) >= 0)) {
                                                                                                                                            v504 = GetPrimitiveArrayCritical(v488, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v488, v504, 2);
                                                                                                                                            if (((int)(v449 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                                qmemcpy(stack, stack, 24);
                                                                                                                                            }
                                                                                                                                            NI.h = 0x5D15DFE67E8DA6BD;
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_511;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (((int)v163) == 255) {
                                                                                                } else {
                                                                                                    v313 = v163 + 1;
                                                                                                }
                                                                                            }
                                                                                            v520 = v34;
                                                                                            v525 = v449 + 8;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v163 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(73740, v557))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v319 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v557 = v319.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v321 = NewGlobalRef(v557);
                                                                                                v318 = sub_46EF4360ED20(env, 73740, v321);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v163.substring(v449, v449 + 8)) == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v226 = v163.substring(v449, v449 + 8).getBytes(v318);
                                                                                            if (v226 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (((int)0) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v324 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v324, 2);
                                                                                            if (((int)1) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v326 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v326, 2);
                                                                                            if (((int)2) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v328 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v328, 2);
                                                                                            if (((int)3) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v330 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v330, 2);
                                                                                            if (((int)4) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v332 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v332, 2);
                                                                                            if (((int)5) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v334 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v334, 2);
                                                                                            if (((int)6) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v336 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v336, 2);
                                                                                            if ((((int)7) >= v226.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v338 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v338, 2);
        // [invalid target] (int)((LOWORD(*(v336 + ((int)6)))) << 8) = (LOBYTE(*(v338 + ((int)7)))) | ((int)((int)((LOWORD(*(v336 + ((int)6)))) << 8)));
                                                                                            v339 = (int)((LOWORD(*(v336 + ((int)6)))) << 8);
                                                                                            v527 = v553 + 1;
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        // goto LABEL_511;
                                                    }
                                                }
                                                // goto LABEL_508;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v520 == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v121 = v520.charAt(v118);
                                    if (v188 == 255) {
                                    } else {
                                        v125 = v188 + 1;
                                    }
                                }
                                v130 = v226 + 1;
                                v131 = (int)(((int)(v130 >>> 32)) >>> 32);
                                v131 = v121 + v130;
                                if (v520 == 0) {
                                    // goto LABEL_508;
                                }
                                v92 = v72 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_508:
            // goto LABEL_509;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
