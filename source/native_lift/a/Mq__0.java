package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Mq
public class Mq {

    private Map c; // Ljava/util/Map;
    private int T; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public Mq() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3cdb6510  ((Ljava/lang/Object;La/xF;La/Priority;)Z)
    // lift confidence: low
    public boolean w(Object arg0, xF arg1, Priority arg2) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v32;
            long v34;
            long v36;
            long v38;
            long v45;
            long v50;
            long v59;
            long v61;
            long v67;
            long v71;
            long v74;
            long v80;
            long v82;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v127;
            long v128;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v147;
            long v160;
            long v161;
            long v169;
            long v175;
            long v178;
            long v184;
            long v185;
            long v189;
            long v194;
            long v195;
            long v199;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v236;
            long v238;
            long v241;
            long v245;
            long v247;
            long v254;
            long v260;
            long v264;
            long v266;
            long v272;
            long v275;
            long v278;
            long v282;
            long v284;
            long v290;
            long v291;
            long v296;
            long v298;
            long v301;
            long v302;
            long v306;
            long v307;
            long v313;
            long v314;
            long v318;
            long v320;
            long v321;
            byte v323;
            long v325;
            long v332;
            long v334;
            long v340;
            long v341;
            long v346;
            long v348;
            long v351;
            long v352;
            long v353;
            long v356;
            long v358;
            long v361;
            long v366;
            long v367;
            long v371;
            long v373;
            long v375;
            long v382;
            long v387;
            long v396;
            long v398;
            long v404;
            long v406;
            long v407;
            long v409;
            long v412;
            long v418;
            long v422;
            long v428;
            long v436;
            long v438;
            long v443;
            Object[] v444 = new Object[6];
            long v445;
            long v446;
            long v447;

        v13 = Mq.a ^ 0x285156738D0D;
        if (((int)(NativeSupport.raw(74046, v443))) == 0) {
            v71 = Object.lookup();
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v80 = env;
            NativeSupport.raw(a1, v74, 2, MethodType.class);
            v82 = MethodType.methodType();
            v447 = v71.findStatic();
            return false;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "q";
            v96[2] = v94;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 74046, v102);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self.c == 0) {
            // goto LABEL_227;
        }
        if ((self.c.get(arg0) instanceof iJ) == 0) {
            // goto LABEL_228;
        }
        v29 = self.c.get(arg0);
        if (v25 == 0) {
            // goto LABEL_92;
        }
        if (0 == 0) {
            // goto LABEL_162;
        }
        v32 = NativeSupport.exceptionOccurred();
        v34 = env;
        if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(74049, v443))) == 0) {
                v36 = Object.lookup();
                return false;
                v38 = new Class[3];
                v38[0] = MethodHandles.Lookup.class;
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v45 = MethodType.methodType();
                return false;
                v36.findStatic();
                return false;
                v50 = new Class[3];
                v50[0] = Object.class;
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v59 = MethodType.methodType();
                v61 = new Object[3];
                v61[0] = v36;
                v61[1] = "q";
                v61[2] = v59;
                v443 = InternalUtil.invokeMethodHandle();
                v443 = InternalUtil.spreadOf();
                v67 = NewGlobalRef(v443);
                // label LABEL_258:
                v443 = sub_46EF4360ED20(a1, 74049, v67);
                // goto LABEL_216;
            }
            // goto LABEL_216;
        }
        // goto LABEL_390;
        // goto LABEL_389;
        if ((jni_c0(a1, v32)) != 0) {
            // goto LABEL_145;
        }
        self.s(arg0);
        // label LABEL_162:
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        // goto LABEL_212;
        v445 = 3;
        if (arg2 == 0) {
            // goto LABEL_210;
        }
        arg2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (arg1 == 0) {
            // label LABEL_210:
            v184 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_212;
            v185 = NativeSupport.raw(a1);
            // label LABEL_213:
            v34 = env;
            if ((NativeSupport.raw(a1, v185, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(74052, v443))) == 0) {
                    v204 = Object.lookup();
                    return false;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return false;
                    v204.findStatic();
                    return false;
                    v218 = new Class[3];
                    v218[0] = Object.class;
                    v218[1] = Long.TYPE;
                    v218[2] = Long.TYPE;
                    v227 = MethodType.methodType();
                    v229 = new Object[3];
                    v229[0] = v204;
                    v229[1] = "q";
                    v229[2] = v227;
                    v443 = InternalUtil.invokeMethodHandle();
                    v443 = InternalUtil.spreadOf();
                    v67 = NewGlobalRef(v443);
                    // goto LABEL_258;
                }
                // label LABEL_216:
                v189 = new Object[3];
                v189[0] = v185;
                v194 = Long.valueOf();
                v189[1] = v194;
                v195 = Long.valueOf();
                v189[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 != 0) {
                    // label LABEL_226:
                    v200 = env;
                    // label LABEL_391:
                    NativeSupport.raw(a1);
                    return false;
                }
                // goto LABEL_227;
            }
            // label LABEL_390:
            v200 = env;
            // goto LABEL_391;
            // label LABEL_389:
            NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_212:
            v185 = NativeSupport.exceptionOccurred();
            // goto LABEL_213;
        }
        if (0x58F703B3C0543D24 == 0) {
            // goto LABEL_210;
        }
        0x58F703B3C0543D24[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        v160 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_359;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v161 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v199[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (Mq.class == 0) {
            // goto LABEL_212;
        }
        if (Mq.class == 0) {
            // goto LABEL_212;
        }
        v160 = env;
        if (Mq.v == 0) {
            // label LABEL_359:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (((int)(NativeSupport.raw(a1, Mq.class, Mq.v, stack))) == 0) {
            return false;
        }
        return false;
        if (arg2 == 0) {
            // goto LABEL_227;
        }
        arg2[0] = /*value unresolved*/ null;
        v169 = Long.valueOf(Mq.a ^ 0x1A2EF0F909E1);
        // [invalid target] Mq.a ^ 0x1A2EF0F909E1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        arg0[0] = /*value unresolved*/ null;
        v175 = Mq.a(arg0);
        if ((Mq.a(arg0)) == 0) {
            return false;
        }
        v178 = new iJ();
        if (v178 == 0) {
            return false;
        }
        if (v178 == 0) {
            // goto LABEL_227;
        }
        super.<init>(arg0, v175, arg2);
        if (self == 0) {
        }
        if (self.c == 0) {
            // label LABEL_387:
            // label LABEL_229:
            return false;
        }
        // label LABEL_145:
        if (self == 0) {
        }
        if (arg1 == 0) {
            // goto LABEL_387;
        }
        v178.C = (int)((int)(arg1.W()));
        // label LABEL_92:
        if (v178 == 0) {
            v127 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_288;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_123;
            }
        }
        if (iJ.class == 0) {
            // goto LABEL_123;
        }
        if (self.H == 0) {
            // goto LABEL_123;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (((int)(NativeSupport.raw(74055, v443))) != 0) {
            // goto LABEL_97;
        }
        // label LABEL_123:
        v128 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v238 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        // label LABEL_338:
        v128 = NativeSupport.raw(a1);
        // goto LABEL_124;
        NativeSupport.raw(a1, v238, 2, v241);
        if (methodType == 0) {
            // goto LABEL_123;
        }
        v245 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        // goto LABEL_123;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        v247 = env;
        if (self.findStatic == 0) {
            v128 = NativeSupport.raw(a1);
            // label LABEL_124:
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_389;
            }
            if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                // goto LABEL_390;
            }
            if (((int)(NativeSupport.raw(74056, v443))) != 0) {
                // label LABEL_127:
                v132 = env;
                v133 = NativeSupport.raw(a1, 3, Object.class, 0);
                v133[0] = v128;
                v139 = Long.valueOf();
                v133[1] = v139;
                v140 = Long.valueOf();
                v133[2] = v140;
                v144 = InternalUtil.invokeSpread();
                if (v144 != 0) {
                    Throw();
                } else {
                    v356 = env;
                    if (NullPointerException.class == 0) {
                        v147 = NativeSupport.raw(a1);
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_143;
                // goto LABEL_312;
            }
            // label LABEL_143:
            v147 = NativeSupport.exceptionOccurred();
            // label LABEL_313:
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_389;
            }
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                // goto LABEL_390;
            }
            // label LABEL_315:
            // goto LABEL_316;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v275 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            // label LABEL_312:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_313;
            NativeSupport.raw(a1, v275, 2, v278);
            if (methodType == 0) {
                // goto LABEL_143;
            }
            v282 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v284 = env;
            if (self.findStatic == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v436 = NativeSupport.raw(a1, "a");
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                // label LABEL_367:
                NativeSupport.exceptionOccurred();
                // label LABEL_368:
                // goto LABEL_390;
            }
            v290 = env;
            v291 = NativeSupport.raw(a1, 3, Class.class, 0, v436, v282, MethodHandles.Lookup.class);
            v290 = env;
            NativeSupport.raw(a1, v291, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v296 = env;
            if (Long.TYPE == 0) {
                v302 = NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v291[1] = v298;
            v291[2] = Long.TYPE;
            // label LABEL_311:
            // label LABEL_440:
            if ((v302 instanceof Pl) == 0) {
                // goto LABEL_454;
            }
            // label LABEL_316:
            if (((int)(NativeSupport.raw(74057, v443))) != 0) {
                // goto LABEL_317;
            }
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            if (lookup == 0) {
                // goto LABEL_372;
            }
            v320 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // label LABEL_372:
            v353 = NativeSupport.exceptionOccurred();
            // goto LABEL_373;
            v306 = env;
            if (Class.class == 0) {
                // goto LABEL_358;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v306 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
            v306 = env;
            if (String.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v325, 1, String.class);
            v306 = env;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, v325, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_333;
            }
            v332 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_333;
            }
            v334 = env;
            if (self.findStatic == 0) {
                v321 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v438 = NativeSupport.raw(a1, "a");
            v320.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_333:
                v321 = NativeSupport.exceptionOccurred();
                // label LABEL_334:
                v34 = env;
                if (Pl.class == 0) {
                    // goto LABEL_389;
                }
                v323 = NativeSupport.raw(a1, v321, Pl.class);
                // goto LABEL_336;
            }
            v340 = env;
            v341 = NativeSupport.raw(a1, 3, Class.class, 0, v438, v332, MethodHandles.Lookup.class);
            v340 = env;
            NativeSupport.raw(a1, v341, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_357:
                v352 = NativeSupport.exceptionOccurred();
                // goto LABEL_452;
            }
            v346 = env;
            if (Long.TYPE == 0) {
                v352 = NativeSupport.raw(a1);
                // goto LABEL_452;
            }
            v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v341[1] = v348;
            v341[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_357;
            }
            v351 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_357;
            }
            v340 = env;
            v422 = NativeSupport.raw(a1, 3, Object.class, 0, v341);
            v422[0] = v320;
            v422[1] = "q";
            v422[2] = v351;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v428 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 74057, v428);
            // label LABEL_317:
            v306 = env;
            v307 = NativeSupport.raw(a1, 3, Object.class, 0);
            v307[0] = v302;
            v313 = Long.valueOf();
            v307[1] = v313;
            v314 = Long.valueOf();
            v307[2] = v314;
            v318 = InternalUtil.invokeSpread();
            if (v318 != 0) {
                Throw();
            } else {
                v358 = env;
                if (NullPointerException.class == 0) {
                    v353 = NativeSupport.raw(a1);
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_372;
            // label LABEL_358:
            v353 = NativeSupport.raw(a1);
            // label LABEL_373:
            v34 = env;
            if (Pl.class == 0) {
                // goto LABEL_389;
            }
            if ((NativeSupport.raw(a1, v353, Pl.class)) == 0) {
                // goto LABEL_390;
            }
            // goto LABEL_375;
            // goto LABEL_357;
            v352 = NativeSupport.raw(a1);
            // label LABEL_452:
            if ((v352 instanceof Pl) != 0) {
                // label LABEL_376:
                if (((int)(NativeSupport.raw(74058, v443))) == 0) {
                    v373 = Object.lookup();
                    return false;
                    v375 = new Class[3];
                    v375[0] = MethodHandles.Lookup.class;
                    v375[1] = String.class;
                    v375[2] = MethodType.class;
                    v382 = MethodType.methodType();
                    return false;
                    v373.findStatic();
                    return false;
                    v387 = new Class[3];
                    v387[0] = Object.class;
                    v387[1] = Long.TYPE;
                    v387[2] = Long.TYPE;
                    v396 = MethodType.methodType();
                    v398 = new Object[3];
                    v398[0] = v373;
                    v398[1] = "q";
                    v398[2] = v396;
                    v443 = InternalUtil.invokeMethodHandle();
                    v443 = InternalUtil.spreadOf();
                    v404 = NewGlobalRef(v443);
                    v443 = sub_46EF4360ED20(a1, 74058, v404);
                }
                v361 = new Object[3];
                v361[0] = v352;
                v366 = Long.valueOf();
                v361[1] = v366;
                v367 = Long.valueOf();
                v361[2] = v367;
                v371 = InternalUtil.invokeSpread();
                if (v371 != 0) {
                    // goto LABEL_226;
                }
                // goto LABEL_387;
            }
            // label LABEL_454:
            v200 = env;
            // goto LABEL_391;
            // goto LABEL_367;
            v290 = env;
            v412 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
            v412[0] = v146;
            v412[1] = "q";
            v412[2] = v301;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v418 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 74056, v418);
            // goto LABEL_127;
            // goto LABEL_311;
            v302 = NativeSupport.raw(a1);
            // goto LABEL_440;
        }
        NativeSupport.raw(a1, "a");
        v236.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (Boolean.class == 0) {
            // goto LABEL_123;
        }
        v127 = env;
        v446 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v254 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        if (Object.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v254, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_123;
        }
        v127 = env;
        v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v254[1] = v260;
        v254[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_123;
        }
        v264 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        v110 = env;
        v266 = NativeSupport.raw(a1, 3, Object.class, 0, v254, v245);
        v266[0] = v236;
        v266[1] = "\u00d8";
        v266[2] = v264;
        v443 = InternalUtil.invokeMethodHandle();
        v443 = InternalUtil.spreadOf();
        v272 = NewGlobalRef(v443);
        v443 = sub_46EF4360ED20(a1, 74055, v272);
        // label LABEL_97:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0);
        v111[0] = v371;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        if ((v25 == 0) || (((int)((int)(v122.booleanValue()))) != 0)) {
            return false;
        }
        if (v178 == 0) {
            v406 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_428:
                v407 = NativeSupport.exceptionOccurred();
                // label LABEL_429:
                v409 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                if ((NativeSupport.raw(a1, v407, Pl.class)) == 0) {
                    v323 = v407 instanceof Pl;
                    // label LABEL_336:
                    if (v323 == 0) {
                        // goto LABEL_390;
                    }
                    // label LABEL_375:
                    // goto LABEL_376;
                }
                // goto LABEL_315;
            }
        }
        if (iJ.class == 0) {
            // goto LABEL_428;
        }
        if (self.H == 0) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (zD.class == 0) {
            // goto LABEL_428;
        }
        if (self.c == 0) {
            // goto LABEL_428;
        }
        if (v407.H != 0) {
            return false;
            // goto LABEL_428;
        }
        v406 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_428;
        // label LABEL_457:
        v407 = NativeSupport.raw(a1);
        // goto LABEL_429;
        // goto LABEL_123;
        // goto LABEL_338;
        // goto LABEL_123;
        // goto LABEL_338;
        // label LABEL_288:
        v128 = NativeSupport.raw(a1);
        // goto LABEL_124;
    }

    // native EA: 0x46ef3cdbba40  (()V)
    // lift confidence: low
    public void U() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            int v22;
            long v24;
            byte v26;
            long v30;
            long v32;
            byte v37;
            long v39;
            long v42;
            long v44;
            int v46;
            int v49;
            long v55;
            long v59;
            long v60;
            long v69;
            long v75;
            long v77;
            long v78;
            long v83;
            long v87;
            long v89;
            long v95;
            long v97;
            long v103;
            long v104;
            byte v110;
            long v112;
            long v114;
            int v117;
            long v120;
            long v122;
            long v129;
            long v134;
            long v140;
            long v143;
            long v145;
            long v151;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v170;
            long v171;
            long v175;
            long v177;
            long v178;
            long v179;
            byte v183;
            long v185;
            long v187;
            long v190;
            long v194;
            long v196;
            long v201;
            long v202;
            long v207;
            long v209;
            long v213;
            long v214;
            long v216;
            long v218;
            long v224;
            long v225;
            long v229;
            long v231;
            long v233;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v264;
            long v267;
            long v268;
            long v271;
            long v273;
            long v279;
            long v280;
            long v287;
            long v289;
            long v291;
            long v298;
            long v303;
            long v306;
            long v314;
            long v316;
            long v322;
            long v328;
            long v329;
            long v335;
            long v336;
            long v340;
            long v342;
            long v343;
            long v344;
            long v349;
            long v351;
            long v354;
            long v358;
            long v360;
            long v365;
            long v366;
            long v371;
            long v373;
            long v377;
            long v378;
            long v382;
            long v383;
            long v389;
            long v390;
            long v394;
            long v396;
            long v397;
            long v399;
            long v405;
            long v410;
            byte v414;
            long v416;
            long v419;
            long v422;
            long v426;
            long v428;
            long v433;
            long v434;
            long v439;
            long v441;
            long v445;
            long v449;
            long v455;
            long v456;
            long v461;
            long v463;
            long v470;
            long v475;
            long v478;
            long v486;
            long v488;
            long v494;
            long v496;
            long v499;
            long v501;
            long v508;
            long v513;
            long v516;
            long v524;
            long v526;
            long v533;
            long v539;
            long v541;
            long v543;
            long v549;
            long v554;
            long v560;
            long v562;
            long v570;
            long v571;
            long v574;
            long v575;
            long v577;
            long v578;

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(74059, v570))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v120 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v122 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v122[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v122[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v122[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v571 = v120.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v134 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v140 = GetStaticObjectField(Long.class);
            v134[0] = v140;
            v134[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v145 = new Object[3];
            v145[0] = v120;
            v145[1] = "q";
            v145[2] = v143;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v570 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v570 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v151 = NewGlobalRef(v570);
            v570 = sub_46EF4360ED20(a1, 74059, v151);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v8 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v13 = Long.valueOf();
        v8[0] = v13;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v8[1] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v18 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (v18 != 0) {
            // goto LABEL_548;
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_548:
            v20 = env;
            if (self.T == 0) {
                // goto LABEL_182;
            }
            v22 = NativeSupport.raw(a1, self, self.T);
            // goto LABEL_549;
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_549:
            self.T = (int)(v22 + 1);
            // goto LABEL_25;
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_25:
            v20 = env;
            v24 = NativeSupport.raw(a1, self, self.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (Map.class == 0) {
                // goto LABEL_170;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_170;
            }
            if (v24 != 0) {
                v26 = v24.isEmpty();
                if (v26 != 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_32;
                // goto LABEL_170;
            }
            v20 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_170;
            // label LABEL_182:
            v153 = NativeSupport.raw(a1);
            // label LABEL_183:
            v160 = env;
            if (Pl.class == 0) {
                // label LABEL_394:
                NativeSupport.raw(a1);
                // goto LABEL_522;
            }
            if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                v179 = env;
                // label LABEL_198:
                v183 = NativeSupport.raw(a1, v153, Pl.class);
                // label LABEL_225:
                if (v183 == 0) {
                    // goto LABEL_522;
                }
                if (((int)(NativeSupport.raw(74061, v570))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v231 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v233 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v233[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v233[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v233[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v240 = MethodType.methodType();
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
                    v231.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v245 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v248 = env;
                    NativeSupport.raw(a1, v245, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v245[1] = Long.TYPE;
                    v245[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v256 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v258 = new Object[3];
                    v258[0] = v231;
                    v258[1] = "q";
                    v258[2] = v256;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v570 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v570 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v264 = NewGlobalRef(v570);
                    v570 = sub_46EF4360ED20(a1, 74061, v264);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v218 = new Object[3];
                v218[0] = v153;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v224 = Long.valueOf();
                v218[1] = v224;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v225 = Long.valueOf();
                v218[2] = v225;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v229 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_4;
                }
                if (v229 != 0) {
                    // goto LABEL_293;
                }
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_296:
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74060, v570))) != 0) {
                // goto LABEL_186;
            }
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            if (lookup == 0) {
                // goto LABEL_202;
            }
            v185 = Object.lookup();
            // goto LABEL_202;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_222;
            }
            v187 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            // label LABEL_222:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_223;
            NativeSupport.raw(a1, v187, 2, v190);
            if (methodType == 0) {
                // goto LABEL_202;
            }
            v194 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            // goto LABEL_202;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            v196 = env;
            if (self.findStatic == 0) {
                v178 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            v554 = NativeSupport.raw(a1, "a");
            v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (Pl.class == 0) {
                // label LABEL_523:
                v229 = NativeSupport.exceptionOccurred();
                // goto LABEL_293;
            }
            v201 = env;
            v202 = NativeSupport.raw(a1, 3, Class.class, 0, v554, v194);
            v201 = env;
            NativeSupport.raw(a1, v202, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            v207 = env;
            if (Long.TYPE == 0) {
                v214 = NativeSupport.raw(a1);
                // goto LABEL_393;
            }
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[1] = v209;
            v202[2] = Long.TYPE;
            // label LABEL_221:
            // label LABEL_393:
            v179 = env;
            // goto LABEL_198;
            v201 = env;
            v399 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
            v399[0] = v185;
            v399[1] = "q";
            v399[2] = v213;
            v570 = InternalUtil.invokeMethodHandle();
            v570 = InternalUtil.spreadOf();
            v405 = NewGlobalRef(v570);
            v570 = sub_46EF4360ED20(a1, 74060, v405);
            // label LABEL_186:
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
            v164[0] = v214;
            v170 = Long.valueOf();
            v164[1] = v170;
            v171 = Long.valueOf();
            v164[2] = v171;
            v175 = InternalUtil.invokeSpread();
            v177 = env;
            if (NativeSupport.hasException()) {
                v178 = NativeSupport.raw(a1);
                // label LABEL_223:
                v216 = env;
                if (Pl.class == 0) {
                    // label LABEL_449:
                    NativeSupport.raw(a1);
                    // goto LABEL_522;
                }
                v183 = NativeSupport.raw(a1, v178, Pl.class);
                // goto LABEL_225;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v175 != 0) {
                    Throw(v175);
                } else {
                    v267 = env;
                    if (NullPointerException.class == 0) {
                        v178 = NativeSupport.raw(a1);
                        // goto LABEL_223;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_202:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_223;
            // goto LABEL_222;
            // goto LABEL_221;
            v214 = NativeSupport.raw(a1);
            // goto LABEL_393;
            // label LABEL_170:
            v153 = NativeSupport.exceptionOccurred();
            // goto LABEL_183;
        }
        // label LABEL_32:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (self.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.values == 0) {
            // goto LABEL_4;
        }
        if (self.c == 0) {
            // goto LABEL_294;
        }
        v30 = self.c.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v30 == 0) {
            // label LABEL_294:
            // label LABEL_295:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_296;
        }
        v32 = v30.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v571 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v32 == 0) {
                // goto LABEL_294;
            }
            v37 = v32.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v37 == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v39 = v32.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (iJ.class == 0) {
                // goto LABEL_4;
            }
            v42 = env;
            if ((NativeSupport.raw(a1, v39, iJ.class)) == 0) {
                // goto LABEL_295;
            }
            if (v18 == 0) {
                // goto LABEL_133;
            }
            if (self == 0) {
                v44 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_274;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
            }
            if (Mq.class == 0) {
                // goto LABEL_279;
            }
            v44 = env;
            if (self.T == 0) {
                // label LABEL_274:
                v268 = NativeSupport.raw(a1);
                // goto LABEL_280;
            }
            v46 = NativeSupport.raw(a1, self, self.T);
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (v39 == 0) {
                v44 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_274;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
            }
            if (iJ.class == 0) {
                // label LABEL_279:
                v268 = NativeSupport.exceptionOccurred();
                // label LABEL_280:
                v271 = env;
                if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
                    // goto LABEL_522;
                }
                // label LABEL_282:
                if (((int)(NativeSupport.raw(74062, v570))) != 0) {
                    // label LABEL_283:
                    v273 = new Object[3];
                    v273[0] = v268;
                    v279 = Long.valueOf();
                    v273[1] = v279;
                    v280 = Long.valueOf();
                    v273[2] = v280;
                    v229 = InternalUtil.invokeSpread();
                    if (v229 == 0) {
                        // goto LABEL_294;
                    }
                    // label LABEL_293:
                    Throw(v229);
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v289 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v291 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v291[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v291[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v291[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v298 = MethodType.methodType();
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
                v289.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v303 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v306 = env;
                NativeSupport.raw(a1, v303, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v303[1] = Long.TYPE;
                v303[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v314 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v316 = new Object[3];
                v316[0] = v289;
                v316[1] = "q";
                v316[2] = v314;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v570 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v322 = NewGlobalRef(v570);
                // label LABEL_520:
                v570 = sub_46EF4360ED20(a1, 74062, v322);
                // goto LABEL_283;
                // label LABEL_521:
                NativeSupport.raw(a1);
                // goto LABEL_522;
            }
            v44 = env;
            if (self.C == 0) {
                // goto LABEL_274;
            }
            v49 = NativeSupport.raw(a1, Long.TYPE, self.C);
            if (NativeSupport.hasException()) {
                // label LABEL_275:
                v158 = NativeSupport.exceptionOccurred();
                v216 = env;
                if (Pl.class == 0) {
                    // goto LABEL_449;
                }
                if ((NativeSupport.raw(a1, v158, Pl.class)) != 0) {
                    // goto LABEL_282;
                }
                // goto LABEL_522;
            }
            if (v46 >= v49) {
                // goto LABEL_123;
            }
            if (v39 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (iJ.class == 0) {
                // goto LABEL_4;
            }
            if (self.T == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xC.class == 0) {
                v158 = NativeSupport.exceptionOccurred();
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_394;
                }
                if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                    v410 = env;
                    // label LABEL_399:
                    v414 = NativeSupport.raw(a1, v158, Pl.class);
                    // label LABEL_490:
                    if (v414 == 0) {
                        // goto LABEL_522;
                    }
                    // goto LABEL_491;
                }
                if (((int)(NativeSupport.raw(74063, v570))) != 0) {
                    // goto LABEL_372;
                }
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                if (lookup == 0) {
                    // goto LABEL_487;
                }
                v416 = Object.lookup();
                // goto LABEL_487;
                v382 = env;
                if (Class.class == 0) {
                    // goto LABEL_428;
                }
                v419 = NativeSupport.raw(a1, 3, Class.class, 0);
                v382 = env;
                // label LABEL_428:
                v397 = NativeSupport.raw(a1);
                // goto LABEL_488;
                NativeSupport.raw(a1, v419, 2, v422);
                if (methodType == 0) {
                    // goto LABEL_487;
                }
                v426 = Object.methodType();
                // goto LABEL_487;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                v428 = env;
                if (self.findStatic == 0) {
                    v397 = NativeSupport.raw(a1);
                    // goto LABEL_488;
                }
                v562 = NativeSupport.raw(a1, "a");
                v416.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_523;
                }
                v433 = env;
                v434 = NativeSupport.raw(a1, 3, Class.class, 0, v562, v426);
                v433 = env;
                NativeSupport.raw(a1, v434, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_544;
                }
                v439 = env;
                if (Long.TYPE == 0) {
                    v541 = NativeSupport.raw(a1);
                    // label LABEL_545:
                    v410 = env;
                    // goto LABEL_399;
                }
                v441 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v434[1] = v441;
                v434[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // label LABEL_544:
                    v541 = NativeSupport.exceptionOccurred();
                    // goto LABEL_545;
                }
                v445 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_426;
                }
                v433 = env;
                v543 = NativeSupport.raw(a1, 3, Object.class, 0, v434);
                v543[0] = v416;
                v543[1] = "q";
                v543[2] = v445;
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // label LABEL_426:
                    v158 = NativeSupport.exceptionOccurred();
                    if ((v158 instanceof Pl) == 0) {
                        // goto LABEL_522;
                    }
                    // goto LABEL_491;
                }
                v570 = InternalUtil.spreadOf();
                v549 = NewGlobalRef(v570);
                v570 = sub_46EF4360ED20(a1, 74063, v549);
                // label LABEL_372:
                v382 = env;
                v383 = NativeSupport.raw(a1, 3, Object.class, 0);
                v383[0] = v158;
                v389 = Long.valueOf();
                v383[1] = v389;
                v390 = Long.valueOf();
                v383[2] = v390;
                v394 = InternalUtil.invokeSpread();
                v396 = env;
                if (NativeSupport.hasException()) {
                    v397 = NativeSupport.raw(a1);
                    // label LABEL_488:
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_521;
                    }
                    v414 = NativeSupport.raw(a1, v397, Pl.class);
                    // goto LABEL_490;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v394 != 0) {
                        Throw(v394);
                    } else {
                        v496 = env;
                        if (NullPointerException.class == 0) {
                            v397 = NativeSupport.raw(a1);
                            // goto LABEL_488;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_487:
                v397 = NativeSupport.exceptionOccurred();
                // goto LABEL_488;
                // goto LABEL_428;
                // goto LABEL_426;
                // goto LABEL_544;
                v541 = NativeSupport.raw(a1);
                // goto LABEL_545;
                v158 = NativeSupport.exceptionOccurred();
                v216 = env;
                if (Pl.class == 0) {
                    // goto LABEL_449;
                }
                if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                    // goto LABEL_522;
                }
                // label LABEL_491:
                if (((int)(NativeSupport.raw(74064, v570))) != 0) {
                    // goto LABEL_283;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v499 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v501 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v501[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v501[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v501[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v508 = MethodType.methodType();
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
                v499.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v513 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v516 = env;
                NativeSupport.raw(a1, v513, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v513[1] = Long.TYPE;
                v513[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v524 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v526 = new Object[3];
                v526[0] = v499;
                v526[1] = "q";
                v526[2] = v524;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v570 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v570 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v322 = NewGlobalRef(v570);
                // goto LABEL_520;
            }
            if (Long.TYPE.T == 0) {
                // goto LABEL_137;
            }
            v55 = env;
            if ((NativeSupport.raw(a1, Long.TYPE.T, xC.class)) == 0) {
                // goto LABEL_137;
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if ((Long.TYPE.T instanceof xC) == 0) {
                // label LABEL_396:
                // goto LABEL_296;
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74065, v570))) == 0) {
                break;
            }
            // label LABEL_109:
            v59 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v97 = NativeSupport.raw(a1, 3, Object.class, 0);
            v97[0] = Long.TYPE.T;
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_298;
            }
            v103 = Long.valueOf();
            v97[1] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v104 = Long.valueOf();
            v97[2] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // label LABEL_298:
            v287 = NativeSupport.exceptionOccurred();
            // goto LABEL_328;
            if (v110 == 0) {
                // label LABEL_123:
                if (v39 == 0) {
                    v112 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_479;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_434;
                    }
                }
                if (iJ.class == 0) {
                    // goto LABEL_434;
                }
                v112 = env;
                if (self.H == 0) {
                    // goto LABEL_479;
                }
                v114 = NativeSupport.raw(a1, Long.TYPE, self.H);
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (zD.class == 0) {
                    // goto LABEL_434;
                }
                if (self.G == 0) {
                    // goto LABEL_434;
                }
                if (v114 == 0) {
                    // goto LABEL_432;
                }
                v114.G();
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                // label LABEL_133:
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
                if (self.remove == 0) {
                    // goto LABEL_4;
                }
                v32.remove();
                // goto LABEL_4;
            }
            // label LABEL_137:
            if (((int)v513) >= 0xFF) {
            } else {
                v117 = v513 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_298;
        }
        if (lookup == 0) {
            // goto LABEL_298;
        }
        v575 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (CallSite.class == 0) {
            // goto LABEL_298;
        }
        v59 = env;
        if (Class.class == 0) {
            // goto LABEL_327;
        }
        v60 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_327;
        }
        NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
        v59 = env;
        if (String.class == 0) {
            // goto LABEL_327;
        }
        NativeSupport.raw(a1, v60, 1, String.class);
        v59 = env;
        if (MethodType.class == 0) {
            // goto LABEL_327;
        }
        NativeSupport.raw(a1, v60, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_298;
        }
        v574 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Mq.class == 0) {
            // goto LABEL_298;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_298;
        }
        v69 = env;
        NativeSupport.raw(a1, "a");
        v577 = v575.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Boolean.class == 0) {
            // goto LABEL_298;
        }
        v75 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_400;
        }
        v578 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v59 = env;
        // label LABEL_327:
        v287 = NativeSupport.raw(a1);
        // goto LABEL_328;
        NativeSupport.raw(a1, v77, 0, v78);
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        v75 = env;
        if (Long.TYPE == 0) {
            // label LABEL_400:
            v287 = NativeSupport.raw(a1);
            // goto LABEL_328;
        }
        v83 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v77[1] = v83;
        v77[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_298;
        }
        v87 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v59 = env;
        if (Object.class == 0) {
            // goto LABEL_327;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0, v77, v574);
        v89[0] = v575;
        v89[1] = "\u00d8";
        v89[2] = v87;
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_298;
        }
        v570 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_298;
        }
        v570 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v95 = NewGlobalRef(v570);
        v570 = sub_46EF4360ED20(a1, 74065, v95);
        // goto LABEL_109;
        v287 = NativeSupport.raw(a1);
        // label LABEL_328:
        v160 = env;
        if (Pl.class == 0) {
            // goto LABEL_394;
        }
        if ((NativeSupport.raw(a1, v287, Pl.class)) == 0) {
            v344 = env;
            // goto LABEL_344;
        }
        if (((int)(NativeSupport.raw(74066, v570))) != 0) {
            // goto LABEL_331;
        }
        if (Object.class == 0) {
            // goto LABEL_434;
        }
        if (lookup == 0) {
            // goto LABEL_434;
        }
        v349 = Object.lookup();
        // goto LABEL_434;
        v328 = env;
        if (Class.class == 0) {
            // goto LABEL_384;
        }
        v351 = NativeSupport.raw(a1, 3, Class.class, 0);
        v328 = env;
        // label LABEL_384:
        v343 = NativeSupport.raw(a1);
        // goto LABEL_435;
        NativeSupport.raw(a1, v351, 2, v354);
        // label LABEL_434:
        v343 = NativeSupport.exceptionOccurred();
        // goto LABEL_435;
        v360 = env;
        if (self.findStatic == 0) {
            v343 = NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        v560 = NativeSupport.raw(a1, "a");
        v349.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (Pl.class == 0) {
            // goto LABEL_523;
        }
        v365 = env;
        if (Class.class == 0) {
            // goto LABEL_533;
        }
        v366 = NativeSupport.raw(a1, 3, Class.class, 0, v560, v358);
        v365 = env;
        if (Object.class == 0) {
            // goto LABEL_533;
        }
        NativeSupport.raw(a1, v366, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_367;
        }
        v371 = env;
        if (Long.TYPE == 0) {
            v378 = NativeSupport.raw(a1);
            // label LABEL_534:
            v344 = env;
            // label LABEL_344:
            if ((NativeSupport.raw(a1, v378, Pl.class)) == 0) {
                // goto LABEL_522;
            }
            // goto LABEL_437;
        }
        v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v366[1] = v373;
        v366[2] = Long.TYPE;
        // label LABEL_367:
        // goto LABEL_534;
        v365 = env;
        if (Object.class == 0) {
            // label LABEL_533:
            v378 = NativeSupport.raw(a1);
            // goto LABEL_534;
        }
        v533 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
        v533[0] = v349;
        v533[1] = "q";
        v533[2] = v377;
        if (InternalUtil.class == 0) {
            // goto LABEL_367;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_367;
        }
        v570 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_367;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_367;
        }
        v570 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_367;
        }
        v539 = NewGlobalRef(v570);
        v570 = sub_46EF4360ED20(a1, 74066, v539);
        // label LABEL_331:
        v328 = env;
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        v329 = NativeSupport.raw(a1, 3, Object.class, 0);
        v329[0] = v378;
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_434;
        }
        v335 = Long.valueOf();
        v329[1] = v335;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        v336 = Long.valueOf();
        v329[2] = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_434;
        }
        v340 = InternalUtil.invokeSpread();
        v342 = env;
        if (NativeSupport.hasException()) {
            v343 = NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_434;
        }
        if (v340 != 0) {
            Throw(v340);
            // goto LABEL_434;
        }
        // label LABEL_432:
        v112 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_434;
        // label LABEL_479:
        v343 = NativeSupport.raw(a1);
        // label LABEL_435:
        v216 = env;
        if (Pl.class == 0) {
            // goto LABEL_449;
        }
        if ((NativeSupport.raw(a1, v343, Pl.class)) == 0) {
            // label LABEL_522:
            Throw(v343);
            // goto LABEL_4;
        }
        // label LABEL_437:
        if (((int)(NativeSupport.raw(74067, v570))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v461 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v463 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v463[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v463[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v463[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v470 = MethodType.methodType();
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
            v461.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v475 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v478 = env;
            NativeSupport.raw(a1, v475, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v475[1] = Long.TYPE;
            v475[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v486 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v488 = new Object[3];
            v488[0] = v461;
            v488[1] = "q";
            v488[2] = v486;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v570 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v570 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v494 = NewGlobalRef(v570);
            v570 = sub_46EF4360ED20(a1, 74067, v494);
        }
        v449 = new Object[3];
        v449[0] = v343;
        v455 = Long.valueOf();
        v449[1] = v455;
        v456 = Long.valueOf();
        v449[2] = v456;
        v229 = InternalUtil.invokeSpread();
        if (v229 != 0) {
            // goto LABEL_293;
        }
        // goto LABEL_396;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3cdc1b00  ((Ljava/lang/Object;)V)
    // lift confidence: medium
    public void s(Object arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v30;
            long v36;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v68;
            long v69;
            long v73;

        v73 = Mq.a ^ 0x33B96A3C65E7;
        if (((int)(NativeSupport.raw(74068, v68))) == 0) {
            v69 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v69 = v69.findStatic();
            return;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v69;
            v51[1] = "q";
            v51[2] = v49;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 74068, v57);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self.c != 0) {
            v73 = self.c.remove(arg0);
            if ((v73 instanceof iJ) == 0) {
                // goto LABEL_67;
            }
            if (v21 != 0) {
                if (v73 == 0) {
                    return;
                }
            } else {
                if (v73 == 0) {
                }
            }
            if (v73.H != 0) {
                v73.H.G();
                return;
            }
        }
        // label LABEL_67:
    }

    // native EA: 0x46ef3cdc2790  (()V)
    // lift confidence: low
    public void F() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v22;
            long v24;
            int v26;
            byte v28;
            long v30;
            long v34;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v79;
            long v82;
            long v84;
            long v90;
            long v91;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v115;
            long v123;
            long v125;
            long v131;
            long v137;
            long v139;

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(74070, v137))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v39 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v41 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v41[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v41[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v41[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v48 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v139 = v39.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v53 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = "q";
            v64[2] = v62;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v137 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v137 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v70 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 74070, v70);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (self.c == 0) {
            // goto LABEL_111;
        }
        v22 = self.c.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // label LABEL_111:
            // label LABEL_112:
            // goto LABEL_4;
        }
        v24 = v22.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v24 == 0) {
                // goto LABEL_111;
            }
            v28 = v24.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v28 == 0) {
                if (self.c == 0) {
                    // goto LABEL_111;
                }
                self.c.clear();
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v30 = v24.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (iJ.class == 0) {
                // goto LABEL_4;
            }
            if ((v30 instanceof iJ) == 0) {
                // goto LABEL_112;
            }
            if (v18 == 0) {
                // goto LABEL_4;
            }
            if (v30 == 0) {
                v34 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_96;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
            }
            if (iJ.class == 0) {
                // goto LABEL_95;
            }
            v34 = env;
            if (self.H == 0) {
                // goto LABEL_96;
            }
            v36 = NativeSupport.raw(a1, v30, self.H);
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (zD.class == 0) {
                // goto LABEL_95;
            }
            if (self.G == 0) {
                // goto LABEL_95;
            }
            if (v36 == 0) {
                break;
            }
            v36.G();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (0 >= 0xFF) {
            } else {
                ++v26;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v34 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_95:
            v79 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_96:
            v79 = NativeSupport.raw(a1);
        }
        v82 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(74071, v137))) != 0) {
                    // goto LABEL_100;
                }
                v98 = Object.lookup();
                v100 = new Class[3];
                v100[0] = MethodHandles.Lookup.class;
                v100[1] = String.class;
                v100[2] = MethodType.class;
                v107 = MethodType.methodType();
                v98.findStatic();
                v112 = new Class[3];
                v115 = env;
                NativeSupport.raw(a1, v112, 0, Object.class);
                v112[1] = Long.TYPE;
                v112[2] = Long.TYPE;
                v123 = MethodType.methodType();
                v125 = new Object[3];
                v125[0] = v98;
                v125[1] = "q";
                v125[2] = v123;
                v137 = InternalUtil.invokeMethodHandle();
                v137 = InternalUtil.spreadOf();
                v131 = NewGlobalRef(v137);
                v137 = sub_46EF4360ED20(a1, 74071, v131);
                // label LABEL_100:
                v84 = new Object[3];
                v84[0] = v79;
                v90 = Long.valueOf();
                v84[1] = v90;
                v91 = Long.valueOf();
                v84[2] = v91;
                v95 = InternalUtil.invokeSpread();
                if (v95 == 0) {
                    // goto LABEL_111;
                }
                Throw(v95);
                // goto LABEL_4;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v79);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3cdc4080  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean v(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, ExceptionCheck x95, ExceptionClear x166, ExceptionOccurred x179, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x21, IsInstanceOf x269, IsSameObject x1, NewGlobalRef x9, NewObjectArray x36, NewStringUTF x18, SetObjectArrayElement x102, Throw x5, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3cdcdec0  (([Ljava/lang/Object;)La/zD;)
    // lift confidence: low
    private static zD a(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v49;
            long v55;
            long v56;
            long v60;
            long v62;
            long v68;
            long v69;
            long v73;
            boolean v75;
            long v79;
            long v82;
            long v84;
            long v91;
            long v96;
            long v102;
            long v105;
            long v107;
            long v113;
            long v115;
            long v116;
            long v118;
            long v124;
            long v126;
            long v133;
            long v139;
            long v143;
            long v145;
            long v151;
            long v153;
            long v155;
            long v162;
            long v168;
            long v174;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v195;
            long v203;
            long v209;
            long v212;
            long v214;
            long v220;
            long v223;
            long v225;
            long v230;
            long v231;
            long v235;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v270;
            long v287;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v301;

        v295 = 0;
        if (arg0 == 0) {
            // goto LABEL_261;
        }
        if (arg0.length <= 0) {
            // goto LABEL_4;
        }
        v295 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_4;
        }
        if ((arg0[2] instanceof Priority) == 0) {
            // label LABEL_79:
            // goto LABEL_262;
        }
        v295 = 1;
        if (arg0.length <= 1) {
            // label LABEL_4:
            // goto LABEL_262;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_79;
        }
        if (arg0[1] == 0) {
            // goto LABEL_261;
        }
        v294 = arg0[1].longValue();
        v20 = Mq.a ^ v294;
        if (((int)(NativeSupport.raw(74082, v292))) == 0) {
            v82 = Object.lookup();
            return null;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            v301 = v82.findStatic();
            return null;
            v96 = new Class[2];
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v82;
            v107[1] = "q";
            v107[2] = v105;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 74082, v113);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74083, v292))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v115 = Object.lookup();
            // goto LABEL_110;
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v34 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v34 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v126 = env;
            if (self.findStatic == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, "a");
            v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Integer.class == 0) {
                // goto LABEL_110;
            }
            v79 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_267;
            }
            v299 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_110:
                v116 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
            }
            v79 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_267;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v139;
            v133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v145 = NativeSupport.raw(a1, 3, Object.class, 0, v133, v124);
            v145[0] = v115;
            v145[1] = "\u00d8";
            v145[2] = v143;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v292 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v292 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v151 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 74083, v151);
        }
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
        v35[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Integer.class == 0) {
            // goto LABEL_110;
        }
        if (self.intValue == 0) {
            // goto LABEL_110;
        }
        v293 = v46.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(74084, v292))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v153 = Object.lookup();
            // goto LABEL_110;
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v155 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
            v34 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v155, 1, String.class);
            v34 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v155, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Mq.class == 0) {
                // goto LABEL_110;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v126 = env;
            if (self.findStatic == 0) {
                // goto LABEL_239;
            }
            v287 = NativeSupport.raw(a1, "a");
            v298 = v153.findStatic();
            // goto LABEL_110;
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v168 = NativeSupport.raw(a1, 2, Class.class, 0, v287, v162, MethodHandles.Lookup.class, v292);
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            v79 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_267;
            }
            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[0] = v174;
            v168[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v34 = env;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
            v179[0] = v153;
            v179[1] = "\u00f4";
            v179[2] = v177;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v292 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v292 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v185 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 74084, v185);
        }
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v49 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v55 = Long.valueOf();
        v49[0] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v56 = Long.valueOf();
        v49[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v60 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(74085, v292))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        if (lookup == 0) {
            // goto LABEL_110;
        }
        v187 = Object.lookup();
        // goto LABEL_110;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v189 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
        v34 = env;
        if (String.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v189, 1, String.class);
        v34 = env;
        if (MethodType.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v189, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_110;
        }
        v195 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v126 = env;
        if (self.findStatic == 0) {
            // label LABEL_239:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        NativeSupport.raw(a1, "a");
        v298 = v187.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Integer.class == 0) {
            // goto LABEL_110;
        }
        v79 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v203 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v203, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v79 = env;
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v203[1] = v209;
        v203[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        v212 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v195);
        v214[0] = v187;
        v214[1] = "\u00d8";
        v214[2] = v212;
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_110;
        }
        v292 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_110;
        }
        v292 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v220 = NewGlobalRef(v292);
        v292 = sub_46EF4360ED20(a1, 74085, v220);
        // label LABEL_54:
        v34 = env;
        v62 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
        v62[0] = v60;
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v68 = Long.valueOf();
        v62[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v69 = Long.valueOf();
        v62[2] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v73 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Integer.class == 0) {
            // goto LABEL_110;
        }
        if (self.intValue == 0) {
            // goto LABEL_110;
        }
        v294 = v73.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v75 = ((int)v293) <= ((int)v294);
        if (!v75) {
            if (CEb.class == 0) {
                // goto LABEL_110;
            }
            if (CEb.class == 0) {
                // goto LABEL_110;
            }
            v79 = env;
            v296 = NativeSupport.raw(a1, CEb.class, CEb.x);
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v297 = 0;
            v297 = new CEb[0];
            if (v297 == 0) {
                // goto LABEL_110;
            }
            if (dh.class == 0) {
                // goto LABEL_110;
            }
            if (self.M == 0) {
                // goto LABEL_110;
            }
            if (v32 != 0) {
                v293 = v32.M(arg0[0]);
                return null;
                // goto LABEL_110;
            }
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_110;
            // goto LABEL_267;
        }
        v296 = 0;
        v296 = new CEb[0];
        if (v296 == 0) {
            return null;
        }
        v295 = tY.A(&CEb.x);
        if (v295 != 0) {
            v295 = v295.V();
            v296 = 4;
            if (v295 != 0) {
                v295 = v295.J(v296);
                if (v295 != 0) {
                    v295 = v295.Y();
                    if (v293 != 0) {
                        v293 = v293.p(arg0[0]);
                        return null;
                    }
                }
            }
        }
        // label LABEL_261:
        // label LABEL_262:
        return null;
        // label LABEL_193:
        v116 = NativeSupport.raw(a1);
        // goto LABEL_194;
        // label LABEL_267:
        v116 = NativeSupport.raw(a1);
        // label LABEL_194:
        v223 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
            // label LABEL_209:
            v236 = env;
            // goto LABEL_210;
        }
        if (((int)(NativeSupport.raw(74086, v292))) == 0) {
            v239 = Object.lookup();
            return null;
            v241 = new Class[3];
            v241[0] = MethodHandles.Lookup.class;
            v241[1] = String.class;
            v241[2] = MethodType.class;
            v248 = MethodType.methodType();
            return null;
            v239.findStatic();
            return null;
            v253 = new Class[3];
            v253[0] = Object.class;
            v253[1] = Long.TYPE;
            v253[2] = Long.TYPE;
            v262 = MethodType.methodType();
            v264 = new Object[3];
            v264[0] = v239;
            v264[1] = "q";
            v264[2] = v262;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 74086, v270);
        }
        v225 = new Object[3];
        v225[0] = v116;
        v230 = Long.valueOf();
        v225[1] = v230;
        v231 = Long.valueOf();
        v225[2] = v231;
        v235 = InternalUtil.invokeSpread();
        if (v235 != 0) {
            v236 = env;
            // label LABEL_210:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_261;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3cdd1430  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3cdd1440  ((JJ)I)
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
        if (Mq.class == 0) {
            // goto LABEL_138;
        }
        if (Mq.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mq.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Mq.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Mq.d[0] != 0) {
            // goto LABEL_7;
        }
        if (Mq.class == 0) {
            // goto LABEL_138;
        }
        if (Mq.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mq.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Mq.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Mq.b[0] != 0) && ((Mq.b[0] instanceof String) != 0)) {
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
                        v26 = Mq.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Mq.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Mq.b[0].toCharArray();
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
                        if (Mq.class == 0) {
                            break;
                        }
                        if (Mq.d == 0) {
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
                        if (Mq.d == 0) {
                            // goto LABEL_135;
                        }
                        Mq.d[(int)v6] = v50;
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

    // native EA: 0x46ef3cdd2300  (()V)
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
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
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
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            Object[] v145 = new Object[2];
            Object[] v147 = new Object[4];
            Object[] v149 = new Object[4];
            Object[] v151 = new Object[7];
            Object[] v154 = new Object[4];
            Object[] v155 = new Object[8];
            Object[] v157 = new Object[6];
            Object[] v158 = new Object[6];
            Object[] v159 = new Object[6];
            Object[] v160 = new Object[6];
            Object[] v161 = new Object[11];

        if (((int)(NativeSupport.raw(74087, v115))) != 0) {
            if (Mq.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x5C003600120062);
            v115 = v35.intern();
            v37 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 74087, v37);
            if (Mq.b == 0) {
                // goto LABEL_70;
            }
        }
        Mq.b[0] = v115;
        if (((int)(NativeSupport.raw(74088, v114))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x48007E00680060);
            v114 = v39.intern();
            v41 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 74088, v41);
        }
        Mq.b[1] = v114;
        if (((int)(NativeSupport.raw(74089, v113))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x6E005B003F006D);
            v113 = v42.intern();
            v44 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 74089, v44);
        }
        Mq.b[2] = v113;
        if (((int)(NativeSupport.raw(74090, v112))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(&0x7A001200630045);
            v112 = v45.intern();
            v47 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 74090, v47);
        }
        Mq.b[3] = v112;
        if (((int)(NativeSupport.raw(74091, v111))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x41007B002F0008);
            v111 = v48.intern();
            v50 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 74091, v50);
        }
        Mq.b[4] = v111;
        Mq.b[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(74092, v110))) != 0) {
            if (Mq.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v110 = v51.intern();
            v53 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 74092, v53);
            if (Mq.d == 0) {
                // goto LABEL_70;
            }
        }
        Mq.d[5] = v110;
        if (((int)(NativeSupport.raw(74093, v109))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x3C0035003A0057);
            v109 = v54.intern();
            v56 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 74093, v56);
        }
        Mq.b[6] = v109;
        if (((int)(NativeSupport.raw(74094, v108))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x9007D00510000);
            v108 = v57.intern();
            v59 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 74094, v59);
        }
        Mq.b[7] = v108;
        if (((int)(NativeSupport.raw(74095, v107))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v107 = v60.intern();
            v62 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 74095, v62);
        }
        Mq.b[8] = v107;
        Mq.b[9] = Integer.TYPE;
        if (((int)(NativeSupport.raw(74096, v106))) != 0) {
            if (Mq.d != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v106 = v63.intern();
            v65 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 74096, v65);
            if (Mq.d != 0) {
                // label LABEL_48:
                Mq.d[9] = v106;
                if (((int)(NativeSupport.raw(74097, v105))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x7D000000220000);
                    v105 = v66.intern();
                    v68 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 74097, v68);
                }
                Mq.b[10] = v105;
                if (((int)(NativeSupport.raw(74098, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v104 = v69.intern();
                    v71 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 74098, v71);
                }
                Mq.b[11] = v104;
                if (((int)(NativeSupport.raw(74099, v103))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v103 = v72.intern();
                    v74 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 74099, v74);
                }
                Mq.b[12] = v103;
                if (((int)(NativeSupport.raw(74100, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v102 = v75.intern();
                    v77 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 74100, v77);
                }
                Mq.b[13] = v102;
                if (((int)(NativeSupport.raw(74101, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v101 = v78.intern();
                    v80 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 74101, v80);
                }
                Mq.b[14] = v101;
                if (((int)(NativeSupport.raw(74102, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v100 = v81.intern();
                    v83 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 74102, v83);
                }
                Mq.b[15] = v100;
                if (((int)(NativeSupport.raw(74103, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v99 = v85.intern();
                    v87 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 74103, v87);
                }
                Mq.b[16] = v99;
                if (((int)(NativeSupport.raw(74104, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v98 = v89.intern();
                    v91 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 74104, v91);
                }
                Mq.b[17] = v98;
                if (((int)(NativeSupport.raw(74105, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v97 = v93.intern();
                    v95 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 74105, v95);
                }
                Mq.b[18] = v97;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3cdd4250  ((JJ)Ljava/lang/Class;)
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

        v53 = Mq.a(arg0);
        v54 = v53;
        if (Mq.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Mq.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Mq.b[0] == 0) || (v15 = Mq.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Mq.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Mq.class == 0) {
            // goto LABEL_41;
        }
        if (Mq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Mq.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Mq.class, Mq.d);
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
        if (Mq.class == 0) {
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
        if (Mq.class == 0) {
            // goto LABEL_41;
        }
        if (Mq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Mq.class, Mq.b);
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

    // native EA: 0x46ef3cdd4a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3cdd4eb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        v30 = Mq.a(arg0);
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
                if (Mq.class == 0) {
                    // goto LABEL_4;
                }
                if (Mq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Mq.b(v30);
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

    // native EA: 0x46ef3cdd5290  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        v150 = Mq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mq.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Mq.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Mq.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.b[0] != 0) {
            v16 = Mq.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Mq.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Mq.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Mq.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Mq.d[0] != 0) {
                        v150 = Mq.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Mq.d[0] != 0) {
                            v150 = Mq.d[0].substring(v151);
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
                            if (Mq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Mq.b(v150);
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
                            if (Mq.d[0] != 0) {
                                v150 = Mq.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Mq.d[0] != 0) {
                                    v150 = Mq.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Mq.d[0] != 0) {
                                        v150 = Mq.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Mq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Mq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Mq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Mq.b == 0) {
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
                                                if (Mq.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Mq.b[(int)v151] = v124;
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
                                                        if (Mq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Mq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Mq.b(v150);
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
                                            if (Mq.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mq.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74106, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74106, v94);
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
                                                if (((int)(NativeSupport.raw(74107, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74107, v148);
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
                                            if (Mq.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mq.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Mq.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Mq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Mq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Mq.b(&0x2C117ABB2A203);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Mq.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Mq.class == 0) {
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
        v108 = Mq.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Mq.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Mq.b[0].getKey();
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

    // native EA: 0x46ef3cdd72a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3cdd7a20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        v37 = Mq.a(arg0);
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
                if (Mq.class == 0) {
                    // goto LABEL_4;
                }
                if (Mq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Mq.b(v37);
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

    // native EA: 0x46ef3cdd7e80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.a == 0) {
            // goto LABEL_4;
        }
        v315 = Mq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mq.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Mq.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Mq.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Mq.b[0] == 0) || (v16 = Mq.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Mq.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Mq.b[0] != 0) {
                v315 = Mq.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        if (Mq.b == 0) {
            // goto LABEL_4;
        }
        v315 = Mq.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (Mq.class == 0) {
                    // goto LABEL_4;
                }
                if (Mq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Mq.b(v315);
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
        if (Mq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Mq.a == 0) {
                // goto LABEL_4;
            }
            v315 = Mq.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74108, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74108, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Mq.b(&0x2C117ABB2A203);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (Mq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Mq.b(v315);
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
                        if (Mq.b == 0) {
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
                        if (Mq.b == 0) {
                            // goto LABEL_289;
                        }
                        Mq.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74109, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74109, v172);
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
                        if (((int)(NativeSupport.raw(74110, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74110, v197);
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
                        if (Mq.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mq.b[0].getName();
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
                        if (Mq.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mq.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(74111, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74111, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (Mq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Mq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Mq.b(&0x2C117ABB2A203);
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
            if (Mq.class == 0) {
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

    // native EA: 0x46ef3cddb3a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 191) {
            if ((((int)v138) != 103) && (((int)v138) != 107)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 192)) {
            // label LABEL_11:
            if (Mq.class == 0) {
                // goto LABEL_22;
            }
            if (Mq.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Mq.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Mq.class, Mq.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Mq.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Mq.class, Mq.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Mq.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Mq.class, Mq.a, arg4);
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
                        case 244:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 107:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 103:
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
        if (Mq.class == 0) {
            // goto LABEL_22;
        }
        if (Mq.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Mq.class, Mq.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Mq.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Mq.class, Mq.b);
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
        if (Mq.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Mq.class, Mq.a, arg4);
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
                                if (v138 == 113) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 216) {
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
        if (((int)(NativeSupport.raw(74112, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 74112, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74113, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 74113, v110);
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
        if (((int)(NativeSupport.raw(74114, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 74114, v113);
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

    // native EA: 0x46ef3cddd1c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Mq.a(arg0);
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

    // native EA: 0x46ef3cddd840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mq.class == 0) {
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
        if (Mq.class == 0) {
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
        if (((int)(NativeSupport.raw(74115, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74115, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74116, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74116, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74117, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74117, v79);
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
            super.<init>(v86, Mq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3cdde9f0  (()V)
    // lift confidence: high
    private static void _40b0589d429164891579afe514590983() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Mq.a = odd.vk(v5.lookupClass());
            Mq.b = new Object[(int)19];
            Mq.d = new String[(int)19];
            Mq.a();
        }
    }

}
