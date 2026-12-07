package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yt
public class yt {

    private static tS P; // La/tS;
    public static CP[] j; // [La/CP;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public yt() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42f607c0  (()Z)
    // lift confidence: low
    public static boolean G() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v57;
            long v63;
            long v64;
            long v68;
            long v70;
            long v71;
            long v72;
            int v73;
            long v75;
            long v77;
            long v84;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v110;
            long v116;
            long v121;
            long v127;
            long v130;
            long v132;
            long v136;
            long v138;
            long v140;
            long v143;
            long v148;
            long v154;
            long v157;
            long v165;
            long v167;
            long v171;
            long v173;
            long v175;
            long v178;
            long v183;
            long v189;
            long v192;
            long v200;
            long v202;
            long v206;
            long v208;
            long v209;
            long v211;
            long v217;
            long v219;
            long v225;
            long v227;
            long v233;
            long v236;
            long v238;
            long v244;
            long v245;
            long v247;
            long v249;
            long v250;
            long v256;
            long v257;
            long v261;
            long v263;
            long v264;
            long v266;
            long v268;
            long v271;
            long v275;
            long v277;
            long v284;
            long v285;
            long v290;
            long v292;
            long v295;
            long v297;
            long v303;
            long v306;
            long v307;
            long v313;
            long v314;
            long v315;
            long v317;
            long v318;
            byte v320;
            long v323;
            long v329;
            long v330;
            long v334;
            long v336;
            long v340;
            long v342;
            long v348;
            long v353;
            long v362;
            long v364;
            long v371;
            long v372;
            long v375;
            long v378;
            long v380;
            long v386;
            long v387;
            long v392;
            long v394;
            long v397;
            long v399;
            long v405;
            long v409;
            long v411;
            long v413;
            long v415;
            long v418;
            long v419;
            long v421;
            long v424;
            long v426;
            long v427;
            long v433;
            long v435;
            long v441;
            long v443;
            long v449;
            long v452;
            long v454;
            long v460;
            long v462;
            long v468;
            long v469;
            long v473;
            long v475;
            long v477;
            long v479;
            long v491;
            long v494;
            long v499;
            long v500;
            long v501;

        if (((int)(NativeSupport.raw(1930, v499))) == 0) {
            v75 = Object.lookup();
            return false;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            v75.findStatic();
            return false;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "\u00c5";
            v100[2] = v98;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1930, v106);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1932, v499))) == 0) {
            v108 = Object.lookup();
            return false;
            v110 = new Class[3];
            v110[0] = MethodHandles.Lookup.class;
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v116 = MethodType.methodType();
            return false;
            v500 = v108.findStatic();
            return false;
            v121 = new Class[2];
            v127 = GetStaticObjectField(Long.class);
            v121[0] = v127;
            v121[1] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v108;
            v132[1] = "o";
            v132[2] = v130;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1932, v136);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1934, v499))) == 0) {
            v138 = Object.lookup();
            return false;
            v140 = new Class[3];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v148 = MethodType.methodType();
            v138.findStatic();
            return false;
            v154 = new Class[3];
            v157 = env;
            NativeSupport.raw(a1, v154, 0, Object.class);
            v154[1] = Long.TYPE;
            v154[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v138;
            v167[1] = "\u00f4";
            v167[2] = v165;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1934, v171);
        }
        v31 = new Object[3];
        v31[0] = v28;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1935, v499))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v178 = env;
            NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v183 = MethodType.methodType();
            v173.findStatic();
            return false;
            v189 = new Class[3];
            v192 = env;
            NativeSupport.raw(a1, v189, 0, Object.class);
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v173;
            v202[1] = "\u00f4";
            v202[2] = v200;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1935, v206);
        }
        v44 = new Object[3];
        v44[0] = v41;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1937, v499))) != 0) {
            // goto LABEL_46;
        }
        if (Object.class == 0) {
            // goto LABEL_173;
        }
        if (lookup == 0) {
            // goto LABEL_173;
        }
        v208 = Object.lookup();
        // goto LABEL_173;
        v56 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v211 = NativeSupport.raw(a1, 3, Class.class, 0);
        v56 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
        v56 = env;
        if (String.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v211, 1, String.class);
        v56 = env;
        if (MethodType.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v211, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_173;
        }
        v217 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        // goto LABEL_173;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        v219 = env;
        if (self.findStatic == 0) {
            v209 = NativeSupport.raw(a1);
            // goto LABEL_201;
        }
        NativeSupport.raw(a1, aBxes);
        v500 = v208.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Float.class == 0) {
            // goto LABEL_173;
        }
        v225 = env;
        if (Float.TYPE == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, Float.class, Float.TYPE);
        v56 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        v56 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, v227, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_173:
            v209 = NativeSupport.exceptionOccurred();
            // goto LABEL_201;
        }
        v225 = env;
        if (Long.TYPE == 0) {
            // label LABEL_351:
            v209 = NativeSupport.raw(a1);
            // label LABEL_201:
            v247 = env;
            if (Pl.class == 0) {
                // goto LABEL_279;
            }
            if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
                // goto LABEL_280;
            }
            if (((int)(NativeSupport.raw(1940, v499))) != 0) {
                // label LABEL_204:
                v249 = env;
                v250 = NativeSupport.raw(a1, 3, Object.class, 0);
                v250[0] = v209;
                v256 = Long.valueOf();
                v250[1] = v256;
                v257 = Long.valueOf();
                v250[2] = v257;
                v261 = InternalUtil.invokeSpread();
                v263 = env;
                if (NativeSupport.hasException()) {
                    v264 = NativeSupport.raw(a1);
                    // label LABEL_245:
                    v247 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_279;
                    }
                    if ((NativeSupport.raw(a1, v264, Pl.class)) == 0) {
                        // goto LABEL_280;
                    }
                    // goto LABEL_247;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v261 != 0) {
                        Throw(v261);
                    } else {
                        v477 = env;
                        if (NullPointerException.class == 0) {
                            v264 = NativeSupport.raw(a1);
                            // goto LABEL_245;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_218:
                v264 = NativeSupport.exceptionOccurred();
                // goto LABEL_245;
                // goto LABEL_244;
            }
            if (Object.class == 0) {
                // goto LABEL_218;
            }
            if (lookup == 0) {
                // goto LABEL_218;
            }
            v266 = Object.lookup();
            // goto LABEL_218;
            v249 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v268 = NativeSupport.raw(a1, 3, Class.class, 0);
            v249 = env;
            // label LABEL_244:
            v264 = NativeSupport.raw(a1);
            // goto LABEL_245;
            NativeSupport.raw(a1, v268, 2, v271);
            if (methodType == 0) {
                // goto LABEL_218;
            }
            v275 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            // goto LABEL_218;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            v277 = env;
            if (self.findStatic == 0) {
                v264 = NativeSupport.raw(a1);
                // goto LABEL_245;
            }
            v491 = NativeSupport.raw(a1, aBxes);
            v501 = v266.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Pl.class == 0) {
                // goto LABEL_363;
            }
            v284 = env;
            v285 = NativeSupport.raw(a1, 3, Class.class, 0, v491, v275, MethodHandles.Lookup.class);
            v284 = env;
            NativeSupport.raw(a1, v285, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            v290 = env;
            if (Long.TYPE == 0) {
                v303 = NativeSupport.raw(a1);
                // goto LABEL_358;
            }
            v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v285[1] = v292;
            v285[2] = Long.TYPE;
            // label LABEL_243:
            // goto LABEL_358;
            v284 = env;
            v297 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
            v297[0] = v266;
            v297[1] = "\u00c5";
            v297[2] = v295;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v418 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1940, v418);
            // goto LABEL_204;
            // goto LABEL_243;
            v303 = NativeSupport.raw(a1);
            // label LABEL_358:
            if ((v303 instanceof Pl) == 0) {
                // goto LABEL_280;
            }
            // goto LABEL_247;
        }
        v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v227[1] = v233;
        v227[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        v236 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v56 = env;
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        v238 = NativeSupport.raw(a1, 3, Object.class, 0, v227, v217);
        v238[0] = v208;
        v238[1] = "\u00c3";
        v238[2] = v236;
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_173;
        }
        v499 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_173;
        }
        v499 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v244 = NewGlobalRef(v499);
        v499 = sub_46EF4360ED20(a1, 1937, v244);
        // label LABEL_46:
        v56 = env;
        if (Object.class == 0) {
            // label LABEL_200:
            v209 = NativeSupport.raw(a1);
            // goto LABEL_201;
        }
        v57 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
        v57[0] = v54;
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_173;
        }
        v63 = Long.valueOf();
        v57[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v64 = Long.valueOf();
        v57[2] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_173;
        }
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Float.class == 0) {
            // goto LABEL_173;
        }
        if (self.floatValue == 0) {
            // goto LABEL_173;
        }
        v70.m128_f32[0] = v68.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v72.m128_i32[0] = 0;
        if (v71.m128_f32[0] <= 0.0) {
            if (v71.m128_f32[0] >= 0.0) {
                v73 = _mm_cvtsi128_si32((long)(_mm_cmpneq_ss(v70, v72)));
            }
        }
        if ((v16 == 0) && (v73 == 0)) {
            if (((int)(NativeSupport.raw(1942, v499))) != 0) {
                // goto LABEL_398;
            }
            v245 = NativeSupport.exceptionOccurred();
            v415 = env;
            if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                if ((v245 instanceof Pl) == 0) {
                    // goto LABEL_280;
                }
                // goto LABEL_266;
            }
            // goto LABEL_247;
            // label LABEL_423:
            NativeSupport.raw(a1);
            // goto LABEL_280;
            // goto LABEL_411;
            v426 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v427 = NativeSupport.raw(a1, 3, Class.class, 0);
            v426 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v427, 0, MethodHandles.Lookup.class);
            v426 = env;
            if (String.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v427, 1, String.class);
            v426 = env;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v427, 2, MethodType.class);
            v433 = MethodType.methodType();
            v435 = env;
            if (self.findStatic == 0) {
                v475 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, aBxes);
            v501 = v413.findStatic();
            v441 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_417;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v426 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v443 = NativeSupport.raw(a1, 3, Class.class, 0);
            v426 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v443, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_411;
            }
            v441 = env;
            if (Long.TYPE == 0) {
                // label LABEL_417:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v449 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v443[1] = v449;
            v443[2] = Long.TYPE;
            v452 = MethodType.methodType();
            v426 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v454 = NativeSupport.raw(a1, 3, Object.class, 0, v443, v433);
            v454[0] = v413;
            v454[1] = "\u00c3";
            v454[2] = v452;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v460 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1942, v460);
            // label LABEL_398:
            v426 = env;
            v462 = NativeSupport.raw(a1, 3, Object.class, 0);
            v462[0] = v54;
            v468 = Long.valueOf();
            v462[1] = v468;
            v469 = Long.valueOf();
            v462[2] = v469;
            v473 = InternalUtil.invokeSpread();
            v473.floatValue();
            return false;
            // goto LABEL_411;
            // label LABEL_418:
            v475 = NativeSupport.raw(a1);
            // goto LABEL_419;
            // label LABEL_411:
            v475 = NativeSupport.exceptionOccurred();
            // label LABEL_419:
            v415 = env;
            if (Pl.class == 0) {
                // goto LABEL_423;
            }
            if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
                v421 = env;
                // goto LABEL_422;
            }
            // label LABEL_247:
            if (((int)(NativeSupport.raw(1946, v499))) != 0) {
                // goto LABEL_248;
            }
            v317 = Object.lookup();
            v371 = env;
            if (Class.class == 0) {
                // goto LABEL_335;
            }
            v372 = NativeSupport.raw(a1, 3, Class.class, 0);
            v371 = env;
            // label LABEL_335:
            v318 = NativeSupport.raw(a1);
            // goto LABEL_259;
            NativeSupport.raw(a1, v372, 2, v375);
            v378 = Object.methodType();
            v380 = env;
            if (self.findStatic == 0) {
                v318 = NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            v494 = NativeSupport.raw(a1, aBxes);
            v501 = v317.findStatic();
            v386 = env;
            v387 = NativeSupport.raw(a1, 3, Class.class, 0, v494, v378, MethodHandles.Lookup.class);
            v386 = env;
            NativeSupport.raw(a1, v387, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_334;
            }
            v392 = env;
            if (Long.TYPE == 0) {
                v405 = NativeSupport.raw(a1);
                // goto LABEL_367;
            }
            v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v387[1] = v394;
            v387[2] = Long.TYPE;
            // label LABEL_334:
            // label LABEL_367:
            v421 = env;
            // label LABEL_422:
            v320 = NativeSupport.raw(a1, v405, Pl.class);
            // goto LABEL_261;
            v386 = env;
            v399 = NativeSupport.raw(a1, 3, Object.class, 0, v387);
            v399[0] = v317;
            v399[1] = "\u00c5";
            v399[2] = v397;
            v499 = InternalUtil.invokeMethodHandle();
            v499 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v499);
            v499 = sub_46EF4360ED20(a1, 1946, v424);
            // label LABEL_248:
            v306 = env;
            if (Object.class == 0) {
                v315 = NativeSupport.raw(a1);
                // goto LABEL_264;
            }
            v307 = NativeSupport.raw(a1, 3, Object.class, 0);
            v307[0] = v405;
            v313 = Long.valueOf();
            v307[1] = v313;
            v314 = Long.valueOf();
            v307[2] = v314;
            v409 = InternalUtil.invokeSpread();
            v411 = env;
            if (NativeSupport.hasException()) {
                v315 = NativeSupport.raw(a1);
                // goto LABEL_264;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v409 != 0) {
                    Throw(v409);
                } else {
                    v479 = env;
                    if (NullPointerException.class == 0) {
                        v315 = NativeSupport.raw(a1);
                        // label LABEL_264:
                        v247 = env;
                        if ((NativeSupport.raw(a1, v315, Pl.class)) != 0) {
                            // goto LABEL_266;
                        }
                        // goto LABEL_280;
                        // label LABEL_279:
                        NativeSupport.raw(a1);
                        // goto LABEL_280;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v315 = NativeSupport.exceptionOccurred();
            // goto LABEL_264;
            // goto LABEL_334;
            v405 = NativeSupport.raw(a1);
            // goto LABEL_367;
            // label LABEL_363:
            v334 = NativeSupport.exceptionOccurred();
            // label LABEL_364:
            v336 = env;
            // goto LABEL_281;
            v318 = NativeSupport.exceptionOccurred();
            // label LABEL_259:
            v247 = env;
            if (Pl.class == 0) {
                // goto LABEL_279;
            }
            v320 = NativeSupport.raw(a1, v318, Pl.class);
            // label LABEL_261:
            if (v320 != 0) {
                // label LABEL_266:
                if (((int)(NativeSupport.raw(1948, v499))) == 0) {
                    v340 = Object.lookup();
                    return false;
                    v342 = new Class[3];
                    v342[0] = MethodHandles.Lookup.class;
                    v342[1] = String.class;
                    v342[2] = MethodType.class;
                    v348 = MethodType.methodType();
                    return false;
                    v501 = v340.findStatic();
                    return false;
                    v353 = new Class[3];
                    v353[0] = Object.class;
                    v353[1] = Long.TYPE;
                    v353[2] = Long.TYPE;
                    v362 = MethodType.methodType();
                    v364 = new Object[3];
                    v364[0] = v340;
                    v364[1] = "\u00c5";
                    v364[2] = v362;
                    v499 = InternalUtil.invokeMethodHandle();
                    v499 = InternalUtil.spreadOf();
                    v419 = NewGlobalRef(v499);
                    v499 = sub_46EF4360ED20(a1, 1948, v419);
                }
                v323 = new Object[3];
                v323[0] = v318;
                v329 = Long.valueOf();
                v323[1] = v329;
                v330 = Long.valueOf();
                v323[2] = v330;
                v334 = InternalUtil.invokeSpread();
                if (v334 == 0) {
                    return false;
                }
                // goto LABEL_364;
            }
            // label LABEL_280:
            v336 = env;
            // label LABEL_281:
            NativeSupport.raw(a1, v318);
        }
    }

    // native EA: 0x46ef42f65b10  ((La/SI;)Z)
    // lift confidence: low
    public static boolean x(SI arg0) {
            long v9;
            long v14;
            long v15;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v78;
            long v80;
            long v84;
            long v89;
            long v90;
            long v94;
            long v96;
            long v102;
            long v105;
            long v111;
            long v112;
            long v116;
            long v119;
            long v121;
            long v124;
            long v127;
            long v135;
            long v141;
            long v145;
            long v147;
            long v153;
            long v212;
            long v219;
            long v220;
            long v221;

        if (((int)(NativeSupport.raw(1950, v219))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v220 = v37.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "\u00c5";
            v62[2] = v60;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 1950, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1952, v219))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v70 = Object.lookup();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v72, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            // goto LABEL_56;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v80 = env;
            if (self.findStatic == 0) {
                // goto LABEL_173;
            }
            v212 = NativeSupport.raw(a1, aBxes);
            v70.findStatic();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v84 = NativeSupport.raw(a1, 3, Class.class, 0, v212, v78);
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v84, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v89 = env;
            v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v84[1] = v90;
            v84[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
            v96[0] = v70;
            v96[1] = "\u00f4";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v219 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v219 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v102 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 1952, v102);
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        v21 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
        v21[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v21[2] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(1954, v219))) != 0) {
            // label LABEL_84:
            v20 = env;
            v105 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
            v105[0] = v32;
            v111 = Long.valueOf();
            v105[1] = v111;
            v112 = Long.valueOf();
            v105[2] = v112;
            v116 = InternalUtil.invokeSpread();
            v116.doubleValue();
            return false;
            // goto LABEL_56;
            // goto LABEL_127;
        }
        // label LABEL_56:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_128;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        // label LABEL_127:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v121, 2, v124);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v127 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        // goto LABEL_56;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v80 = env;
        NativeSupport.raw(a1, aBxes);
        v119.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Double.class == 0) {
            // goto LABEL_56;
        }
        v89 = env;
        v221 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v135, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v89 = env;
        v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[1] = v141;
        v135[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v145 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v20 = env;
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135, v127);
        v147[0] = v119;
        v147[1] = "\u00f4";
        v147[2] = v145;
        v219 = InternalUtil.invokeMethodHandle();
        v219 = InternalUtil.spreadOf();
        v153 = NewGlobalRef(v219);
        v219 = sub_46EF4360ED20(a1, 1954, v153);
        // goto LABEL_84;
        // goto LABEL_56;
        // goto LABEL_127;
        // goto LABEL_176;
        // label LABEL_173:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_128;
    }

    // native EA: 0x46ef42f67fa0  (()D)
    // lift confidence: medium
    public static double j() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v26;
            long v27;
            long v31;
            long v33;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v59;
            long v65;
            long v66;
            long v70;
            long v76;
            long v78;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v114;
            long v119;
            long v125;
            long v128;
            long v136;
            long v138;
            long v142;
            long v144;
            long v146;
            long v149;
            long v154;
            long v160;
            long v163;
            long v171;
            long v173;
            long v177;
            long v179;
            long v181;
            long v184;
            long v189;
            long v198;
            long v201;
            long v209;
            long v211;
            long v215;
            long v217;
            long v219;
            long v222;
            long v227;
            long v236;
            long v245;
            long v247;
            long v251;
            long v263;
            long v264;
            long v265;
            double v268;
            double v269;

        v6 = yt.a ^ 0xE5FDD70451;
        v268 = -1.3576671664166093e306;
        if (((int)(NativeSupport.raw(1961, v263))) == 0) {
            v76 = Object.lookup();
            return 0.0;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            v264 = v76.findStatic();
            return 0.0;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v76;
            v101[1] = "o";
            v101[2] = v99;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 1961, v107);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v269 = -1.0120150826733975e306;
        if (((int)(NativeSupport.raw(1962, v263))) == 0) {
            v109 = Object.lookup();
            return 0.0;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            v109.findStatic();
            return 0.0;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v109;
            v138[1] = "\u00f4";
            v138[2] = v136;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 1962, v142);
        }
        v20 = new Object[3];
        v20[0] = v18;
        v26 = Long.valueOf();
        v20[1] = v26;
        v27 = Long.valueOf();
        v20[2] = v27;
        v31 = InternalUtil.invokeSpread();
        v269 = -9.638306293739902e305;
        if (((int)(NativeSupport.raw(1963, v263))) == 0) {
            v144 = Object.lookup();
            return 0.0;
            v146 = new Class[3];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v146[1] = String.class;
            v146[2] = MethodType.class;
            v154 = MethodType.methodType();
            v144.findStatic();
            return 0.0;
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, Object.class);
            v160[1] = Long.TYPE;
            v160[2] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v144;
            v173[1] = "\u00f4";
            v173[2] = v171;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v177 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 1963, v177);
        }
        v33 = new Object[3];
        v33[0] = v31;
        v39 = Long.valueOf();
        v33[1] = v39;
        v40 = Long.valueOf();
        v33[2] = v40;
        v44 = InternalUtil.invokeSpread();
        v269 = -5.943445149088584e305;
        if (((int)(NativeSupport.raw(1964, v263))) == 0) {
            v179 = Object.lookup();
            return 0.0;
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v189 = MethodType.methodType();
            v179.findStatic();
            v198 = new Class[3];
            v201 = env;
            NativeSupport.raw(a1, v198, 0, Object.class);
            v198[1] = Long.TYPE;
            v198[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v179;
            v211[1] = "\u00c3";
            v211[2] = v209;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 1964, v215);
        }
        v46 = new Object[3];
        v46[0] = v44;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v268 = v56.doubleValue();
        if (((int)(NativeSupport.raw(1966, v263))) == 0) {
            v217 = Object.lookup();
            return 0.0;
            v219 = new Class[3];
            v222 = env;
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v227 = MethodType.methodType();
            v265 = v217.findStatic();
            v236 = new Class[3];
            v236[0] = Object.class;
            v236[1] = Long.TYPE;
            v236[2] = Long.TYPE;
            v245 = MethodType.methodType();
            v247 = new Object[3];
            v247[0] = v217;
            v247[1] = "\u00c3";
            v247[2] = v245;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v251 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 1966, v251);
        }
        v59 = new Object[3];
        v59[0] = v44;
        v65 = Long.valueOf();
        v59[1] = v65;
        v66 = Long.valueOf();
        v59[2] = v66;
        v70 = InternalUtil.invokeSpread();
        v269 = v70.doubleValue();
        v268 = Math.hypot(v268);
    }

    public static void Q(tS arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static tS D() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42f6ac20  ((La/tS;)Z)
    // lift confidence: low
    public static boolean F(tS arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v47;
            long v49;
            byte v51;
            long v53;
            long v54;
            long v60;
            long v61;
            long v65;
            long v68;
            long v70;
            long v71;
            long v77;
            long v79;
            long v85;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v141;
            long v144;
            long v146;
            long v152;
            long v154;
            long v155;
            long v157;
            long v163;
            long v165;
            long v171;
            long v173;
            long v179;
            long v183;
            long v185;
            long v191;
            long v194;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v215;
            long v218;
            long v222;
            long v224;
            long v229;
            long v230;
            long v235;
            long v237;
            long v241;
            long v242;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v260;
            long v262;
            long v264;
            long v267;
            long v271;
            long v273;
            long v278;
            long v279;
            long v284;
            long v286;
            long v290;
            long v291;
            long v294;
            long v295;
            long v301;
            long v302;
            long v306;
            long v308;
            long v309;
            long v311;
            long v313;
            long v320;
            long v322;
            long v327;
            long v328;
            long v333;
            long v335;
            long v339;
            long v340;
            long v343;
            long v349;
            long v350;
            long v354;
            long v357;
            long v359;
            long v366;
            long v371;
            long v374;
            long v382;
            long v384;
            long v390;
            long v392;
            long v394;
            long v395;
            long v397;
            long v400;
            long v401;
            long v404;
            long v409;
            long v411;
            long v412;
            long v418;
            long v420;
            long v426;
            long v428;
            long v429;
            long v434;
            long v438;
            long v440;
            long v446;
            long v448;
            long v454;
            long v457;
            long v463;
            long v466;
            long v472;
            long v475;
            long v476;
            long v478;
            long v485;
            long v487;
            long v494;
            long v496;
            long v502;
            long v505;
            long v507;
            long v513;
            long v521;
            long v523;
            long v525;
            long v535;
            long v536;
            long v537;

        if (((int)(NativeSupport.raw(1965, v535))) == 0) {
            v121 = Object.lookup();
            return false;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            v536 = v121.findStatic();
            return false;
            v135 = new Class[2];
            v141 = GetStaticObjectField(Long.class);
            v135[0] = v141;
            v135[1] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v121;
            v146[1] = "\u00c5";
            v146[2] = v144;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 1965, v152);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        return false;
        if (((int)(NativeSupport.raw(1970, v535))) != 0) {
            // label LABEL_17:
            v21 = env;
            v22 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
            v22[0] = arg0;
            v28 = Long.valueOf();
            v22[1] = v28;
            v29 = Long.valueOf();
            v22[2] = v29;
            v33 = InternalUtil.invokeSpread();
            v35 = v33.booleanValue();
            if (v19 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(1974, v535))) != 0) {
                // goto LABEL_32;
            }
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            if (lookup == 0) {
                // goto LABEL_340;
            }
            v394 = Object.lookup();
            // goto LABEL_340;
            v411 = env;
            if (Class.class == 0) {
                // goto LABEL_385;
            }
            v412 = NativeSupport.raw(a1, 3, Class.class, 0);
            v411 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v412, 0, MethodHandles.Lookup.class);
            v411 = env;
            if (String.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v412, 1, String.class);
            v411 = env;
            if (MethodType.class == 0) {
                // goto LABEL_385;
            }
            NativeSupport.raw(a1, v412, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_340;
            }
            v418 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            // goto LABEL_340;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            v420 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v394.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_340;
                }
                v426 = env;
                v537 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v411 = env;
                // label LABEL_385:
                v395 = NativeSupport.raw(a1);
                // goto LABEL_341;
                NativeSupport.raw(a1, v428, 0, v429);
                if (Long.class == 0) {
                    // goto LABEL_340;
                }
                v426 = env;
                v434 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v428[1] = v434;
                v428[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_340;
                }
                v438 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                v411 = env;
                v440 = NativeSupport.raw(a1, 3, Object.class, 0, v428, v418);
                v440[0] = v394;
                v440[1] = "\u00f4";
                v440[2] = v438;
                if (InternalUtil.class == 0) {
                    // goto LABEL_340;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_340;
                }
                v535 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_340;
                }
                v535 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                v446 = NewGlobalRef(v535);
                v535 = sub_46EF4360ED20(a1, 1974, v446);
                // label LABEL_32:
                v37 = env;
                if (Object.class == 0) {
                    v401 = NativeSupport.raw(a1);
                    // label LABEL_351:
                    v397 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_464;
                    }
                    if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                        v404 = env;
                        // goto LABEL_396;
                    }
                    // label LABEL_163:
                    if (((int)(NativeSupport.raw(1977, v535))) != 0) {
                        // goto LABEL_164;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_178;
                    }
                    if (lookup == 0) {
                        // goto LABEL_178;
                    }
                    v213 = Object.lookup();
                    // goto LABEL_178;
                    v196 = env;
                    if (Class.class == 0) {
                        // goto LABEL_198;
                    }
                    v215 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v196 = env;
                    // label LABEL_198:
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                    NativeSupport.raw(a1, v215, 2, v218);
                    if (methodType == 0) {
                        // goto LABEL_178;
                    }
                    v222 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_178;
                    }
                    // goto LABEL_178;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_178;
                    }
                    v224 = env;
                    if (self.findStatic == 0) {
                        v211 = NativeSupport.raw(a1);
                        // goto LABEL_199;
                    }
                    v521 = NativeSupport.raw(a1, aBxes);
                    v213.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_178;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_335;
                    }
                    v229 = env;
                    v230 = NativeSupport.raw(a1, 3, Class.class, 0, v521, v222, MethodHandles.Lookup.class);
                    v229 = env;
                    NativeSupport.raw(a1, v230, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_197;
                    }
                    v235 = env;
                    if (Long.TYPE == 0) {
                        v242 = NativeSupport.raw(a1);
                        // goto LABEL_395;
                    }
                    v237 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v230[1] = v237;
                    v230[2] = Long.TYPE;
                    // label LABEL_197:
                    // label LABEL_395:
                    v404 = env;
                    // label LABEL_396:
                    if ((NativeSupport.raw(a1, v242, Pl.class)) == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_201;
                    v229 = env;
                    v448 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                    v448[0] = v213;
                    v448[1] = "\u00c5";
                    v448[2] = v241;
                    v535 = InternalUtil.invokeMethodHandle();
                    v535 = InternalUtil.spreadOf();
                    v454 = NewGlobalRef(v535);
                    v535 = sub_46EF4360ED20(a1, 1977, v454);
                    // label LABEL_164:
                    v196 = env;
                    v197 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v197[0] = v242;
                    v203 = Long.valueOf();
                    v197[1] = v203;
                    v204 = Long.valueOf();
                    v197[2] = v204;
                    v208 = InternalUtil.invokeSpread();
                    v210 = env;
                    if (NativeSupport.hasException()) {
                        v211 = NativeSupport.raw(a1);
                        // label LABEL_199:
                        v194 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_290;
                        }
                        if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                            // goto LABEL_291;
                        }
                        // goto LABEL_201;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v208 != 0) {
                            Throw(v208);
                        } else {
                            v392 = env;
                            if (NullPointerException.class == 0) {
                                v211 = NativeSupport.raw(a1);
                                // goto LABEL_199;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_178:
                    v211 = NativeSupport.exceptionOccurred();
                    // goto LABEL_199;
                    // goto LABEL_198;
                    // goto LABEL_197;
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_395;
                }
                v38 = NativeSupport.raw(a1, 3, Object.class, 0);
                v38[0] = arg0;
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_349;
                }
                v44 = Long.valueOf();
                v38[1] = v44;
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                v45 = Long.valueOf();
                v38[2] = v45;
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                // label LABEL_349:
                v401 = NativeSupport.exceptionOccurred();
                // goto LABEL_351;
                v49 = v47.method();
                v51 = v49.booleanValue();
                if (v51 != v35) {
                    return false;
                }
                if (((int)(NativeSupport.raw(1979, v535))) != 0) {
                    // label LABEL_47:
                    v53 = env;
                    v54 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v54[0] = arg0;
                    v60 = Long.valueOf();
                    v54[1] = v60;
                    v61 = Long.valueOf();
                    v54[2] = v61;
                    v65 = InternalUtil.invokeSpread();
                    LOBYTE(Pl.class) = v65.booleanValue();
                    if (((int)(NativeSupport.raw(1985, v535))) != 0) {
                        // goto LABEL_90;
                    }
                    // label LABEL_103:
                    v119 = NativeSupport.exceptionOccurred();
                    // goto LABEL_460;
                    v70 = env;
                    v71 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v70 = env;
                    NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
                    v70 = env;
                    NativeSupport.raw(a1, v71, 1, String.class);
                    v70 = env;
                    NativeSupport.raw(a1, v71, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_103;
                    }
                    v77 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    // goto LABEL_103;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_103;
                    }
                    v79 = env;
                    if (self.findStatic == 0) {
                        v119 = NativeSupport.raw(a1);
                        // goto LABEL_460;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v537 = v68.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_103;
                    }
                    v85 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_458;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v70 = env;
                    if (Class.class == 0) {
                        // goto LABEL_459;
                    }
                    v87 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v70 = env;
                    if (Object.class == 0) {
                        // goto LABEL_459;
                    }
                    NativeSupport.raw(a1, v87, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    v85 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_458:
                        v119 = NativeSupport.raw(a1);
                        // goto LABEL_460;
                    }
                    v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v87[1] = v93;
                    v87[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_103;
                    }
                    v96 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    v70 = env;
                    v98 = NativeSupport.raw(a1, 3, Object.class, 0, v87, v77);
                    v98[0] = v68;
                    v98[1] = "\u00f4";
                    v98[2] = v96;
                    v535 = InternalUtil.invokeMethodHandle();
                    v535 = InternalUtil.spreadOf();
                    v104 = NewGlobalRef(v535);
                    v535 = sub_46EF4360ED20(a1, 1985, v104);
                    // label LABEL_90:
                    v70 = env;
                    v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v106[0] = arg0;
                    v112 = Long.valueOf();
                    v106[1] = v112;
                    v113 = Long.valueOf();
                    v106[2] = v113;
                    v117 = InternalUtil.invokeSpread();
                    v117.booleanValue();
                    return false;
                    // goto LABEL_103;
                    // goto LABEL_459;
                    // goto LABEL_103;
                    // label LABEL_459:
                    v119 = NativeSupport.raw(a1);
                    // label LABEL_460:
                    v397 = env;
                    if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
                        if ((v119 instanceof Pl) == 0) {
                            // goto LABEL_291;
                        }
                        // goto LABEL_277;
                    }
                    // goto LABEL_239;
                    // label LABEL_464:
                    NativeSupport.raw(a1);
                    // goto LABEL_291;
                    // goto LABEL_425;
                    // goto LABEL_452;
                }
                // label LABEL_425:
                v476 = NativeSupport.exceptionOccurred();
                // goto LABEL_453;
                v53 = env;
                v478 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                NativeSupport.raw(a1, v478, 0, MethodHandles.Lookup.class);
                v53 = env;
                NativeSupport.raw(a1, v478, 1, String.class);
                v53 = env;
                NativeSupport.raw(a1, v478, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_425;
                }
                v485 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                // goto LABEL_425;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_425;
                }
                v487 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v536 = v475.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_425;
                    }
                    v494 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v53 = env;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v496 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v53 = env;
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    NativeSupport.raw(a1, v496, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_425;
                    }
                    v494 = env;
                    v502 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v496[1] = v502;
                    v496[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    v505 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v53 = env;
                    v507 = NativeSupport.raw(a1, 3, Object.class, 0, v496, v485);
                    v507[0] = v475;
                    v507[1] = "\u00f4";
                    v507[2] = v505;
                    v535 = InternalUtil.invokeMethodHandle();
                    v535 = InternalUtil.spreadOf();
                    v513 = NewGlobalRef(v535);
                    v535 = sub_46EF4360ED20(a1, 1979, v513);
                    // goto LABEL_47;
                    // goto LABEL_425;
                    // goto LABEL_452;
                    v476 = NativeSupport.raw(a1);
                } else {
                    v476 = NativeSupport.raw(a1);
                }
                // label LABEL_453:
                v397 = env;
                if (Pl.class == 0) {
                    // goto LABEL_464;
                }
                if ((NativeSupport.raw(a1, v476, Pl.class)) == 0) {
                    if ((v476 instanceof Pl) == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_239;
                }
                // label LABEL_201:
                if (((int)(NativeSupport.raw(1982, v535))) != 0) {
                    // goto LABEL_202;
                }
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                if (lookup == 0) {
                    // goto LABEL_216;
                }
                v262 = Object.lookup();
                // goto LABEL_216;
                v245 = env;
                if (Class.class == 0) {
                    // goto LABEL_236;
                }
                v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                v245 = env;
                // label LABEL_236:
                v260 = NativeSupport.raw(a1);
                // goto LABEL_237;
                NativeSupport.raw(a1, v264, 2, v267);
                if (methodType == 0) {
                    // goto LABEL_216;
                }
                v271 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                // goto LABEL_216;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                v273 = env;
                if (self.findStatic == 0) {
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                }
                v523 = NativeSupport.raw(a1, aBxes);
                v262.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                if (Pl.class == 0) {
                    // goto LABEL_335;
                }
                v278 = env;
                v279 = NativeSupport.raw(a1, 3, Class.class, 0, v523, v271, MethodHandles.Lookup.class);
                v278 = env;
                NativeSupport.raw(a1, v279, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_235:
                    v291 = NativeSupport.exceptionOccurred();
                    // goto LABEL_406;
                }
                v284 = env;
                if (Long.TYPE == 0) {
                    v291 = NativeSupport.raw(a1);
                    // goto LABEL_406;
                }
                v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v279[1] = v286;
                v279[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_235;
                }
                v290 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                v278 = env;
                v457 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
                v457[0] = v262;
                v457[1] = "\u00c5";
                v457[2] = v290;
                v535 = InternalUtil.invokeMethodHandle();
                v535 = InternalUtil.spreadOf();
                v463 = NewGlobalRef(v535);
                v535 = sub_46EF4360ED20(a1, 1982, v463);
                // label LABEL_202:
                v245 = env;
                v246 = NativeSupport.raw(a1, 3, Object.class, 0);
                v246[0] = v476;
                v252 = Long.valueOf();
                v246[1] = v252;
                v253 = Long.valueOf();
                v246[2] = v253;
                v257 = InternalUtil.invokeSpread();
                v259 = env;
                if (NativeSupport.hasException()) {
                    v260 = NativeSupport.raw(a1);
                    // label LABEL_237:
                    v194 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_290;
                    }
                    if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                        // goto LABEL_291;
                    }
                    // label LABEL_239:
                    if (((int)(NativeSupport.raw(1987, v535))) != 0) {
                        // goto LABEL_240;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_254;
                    }
                    if (lookup == 0) {
                        // goto LABEL_254;
                    }
                    v311 = Object.lookup();
                    // goto LABEL_254;
                    v294 = env;
                    if (Class.class == 0) {
                        // goto LABEL_274;
                    }
                    v313 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v294 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
                    v294 = env;
                    if (String.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v313, 1, String.class);
                    v294 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v313, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_254;
                    }
                    v320 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_254;
                    }
                    // goto LABEL_254;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_254;
                    }
                    v322 = env;
                    if (self.findStatic == 0) {
                        v309 = NativeSupport.raw(a1);
                        // goto LABEL_275;
                    }
                    v525 = NativeSupport.raw(a1, aBxes);
                    v311.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_254:
                        v309 = NativeSupport.exceptionOccurred();
                        // goto LABEL_275;
                    }
                    v327 = env;
                    v328 = NativeSupport.raw(a1, 3, Class.class, 0, v525, v320, MethodHandles.Lookup.class);
                    v327 = env;
                    NativeSupport.raw(a1, v328, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_273:
                        v340 = NativeSupport.exceptionOccurred();
                        // goto LABEL_417;
                    }
                    v333 = env;
                    if (Long.TYPE == 0) {
                        v340 = NativeSupport.raw(a1);
                        // goto LABEL_417;
                    }
                    v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[1] = v335;
                    v328[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_273;
                    }
                    v339 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v327 = env;
                    v466 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
                    v466[0] = v311;
                    v466[1] = "\u00c5";
                    v466[2] = v339;
                    v535 = InternalUtil.invokeMethodHandle();
                    v535 = InternalUtil.spreadOf();
                    v472 = NewGlobalRef(v535);
                    v535 = sub_46EF4360ED20(a1, 1987, v472);
                    // label LABEL_240:
                    v294 = env;
                    v295 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v295[0] = v260;
                    if (Long.class == 0) {
                        // goto LABEL_254;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_254;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_254;
                    }
                    v301 = Long.valueOf();
                    v295[1] = v301;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_254;
                    }
                    v302 = Long.valueOf();
                    v295[2] = v302;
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
                    v306 = InternalUtil.invokeSpread();
                    v308 = env;
                    if (NativeSupport.hasException()) {
                        v309 = NativeSupport.raw(a1);
                        // goto LABEL_275;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_254;
                    }
                    if (v306 != 0) {
                        Throw(v306);
                        // goto LABEL_254;
                    }
                    v409 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_254;
                    v309 = NativeSupport.raw(a1);
                    // label LABEL_275:
                    v194 = env;
                    if ((NativeSupport.raw(a1, v309, Pl.class)) != 0) {
                        // label LABEL_277:
                        if (((int)(NativeSupport.raw(1988, v535))) == 0) {
                            v357 = Object.lookup();
                            return false;
                            v359 = new Class[3];
                            v359[0] = MethodHandles.Lookup.class;
                            v359[1] = String.class;
                            v359[2] = MethodType.class;
                            v366 = MethodType.methodType();
                            return false;
                            v357.findStatic();
                            return false;
                            v371 = new Class[3];
                            v374 = env;
                            NativeSupport.raw(a1, v371, 0, Object.class);
                            v371[1] = Long.TYPE;
                            v371[2] = Long.TYPE;
                            v382 = MethodType.methodType();
                            v384 = new Object[3];
                            v384[0] = v357;
                            v384[1] = "\u00c5";
                            v384[2] = v382;
                            v535 = InternalUtil.invokeMethodHandle();
                            v535 = InternalUtil.spreadOf();
                            v390 = NewGlobalRef(v535);
                            v535 = sub_46EF4360ED20(a1, 1988, v390);
                        }
                        v343 = new Object[3];
                        v343[0] = v309;
                        v349 = Long.valueOf();
                        v343[1] = v349;
                        v350 = Long.valueOf();
                        v343[2] = v350;
                        v354 = InternalUtil.invokeSpread();
                        if (v354 == 0) {
                            return false;
                        }
                        // label LABEL_336:
                        Throw(v354);
                        return false;
                    }
                    // label LABEL_291:
                    Throw(v309);
                    return false;
                    // label LABEL_290:
                    NativeSupport.raw(a1);
                    // goto LABEL_291;
                    // label LABEL_274:
                    v309 = NativeSupport.raw(a1);
                    // goto LABEL_275;
                    // goto LABEL_273;
                    v340 = NativeSupport.raw(a1);
                    // label LABEL_417:
                    if ((v340 instanceof v371) != 0) {
                        // goto LABEL_277;
                    }
                    // goto LABEL_291;
                    // label LABEL_335:
                    v354 = NativeSupport.exceptionOccurred();
                    // goto LABEL_336;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v257 != 0) {
                        Throw(v257);
                    } else {
                        v400 = env;
                        if (NullPointerException.class == 0) {
                            v260 = NativeSupport.raw(a1);
                            // goto LABEL_237;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_216:
                v260 = NativeSupport.exceptionOccurred();
                // goto LABEL_237;
                // goto LABEL_236;
                // goto LABEL_235;
                v291 = NativeSupport.raw(a1);
                // label LABEL_406:
                if ((v291 instanceof v371) == 0) {
                    // goto LABEL_291;
                }
                // goto LABEL_239;
                // label LABEL_452:
                v476 = NativeSupport.raw(a1);
                // goto LABEL_453;
                // goto LABEL_340;
                // goto LABEL_349;
                // label LABEL_340:
                v395 = NativeSupport.exceptionOccurred();
                // goto LABEL_341;
                // goto LABEL_385;
                v395 = NativeSupport.raw(a1);
            } else {
                v395 = NativeSupport.raw(a1);
            }
            // label LABEL_341:
            v397 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v395, Pl.class)) == 0) {
                if ((v395 instanceof Pl) == 0) {
                    // goto LABEL_291;
                }
                // goto LABEL_201;
            }
            // goto LABEL_163;
            // goto LABEL_133;
            // label LABEL_160:
            v155 = NativeSupport.raw(a1);
            // goto LABEL_161;
        }
        v154 = Object.lookup();
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
        v21 = env;
        if (String.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v157, 1, String.class);
        v21 = env;
        if (MethodType.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v157, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_133;
        }
        v163 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        // goto LABEL_133;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v165 = env;
        if (self.findStatic == 0) {
            v155 = NativeSupport.raw(a1);
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, aBxes);
        v154.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (Boolean.class == 0) {
            // goto LABEL_133;
        }
        v171 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_333;
        }
        v537 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v173 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v173, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_133;
        }
        v171 = env;
        if (Long.TYPE == 0) {
            // label LABEL_333:
            v155 = NativeSupport.raw(a1);
            // goto LABEL_161;
        }
        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v173[1] = v179;
        v173[2] = Long.TYPE;
        v183 = MethodType.methodType();
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        v185 = NativeSupport.raw(a1, 3, Object.class, 0, v173, v163);
        v185[0] = v154;
        v185[1] = "\u00f4";
        v185[2] = v183;
        v535 = InternalUtil.invokeMethodHandle();
        v535 = InternalUtil.spreadOf();
        v191 = NewGlobalRef(v535);
        v535 = sub_46EF4360ED20(a1, 1970, v191);
        // goto LABEL_17;
        // label LABEL_133:
        v155 = NativeSupport.exceptionOccurred();
        // label LABEL_161:
        v194 = env;
        if (Pl.class == 0) {
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
            // goto LABEL_291;
        }
        // goto LABEL_163;
    }

    public static float i(boolean arg0, boolean arg1) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef42f70440  ((La/mz;)La/mz;)
    // lift confidence: medium
    public static mz u(mz arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v30;
            long v31;
            long v35;
            long v44;
            long v47;
            long v55;
            long v62;
            long v65;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v89;
            long v94;
            long v103;
            long v106;
            long v114;
            long v116;
            long v120;
            long v125;
            long v130;
            double v131;
            double v132;

        v9 = yt.a ^ 0x5FEDD6DAE10E;
        v132 = 1.9101575373265758e-182;
        if (((int)(NativeSupport.raw(1971, v125))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v44.findStatic();
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, Object.class);
            v62[1] = Long.TYPE;
            v62[2] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v44;
            v76[1] = "\u00c3";
            v76[2] = v74;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 1971, v82);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v131 = v21.doubleValue();
        if (((int)(NativeSupport.raw(1972, v125))) == 0) {
            v84 = Object.lookup();
            return null;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v84.findStatic();
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v84;
            v116[1] = "\u00c3";
            v116[2] = v114;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 1972, v120);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v132 = v35.doubleValue();
        v131 = Math.hypot(v131);
        v130 = yt.E(arg0);
    }

    // native EA: 0x46ef42f718c0  ((La/mz;D)La/mz;)
    // lift confidence: high
    public static mz E(mz arg0, double arg1) {
            Object[] v9 = new Object[7];

            return v9 = arg1;
    }

    // native EA: 0x46ef42f71980  ((La/mz;DD)La/mz;)
    // lift confidence: high
    public static mz T(mz arg0, double arg1, double arg2) {
            Object[] v12 = new Object[9];

            return v12 = arg1;
    }

    // native EA: 0x46ef42f71aa0  ((La/mz;DDLa/tS;)La/mz;)
    // lift confidence: low
    public static mz C(mz arg0, double arg1, double arg2, tS arg3) {
            long v12;
            long v16;
            long v17;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v59;
            long v61;
            long v67;
            long v69;
            long v74;
            long v75;
            long v79;
            double v81;
            long v83;
            long v88;
            long v89;
            long v93;
            double v95;
            double v103;
            double v104;
            double v106;
            long v108;
            long v110;
            long v115;
            long v116;
            long v120;
            long v126;
            long v127;
            long v129;
            long v135;
            long v136;
            long v140;
            long v146;
            long v148;
            long v155;
            long v164;
            long v167;
            long v175;
            long v177;
            long v183;
            long v185;
            long v187;
            long v194;
            long v201;
            long v203;
            long v209;
            long v212;
            long v214;
            long v220;
            long v223;
            long v225;
            long v228;
            long v233;
            long v242;
            long v245;
            long v253;
            long v255;
            long v259;
            long v262;
            long v264;
            long v271;
            long v279;
            long v288;
            long v290;
            long v296;
            long v303;
            double v304;
            double v305;
            double v306;
            double v307;
            long v310;

        v304 = COERCE_DOUBLE(yt.a);
        v305 = 0x4834E3C90923;
        v12 = v304 ^ 0x4834E3C90923;
        if (yt.class == 0) {
            // goto LABEL_9;
        }
        if (yt.class == 0) {
            // goto LABEL_9;
        }
        v16 = env;
        if (yt.F == 0) {
            // goto LABEL_187;
        }
        v304 = NativeSupport.raw(a1, yt.class, yt.F, arg3);
        if (NativeSupport.hasException()) {
            // label LABEL_9:
            v17 = NativeSupport.exceptionOccurred();
            // goto LABEL_10;
        }
        if (((int)v304) == 0) {
            v126 = env;
            v127 = COERCE_DOUBLE(NativeSupport.raw(a1, mz.class));
            if (v127 == 0.0) {
                // goto LABEL_9;
            }
            v306 = 0.0;
            if (((int)(NativeSupport.raw(1978, v303))) != 0) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_9;
            }
            if (lookup == 0) {
                // goto LABEL_9;
            }
            v185 = Object.lookup();
            // goto LABEL_9;
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v187 = NativeSupport.raw(a1, 3, Class.class, 0);
            v16 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
            v16 = env;
            if (String.class == 0) {
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, v187, 1, String.class);
            v16 = env;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, v187, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_9;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            // goto LABEL_9;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_9;
            }
            v126 = env;
            NativeSupport.raw(a1, aBxes);
            v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (Double.class == 0) {
                // goto LABEL_9;
            }
            v201 = env;
            if (Double.TYPE == 0) {
                // label LABEL_221:
                v17 = NativeSupport.raw(a1);
                // label LABEL_10:
                v20 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v17), Pl.class)) != 0) {
                        v305 = -1.8130711763771664e241;
                        if (((int)(NativeSupport.raw(1980, v303))) == 0) {
                            v36 = Object.lookup();
                            return null;
                            v38 = new Class[3];
                            v38[0] = MethodHandles.Lookup.class;
                            v38[1] = String.class;
                            v38[2] = MethodType.class;
                            v45 = MethodType.methodType();
                            return null;
                            v36.findStatic();
                            return null;
                            v50 = new Class[3];
                            v50[0] = Object.class;
                            v50[1] = Long.TYPE;
                            v50[2] = Long.TYPE;
                            v59 = MethodType.methodType();
                            v61 = new Object[3];
                            v61[0] = v36;
                            v61[1] = "\u00c5";
                            v61[2] = v59;
                            v303 = InternalUtil.invokeMethodHandle();
                            v303 = InternalUtil.spreadOf();
                            v67 = NewGlobalRef(v303);
                            v303 = sub_46EF4360ED20(a1, 1980, v67);
                        }
                        v22 = new Object[3];
                        v22[0] = COERCE_DOUBLE(v17);
                        v27 = Long.valueOf();
                        v22[1] = v27;
                        v28 = Long.valueOf();
                        v22[2] = v28;
                        v32 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v32 != 0.0) {
                            v33 = env;
                            // label LABEL_26:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_190:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v33 = env;
                // goto LABEL_26;
            }
            v310 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v203 = NativeSupport.raw(a1, 3, Class.class, 0);
            v16 = env;
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, v203, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_9;
            }
            v201 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_221;
            }
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v203[1] = v209;
            v203[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_9;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            v16 = env;
            if (Object.class == 0) {
                // label LABEL_187:
                v17 = NativeSupport.raw(a1);
                // goto LABEL_10;
            }
            v214 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v194);
            v214[0] = v185;
            v214[1] = "\u00c3";
            v214[2] = v212;
            if (InternalUtil.class == 0) {
                // goto LABEL_9;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_9;
            }
            v303 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_9;
            }
            v303 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            v220 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 1978, v220);
            // label LABEL_110:
            v16 = env;
            v129 = NativeSupport.raw(a1, 3, Object.class, 0);
            v129[0] = COERCE_DOUBLE(arg0);
            if (Long.class == 0) {
                // goto LABEL_9;
            }
            if (Long.class == 0) {
                // goto LABEL_9;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_9;
            }
            v135 = Long.valueOf();
            v129[1] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            v136 = Long.valueOf();
            v129[2] = v136;
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_9;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_9;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_9;
            }
            v140 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (Double.class == 0) {
                // goto LABEL_9;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_9;
            }
            v307 = v140.doubleValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_9;
            }
            if (mz.class == 0) {
                // goto LABEL_9;
            }
            if (mz.class == 0) {
                // goto LABEL_9;
            }
            if (self. >= init>) {
                // goto LABEL_9;
            }
            if (v305 != 0.0) {
                super.<init>(v12);
                return null;
                // goto LABEL_9;
            }
            v201 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_9;
            // goto LABEL_221;
            // goto LABEL_187;
            v17 = NativeSupport.raw(a1);
            // goto LABEL_10;
        }
        v305 = -4.2282748306718725e241;
        if (((int)(NativeSupport.raw(1981, v303))) == 0) {
            v146 = Object.lookup();
            return null;
            v148 = new Class[3];
            v148[0] = MethodHandles.Lookup.class;
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v155 = MethodType.methodType();
            v146.findStatic();
            v164 = new Class[3];
            v167 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v146;
            v177[1] = "\u00c3";
            v177[2] = v175;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 1981, v183);
        }
        v69 = new Object[3];
        v69[0] = COERCE_DOUBLE(arg0);
        v74 = Long.valueOf();
        v69[1] = v74;
        v75 = Long.valueOf();
        v69[2] = v75;
        v79 = InternalUtil.invokeSpread();
        v304 = v79.doubleValue();
        v81 = v304 * (1.0 - arg2);
        v305 = -1.6585804088811296e241;
        if (((int)(NativeSupport.raw(1983, v303))) == 0) {
            v223 = Object.lookup();
            return null;
            v225 = new Class[3];
            v228 = env;
            NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
            v225[1] = String.class;
            v225[2] = MethodType.class;
            v233 = MethodType.methodType();
            v223.findStatic();
            v242 = new Class[3];
            v245 = env;
            NativeSupport.raw(a1, v242, 0, Object.class);
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v253 = MethodType.methodType();
            v255 = new Object[3];
            v255[0] = v223;
            v255[1] = "\u00c3";
            v255[2] = v253;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 1983, v259);
        }
        v83 = new Object[3];
        v83[0] = COERCE_DOUBLE(arg0);
        v88 = Long.valueOf();
        v83[1] = v88;
        v89 = Long.valueOf();
        v83[2] = v89;
        v93 = InternalUtil.invokeSpread();
        v304 = v93.doubleValue();
        v95 = (1.0 - arg2) * v304;
        v304 = yt.w(arg3);
        v304 = Math.toRadians(v304);
        v305 = double(a1);
        v103 = arg1 * arg2;
        v104 = v305 * v103;
        v305 = double(a1);
        v305 = v103 * v305;
        v106 = v305 + v95;
        v304 = v305 + v95;
        v108 = COERCE_DOUBLE(new mz());
        if (v108 != 0.0) {
            v306 = v81 - v104;
            if (((int)(NativeSupport.raw(1984, v303))) == 0) {
                v262 = Object.lookup();
                return null;
                v264 = new Class[3];
                v264[0] = MethodHandles.Lookup.class;
                v264[1] = String.class;
                v264[2] = MethodType.class;
                v271 = MethodType.methodType();
                return null;
                v262.findStatic();
                v279 = new Class[3];
                v279[0] = Object.class;
                v279[1] = Long.TYPE;
                v279[2] = Long.TYPE;
                v288 = MethodType.methodType();
                v290 = new Object[3];
                v290[0] = v262;
                v290[1] = "\u00c3";
                v290[2] = v288;
                v303 = InternalUtil.invokeMethodHandle();
                v303 = InternalUtil.spreadOf();
                v296 = NewGlobalRef(v303);
                v303 = sub_46EF4360ED20(a1, 1984, v296);
            }
            v110 = new Object[3];
            v110[0] = COERCE_DOUBLE(arg0);
            v115 = Long.valueOf();
            v110[1] = v115;
            v116 = Long.valueOf();
            v110[2] = v116;
            v120 = InternalUtil.invokeSpread();
            v307 = v120.doubleValue();
            if (v108 != 0.0) {
                super.<init>(v306);
                return null;
            }
            // goto LABEL_190;
        }
    }

    // native EA: 0x46ef42f750a0  ((La/CEs;)Z)
    // lift confidence: low
    public static boolean s(CEs arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x271, ExceptionClear x53, ExceptionOccurred x161, GetStaticLongField x1, GetStaticObjectField x62, IsInstanceOf x54, NewGlobalRef x27, NewObjectArray x108, NewStringUTF x54, SetObjectArrayElement x322, Throw x16, ThrowNew x15
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef42f85ab0  ((D)V)
    // lift confidence: low
    public static void A(double arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v38;
            long v43;
            long v51;
            long v53;
            long v59;
            long v62;
            long v64;
            long v69;
            long v70;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v99;
            long v101;
            long v107;
            long v113;
            long v118;
            long v119;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v149;
            long v151;
            long v157;
            long v162;
            long v171;
            long v173;
            long v177;
            long v179;
            long v184;
            long v185;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v219;
            long v221;
            long v226;
            long v227;
            long v230;
            long v232;
            long v234;
            long v241;
            long v249;
            long v258;
            long v260;
            long v264;
            long v266;
            long v271;
            long v272;
            long v276;
            long v279;
            long v281;
            long v288;
            long v296;
            long v313;
            long v315;
            long v319;
            long v321;
            long v326;
            long v328;
            long v329;
            long v334;
            long v335;
            long v340;
            long v342;
            long v349;
            long v354;
            long v360;
            long v363;
            long v365;
            long v371;
            long v374;
            long v376;
            long v382;
            long v387;
            long v390;
            long v398;
            long v400;
            long v404;
            long v406;
            long v408;
            long v415;
            long v420;
            long v428;
            long v430;
            long v434;
            long v452;
            long v453;
            long v454;
            long v455;
            double v456;
            double v457;
            double v458;

        v8 = yt.a ^ 0x6DACDA785790;
        if (((int)(NativeSupport.raw(1991, v452))) == 0) {
            v29 = Object.lookup();
            return;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v453 = v29.findStatic();
            return;
            v43 = new Class[2];
            v43[0] = Long.TYPE;
            v43[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v29;
            v53[1] = "\u00c5";
            v53[2] = v51;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 1991, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (yt.class == 0) {
            v25 = NativeSupport.exceptionOccurred();
            v62 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // label LABEL_294:
                Throw(v25);
                return;
            }
            // goto LABEL_53;
        }
        v25 = NativeSupport.exceptionOccurred();
        v27 = env;
        if (Pl.class == 0) {
            // label LABEL_293:
            NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
            // goto LABEL_294;
        }
        // label LABEL_53:
        v456 = -2.7440343266096374e-93;
        if (((int)(NativeSupport.raw(1994, v452))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            return;
            v76.findStatic();
            return;
            v90 = new Class[3];
            v90[0] = Object.class;
            v90[1] = Long.TYPE;
            v90[2] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v76;
            v101[1] = "\u00c5";
            v101[2] = v99;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 1994, v107);
        }
        v64 = new Object[3];
        v64[0] = v25;
        v69 = Long.valueOf();
        v64[1] = v69;
        v70 = Long.valueOf();
        v64[2] = v70;
        v74 = InternalUtil.invokeSpread();
        if (v74 != 0) {
            Throw();
        }
        return;
        v455 = (int)(yt.class.method());
        if (NativeSupport.hasException()) {
            v25 = NativeSupport.exceptionOccurred();
            v27 = env;
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // goto LABEL_294;
            }
            // goto LABEL_53;
            // goto LABEL_293;
        }
        if (v20 == 0.0) {
            if (((int)v455) == 0) {
                return;
            }
            v455 = 1;
        }
        v455 = yt.w(v455);
        if (((int)(NativeSupport.raw(1996, v452))) == 0) {
            v340 = Object.lookup();
            return;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            v453 = v340.findStatic();
            return;
            v354 = new Class[2];
            v360 = GetStaticObjectField(Long.class);
            v354[0] = v360;
            v354[1] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v340;
            v365[1] = "o";
            v365[2] = v363;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 1996, v371);
        }
        v113 = new Object[2];
        v118 = Long.valueOf();
        v113[0] = v118;
        v119 = Long.valueOf();
        v113[1] = v119;
        v123 = InternalUtil.invokeSpread();
        v456 = -2.683397660891255e-93;
        if (((int)(NativeSupport.raw(1997, v452))) == 0) {
            v374 = Object.lookup();
            return;
            v376 = new Class[3];
            v376[0] = MethodHandles.Lookup.class;
            v376[1] = String.class;
            v376[2] = MethodType.class;
            v382 = MethodType.methodType();
            return;
            v374.findStatic();
            return;
            v387 = new Class[3];
            v390 = env;
            NativeSupport.raw(a1, v387, 0, Object.class);
            v387[1] = Long.TYPE;
            v387[2] = Long.TYPE;
            v398 = MethodType.methodType();
            v400 = new Object[3];
            v400[0] = v374;
            v400[1] = "\u00f4";
            v400[2] = v398;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v404 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 1997, v404);
        }
        v125 = new Object[3];
        v125[0] = v123;
        v130 = Long.valueOf();
        v125[1] = v130;
        v131 = Long.valueOf();
        v125[2] = v131;
        v135 = InternalUtil.invokeSpread();
        v456 = double(a1);
        v456 = (-v456) * arg0;
        v457 = -3.7764359809330046e-93;
        if (((int)(NativeSupport.raw(1999, v452))) == 0) {
            v406 = Object.lookup();
            return;
            v408 = new Class[3];
            v408[0] = MethodHandles.Lookup.class;
            v408[1] = String.class;
            v408[2] = MethodType.class;
            v415 = MethodType.methodType();
            return;
            v453 = v406.findStatic();
            v420 = new Class[2];
            v420[0] = Long.TYPE;
            v420[1] = Long.TYPE;
            v428 = MethodType.methodType();
            v430 = new Object[3];
            v430[0] = v406;
            v430[1] = "o";
            v430[2] = v428;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v434 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 1999, v434);
        }
        v137 = new Object[2];
        v142 = Long.valueOf();
        v137[0] = v142;
        v143 = Long.valueOf();
        v137[1] = v143;
        v147 = InternalUtil.invokeSpread();
        v458 = -2.683397660891255e-93;
        if (((int)(NativeSupport.raw(2000, v452))) == 0) {
            v149 = Object.lookup();
            return;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v157 = MethodType.methodType();
            return;
            v453 = v149.findStatic();
            return;
            v162 = new Class[3];
            v162[0] = Object.class;
            v162[1] = Long.TYPE;
            v162[2] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v149;
            v173[1] = "\u00f4";
            v173[2] = v171;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v177 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 2000, v177);
        }
        v179 = new Object[3];
        v179[0] = COERCE_DOUBLE(v147);
        v184 = Long.valueOf();
        v179[1] = v184;
        v185 = Long.valueOf();
        v179[2] = v185;
        v188 = InternalUtil.invokeSpread();
        v458 = -2.468482909523571e-93;
        if (((int)(NativeSupport.raw(2002, v452))) == 0) {
            v190 = Object.lookup();
            return;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v199 = MethodType.methodType();
            return;
            v454 = v190.findStatic();
            return;
            v204 = new Class[3];
            v204[0] = Object.class;
            v204[1] = Long.TYPE;
            v204[2] = Long.TYPE;
            v213 = MethodType.methodType();
            v215 = new Object[3];
            v215[0] = v190;
            v215[1] = "\u00f4";
            v215[2] = v213;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 2002, v219);
        }
        v221 = new Object[3];
        v221[0] = COERCE_DOUBLE(v188);
        v226 = Long.valueOf();
        v221[1] = v226;
        v227 = Long.valueOf();
        v221[2] = v227;
        v230 = InternalUtil.invokeSpread();
        v458 = -2.3679692590284295e-93;
        if (((int)(NativeSupport.raw(2003, v452))) == 0) {
            v232 = Object.lookup();
            return;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v241 = MethodType.methodType();
            return;
            v454 = v232.findStatic();
            v249 = new Class[3];
            v249[0] = Object.class;
            v249[1] = Long.TYPE;
            v249[2] = Long.TYPE;
            v258 = MethodType.methodType();
            v260 = new Object[3];
            v260[0] = v232;
            v260[1] = "\u00c3";
            v260[2] = v258;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v264 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 2003, v264);
        }
        v266 = new Object[3];
        v266[0] = COERCE_DOUBLE(v230);
        v271 = Long.valueOf();
        v266[1] = v271;
        v272 = Long.valueOf();
        v266[2] = v272;
        v276 = InternalUtil.invokeSpread();
        v457 = v276.doubleValue();
        v458 = double(a1);
        v458 = arg0 * v458;
        if (((int)(NativeSupport.raw(2004, v452))) == 0) {
            v279 = Object.lookup();
            return;
            v281 = new Class[3];
            v281[0] = MethodHandles.Lookup.class;
            v281[1] = String.class;
            v281[2] = MethodType.class;
            v288 = MethodType.methodType();
            return;
            v453 = v279.findStatic();
            v296 = new Class[6];
            v296[0] = Object.class;
            v296[1] = Double.TYPE;
            v296[2] = Double.TYPE;
            v296[3] = Double.TYPE;
            v296[4] = Long.TYPE;
            v296[5] = Long.TYPE;
            v313 = MethodType.methodType();
            v315 = new Object[3];
            v315[0] = v279;
            v315[1] = "\u00f4";
            v315[2] = v313;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 2004, v319);
        }
        v321 = new Object[6];
        v321[0] = v135;
        v326 = Double.valueOf();
        v321[1] = v326;
        v328 = Double.valueOf();
        v321[2] = v328;
        v329 = Double.valueOf();
        v321[3] = v329;
        v334 = Long.valueOf();
        v321[4] = v334;
        v335 = Long.valueOf();
        v321[5] = v335;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42f8ac10  ((D)La/eX;)
    // lift confidence: low
    public static eX f(double arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v53;
            long v54;
            long v56;
            long v58;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v106;
            long v114;
            long v116;
            long v120;
            long v122;
            long v124;
            long v131;
            long v136;
            long v139;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v163;
            long v171;
            long v178;
            long v181;
            long v183;
            long v187;
            long v191;
            long v195;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v211;
            long v217;
            long v222;
            long v230;
            long v232;
            long v236;
            long v238;
            long v243;
            long v244;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v271;
            long v273;
            long v277;
            long v279;
            long v284;
            long v285;
            long v288;
            long v291;
            long v293;
            long v300;
            long v308;
            long v317;
            long v319;
            long v323;
            long v325;
            long v330;
            long v331;
            long v335;
            double v337;
            double v338;
            float v339;
            double v340;
            long v343;
            long v345;
            long v352;
            long v361;
            long v370;
            long v372;
            long v376;
            long v378;
            long v380;
            long v382;
            long v389;
            long v398;
            long v405;
            long v407;
            long v413;
            long v415;
            long v419;
            long v423;
            long v427;
            long v430;
            long v432;
            long v439;
            long v448;
            long v455;
            long v457;
            long v463;
            long v465;
            long v469;
            long v473;
            long v478;
            long v480;
            long v487;
            long v496;
            long v503;
            long v505;
            long v511;
            long v513;
            long v517;
            long v521;
            long v526;
            long v528;
            long v535;
            long v544;
            long v551;
            long v553;
            long v559;
            long v561;
            long v565;
            long v569;
            long v573;
            double v577;
            double v588;
            double v589;
            double v590;
            long v593;
            double v594;
            int v595;
            int v596;
            long v617;
            long v618;
            double v619;
            int v620;
            long v621;
            long v622;
            long v623;

        v619 = COERCE_DOUBLE(yt.a);
        v9 = v619 ^ 0x3F8955CED4A3;
        v619 = 1.2150388892063462e-79;
        v620 = v9;
        if (((int)(NativeSupport.raw(2010, v617))) == 0) {
            v56 = Object.lookup();
            return null;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v623 = v56.findStatic();
            return null;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "o";
            v81[2] = v79;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2010, v87);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v620 = 0x2F8531965114F768;
        *((v620) + 1) = v9;
        if (((int)(NativeSupport.raw(2011, v617))) == 0) {
            v89 = Object.lookup();
            return null;
            v91 = new Class[3];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v98 = MethodType.methodType();
            return null;
            v89.findStatic();
            return null;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v89;
            v116[1] = "\u00f4";
            v116[2] = v114;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2011, v120);
        }
        v23 = new Object[3];
        v23[0] = COERCE_DOUBLE(v21);
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v620 = 0x2F9AC143DB7F227B;
        *((v620) + 1) = v9;
        if (((int)(NativeSupport.raw(2012, v617))) == 0) {
            v122 = Object.lookup();
            return null;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v131 = MethodType.methodType();
            return null;
            v122.findStatic();
            return null;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, Object.class);
            v136[1] = Long.TYPE;
            v136[2] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v122;
            v149[1] = "\u00f4";
            v149[2] = v147;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2012, v153);
        }
        v35 = new Object[3];
        v35[0] = COERCE_DOUBLE(v33);
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v620 = 0x2F85FBD1DE8471DE;
        *((v620) + 1) = v9;
        if (((int)(NativeSupport.raw(2013, v617))) == 0) {
            v155 = Object.lookup();
            return null;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v163 = MethodType.methodType();
            return null;
            v155.findStatic();
            v171 = new Class[3];
            v171[0] = Object.class;
            v178 = GetStaticObjectField(Long.class);
            v171[1] = v178;
            v171[2] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v155;
            v183[1] = "\u00c3";
            v183[2] = v181;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2013, v187);
        }
        v48 = new Object[3];
        v48[0] = COERCE_DOUBLE(v45);
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v191 = InternalUtil.invokeSpread();
        v619 = v191.floatValue();
        v620 = 0x2F8C3F27327FE76D;
        *((v620) + 1) = v9;
        if (((int)(NativeSupport.raw(2016, v617))) == 0) {
            v343 = Object.lookup();
            return null;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return null;
            v618 = v343.findStatic();
            v361 = new Class[3];
            v361[0] = Object.class;
            v361[1] = Long.TYPE;
            v361[2] = Long.TYPE;
            v370 = MethodType.methodType();
            v372 = new Object[3];
            v372[0] = v343;
            v372[1] = "\u00c3";
            v372[2] = v370;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v376 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2016, v376);
        }
        v195 = new Object[3];
        v195[0] = COERCE_DOUBLE(v45);
        v200 = Long.valueOf();
        v195[1] = v200;
        v201 = Long.valueOf();
        v195[2] = v201;
        v205 = InternalUtil.invokeSpread();
        v619 = v205.floatValue();
        v207 = (long)((int)v619);
        v619 = 2.197883705255154e-79;
        v620 = v9;
        if (((int)(NativeSupport.raw(2018, v617))) == 0) {
            v209 = Object.lookup();
            return null;
            v211 = new Class[3];
            v211[0] = MethodHandles.Lookup.class;
            v211[1] = String.class;
            v211[2] = MethodType.class;
            v217 = MethodType.methodType();
            return null;
            v618 = v209.findStatic();
            return null;
            v222 = new Class[2];
            v222[0] = Long.TYPE;
            v222[1] = Long.TYPE;
            v230 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v209;
            v232[1] = "\u00c5";
            v232[2] = v230;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2018, v236);
        }
        v238 = new Object[2];
        v243 = Long.valueOf();
        v238[0] = v243;
        v244 = Long.valueOf();
        v238[1] = v244;
        v247 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v620 = 0x2F856B855FCBDC12;
        *((v620) + 1) = v9;
        if (((int)(NativeSupport.raw(2020, v617))) == 0) {
            v249 = Object.lookup();
            return null;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            return null;
            v622 = v249.findStatic();
            return null;
            v263 = new Class[2];
            v263[0] = Long.TYPE;
            v263[1] = Long.TYPE;
            v271 = MethodType.methodType();
            v273 = new Object[3];
            v273[0] = v249;
            v273[1] = "\u00c5";
            v273[2] = v271;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2020, v277);
        }
        v279 = new Object[2];
        v284 = Long.valueOf();
        v279[0] = v284;
        v285 = Long.valueOf();
        v279[1] = v285;
        v288 = InternalUtil.invokeSpread();
        v620 = v288;
        if (((long)v620) == 0) {
            // label LABEL_513:
            return null;
        }
        v620 = v620.y();
        *((v620) + 1) = 0x2F807C69AD300205;
        if (((int)(NativeSupport.raw(2023, v617))) == 0) {
            v291 = Object.lookup();
            return null;
            v293 = new Class[3];
            v293[0] = MethodHandles.Lookup.class;
            v293[1] = String.class;
            v293[2] = MethodType.class;
            v300 = MethodType.methodType();
            return null;
            v622 = v291.findStatic();
            v308 = new Class[3];
            v308[0] = Object.class;
            v308[1] = Long.TYPE;
            v308[2] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v291;
            v319[1] = "\u00f4";
            v319[2] = v317;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 2023, v323);
        }
        v325 = new Object[3];
        v325[0] = v620;
        v330 = Long.valueOf();
        v325[1] = v330;
        v331 = Long.valueOf();
        v325[2] = v331;
        v335 = InternalUtil.invokeSpread();
        v620 = v335.floatValue();
        v620 = v247;
        if (v247 != 0.0) {
            v340 = (float)(v620 + 90.0);
            // goto LABEL_503;
        }
        v620 = 0;
        if (v619 != 0.0) {
            v378.m128_i32[0] = 0;
            if (v207.m128_f32[0] <= 0.0) {
                if (v207.m128_f32[0] >= 0.0) {
                    v619 = (_mm_cvtsi128_si32((long)(_mm_cmpneq_ss(v207, v378)))) & 1;
                    // label LABEL_492:
                    if (v619 <= 0.0) {
                        if (v619 < 0.0) {
                            v337 = -1.0;
                        }
                    } else {
                        v337 = 1.0;
                    }
                    v338 = 0.0;
                    // goto LABEL_498;
                }
                v619 = v620;
                0 = v619;
                if (v619 <= 0.0) {
                    v620 = 12533;
                    *((v620) + 1) = v619 ^ 0x1B986691490B6A0B;
                    if (((int)(NativeSupport.raw(2062, v617))) == 0) {
                        v526 = Object.lookup();
                        return null;
                        v528 = new Class[3];
                        v528[0] = MethodHandles.Lookup.class;
                        v528[1] = String.class;
                        v528[2] = MethodType.class;
                        v535 = MethodType.methodType();
                        return null;
                        v526.findStatic();
                        v544 = new Class[2];
                        v544[0] = Integer.TYPE;
                        v544[1] = Long.TYPE;
                        v551 = MethodType.methodType();
                        v553 = new Object[3];
                        v553[0] = v526;
                        v553[1] = "q";
                        v553[2] = v551;
                        v617 = InternalUtil.invokeMethodHandle();
                        v617 = InternalUtil.spreadOf();
                        v559 = NewGlobalRef(v617);
                        v617 = sub_46EF4360ED20(a1, 2062, v559);
                    }
                    v561 = new Object[2];
                    v565 = Integer.valueOf();
                    v561[0] = v565;
                    v569 = Long.valueOf();
                    v561[1] = v569;
                    v573 = InternalUtil.invokeSpread();
                    v620 = v573.intValue();
                    // goto LABEL_491;
                }
                v620 = 1999;
                *((v620) + 1) = v619 ^ 0xE2FC08617DDD33;
                if (((int)(NativeSupport.raw(2060, v617))) == 0) {
                    v430 = Object.lookup();
                    return null;
                    v432 = new Class[3];
                    v432[0] = MethodHandles.Lookup.class;
                    v432[1] = String.class;
                    v432[2] = MethodType.class;
                    v439 = MethodType.methodType();
                    return null;
                    v430.findStatic();
                    v448 = new Class[2];
                    v448[0] = Integer.TYPE;
                    v448[1] = Long.TYPE;
                    v455 = MethodType.methodType();
                    v457 = new Object[3];
                    v457[0] = v430;
                    v457[1] = "q";
                    v457[2] = v455;
                    v617 = InternalUtil.invokeMethodHandle();
                    v617 = InternalUtil.spreadOf();
                    v463 = NewGlobalRef(v617);
                    v617 = sub_46EF4360ED20(a1, 2060, v463);
                }
                v465 = new Object[2];
                v469 = Integer.valueOf();
                v465[0] = v469;
                v473 = Long.valueOf();
                v465[1] = v473;
                v427 = InternalUtil.invokeSpread();
            } else {
                v619 = v620;
                v620 = v619;
                if (v619 <= 0.0) {
                    v620 = 1999;
                    *((v620) + 1) = v619 ^ 0xE2FC08617DDD33;
                    if (((int)(NativeSupport.raw(2038, v617))) == 0) {
                        v478 = Object.lookup();
                        return null;
                        v480 = new Class[3];
                        v480[0] = MethodHandles.Lookup.class;
                        v480[1] = String.class;
                        v480[2] = MethodType.class;
                        v487 = MethodType.methodType();
                        return null;
                        v478.findStatic();
                        v496 = new Class[2];
                        v496[0] = Integer.TYPE;
                        v496[1] = Long.TYPE;
                        v503 = MethodType.methodType();
                        v505 = new Object[3];
                        v505[0] = v478;
                        v505[1] = "q";
                        v505[2] = v503;
                        v617 = InternalUtil.invokeMethodHandle();
                        v617 = InternalUtil.spreadOf();
                        v511 = NewGlobalRef(v617);
                        v617 = sub_46EF4360ED20(a1, 2038, v511);
                    }
                    v513 = new Object[2];
                    v517 = Integer.valueOf();
                    v513[0] = v517;
                    v521 = Long.valueOf();
                    v513[1] = v521;
                    v427 = InternalUtil.invokeSpread();
                } else {
                    v620 = 12533;
                    *((v620) + 1) = v619 ^ 0x1B986691490B6A0B;
                    if (((int)(NativeSupport.raw(2037, v617))) == 0) {
                        v380 = Object.lookup();
                        return null;
                        v382 = new Class[3];
                        v382[0] = MethodHandles.Lookup.class;
                        v382[1] = String.class;
                        v382[2] = MethodType.class;
                        v389 = MethodType.methodType();
                        return null;
                        v380.findStatic();
                        v398 = new Class[2];
                        v398[0] = Integer.TYPE;
                        v398[1] = Long.TYPE;
                        v405 = MethodType.methodType();
                        v407 = new Object[3];
                        v407[0] = v380;
                        v407[1] = "q";
                        v407[2] = v405;
                        v617 = InternalUtil.invokeMethodHandle();
                        v617 = InternalUtil.spreadOf();
                        v413 = NewGlobalRef(v617);
                        v617 = sub_46EF4360ED20(a1, 2037, v413);
                    }
                    v415 = new Object[2];
                    v419 = Integer.valueOf();
                    v415[0] = v419;
                    v423 = Long.valueOf();
                    v415[1] = v423;
                    v427 = InternalUtil.invokeSpread();
                }
            }
            v620 = v427.intValue();
            // label LABEL_491:
            v339 = ((float)((int)v620)) + v619;
            v619 = v339;
            // goto LABEL_492;
        }
        // label LABEL_498:
        v620 = 1119092736;
        v577 = (float)(v339 + 90.0);
        v619 = Math.toRadians(v577);
        v619 = double(a1);
        // label LABEL_503:
        v620 = 1119092736;
        v619 = Math.toRadians(v577);
        v619 = double(a1);
        v588 = v337 * arg0;
        v589 = v338 * arg0;
        *((v620) + 1) = v619;
        v620 = v589 * v619;
        v590 = (v588 * v619) - (v589 * v619);
        v593 = COERCE_DOUBLE(new eX());
        if (v593 != 0.0) {
            v594 = (v589 * v619) + (v588 * v619);
            v620 = v593;
            v595 = v594;
            *((v620) + 1) = __PAIR64__((int)(v594 >>> 32), v595);
            v596 = v590;
            v621 = __PAIR64__((int)(v590 >>> 32), v596);
            if (((long)v620) != 0) {
                super.<init>((v620) + 8);
                return null;
            }
            // goto LABEL_513;
        }
    }

    // native EA: 0x46ef42f91ba0  ((Z)D)
    // lift confidence: low
    public static double w(boolean arg0) {
        // assembly fallback; JNI calls observed: CallStaticDoubleMethodA x1, ExceptionCheck x265, ExceptionClear x12, ExceptionOccurred x37, GetStaticLongField x1, GetStaticObjectField x64, IsInstanceOf x10, NewGlobalRef x28, NewObjectArray x109, NewStringUTF x56, SetObjectArrayElement x308, Throw x2, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0;
    }

    // native EA: 0x46ef42fa1180  (()F)
    // lift confidence: high
    public static float s() {
            long v7;

            return v7 = yt.w(&yt.P);
    }

    // native EA: 0x46ef42fa1290  ((La/tS;)F)
    // lift confidence: low
    public static float w(tS arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x216, ExceptionClear x32, ExceptionOccurred x83, GetStaticLongField x1, GetStaticObjectField x53, IsInstanceOf x30, NewGlobalRef x22, NewObjectArray x88, NewStringUTF x44, SetObjectArrayElement x258, Throw x8, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef42fae200  (()F)
    // lift confidence: low
    public static float R() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v63;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v114;
            long v117;
            long v125;
            long v127;
            long v131;
            long v134;
            long v137;
            long v142;
            long v145;
            long v148;
            long v156;
            long v158;
            long v162;
            long v165;
            long v168;
            long v173;
            long v176;
            long v182;
            long v185;
            long v187;
            long v191;
            long v194;
            long v197;
            long v202;
            long v206;
            long v209;
            long v218;
            long v220;
            long v224;
            long v229;
            long v231;
            long v237;
            long v242;
            long v251;
            long v253;
            long v257;
            long v260;
            long v265;
            long v266;
            long v270;
            long v272;
            long v278;
            long v287;
            long v297;
            long v299;
            long v303;
            long v306;
            long v311;
            long v312;
            long v315;
            long v318;
            long v320;
            long v327;
            long v335;
            long v343;
            long v345;
            long v349;
            long v351;
            long v356;
            long v357;
            long v361;
            long v384;
            long v385;
            long v386;
            long v387;

        if (((int)(NativeSupport.raw(2082, v384))) == 0) {
            v65 = Object.lookup();
            return 0.0f;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            return 0.0f;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "o";
            v90[2] = v88;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2082, v96);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2085, v384))) == 0) {
            v98 = Object.lookup();
            return 0.0f;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v98.findStatic();
            return 0.0f;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v98;
            v127[1] = "\u00f4";
            v127[2] = v125;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2085, v131);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2088, v384))) == 0) {
            v386 = Object.lookup();
            return 0.0f;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            return 0.0f;
            v387 = v386.findStatic();
            return 0.0f;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v386;
            v158[1] = "\u00f4";
            v158[2] = v156;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2088, v162);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2089, v384))) == 0) {
            v386 = Object.lookup();
            return 0.0f;
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v173 = MethodType.methodType();
            return 0.0f;
            v387 = v386.findStatic();
            v176 = new Class[2];
            v182 = GetStaticObjectField(Long.class);
            v176[0] = v182;
            v176[1] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v386;
            v187[1] = "o";
            v187[2] = v185;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2089, v191);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2090, v384))) == 0) {
            v386 = Object.lookup();
            return 0.0f;
            v194 = new Class[3];
            v197 = env;
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v202 = MethodType.methodType();
            v387 = v386.findStatic();
            v206 = new Class[3];
            v209 = env;
            NativeSupport.raw(a1, v206, 0, Object.class);
            v206[1] = Long.TYPE;
            v206[2] = Long.TYPE;
            v218 = MethodType.methodType();
            v220 = new Object[3];
            v220[0] = v386;
            v220[1] = "\u00f4";
            v220[2] = v218;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2090, v224);
        }
        v57 = new Object[3];
        v57[0] = v54;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v386 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2091, v384))) == 0) {
            v229 = Object.lookup();
            return 0.0f;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v237 = MethodType.methodType();
            return 0.0f;
            v385 = v229.findStatic();
            return 0.0f;
            v242 = new Class[3];
            v242[0] = Object.class;
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v229;
            v253[1] = "\u00f4";
            v253[2] = v251;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2091, v257);
        }
        v260 = new Object[3];
        v260[0] = v386;
        v265 = Long.valueOf();
        v260[1] = v265;
        v266 = Long.valueOf();
        v260[2] = v266;
        v385 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2094, v384))) == 0) {
            v270 = Object.lookup();
            return 0.0f;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v278 = MethodType.methodType();
            return 0.0f;
            v387 = v270.findStatic();
            v287 = new Class[4];
            v287[0] = Object.class;
            v287[1] = Object.class;
            v287[2] = Long.TYPE;
            v287[3] = Long.TYPE;
            v297 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v270;
            v299[1] = "\u00f4";
            v299[2] = v297;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2094, v303);
        }
        v306 = new Object[4];
        v306[0] = v42;
        v306[1] = v385;
        v311 = Long.valueOf();
        v306[2] = v311;
        v312 = Long.valueOf();
        v306[3] = v312;
        v315 = InternalUtil.invokeSpread();
        v315.doubleValue();
        if (((int)(NativeSupport.raw(2095, v384))) == 0) {
            v318 = Object.lookup();
            return 0.0f;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v327 = MethodType.methodType();
            return 0.0f;
            v385 = v318.findStatic();
            v335 = new Class[2];
            v335[0] = Long.TYPE;
            v335[1] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v318;
            v345[1] = "\u00c5";
            v345[2] = v343;
            v384 = InternalUtil.invokeMethodHandle();
            v384 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v384);
            v384 = sub_46EF4360ED20(a1, 2095, v349);
        }
        v351 = new Object[2];
        v356 = Long.valueOf();
        v351[0] = v356;
        v357 = Long.valueOf();
        v351[1] = v357;
        v361 = InternalUtil.invokeSpread();
        v361.floatValue();
        NativeSupport.raw(a1);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42fb2610  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42fb2620  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x21D5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (yt.c == 0) {
            // goto LABEL_206;
        }
        v158 = yt.c.get(v9);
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
        if (yt.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= yt.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(yt.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(yt.b, v40, 2);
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
        if (yt.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = yt.d.get(v158);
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
            if (((int)(NativeSupport.raw(2101, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 2101, v119);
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
            if (((int)(NativeSupport.raw(2103, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 2103, v125);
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
                        if (((int)(NativeSupport.raw(2110, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x740079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 2110, v155);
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
            if (yt.class == 0) {
                // goto LABEL_185;
            }
            if (yt.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (yt.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, yt.class, yt.d);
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
        if (yt.c == 0) {
            // goto LABEL_206;
        }
        v158 = yt.c.putIfAbsent(v9);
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

    // native EA: 0x46ef42fb4930  ((IJIIJ)I)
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

    // native EA: 0x46ef42fb4a30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = yt.a(v73);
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

    // native EA: 0x46ef42fb5630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yt.class == 0) {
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
        if (((int)(NativeSupport.raw(2104, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 2104, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(2105, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 2105, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(2107, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 2107, v86);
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

    // native EA: 0x46ef42fb68a0  ((JJ)I)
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
        if (yt.class == 0) {
            // goto LABEL_138;
        }
        if (yt.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yt.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yt.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yt.f[0] != 0) {
            // goto LABEL_7;
        }
        if (yt.class == 0) {
            // goto LABEL_138;
        }
        if (yt.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yt.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yt.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yt.e[0] != 0) && ((yt.e[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = yt.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yt.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yt.e[0].toCharArray();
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
                        if (yt.class == 0) {
                            break;
                        }
                        if (yt.f == 0) {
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
                        if (yt.f == 0) {
                            // goto LABEL_135;
                        }
                        yt.f[(int)v6] = v50;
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

    // native EA: 0x46ef42fb7760  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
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
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            Object[] v516 = new Object[3];
            Object[] v519 = new Object[4];
            Object[] v522 = new Object[4];
            Object[] v525 = new Object[3];
            Object[] v527 = new Object[4];
            Object[] v529 = new Object[5];
            Object[] v532 = new Object[5];
            Object[] v535 = new Object[5];
            Object[] v538 = new Object[5];
            Object[] v541 = new Object[5];
            Object[] v544 = new Object[5];
            Object[] v547 = new Object[5];
            Object[] v550 = new Object[5];
            Object[] v553 = new Object[5];
            Object[] v556 = new Object[5];
            Object[] v559 = new Object[5];
            Object[] v562 = new Object[5];
            Object[] v565 = new Object[5];
            Object[] v567 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v573 = new Object[5];
            Object[] v575 = new Object[8];
            Object[] v578 = new Object[8];
            Object[] v581 = new Object[8];
            Object[] v584 = new Object[8];
            Object[] v587 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v593 = new Object[4];
            Object[] v594 = new Object[4];
            Object[] v595 = new Object[7];
            Object[] v597 = new Object[6];
            Object[] v599 = new Object[6];
            Object[] v601 = new Object[6];
            Object[] v603 = new Object[6];
            Object[] v604 = new Object[6];
            Object[] v605 = new Object[6];
            Object[] v606 = new Object[6];
            Object[] v607 = new Object[6];
            Object[] v608 = new Object[6];
            Object[] v609 = new Object[6];
            Object[] v610 = new Object[6];
            Object[] v611 = new Object[6];
            Object[] v612 = new Object[6];
            Object[] v613 = new Object[6];
            Object[] v614 = new Object[6];
            Object[] v615 = new Object[6];
            Object[] v616 = new Object[6];
            Object[] v617 = new Object[6];
            Object[] v618 = new Object[6];
            Object[] v619 = new Object[6];
            Object[] v620 = new Object[6];
            Object[] v621 = new Object[6];
            Object[] v622 = new Object[8];
            Object[] v623 = new Object[14];

        if (((int)(NativeSupport.raw(2113, v414))) != 0) {
            if (yt.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x5C002D005B0017);
            v414 = v38.intern();
            v40 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(env, 2113, v40);
            if (yt.e != 0) {
                // label LABEL_7:
                yt.e[0] = v414;
                yt.e[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(2115, v413))) != 0) {
                    if (yt.f != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v413 = v42.intern();
                    v44 = NewGlobalRef(v413);
                    v413 = sub_46EF4360ED20(env, 2115, v44);
                    if (yt.f != 0) {
                        // label LABEL_17:
                        yt.f[1] = v413;
                        if (((int)(NativeSupport.raw(2116, v412))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x58006F007E0029);
                            v412 = v45.intern();
                            v47 = NewGlobalRef(v412);
                            v412 = sub_46EF4360ED20(env, 2116, v47);
                        }
                        yt.e[2] = v412;
                        if (((int)(NativeSupport.raw(2117, v411))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x74003700140062);
                            v411 = v48.intern();
                            v50 = NewGlobalRef(v411);
                            v411 = sub_46EF4360ED20(env, 2117, v50);
                        }
                        yt.e[3] = v411;
                        if (((int)(NativeSupport.raw(2119, v410))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x38007E00320035);
                            v410 = v51.intern();
                            v53 = NewGlobalRef(v410);
                            v410 = sub_46EF4360ED20(env, 2119, v53);
                        }
                        yt.e[4] = v410;
                        if (((int)(NativeSupport.raw(2120, v409))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x6C00140064002E);
                            v409 = v54.intern();
                            v56 = NewGlobalRef(v409);
                            v409 = sub_46EF4360ED20(env, 2120, v56);
                        }
                        yt.e[5] = v409;
                        if (((int)(NativeSupport.raw(2121, v408))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x4E003400570006);
                            v408 = v57.intern();
                            v59 = NewGlobalRef(v408);
                            v408 = sub_46EF4360ED20(env, 2121, v59);
                        }
                        yt.e[6] = v408;
                        if (((int)(NativeSupport.raw(2123, v407))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x320033001E0045);
                            v407 = v60.intern();
                            v62 = NewGlobalRef(v407);
                            v407 = sub_46EF4360ED20(env, 2123, v62);
                        }
                        yt.e[7] = v407;
                        yt.e[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(2124, v406))) != 0) {
                            if (yt.f != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v406 = v63.intern();
                            v65 = NewGlobalRef(v406);
                            v406 = sub_46EF4360ED20(env, 2124, v65);
                            if (yt.f != 0) {
                                // label LABEL_45:
                                yt.f[8] = v406;
                                yt.e[9] = Void.TYPE;
                                if (((int)(NativeSupport.raw(2125, v405))) != 0) {
                                    if (yt.f != 0) {
                                        // label LABEL_55:
                                        yt.f[9] = v405;
                                        if (((int)(NativeSupport.raw(2127, v404))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0xA003A0047007E);
                                            v404 = v69.intern();
                                            v71 = NewGlobalRef(v404);
                                            v404 = sub_46EF4360ED20(env, 2127, v71);
                                        }
                                        yt.e[10] = v404;
                                        if (((int)(NativeSupport.raw(2128, v403))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x720011006B002E);
                                            v403 = v72.intern();
                                            v74 = NewGlobalRef(v403);
                                            v403 = sub_46EF4360ED20(env, 2128, v74);
                                        }
                                        yt.e[11] = v403;
                                        if (((int)(NativeSupport.raw(2129, v402))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x33000C00520037);
                                            v402 = v76.intern();
                                            v78 = NewGlobalRef(v402);
                                            v402 = sub_46EF4360ED20(env, 2129, v78);
                                        }
                                        yt.e[12] = v402;
                                        if (((int)(NativeSupport.raw(2130, v401))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x1400080021004D);
                                            v401 = v80.intern();
                                            v82 = NewGlobalRef(v401);
                                            v401 = sub_46EF4360ED20(env, 2130, v82);
                                        }
                                        yt.e[13] = v401;
                                        if (((int)(NativeSupport.raw(2132, v400))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v400 = v84.intern();
                                            v86 = NewGlobalRef(v400);
                                            v400 = sub_46EF4360ED20(env, 2132, v86);
                                        }
                                        yt.e[14] = v400;
                                        if (((int)(NativeSupport.raw(2134, v399))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x6700210002003E);
                                            v399 = v88.intern();
                                            v90 = NewGlobalRef(v399);
                                            v399 = sub_46EF4360ED20(env, 2134, v90);
                                        }
                                        yt.e[15] = v399;
                                        yt.e[16] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(2135, v398))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v99 = NativeSupport.newString(stack);
                                            v398 = v99.intern();
                                            v101 = NewGlobalRef(v398);
                                            v398 = sub_46EF4360ED20(env, 2135, v101);
                                        }
                                        if (yt.f != 0) {
                                            yt.f[16] = v398;
                                            if (((int)(NativeSupport.raw(2136, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x47002D00270062);
                                                v397 = v103.intern();
                                                v105 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 2136, v105);
                                            }
                                            yt.e[17] = v397;
                                            if (((int)(NativeSupport.raw(2137, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v396 = v107.intern();
                                                v109 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 2137, v109);
                                            }
                                            yt.e[18] = v396;
                                            if (((int)(NativeSupport.raw(2138, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x17003800150024);
                                                v395 = v111.intern();
                                                v113 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 2138, v113);
                                            }
                                            yt.e[19] = v395;
                                            if (((int)(NativeSupport.raw(2139, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x2000370010002F);
                                                v394 = v115.intern();
                                                v117 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 2139, v117);
                                            }
                                            yt.e[20] = v394;
                                            if (((int)(NativeSupport.raw(2140, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x2A007900590053);
                                                v393 = v119.intern();
                                                v121 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 2140, v121);
                                            }
                                            yt.e[21] = v393;
                                            if (((int)(NativeSupport.raw(2141, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x30003D001C0043);
                                                v392 = v123.intern();
                                                v125 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 2141, v125);
                                            }
                                            yt.e[22] = v392;
                                            if (((int)(NativeSupport.raw(2142, v391))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0xF004A00750022);
                                                v391 = v127.intern();
                                                v129 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 2142, v129);
                                            }
                                            yt.e[23] = v391;
                                            if (((int)(NativeSupport.raw(2143, v390))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x5C006500180046);
                                                v390 = v131.intern();
                                                v133 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 2143, v133);
                                            }
                                            yt.e[24] = v390;
                                            if (((int)(NativeSupport.raw(2144, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x470008004A0002);
                                                v389 = v135.intern();
                                                v137 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 2144, v137);
                                            }
                                            yt.e[25] = v389;
                                            if (((int)(NativeSupport.raw(2145, v388))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&393319);
                                                v388 = v139.intern();
                                                v141 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 2145, v141);
                                            }
                                            yt.e[26] = v388;
                                            if (((int)(NativeSupport.raw(2146, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x75001B00280051);
                                                v387 = v143.intern();
                                                v145 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 2146, v145);
                                            }
                                            yt.e[27] = v387;
                                            if (((int)(NativeSupport.raw(2147, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v386 = v147.intern();
                                                v149 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 2147, v149);
                                            }
                                            yt.e[28] = v386;
                                            if (((int)(NativeSupport.raw(2149, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v385 = v151.intern();
                                                v153 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 2149, v153);
                                            }
                                            yt.e[29] = v385;
                                            if (((int)(NativeSupport.raw(2150, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v384 = v155.intern();
                                                v157 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 2150, v157);
                                            }
                                            yt.e[30] = v384;
                                            if (((int)(NativeSupport.raw(2152, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v383 = v159.intern();
                                                v161 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 2152, v161);
                                            }
                                            yt.e[31] = v383;
                                            if (((int)(NativeSupport.raw(2153, v382))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v382 = v163.intern();
                                                v165 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 2153, v165);
                                            }
                                            yt.e[32] = v382;
                                            if (((int)(NativeSupport.raw(2154, v381))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v381 = v167.intern();
                                                v169 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 2154, v169);
                                            }
                                            yt.e[33] = v381;
                                            if (((int)(NativeSupport.raw(2155, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v380 = v171.intern();
                                                v173 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 2155, v173);
                                            }
                                            yt.e[34] = v380;
                                            if (((int)(NativeSupport.raw(2157, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v379 = v175.intern();
                                                v177 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 2157, v177);
                                            }
                                            yt.e[35] = v379;
                                            if (((int)(NativeSupport.raw(2158, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v378 = v179.intern();
                                                v181 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 2158, v181);
                                            }
                                            yt.e[36] = v378;
                                            if (((int)(NativeSupport.raw(2160, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v377 = v183.intern();
                                                v185 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 2160, v185);
                                            }
                                            yt.e[37] = v377;
                                            if (((int)(NativeSupport.raw(2162, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v376 = v187.intern();
                                                v189 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 2162, v189);
                                            }
                                            yt.e[38] = v376;
                                            if (((int)(NativeSupport.raw(2163, v375))) != 0) {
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
                                                v375 = v191.intern();
                                                v193 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 2163, v193);
                                            }
                                            yt.e[39] = v375;
                                            if (((int)(NativeSupport.raw(2168, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v374 = v195.intern();
                                                v197 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 2168, v197);
                                            }
                                            yt.e[40] = v374;
                                            if (((int)(NativeSupport.raw(2169, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v373 = v199.intern();
                                                v201 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 2169, v201);
                                            }
                                            yt.e[41] = v373;
                                            if (((int)(NativeSupport.raw(2170, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v372 = v203.intern();
                                                v205 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 2170, v205);
                                            }
                                            yt.e[42] = v372;
                                            if (((int)(NativeSupport.raw(2171, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v371 = v207.intern();
                                                v209 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 2171, v209);
                                            }
                                            yt.e[43] = v371;
                                            if (((int)(NativeSupport.raw(2172, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v370 = v211.intern();
                                                v213 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 2172, v213);
                                            }
                                            yt.e[44] = v370;
                                            if (((int)(NativeSupport.raw(2175, v369))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v369 = v215.intern();
                                                v217 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 2175, v217);
                                            }
                                            yt.e[45] = v369;
                                            if (((int)(NativeSupport.raw(2177, v368))) != 0) {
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
                                                v219 = NativeSupport.newString(stack);
                                                v368 = v219.intern();
                                                v221 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 2177, v221);
                                            }
                                            yt.e[46] = v368;
                                            if (((int)(NativeSupport.raw(2178, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v367 = v223.intern();
                                                v225 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 2178, v225);
                                            }
                                            yt.e[47] = v367;
                                            if (((int)(NativeSupport.raw(2179, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v366 = v227.intern();
                                                v229 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 2179, v229);
                                            }
                                            yt.e[48] = v366;
                                            if (((int)(NativeSupport.raw(2180, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v365 = v231.intern();
                                                v233 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 2180, v233);
                                            }
                                            yt.e[49] = v365;
                                            if (((int)(NativeSupport.raw(2182, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v364 = v235.intern();
                                                v237 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 2182, v237);
                                            }
                                            yt.e[50] = v364;
                                            if (((int)(NativeSupport.raw(2185, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v363 = v239.intern();
                                                v241 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 2185, v241);
                                            }
                                            yt.e[51] = v363;
                                            if (((int)(NativeSupport.raw(2186, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v362 = v243.intern();
                                                v245 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 2186, v245);
                                            }
                                            yt.e[52] = v362;
                                            if (((int)(NativeSupport.raw(2188, v361))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v361 = v247.intern();
                                                v249 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 2188, v249);
                                            }
                                            yt.e[53] = v361;
                                            if (((int)(NativeSupport.raw(2191, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v360 = v251.intern();
                                                v253 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 2191, v253);
                                            }
                                            yt.e[54] = v360;
                                            if (((int)(NativeSupport.raw(2192, v359))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v359 = v255.intern();
                                                v257 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 2192, v257);
                                            }
                                            yt.e[55] = v359;
                                            if (((int)(NativeSupport.raw(2194, v358))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v358 = v259.intern();
                                                v261 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 2194, v261);
                                            }
                                            yt.e[56] = v358;
                                            if (((int)(NativeSupport.raw(2196, v357))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v263 = NativeSupport.newString(stack);
                                                v357 = v263.intern();
                                                v265 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 2196, v265);
                                            }
                                            yt.e[57] = v357;
                                            if (((int)(NativeSupport.raw(2198, v356))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v267 = NativeSupport.newString(stack);
                                                v356 = v267.intern();
                                                v269 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 2198, v269);
                                            }
                                            yt.e[58] = v356;
                                            if (((int)(NativeSupport.raw(2199, v355))) != 0) {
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
                                                v271 = NativeSupport.newString(stack);
                                                v355 = v271.intern();
                                                v273 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 2199, v273);
                                            }
                                            yt.e[59] = v355;
                                            if (((int)(NativeSupport.raw(2200, v354))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v275 = NativeSupport.newString(stack);
                                                v354 = v275.intern();
                                                v277 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 2200, v277);
                                            }
                                            yt.e[60] = v354;
                                            if (((int)(NativeSupport.raw(2201, v353))) != 0) {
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
                                                v279 = NativeSupport.newString(stack);
                                                v353 = v279.intern();
                                                v281 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 2201, v281);
                                            }
                                            yt.e[61] = v353;
                                            if (((int)(NativeSupport.raw(2203, v352))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v283 = NativeSupport.newString(stack);
                                                v352 = v283.intern();
                                                v285 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 2203, v285);
                                            }
                                            yt.e[62] = v352;
                                            if (((int)(NativeSupport.raw(2206, v351))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v287 = NativeSupport.newString(stack);
                                                v351 = v287.intern();
                                                v289 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 2206, v289);
                                            }
                                            yt.e[63] = v351;
                                            if (((int)(NativeSupport.raw(2208, v350))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v291 = NativeSupport.newString(stack);
                                                v350 = v291.intern();
                                                v293 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 2208, v293);
                                            }
                                            yt.e[64] = v350;
                                            if (((int)(NativeSupport.raw(2211, v349))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v295 = NativeSupport.newString(stack);
                                                v349 = v295.intern();
                                                v297 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 2211, v297);
                                            }
                                            yt.e[65] = v349;
                                            if (((int)(NativeSupport.raw(2213, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v299 = NativeSupport.newString(stack);
                                                v348 = v299.intern();
                                                v301 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 2213, v301);
                                            }
                                            yt.e[66] = v348;
                                            if (((int)(NativeSupport.raw(2216, v347))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v303 = NativeSupport.newString(stack);
                                                v347 = v303.intern();
                                                v305 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 2216, v305);
                                            }
                                            yt.e[67] = v347;
                                            if (((int)(NativeSupport.raw(2218, v346))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v307 = NativeSupport.newString(stack);
                                                v346 = v307.intern();
                                                v309 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 2218, v309);
                                            }
                                            yt.e[68] = v346;
                                            if (((int)(NativeSupport.raw(2221, v345))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v311 = NativeSupport.newString(stack);
                                                v345 = v311.intern();
                                                v313 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 2221, v313);
                                            }
                                            yt.e[69] = v345;
                                            if (((int)(NativeSupport.raw(2222, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v315 = NativeSupport.newString(stack);
                                                v344 = v315.intern();
                                                v317 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 2222, v317);
                                            }
                                            yt.e[70] = v344;
                                            if (((int)(NativeSupport.raw(2224, v343))) != 0) {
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
                                                v319 = NativeSupport.newString(stack);
                                                v343 = v319.intern();
                                                v321 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 2224, v321);
                                            }
                                            yt.e[71] = v343;
                                            if (((int)(NativeSupport.raw(2226, v342))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v323 = NativeSupport.newString(stack);
                                                v342 = v323.intern();
                                                v325 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 2226, v325);
                                            }
                                            yt.e[72] = v342;
                                            if (((int)(NativeSupport.raw(2229, v341))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v327 = NativeSupport.newString(stack);
                                                v341 = v327.intern();
                                                v329 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 2229, v329);
                                            }
                                            yt.e[73] = v341;
                                            if (((int)(NativeSupport.raw(2231, v340))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v331 = NativeSupport.newString(stack);
                                                v340 = v331.intern();
                                                v333 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 2231, v333);
                                            }
                                            yt.e[74] = v340;
                                            if (((int)(NativeSupport.raw(2233, v339))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v335 = NativeSupport.newString(stack);
                                                v339 = v335.intern();
                                                v337 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 2233, v337);
                                            }
                                            yt.e[75] = v339;
                                            return;
                                        }
                                        // label LABEL_163:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v405 = v66.intern();
                                    v68 = NewGlobalRef(v405);
                                    v405 = sub_46EF4360ED20(env, 2125, v68);
                                    if (yt.f != 0) {
                                        // goto LABEL_55;
                                    }
                                }
                                // goto LABEL_163;
                            }
                        }
                        // goto LABEL_163;
                    }
                }
                // goto LABEL_163;
            }
        }
        // goto LABEL_163;
    }

    // native EA: 0x46ef42fbf4d0  ((JJ)Ljava/lang/Class;)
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

        v53 = yt.a(arg0);
        v54 = v53;
        if (yt.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yt.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yt.e[0] == 0) || (v15 = yt.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yt.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yt.class == 0) {
            // goto LABEL_41;
        }
        if (yt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yt.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yt.class, yt.f);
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
        if (yt.class == 0) {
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
        if (yt.class == 0) {
            // goto LABEL_41;
        }
        if (yt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yt.class, yt.e);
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

    // native EA: 0x46ef42fbfcb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42fc0130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        v30 = yt.a(arg0);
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
                if (yt.class == 0) {
                    // goto LABEL_4;
                }
                if (yt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = yt.b(v30);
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

    // native EA: 0x46ef42fc0510  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        v150 = yt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yt.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yt.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yt.e[0] != 0) {
            v16 = yt.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yt.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yt.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yt.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yt.f[0] != 0) {
                        v150 = yt.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yt.f[0] != 0) {
                            v150 = yt.f[0].substring(v151);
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
                            if (yt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yt.b(v150);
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
                            if (yt.f[0] != 0) {
                                v150 = yt.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yt.f[0] != 0) {
                                    v150 = yt.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yt.f[0] != 0) {
                                        v150 = yt.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yt.e == 0) {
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
                                                if (yt.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yt.e[(int)v151] = v124;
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
                                                        if (yt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yt.b(v150);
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
                                            if (yt.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yt.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2148, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2148, v94);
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
                                                if (((int)(NativeSupport.raw(2151, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2151, v148);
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
                                            if (yt.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yt.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yt.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yt.b(&0x707BF1DA700EC);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yt.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yt.class == 0) {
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
        v108 = yt.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yt.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yt.e[0].getKey();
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

    // native EA: 0x46ef42fc24f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42fc2c70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        v37 = yt.a(arg0);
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
                if (yt.class == 0) {
                    // goto LABEL_4;
                }
                if (yt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = yt.b(v37);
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

    // native EA: 0x46ef42fc30d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        v315 = yt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yt.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yt.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yt.e[0] == 0) || (v16 = yt.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yt.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yt.e[0] != 0) {
                v315 = yt.e[0].getKey();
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
        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.b == 0) {
            // goto LABEL_4;
        }
        v315 = yt.b(v315);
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
                if (yt.class == 0) {
                    // goto LABEL_4;
                }
                if (yt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = yt.b(v315);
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
        if (yt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yt.a == 0) {
                // goto LABEL_4;
            }
            v315 = yt.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(2156, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2156, v105);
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
                v315 = yt.b(&0x707BF1DA700EC);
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
                            if (yt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yt.b(v315);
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
                        if (yt.e == 0) {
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
                        if (yt.e == 0) {
                            // goto LABEL_289;
                        }
                        yt.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2159, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2159, v172);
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
                        if (((int)(NativeSupport.raw(2161, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2161, v197);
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
                        if (yt.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yt.e[0].getName();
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
                        if (yt.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yt.e[0].getName();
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
                                if (((int)(NativeSupport.raw(2164, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2164, v223);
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
                        if (yt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yt.b(&0x707BF1DA700EC);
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
            if (yt.class == 0) {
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

    // native EA: 0x46ef42fc65f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 163)) > 0x2B) || (, !(_bittest64(&0x80100000001, (int)(v139 + 93))))) {
            if (((int)v139) != 111) {
                if (yt.class == 0) {
                    // goto LABEL_19;
                }
                if (yt.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (yt.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, yt.class, yt.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (yt.e == 0) {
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
                v139 = NativeSupport.raw(a1, yt.class, yt.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (yt.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, yt.class, yt.a, arg4);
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
                                    if (v139 == 197) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 244) {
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
        if (yt.class == 0) {
            // goto LABEL_19;
        }
        if (yt.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, yt.class, yt.c, arg4);
        v20 = env;
        if (yt.e == 0) {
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
        v139 = NativeSupport.raw(a1, yt.class, yt.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (yt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, yt.class, yt.a, arg4);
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
                            case 111:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 206:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 195:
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
        if (((int)(NativeSupport.raw(2165, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 2165, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2166, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 2166, v111);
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
        if (((int)(NativeSupport.raw(2167, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 2167, v114);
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

    // native EA: 0x46ef42fc8410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yt.a(arg0);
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

    // native EA: 0x46ef42fc8a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yt.class == 0) {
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
        if (yt.class == 0) {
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
        if (((int)(NativeSupport.raw(2173, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2173, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2174, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2174, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2176, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2176, v79);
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
            super.<init>(v86, yt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42fc9c40  (()V)
    // lift confidence: low
    private static void _89bbab41d807971588273c702a7c950a() {
            long v23;
            long v28;
            long v33;
            long v37;
            int v41;
            long v45;
            long v47;
            long v48;
            long v50;
            int v52;
            int v55;
            long v62;
            long v67;
            long v69;
            long v70;
            long v72;
            long v79;
            long v80;
            long v82;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            int v104;
            int v110;
            int v115;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            int v131;
            int v135;
            long v136;
            int v137;
            long v138;
            int v139;
            long v140;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v153;
            int v163;
            long v164;
            long v166;
            long v169;
            long v170;
            long v172;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            int v191;
            int v194;
            long v204;
            long v211;
            long v217;
            long v219;
            long v226;
            long v235;
            long v242;
            long v244;
            long v250;
            long v252;
            long v256;
            long v260;
            long v264;
            long v269;
            long v270;
            long v272;
            long v274;
            long v281;
            long v286;
            long v294;
            long v296;
            long v302;
            long v304;
            long v309;
            long v310;
            long v313;
            long v315;
            long v317;
            long v324;
            long v329;
            long v337;
            long v339;
            long v343;
            long v345;
            long v350;
            long v351;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v378;
            long v380;
            long v384;
            long v386;
            long v391;
            long v392;
            long v395;
            long v397;
            long v399;
            long v406;
            long v411;
            long v419;
            long v421;
            long v425;
            long v427;
            long v432;
            long v433;
            long v436;
            long v438;
            long v440;
            long v447;
            long v452;
            long v460;
            long v462;
            long v466;
            long v468;
            long v473;
            long v474;
            long v477;
            long v479;
            long v481;
            long v488;
            long v493;
            long v501;
            long v503;
            long v507;
            long v509;
            long v514;
            long v515;
            long v519;
            long v521;
            long v523;
            long v530;
            long v539;
            long v546;
            long v548;
            long v552;
            long v554;
            long v558;
            long v562;
            long v565;
            long v568;
            long v570;
            long v577;
            long v582;
            long v590;
            long v592;
            long v596;
            long v598;
            long v603;
            long v604;
            long v608;
            Object[] v631 = new Object[4];
            Object[] v632 = new Object[4];
            Object[] v633 = new Object[4];
            Object[] v634 = new Object[4];
            Object[] v636 = new Object[2];
            Object[] v638 = new Object[2];
            int v642;
            long v670;
            long v671;
            long v672;
            long v673;
            long v674;
            long v675;
            long v676;
            long v678;
            long v679;
            long v692;
            long v693;
            long v694;
            long v695;
            long v696;
            long v697;
            long v700;

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v694 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v694 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_105:
            // goto LABEL_4;
        }
        v694 = v694.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Qi == 0) {
            // goto LABEL_4;
        }
        v694 = odd.Qi(v694);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        yt.a = v694;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v678 = yt.a ^ 0x2F3D352F3FE8;
        v694 = (int)(((yt.a ^ 0x2F3D352F3FE8) >> 32) >>> 32);
        v694 = 76;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v694 = new Object[(int)v694];
        if (v694 == 0) {
            // goto LABEL_4;
        }
        if (yt.e == 0) {
            // goto LABEL_4;
        }
        yt.e = v694;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v694 = 76;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v694 = new String[(int)v694];
        if (v694 == 0) {
            // goto LABEL_4;
        }
        if (yt.f == 0) {
            // goto LABEL_4;
        }
        yt.f = v694;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.a == 0) {
            // goto LABEL_4;
        }
        yt.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v23 = new HashMap();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        v696.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        super.<init>(v696);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.d == 0) {
            // goto LABEL_4;
        }
        yt.d = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(2183, v670))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v670 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v670);
            v28 = sub_46EF4360ED20(a1, 2183, v47);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v694 = Cipher.getInstance(v28);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v695 = (int)(((int)(v694 >>> 32)) >>> 32);
        v695 = 2;
        if (((int)(NativeSupport.raw(2184, v671))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v671 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v671);
            v33 = sub_46EF4360ED20(a1, 2184, v50);
        }
        v696.m256i_i64[0] = v33;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v696.m256i_i64[0] = SecretKeyFactory.getInstance(v696);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v696.m256i_i32[2] = 8;
        v37 = new byte[8];
        v696.m256i_i64[1] = v37;
        if (v37 == 0) {
            // goto LABEL_4;
        }
        v696.m256i_i64[2] = v37;
        v696.m256i_i32[6] = 0;
        v697 = (int)(SHIBYTE(yt.a));
        if ((v696.m256i_i32[6] >= v37.length) || (v696.m256i_i32[6] < 0)) {
            if (ArrayIndexOutOfBoundsException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        NativeSupport.setByteArrayRegion(v37, v696.m256i_u32[6], 1, v697);
        do {
            v696.m256i_i64[2] = v696.m256i_i64[1];
            v696.m256i_i32[6] = 1;
            v697 = (int)((byte)(((long)(v678 << 8)) >> 56));
            if (v696.m256i_i64[1] == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_105;
            }
            v55 = v696.m256i_i64[1].length;
            if ((v696.m256i_i32[6] >= v55) || (v696.m256i_i32[6] < 0)) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_105;
            }
            NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v697);
            if (0 < 0xFF) {
                v52 = 0 + 1;
            } else {
                v642 = *v696.m256i_i8;
                *v696.m256i_i8 = v642;
            }
            v696.m256i_i32[4] = ++v41;
            v696.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v696.m256i_i64[2] = new DESKeySpec();
        if (v696.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v696.m256i_u64[2]) = *(v696.m256i_u64[1]);
        v696.m256i_i64[1] = v696.m256i_i64[3];
        v696.m256i_i64[2] = v696.m256i_i64[3];
        v696.m256i_i64[3] = v696.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v696.m256i_i64[2] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        super.<init>(v696.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v696.m256i_i64[0] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        v696.m256i_i64[0] = v696.m256i_i64[0].generateSecret(v696.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v62 = new IvParameterSpec();
        v696.m256i_i64[1] = v62;
        if (v62 == 0) {
            // goto LABEL_4;
        }
        v696.m256i_i64[2] = v62;
        v696.m256i_i32[6] = 8;
        v696.m256i_i64[3] = new byte[8];
        if (v696.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v696.m256i_i64[2] == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        super.<init>(v696.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v694 == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_105;
        }
        v694.init(v695);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v694 = 4;
        v67 = new long[4];
        if (v67 == 0) {
            // goto LABEL_4;
        }
        v694 = 0;
        if (((int)(NativeSupport.raw(2187, v672))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v70 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v672 = v70.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = NewGlobalRef(v672);
            v69 = sub_46EF4360ED20(a1, 2187, v72);
        }
        v694 = sub_46EF4360F510(a1, v69);
        v695 = 0;
        v696.m256i_i32[0] = 8;
        // label LABEL_113:
        v692 = v694;
        if (v69 != 0) {
            v694 = v69.substring(v695);
            if (((int)(NativeSupport.raw(2189, v673))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v673 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v673);
                v79 = sub_46EF4360ED20(a1, 2189, v82);
            }
            if (v694 != 0) {
                v694 = v694.getBytes(v79);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v695 = 0;
                v696.m256i_i64[0] = v694;
                v696.m256i_i32[2] = 0;
                if (v694 != 0) {
                    if ((v696.m256i_i32[2] >= v694.length) || (v696.m256i_i32[2] < 0)) {
                        // goto LABEL_696;
                    } else {
                        v86 = GetPrimitiveArrayCritical(v694, 0);
                        v696.m256i_i32[0] = *(v86 + v696.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v694, v86, 2);
                        v696.m256i_i64[0] = ((long)v696.m256i_u32[0]) << 56;
                        v696.m256i_i64[1] = v694;
                        v696.m256i_i32[4] = 1;
                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                            // goto LABEL_696;
                        } else {
                            v88 = GetPrimitiveArrayCritical(v694, 0);
                            v696.m256i_i32[2] = *(v88 + v696.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v694, v88, 2);
                            v696.m256i_i64[2] = 2;
                            v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 48;
                            v696.m256i_i64[1] = v694;
                            if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                // goto LABEL_696;
                            } else {
                                v90 = GetPrimitiveArrayCritical(v694, 0);
                                v696.m256i_i32[2] = *(v90 + v696.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v694, v90, 2);
                                v696.m256i_i64[2] = 3;
                                v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 40;
                                v696.m256i_i64[1] = v694;
                                if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                    // goto LABEL_696;
                                } else {
                                    v92 = GetPrimitiveArrayCritical(v694, 0);
                                    v696.m256i_i32[2] = *(v92 + v696.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v694, v92, 2);
                                    v696.m256i_i64[2] = 4;
                                    v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 32;
                                    v696.m256i_i64[1] = v694;
                                    if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                        // goto LABEL_696;
                                    } else {
                                        v94 = GetPrimitiveArrayCritical(v694, 0);
                                        v696.m256i_i32[2] = *(v94 + v696.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v694, v94, 2);
                                        v696.m256i_i64[2] = 5;
                                        v696.m256i_i64[0] = (int)(v696.m256i_i32[2] << 24);
                                        v696.m256i_i64[1] = v694;
                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                            // goto LABEL_696;
                                        } else {
                                            v96 = GetPrimitiveArrayCritical(v694, 0);
                                            v696.m256i_i32[2] = *(v96 + v696.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v694, v96, 2);
                                            v696.m256i_i64[2] = 6;
                                            v696.m256i_i64[0] = v696.m256i_u8[8] << 16;
                                            v696.m256i_i64[1] = v694;
                                            if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                // goto LABEL_696;
                                            } else {
                                                v98 = GetPrimitiveArrayCritical(v694, 0);
                                                v696.m256i_i32[2] = *(v98 + v696.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v694, v98, 2);
                                                v696.m256i_i64[2] = 7;
                                                v696.m256i_i64[0] = (int)(v696.m256i_i16[4] << 8);
                                                v696.m256i_i64[1] = v694;
                                                if ((v696.m256i_i32[4] < v694.length) && (v696.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v694, 0);
                                                    v696.m256i_i32[2] = *(v100 + v696.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v694, v100, 2);
                                                    v696.m256i_i64[0] = v696.m256i_u8[8];
                                                    v696.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v696.m256i_u64[1]) = *v696.m256i_i8;
                                                    v696.m256i_i64[0] = v696.m256i_i64[2];
                                                    v696.m256i_i32[2] = 8;
                                                    v102 = new byte[8];
                                                    v696.m256i_i64[1] = v102;
                                                    if (v102 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v104 = 0 + 1;
                                                    while (1) {
                                                        v692 = 8;
                                                        v693 = v692;
                                                        v696.m256i_i64[2] = v102;
                                                        v696.m256i_i32[6] = 0;
                                                        v697 = (int)(SHIBYTE(v696.m256i_u64[1]));
                                                        if ((v696.m256i_i32[6] >= v102.length) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v102, v696.m256i_u32[6], 1, v697);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 1;
                                                        v697 = (int)(SBYTE6(v696.m256i_u64[1]));
                                                        v115 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v115) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v697);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 2;
                                                        v697 = (int)(SBYTE5(v696.m256i_u64[1]));
                                                        v117 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v117) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v697);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 3;
                                                        v119 = (int)(v696.m256i_u64[1] >>> 32);
                                                        v119 = SBYTE4(v696.m256i_u64[1]);
                                                        v120 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v120) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v119);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 4;
                                                        v122 = v696.m256i_u64[1] >> 24;
                                                        v122 = SBYTE3(v696.m256i_u64[1]);
                                                        v123 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v123) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v122);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 5;
                                                        v125 = v696.m256i_u64[1] >> 16;
                                                        v125 = SBYTE2(v696.m256i_u64[1]);
                                                        v126 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v126) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v125);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 6;
                                                        v128 = v696.m256i_u64[1] >> 8;
                                                        v128 = SBYTE1(v696.m256i_u64[1]);
                                                        v129 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v129) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v128);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 7;
                                                        v697 = (int)(((int)(v696.m256i_u64[1] >>> 32)) >>> 32);
                                                        v697 = (byte)v696.m256i_u64[1];
                                                        v131 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v131) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v696.m256i_i64[1], v696.m256i_u32[6], 1, v697);
                                                        v696.m256i_i64[1] = v694;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.doFinal == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v696.m256i_i64[1] == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v696.m256i_i64[1] = v696.m256i_i64[1].doFinal(v696.m256i_u64[2]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v696.m256i_i32[4] = 0;
                                                        if (v696.m256i_i64[1] == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v135 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[4] >= v135) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v136 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[2] = *(v136 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v136, 2);
                                                        v696.m256i_i64[1] = ((long)v696.m256i_u32[2]) << 56;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v696.m256i_i32[6] = 1;
                                                        v137 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v137) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v138 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v138 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v138, 2);
                                                        v696.m256i_i64[3] = 2;
                                                        v696.m256i_i64[1] = ((long)v696.m256i_u8[16]) << 48;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v139 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v139) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v140 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v140 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v140, 2);
                                                        v696.m256i_i64[3] = 3;
                                                        v696.m256i_i64[1] = ((long)v696.m256i_u8[16]) << 40;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v141 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v141) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v142 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v142 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v142, 2);
                                                        v696.m256i_i64[3] = 4;
                                                        v696.m256i_i64[1] = ((long)v696.m256i_u8[16]) << 32;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v143 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v143) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v144 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v144 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v144, 2);
                                                        v696.m256i_i64[3] = 5;
                                                        v696.m256i_i64[1] = (int)(v696.m256i_i32[4] << 24);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v145 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v145) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v146 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v146 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v146, 2);
                                                        v696.m256i_i64[3] = 6;
                                                        v696.m256i_i64[1] = v696.m256i_u8[16] << 16;
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v147 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v147) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v148 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v148 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v148, 2);
                                                        v696.m256i_i64[3] = 7;
                                                        v696.m256i_i64[1] = (int)(v696.m256i_i16[8] << 8);
                                                        v696.m256i_i64[2] = v696.m256i_i64[1];
                                                        v149 = v696.m256i_i64[1].length;
                                                        if ((v696.m256i_i32[6] >= v149) || (v696.m256i_i32[6] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v150 = GetPrimitiveArrayCritical(v696.m256i_i64[1], 0);
                                                        v696.m256i_i32[4] = *(v150 + v696.m256i_i32[6]);
                                                        ReleasePrimitiveArrayCritical(v696.m256i_i64[1], v150, 2);
                                                        v696.m256i_i64[3] = 255;
                                                        v696.m256i_i64[1] = v696.m256i_u8[16];
                                                        *(v696.m256i_u64[1]) = *v696.m256i_i8;
                                                        v696.m256i_i64[0] = v696.m256i_i64[2];
                                                        if (0 >= 0xFF) {
                                                        } else {
                                                            v151 = 0 + 1;
                                                        }
                                                        v679 = v151;
                                                        if (v696.m256i_i32[2] != 0) {
                                                            if (v67 == 0) {
                                                                // goto LABEL_299;
                                                            }
                                                            if ((((int)v695) >= v67.length) || (((int)v695) < 0)) {
                                                                // label LABEL_299:
                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_696;
                                                            }
                                                            SetLongArrayRegion(v67, (int)v695, 1, v696.m256i_i64[0]);
                                                            v694 = v692;
                                                            v695 = v693;
                                                            if (((int)v692) < ((int)v693)) {
                                                                if (((int)v679) == 255) {
                                                                } else {
                                                                    v191 = v679 + 1;
                                                                }
                                                                v695 = v692;
                                                                v194 = v692 + 8;
                                                                v696.m256i_i32[0] = v692 + 8;
                                                                // goto LABEL_113;
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(2193, v674))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v164 = NativeSupport.newString(stack);
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v674 = v164.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v166 = NewGlobalRef(v674);
                                                                v153 = sub_46EF4360ED20(a1, 2193, v166);
                                                            }
                                                            v694 = sub_46EF4360F510(a1, v153);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                        } else {
                                                            if (v694 == 0) {
                                                                if (NullPointerException.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_696;
                                                            }
                                                            if ((((int)v153) >= v694.length) || (((int)v153) < 0)) {
                                                                if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_696;
                                                            }
                                                            SetLongArrayRegion(v67, (int)v153, 1, v696.m256i_i64[0]);
                                                            v694 = v692;
                                                            v695 = v693;
                                                            if (((int)v692) >= ((int)v693)) {
                                                                if (yt.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (yt.b == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                yt.b = v67;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v204 = new ConcurrentHashMap();
                                                                if (v204 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v204 != 0) {
                                                                    super.<init>();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (yt.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (yt.c == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    yt.c = v204;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (tS.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v211 = new tS();
                                                                    if (v211 == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v696.m256i_i32[0] = 0;
                                                                    v696.m256i_i32[2] = 0;
                                                                    v696.m256i_i32[4] = 0;
                                                                    v696.m256i_i32[6] = 0;
                                                                    if (self. >= init>) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v211 != 0) {
                                                                        super.<init>(v696);
                                                                        yt.P = v211;
                                                                        v694 = 19369;
                                                                        v696.m256i_i64[0] = v678;
                                                                        v695 = yt.a ^ 0x5900F690E3F31156;
                                                                        if (((int)(NativeSupport.raw(2204, v700))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v219 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v219[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v219[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v219[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v226 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217.findStatic();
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
                                                                            v235 = new Class[2];
                                                                            v235[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v235[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v242 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v244 = new Object[3];
                                                                            v244[0] = v217;
                                                                            v244[1] = "q";
                                                                            v244[2] = v242;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v700 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v700 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v250 = NewGlobalRef(v700);
                                                                            v700 = sub_46EF4360ED20(a1, 2204, v250);
                                                                        }
                                                                        v252 = new Object[2];
                                                                        v256 = Integer.valueOf();
                                                                        v252[0] = v256;
                                                                        v260 = Long.valueOf();
                                                                        v252[1] = v260;
                                                                        v264 = InternalUtil.invokeSpread();
                                                                        v694 = v264.intValue();
                                                                        if (((int)v694) < 0) {
                                                                            sub_46EF43746ED0(stack, (int)v694);
                                                                            if (v631[3] >= 0x10) {
                                                                            }
                                                                            NativeSupport.raw(stack);
                                                                        } else {
                                                                            v269 = env;
                                                                            v270 = NativeSupport.raw(a1, (int)v694, CP.class, 0);
                                                                            if (v270 != 0) {
                                                                                v696.m256i_i32[0] = 0;
                                                                                v696.m256i_i64[1] = 0xC4CFC3A6AB9A9262;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2205, v700))) == 0) {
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
                                                                                    // goto LABEL_4;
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
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v286 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v286[0] = Long.TYPE;
                                                                                    v286[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v296 = new Object[3];
                                                                                    v296[0] = v272;
                                                                                    v296[1] = "o";
                                                                                    v296[2] = v294;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v302 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2205, v302);
                                                                                }
                                                                                v304 = new Object[2];
                                                                                v309 = Long.valueOf();
                                                                                v304[0] = v309;
                                                                                v310 = Long.valueOf();
                                                                                v304[1] = v310;
                                                                                v313 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v313;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 1;
                                                                                v696.m256i_i64[1] = 0xC4D17E911DB5A12B;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2207, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v315 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v317 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v317[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v317[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v317[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v324 = MethodType.methodType();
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
                                                                                    v692 = v315.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v329 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v329[0] = Long.TYPE;
                                                                                    v329[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v337 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v339 = new Object[3];
                                                                                    v339[0] = v315;
                                                                                    v339[1] = "o";
                                                                                    v339[2] = v337;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v343 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2207, v343);
                                                                                }
                                                                                v345 = new Object[2];
                                                                                v350 = Long.valueOf();
                                                                                v345[0] = v350;
                                                                                v351 = Long.valueOf();
                                                                                v345[1] = v351;
                                                                                v354 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v354;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 2;
                                                                                v696.m256i_i64[1] = 0xC4CC6600DE15E395;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2209, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v356 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v358 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v358[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v358[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v358[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v365 = MethodType.methodType();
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
                                                                                    v692 = v356.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v370 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v370[0] = Long.TYPE;
                                                                                    v370[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v378 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v380 = new Object[3];
                                                                                    v380[0] = v356;
                                                                                    v380[1] = "o";
                                                                                    v380[2] = v378;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v384 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2209, v384);
                                                                                }
                                                                                v386 = new Object[2];
                                                                                v391 = Long.valueOf();
                                                                                v386[0] = v391;
                                                                                v392 = Long.valueOf();
                                                                                v386[1] = v392;
                                                                                v395 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v395;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 3;
                                                                                v696.m256i_i64[1] = 0xC4CC131F23A4F8A9;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2210, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v397 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v399 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v399[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v399[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v399[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v406 = MethodType.methodType();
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
                                                                                    v692 = v397.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v411 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v411[0] = Long.TYPE;
                                                                                    v411[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v419 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v421 = new Object[3];
                                                                                    v421[0] = v397;
                                                                                    v421[1] = "o";
                                                                                    v421[2] = v419;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v425 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2210, v425);
                                                                                }
                                                                                v427 = new Object[2];
                                                                                v432 = Long.valueOf();
                                                                                v427[0] = v432;
                                                                                v433 = Long.valueOf();
                                                                                v427[1] = v433;
                                                                                v436 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v436;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 4;
                                                                                v696.m256i_i64[1] = 0xC4CD2F252B0BB303;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2212, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v438 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v440[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v447 = MethodType.methodType();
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
                                                                                    v692 = v438.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v452 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v452[0] = Long.TYPE;
                                                                                    v452[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v460 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v462 = new Object[3];
                                                                                    v462[0] = v438;
                                                                                    v462[1] = "o";
                                                                                    v462[2] = v460;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v466 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2212, v466);
                                                                                }
                                                                                v468 = new Object[2];
                                                                                v473 = Long.valueOf();
                                                                                v468[0] = v473;
                                                                                v474 = Long.valueOf();
                                                                                v468[1] = v474;
                                                                                v477 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v477;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 5;
                                                                                v696.m256i_i64[1] = 0xC4CA87DA9CA11904;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2215, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v479 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v481 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v481[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v481[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v481[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v488 = MethodType.methodType();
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
                                                                                    v692 = v479.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v493 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v493[0] = Long.TYPE;
                                                                                    v493[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v501 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v503 = new Object[3];
                                                                                    v503[0] = v479;
                                                                                    v503[1] = "o";
                                                                                    v503[2] = v501;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v507 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2215, v507);
                                                                                }
                                                                                v509 = new Object[2];
                                                                                v514 = Long.valueOf();
                                                                                v509[0] = v514;
                                                                                v515 = Long.valueOf();
                                                                                v509[1] = v515;
                                                                                v519 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v519;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                v696.m256i_i32[0] = 16589;
                                                                                v696.m256i_i64[2] = v678;
                                                                                v696.m256i_i64[1] = yt.a ^ 0x44FA97B3E5801A30;
                                                                                if (((int)(NativeSupport.raw(2217, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v521 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v523 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v523[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v523[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v523[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v530 = MethodType.methodType();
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
                                                                                    v676 = v521.findStatic();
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
                                                                                    v539 = new Class[2];
                                                                                    v539[0] = Integer.TYPE;
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v539[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v546 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v548 = new Object[3];
                                                                                    v548[0] = v521;
                                                                                    v548[1] = "q";
                                                                                    v548[2] = v546;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v552 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2217, v552);
                                                                                }
                                                                                v554 = new Object[2];
                                                                                v558 = Integer.valueOf();
                                                                                v554[0] = v558;
                                                                                v562 = Long.valueOf();
                                                                                v554[1] = v562;
                                                                                v565 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i32[0] = v565.intValue();
                                                                                v696.m256i_i64[1] = 0xC4C9CDD053E47D39;
                                                                                v696.m256i_i64[2] = v678;
                                                                                if (((int)(NativeSupport.raw(2219, v700))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v568 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v570 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v570[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v570[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v570[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v577 = MethodType.methodType();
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
                                                                                    v678 = v568.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v582 = new Class[2];
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v582[0] = Long.TYPE;
                                                                                    v582[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v590 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v592 = new Object[3];
                                                                                    v592[0] = v568;
                                                                                    v592[1] = "o";
                                                                                    v592[2] = v590;
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v700 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v596 = NewGlobalRef(v700);
                                                                                    v700 = sub_46EF4360ED20(a1, 2219, v596);
                                                                                }
                                                                                v598 = new Object[2];
                                                                                v603 = Long.valueOf();
                                                                                v598[0] = v603;
                                                                                v604 = Long.valueOf();
                                                                                v598[1] = v604;
                                                                                v608 = InternalUtil.invokeSpread();
                                                                                v696.m256i_i64[1] = v608;
                                                                                v270[v696.m256i_u32[0]] = v696.m256i_i64[1];
                                                                                yt.j = v270;
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                }
                                                                // label LABEL_696:
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)v679) == 255) {
                                                            } else {
                                                                v163 = v679 + 1;
                                                            }
                                                        }
                                                        v679 = v163;
                                                        v692 = InternalUtil.class;
                                                        v695 = v692;
                                                        v110 = v692 + 8;
                                                        v696.m256i_i32[0] = v110;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v153 == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v694 = v153.substring(v695);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(2195, v675))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v170 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v675 = v170.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v172 = NewGlobalRef(v675);
                                                            v169 = sub_46EF4360ED20(a1, 2195, v172);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v694 == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v694 = v694.getBytes(v169);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v695 = v104;
                                                        v696.m256i_i64[0] = v694;
                                                        v696.m256i_i32[2] = 0;
                                                        if (v694 == 0) {
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        if ((v696.m256i_i32[2] >= v694.length) || (v696.m256i_i32[2] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v175 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[0] = *(v175 + v696.m256i_i32[2]);
                                                        ReleasePrimitiveArrayCritical(v694, v175, 2);
                                                        v696.m256i_i64[0] = ((long)v696.m256i_u32[0]) << 56;
                                                        v696.m256i_i64[1] = v694;
                                                        v696.m256i_i32[4] = 1;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v177 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v177 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v177, 2);
                                                        v696.m256i_i64[2] = 2;
                                                        v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 48;
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v179 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v179 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v179, 2);
                                                        v696.m256i_i64[2] = 3;
                                                        v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 40;
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v181 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v181 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v181, 2);
                                                        v696.m256i_i64[2] = 4;
                                                        v696.m256i_i64[0] = ((long)v696.m256i_u8[8]) << 32;
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v183 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v183 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v183, 2);
                                                        v696.m256i_i64[2] = 5;
                                                        v696.m256i_i64[0] = (int)(v696.m256i_i32[2] << 24);
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v185 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v185 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v185, 2);
                                                        v696.m256i_i64[2] = 6;
                                                        v696.m256i_i64[0] = v696.m256i_u8[8] << 16;
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v187 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v187 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v187, 2);
                                                        v696.m256i_i64[2] = 7;
                                                        v696.m256i_i64[0] = (int)(v696.m256i_i16[4] << 8);
                                                        v696.m256i_i64[1] = v694;
                                                        if ((v696.m256i_i32[4] >= v694.length) || (v696.m256i_i32[4] < 0)) {
                                                            if (ArrayIndexOutOfBoundsException.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_696;
                                                        }
                                                        v189 = GetPrimitiveArrayCritical(v694, 0);
                                                        v696.m256i_i32[2] = *(v189 + v696.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v694, v189, 2);
                                                        *v696.m256i_i8 = v696.m256i_u8[8] | ((int)v696.m256i_u64[0]);
                                                        *(v696.m256i_u64[1]) = *v696.m256i_i8;
                                                        v696.m256i_i64[0] = v696.m256i_i64[2];
                                                        v696.m256i_i32[2] = 8;
                                                        v696.m256i_i64[1] = new byte[8];
                                                        v104 = v104 + 1;
                                                        if (v696.m256i_i64[1] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                                // goto LABEL_696;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // goto LABEL_696;
                }
            } else {
                // goto LABEL_696;
            }
        } else {
            // goto LABEL_696;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
