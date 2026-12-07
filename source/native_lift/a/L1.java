package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/L1
public class L1 {

    private CEp o; // La/CEp;
    private Ga t; // La/Ga;
    private Wd B; // La/Wd;
    private ArrayDeque r; // Ljava/util/ArrayDeque;
    private ArrayDeque g; // Ljava/util/ArrayDeque;
    private Object J; // Ljava/lang/Object;
    private static int[] M; // [I
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public L1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bd11a80  ((La/YF;)V)
    // lift confidence: low
    public void h(YF arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v41;
            long v49;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v90;
            long v95;
            long v101;
            long v107;
            long v110;
            long v112;
            long v116;
            long v121;
            long v122;
            long v123;
            long v125;
            long v127;
            long v132;
            long v133;
            long v137;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v170;
            long v179;
            long v180;
            long v186;
            long v187;
            long v189;
            long v191;
            long v195;
            long v198;
            long v200;
            long v201;
            long v208;
            long v210;
            long v216;
            long v218;
            long v223;
            long v226;
            long v228;
            long v234;
            long v236;
            long v242;
            long v243;
            long v247;
            long v250;
            long v252;
            long v259;
            long v267;
            long v273;
            long v276;
            long v278;
            long v284;
            long v286;
            long v292;
            long v293;
            long v298;
            long v299;
            long v301;
            long v302;
            long v304;
            long v306;
            long v307;
            long v311;
            long v317;
            long v318;
            long v323;
            long v324;
            long v326;
            long v328;
            long v333;
            long v334;
            long v338;
            long v341;
            long v343;
            long v350;
            long v355;
            long v364;
            long v366;
            long v372;
            long v376;
            long v379;
            long v380;
            long v387;
            long v389;
            long v395;
            long v397;
            long v398;
            long v403;
            long v406;
            long v408;
            long v414;
            long v415;
            long v418;
            long v420;
            long v427;
            long v432;
            long v441;
            long v443;
            long v450;
            long v451;
            long v458;
            long v460;
            long v466;
            long v468;
            long v473;
            long v478;
            long v481;
            long v483;
            long v489;
            long v494;
            long v496;
            long v503;
            long v508;
            long v517;
            long v519;
            long v526;
            long v538;
            long v539;
            long v541;
            long v542;

        v10 = L1.a ^ 0x2199D1F01CAD;
        if (((int)(NativeSupport.raw(78535, v538))) == 0) {
            v52 = Object.lookup();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v541 = v52.findStatic();
            return;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00ed";
            v77[2] = v75;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 78535, v83);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78536, v538))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v95 = MethodType.methodType();
            v542 = v85.findStatic();
            return;
            v101 = new Class[2];
            v107 = GetStaticObjectField(Long.class);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v85;
            v112[1] = "\u00ed";
            v112[2] = v110;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 78536, v116);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v41 = Long.valueOf(L1.a ^ 0x51E19F663056);
        // [invalid target] L1.a ^ 0x51E19F663056[0] = /*value unresolved*/ null;
        if (v34 == 0) {
            // goto LABEL_306;
        }
        v34[0] = /*value unresolved*/ null;
        if (self.r == 0) {
            // label LABEL_306:
            // goto LABEL_307;
        }
        self.r[0] = /*value unresolved*/ null;
        v49 = L1.R(self.r);
        if (v22 == 0) {
            // goto LABEL_160;
        }
        if (v49 != 0) {
            // goto LABEL_161;
        }
        if (CEb.class == 0) {
            // goto LABEL_104;
        }
        if (CEb.class == 0) {
            // goto LABEL_104;
        }
        v121 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (dh.class == 0) {
            // goto LABEL_104;
        }
        if (self.w == 0) {
            // goto LABEL_104;
        }
        if (v34 != 0) {
            v539 = v34.w(self, NativeSupport.raw(a1, CEb.class, CEb.W));
            if (((int)v539) != 0) {
                if (v34 != 0) {
                    v34.y(self, CEb.W);
                    // label LABEL_161:
                    if (((int)(NativeSupport.raw(78542, v538))) != 0) {
                        // goto LABEL_162;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_271;
                    }
                    if (lookup == 0) {
                        // goto LABEL_271;
                    }
                    v301 = Object.lookup();
                    // goto LABEL_271;
                    v379 = env;
                    if (Class.class == 0) {
                        // goto LABEL_402;
                    }
                    v380 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v379 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_402;
                    }
                    NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
                    v379 = env;
                    if (String.class == 0) {
                        // goto LABEL_402;
                    }
                    NativeSupport.raw(a1, v380, 1, String.class);
                    v379 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_402;
                    }
                    NativeSupport.raw(a1, v380, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_271;
                    }
                    v387 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    // goto LABEL_271;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_271;
                    }
                    v389 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "a");
                        v301.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_271;
                        }
                        v395 = env;
                        v541 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v379 = env;
                        // label LABEL_402:
                        v302 = NativeSupport.raw(a1);
                        // goto LABEL_272;
                        NativeSupport.raw(a1, v397, 0, v398);
                        if (Long.class == 0) {
                            // goto LABEL_271;
                        }
                        v395 = env;
                        v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v397[1] = v403;
                        v397[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_271;
                        }
                        v406 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v379 = env;
                        v408 = NativeSupport.raw(a1, 3, Object.class, 0, v397, v387);
                        v408[0] = v301;
                        v408[1] = "\u00cf";
                        v408[2] = v406;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_271;
                        }
                        v538 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_271;
                        }
                        v538 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v414 = NewGlobalRef(v538);
                        v538 = sub_46EF4360ED20(a1, 78542, v414);
                        // label LABEL_162:
                        v179 = env;
                        if (Object.class == 0) {
                            v304 = NativeSupport.raw(a1);
                            // goto LABEL_293;
                        }
                        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v526);
                        v180[0] = arg0;
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_275;
                        }
                        v186 = Long.valueOf();
                        v180[1] = v186;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v187 = Long.valueOf();
                        v180[2] = v187;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        // label LABEL_275:
                        v304 = NativeSupport.exceptionOccurred();
                        // label LABEL_293:
                        v326 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_442;
                        }
                        if ((NativeSupport.raw(a1, v304, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_443;
                        }
                        // label LABEL_295:
                        if (((int)(NativeSupport.raw(78543, v538))) == 0) {
                            v341 = Object.lookup();
                            return;
                            v343 = new Class[3];
                            v343[0] = MethodHandles.Lookup.class;
                            v343[1] = String.class;
                            v343[2] = MethodType.class;
                            v350 = MethodType.methodType();
                            return;
                            v341.findStatic();
                            return;
                            v355 = new Class[3];
                            v355[0] = Object.class;
                            v355[1] = Long.TYPE;
                            v355[2] = Long.TYPE;
                            v364 = MethodType.methodType();
                            v366 = new Object[3];
                            v366[0] = v341;
                            v366[1] = "\u00ed";
                            v366[2] = v364;
                            v538 = InternalUtil.invokeMethodHandle();
                            v538 = InternalUtil.spreadOf();
                            v372 = NewGlobalRef(v538);
                            // goto LABEL_481;
                        }
                        // label LABEL_296:
                        v328 = new Object[3];
                        v328[0] = v304;
                        v333 = Long.valueOf();
                        v328[1] = v333;
                        v334 = Long.valueOf();
                        v328[2] = v334;
                        v338 = InternalUtil.invokeSpread();
                        if (v338 == 0) {
                            // goto LABEL_306;
                        }
                        // label LABEL_118:
                        Throw();
                        return;
                        v191 = v189.method();
                        if (((int)((int)(v191.booleanValue()))) == 0) {
                        }
                        if (v338 != 0) {
                            // goto LABEL_180;
                        }
                        v195 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        // label LABEL_180:
                        if (L1.class == 0) {
                            // goto LABEL_447;
                        }
                        if (self.J == 0) {
                            // goto LABEL_447;
                        }
                        v338.J = self;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (((int)(NativeSupport.raw(78544, v538))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_447;
                            }
                            if (lookup == 0) {
                                // goto LABEL_447;
                            }
                            v198 = Object.lookup();
                            // goto LABEL_447;
                            v200 = env;
                            if (Class.class == 0) {
                                // goto LABEL_438;
                            }
                            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v200 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_438;
                            }
                            NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
                            v200 = env;
                            if (String.class == 0) {
                                // goto LABEL_438;
                            }
                            NativeSupport.raw(a1, v201, 1, String.class);
                            v200 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_438;
                            }
                            NativeSupport.raw(a1, v201, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_447;
                            }
                            v208 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_447;
                            }
                            // goto LABEL_447;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_447;
                            }
                            v210 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_444;
                            }
                            NativeSupport.raw(a1, "a");
                            v198.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_447;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_447;
                            }
                            v216 = env;
                            if (Boolean.TYPE == 0) {
                                // goto LABEL_445;
                            }
                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v200 = env;
                            if (Class.class == 0) {
                                // goto LABEL_438;
                            }
                            v218 = NativeSupport.raw(a1, 2, Class.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_447;
                            }
                            v216 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_445;
                            }
                            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v218[0] = v223;
                            v218[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_447;
                            }
                            v226 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_447;
                            }
                            v200 = env;
                            if (Object.class == 0) {
                                // goto LABEL_438;
                            }
                            v228 = NativeSupport.raw(a1, 3, Object.class, 0, v218, v208);
                            v228[0] = v198;
                            v228[1] = "\u00ed";
                            v228[2] = v226;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_447;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_447;
                            }
                            v538 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_447;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_447;
                            }
                            v538 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_447;
                            }
                            v234 = NewGlobalRef(v538);
                            v538 = sub_46EF4360ED20(a1, 78544, v234);
                        }
                        v200 = env;
                        if (Object.class == 0) {
                            // goto LABEL_438;
                        }
                        v236 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_447;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_447;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_447;
                        }
                        v242 = Long.valueOf();
                        v236[0] = v242;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        v243 = Long.valueOf();
                        v236[1] = v243;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_447;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_447;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_447;
                        }
                        v247 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_447;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_447;
                        }
                        v539 = (int)(v247.booleanValue());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (((int)v539) != 0) {
                            return;
                        }
                        v539 = 2;
                        v539 = new int[2];
                        if (v539 == 0) {
                            // goto LABEL_447;
                        }
                        if (((int)(NativeSupport.raw(78545, v538))) != 0) {
                            // goto LABEL_257;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_447;
                        }
                        if (lookup == 0) {
                            // goto LABEL_447;
                        }
                        v250 = Object.lookup();
                        // goto LABEL_447;
                        v200 = env;
                        if (Class.class == 0) {
                            // goto LABEL_438;
                        }
                        v252 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v200 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_438;
                        }
                        NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
                        v200 = env;
                        if (String.class == 0) {
                            // goto LABEL_438;
                        }
                        NativeSupport.raw(a1, v252, 1, String.class);
                        v200 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_438;
                        }
                        NativeSupport.raw(a1, v252, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_447;
                        }
                        v259 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        // goto LABEL_447;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_447;
                        }
                        v210 = env;
                        NativeSupport.raw(a1, "a");
                        v250.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_447;
                        }
                        v216 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v200 = env;
                        if (Class.class == 0) {
                            // goto LABEL_438;
                        }
                        v267 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v200 = env;
                        if (Object.class == 0) {
                            // goto LABEL_438;
                        }
                        NativeSupport.raw(a1, v267, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_447;
                        }
                        v216 = env;
                        v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v267[1] = v273;
                        v267[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_447;
                        }
                        v276 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        v200 = env;
                        if (Object.class == 0) {
                            // goto LABEL_438;
                        }
                        v278 = NativeSupport.raw(a1, 3, Object.class, 0, v267, v259);
                        v278[0] = v250;
                        v278[1] = "\u00ed";
                        v278[2] = v276;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_447;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_447;
                        }
                        v538 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_447;
                        }
                        v538 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        v284 = NewGlobalRef(v538);
                        v538 = sub_46EF4360ED20(a1, 78545, v284);
                        // label LABEL_257:
                        v200 = env;
                        v286 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v286[0] = v539;
                        v292 = Long.valueOf();
                        v286[1] = v292;
                        v293 = Long.valueOf();
                        v286[2] = v293;
                        InternalUtil.invokeSpread();
                        v298 = env;
                        if (NativeSupport.hasException()) {
                            v299 = NativeSupport.raw(a1);
                            // label LABEL_448:
                            v125 = env;
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_449;
                            }
                            if ((NativeSupport.raw(a1, v299, IllegalArgumentException.class)) == 0) {
                                // goto LABEL_443;
                            }
                            // label LABEL_452:
                            if (((int)(NativeSupport.raw(78546, v538))) == 0) {
                                v494 = Object.lookup();
                                return;
                                v496 = new Class[3];
                                v496[0] = MethodHandles.Lookup.class;
                                v496[1] = String.class;
                                v496[2] = MethodType.class;
                                v503 = MethodType.methodType();
                                return;
                                v494.findStatic();
                                return;
                                v508 = new Class[3];
                                v508[0] = Object.class;
                                v508[1] = Long.TYPE;
                                v508[2] = Long.TYPE;
                                v517 = MethodType.methodType();
                                v519 = new Object[3];
                                v519[0] = v494;
                                v519[1] = "\u00ed";
                                v519[2] = v517;
                                v538 = InternalUtil.invokeMethodHandle();
                                v538 = InternalUtil.spreadOf();
                                v372 = NewGlobalRef(v538);
                                // label LABEL_481:
                                v538 = sub_46EF4360ED20(a1, 78546, v372);
                                // goto LABEL_296;
                            }
                            // goto LABEL_296;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            return;
                        }
                        // label LABEL_447:
                        v299 = NativeSupport.exceptionOccurred();
                        // goto LABEL_448;
                        // label LABEL_438:
                        v299 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                        // label LABEL_445:
                        v299 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                        // label LABEL_444:
                        v299 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                        v123 = NativeSupport.raw(a1);
                        v326 = env;
                        if ((NativeSupport.raw(a1, v123, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_452;
                        }
                        // label LABEL_443:
                        Throw(v123);
                        return;
                        // label LABEL_442:
                        NativeSupport.raw(a1);
                        // goto LABEL_443;
                        // goto LABEL_271;
                        // goto LABEL_275;
                        // label LABEL_271:
                        v302 = NativeSupport.exceptionOccurred();
                        // goto LABEL_272;
                        // goto LABEL_402;
                        v302 = NativeSupport.raw(a1);
                    } else {
                        v302 = NativeSupport.raw(a1);
                    }
                    // label LABEL_272:
                    v125 = env;
                    if ((NativeSupport.raw(a1, v302, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_443;
                    }
                    // goto LABEL_295;
                    // label LABEL_449:
                    NativeSupport.raw(a1);
                    // goto LABEL_443;
                }
                // label LABEL_436:
                // label LABEL_307:
                return;
            }
            // label LABEL_160:
            if (v49 != 0) {
                // goto LABEL_161;
            }
            if (((int)(NativeSupport.raw(78540, v538))) != 0) {
                // goto LABEL_277;
            }
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            if (lookup == 0) {
                // goto LABEL_339;
            }
            v376 = Object.lookup();
            // goto LABEL_339;
            v450 = env;
            v451 = NativeSupport.raw(a1, 3, Class.class, 0);
            v450 = env;
            NativeSupport.raw(a1, v451, 0, MethodHandles.Lookup.class);
            v450 = env;
            NativeSupport.raw(a1, v451, 1, String.class);
            v450 = env;
            NativeSupport.raw(a1, v451, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_339;
            }
            v458 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            // goto LABEL_339;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            v460 = env;
            if (self.findStatic == 0) {
                v324 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, "a");
            v541 = v376.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (Void.class == 0) {
                // goto LABEL_339;
            }
            v466 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_486;
            }
            v542 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v450 = env;
            if (Class.class == 0) {
                // goto LABEL_431;
            }
            v468 = NativeSupport.raw(a1, 4, Class.class, 0);
            v450 = env;
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v468, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_339;
            }
            v466 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_486;
            }
            v473 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v468[1] = v473;
            if (Long.class == 0) {
                // goto LABEL_339;
            }
            v466 = env;
            if (Long.TYPE == 0) {
                // label LABEL_486:
                v324 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v478 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v468[2] = v478;
            v468[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            v481 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v450 = env;
            v483 = NativeSupport.raw(a1, 3, Object.class, 0, v468, v458);
            v483[0] = v376;
            v483[1] = "\u00cf";
            v483[2] = v481;
            if (InternalUtil.class == 0) {
                // goto LABEL_339;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_339;
            }
            v538 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_339;
            }
            v538 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v489 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 78540, v489);
            // label LABEL_277:
            v306 = env;
            if (Object.class != 0) {
                v307 = NativeSupport.raw(a1, 4, Object.class, 0);
                v307[0] = arg0;
                v311 = Boolean.valueOf();
                v307[1] = v311;
                if (NativeSupport.hasException()) {
                    // goto LABEL_339;
                }
                v317 = Long.valueOf();
                v307[2] = v317;
                if (NativeSupport.hasException()) {
                    // goto LABEL_339;
                }
                v318 = Long.valueOf();
                v307[3] = v318;
                if (NativeSupport.hasException()) {
                    // goto LABEL_339;
                }
                InternalUtil.invokeSpread();
                v323 = env;
                if (NativeSupport.hasException()) {
                    v324 = NativeSupport.raw(a1);
                    // label LABEL_340:
                    v125 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_449;
                    }
                    if ((NativeSupport.raw(a1, v324, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_443;
                    }
                    // label LABEL_373:
                    if (((int)(NativeSupport.raw(78541, v538))) == 0) {
                        v418 = Object.lookup();
                        return;
                        v420 = new Class[3];
                        v420[0] = MethodHandles.Lookup.class;
                        v420[1] = String.class;
                        v420[2] = MethodType.class;
                        v427 = MethodType.methodType();
                        return;
                        v418.findStatic();
                        return;
                        v432 = new Class[3];
                        v432[0] = Object.class;
                        v432[1] = Long.TYPE;
                        v432[2] = Long.TYPE;
                        v441 = MethodType.methodType();
                        v443 = new Object[3];
                        v443[0] = v418;
                        v443[1] = "\u00ed";
                        v443[2] = v441;
                        v538 = InternalUtil.invokeMethodHandle();
                        v538 = InternalUtil.spreadOf();
                        v372 = NewGlobalRef(v538);
                        // goto LABEL_481;
                    }
                    // goto LABEL_296;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_161;
                }
                // label LABEL_339:
                v324 = NativeSupport.exceptionOccurred();
                // goto LABEL_340;
                v415 = NativeSupport.exceptionOccurred();
            } else {
                v415 = NativeSupport.raw(a1);
            }
            v326 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_442;
            }
            if ((NativeSupport.raw(a1, v415, IllegalArgumentException.class)) == 0) {
                // goto LABEL_443;
            }
            // goto LABEL_373;
            // label LABEL_431:
            v324 = NativeSupport.raw(a1);
            // goto LABEL_340;
            // goto LABEL_104;
        }
        v121 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_104:
        v122 = NativeSupport.exceptionOccurred();
        // label LABEL_105:
        v125 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_449;
        }
        if ((NativeSupport.raw(a1, v122, IllegalArgumentException.class)) == 0) {
            // goto LABEL_443;
        }
        if (((int)(NativeSupport.raw(78539, v538))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            return;
            v139.findStatic();
            return;
            v153 = new Class[3];
            v153[0] = Object.class;
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v139;
            v164[1] = "\u00ed";
            v164[2] = v162;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 78539, v170);
        }
        v127 = new Object[3];
        v127[0] = v122;
        v132 = Long.valueOf();
        v127[1] = v132;
        v133 = Long.valueOf();
        v127[2] = v133;
        v137 = InternalUtil.invokeSpread();
        if (v137 != 0) {
            // goto LABEL_118;
        }
        // goto LABEL_436;
        v122 = NativeSupport.raw(a1);
        // goto LABEL_105;
    }

    // native EA: 0x46ef3bd17dc0  ((La/Yy;)V)
    // lift confidence: low
    public void k(Yy arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            long v41;
            long v42;
            long v43;
            long v44;
            long v53;
            long v54;
            long v56;
            long v58;
            long v60;
            long v63;
            long v69;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v96;
            long v101;
            long v107;
            long v113;
            long v116;
            long v118;
            long v122;
            long v124;
            long v126;
            long v129;
            long v131;
            long v136;
            long v137;
            long v141;
            long v142;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            boolean v181;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v200;
            long v203;
            long v206;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v221;
            long v223;
            long v230;
            long v232;
            long v238;
            long v239;
            long v244;
            long v246;
            long v249;
            long v251;
            long v257;
            long v260;
            long v261;
            long v267;
            long v268;
            long v272;
            long v274;
            long v275;
            byte v277;
            long v278;
            long v281;
            long v282;
            long v289;
            long v291;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v310;
            long v316;
            long v318;
            long v319;
            long v323;
            long v329;
            long v330;
            long v335;
            long v336;
            long v338;
            long v340;
            long v346;
            long v348;
            long v355;
            long v357;
            long v363;
            long v366;
            long v368;
            long v374;
            long v377;
            long v379;
            long v380;
            long v387;
            long v389;
            long v395;
            long v397;
            long v402;
            long v407;
            long v410;
            long v412;
            long v418;
            long v420;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v457;
            long v462;
            long v463;
            long v467;
            long v469;
            long v472;
            long v474;
            long v477;
            long v479;
            long v481;
            long v483;
            long v486;
            long v488;
            long v495;
            long v500;
            long v509;
            long v511;
            long v517;
            long v522;
            long v524;
            long v531;
            Object[] v532 = new Object[6];
            long v533;
            long v534;

        v10 = L1.a ^ 0x3B589216F8A6;
        if (((int)(NativeSupport.raw(78547, v531))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v69 = MethodType.methodType();
            v533 = v58.findStatic();
            return;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00ed";
            v83[2] = v81;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 78547, v89);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78548, v531))) == 0) {
            v91 = Object.lookup();
            return;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v101 = MethodType.methodType();
            v534 = v91.findStatic();
            return;
            v107 = new Class[2];
            v113 = GetStaticObjectField(Long.class);
            v107[0] = v113;
            v107[1] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v91;
            v118[1] = "\u00ed";
            v118[2] = v116;
            v531 = InternalUtil.invokeMethodHandle();
            v531 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v531);
            v531 = sub_46EF4360ED20(a1, 78548, v122);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (self == 0) {
            v124 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
        }
        if (L1.class == 0) {
            // goto LABEL_112;
        }
        if (self.g == 0) {
            // goto LABEL_112;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        // label LABEL_112:
        v126 = NativeSupport.exceptionOccurred();
        // goto LABEL_114;
        v41 = env;
        if (L1.valueOf == 0) {
            // label LABEL_109:
            v126 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v42 = NativeSupport.raw(a1, v39, L1.valueOf, stack+4);
        // [invalid target] new Object[(int)3][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v43 = *((v22) + 1);
        v44 = *((v22) + 1);
        if ((*((v22) + 1)) != 0) {
            v44[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (self.g != 0) {
                self.g[0] = /*value unresolved*/ null;
                v41 = env;
                if ((NativeSupport.raw(a1, L1.class, L1.R, stack)) != 0) {
                    return;
                }
                v53 = env;
                if (CEb.W == 0) {
                    // goto LABEL_212;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_49;
                }
                if (dh.class == 0) {
                    // goto LABEL_191;
                }
                if (self.w == 0) {
                    // goto LABEL_191;
                }
                if ((*((v22) + 1)) != 0) {
                    if (NativeSupport.hasException()) {
                        // label LABEL_49:
                        v54 = NativeSupport.exceptionOccurred();
                        v56 = env;
                        if ((NativeSupport.raw(a1, v54, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_345;
                        }
                        // goto LABEL_194;
                        // goto LABEL_344;
                    }
                    if (((long)v22) == 0) {
                        // label LABEL_179:
                        if (((int)(*((v22) + 1).w(self, NativeSupport.raw(a1, CEb.class, CEb.W)))) != 0) {
                            return;
                        }
                        if (CEb.class == 0) {
                            // goto LABEL_385;
                        }
                        if (CEb.class == 0) {
                            // goto LABEL_385;
                        }
                        v200 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_385;
                        }
                        if (dh.class == 0) {
                            // goto LABEL_385;
                        }
                        if (self.y == 0) {
                            // goto LABEL_385;
                        }
                        if ((*((v22) + 1)) != 0) {
                            *((v22) + 1).y(self, NativeSupport.raw(a1, CEb.class, CEb.W));
                            return;
                            // goto LABEL_385;
                        }
                        v200 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_385:
                        v420 = NativeSupport.exceptionOccurred();
                        // label LABEL_386:
                        v129 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_429;
                        }
                        if ((NativeSupport.raw(a1, v420, IllegalArgumentException.class)) != 0) {
                            if (((int)(NativeSupport.raw(78555, v531))) == 0) {
                                v424 = Object.lookup();
                                return;
                                v426 = new Class[3];
                                v426[0] = MethodHandles.Lookup.class;
                                v426[1] = String.class;
                                v426[2] = MethodType.class;
                                v433 = MethodType.methodType();
                                return;
                                v424.findStatic();
                                return;
                                v438 = new Class[3];
                                v438[0] = Object.class;
                                v438[1] = Long.TYPE;
                                v438[2] = Long.TYPE;
                                v447 = MethodType.methodType();
                                v449 = new Object[3];
                                v449[0] = v424;
                                v449[1] = "\u00ed";
                                v449[2] = v447;
                                v531 = InternalUtil.invokeMethodHandle();
                                v531 = InternalUtil.spreadOf();
                                v455 = NewGlobalRef(v531);
                                v531 = sub_46EF4360ED20(a1, 78555, v455);
                            }
                            v457 = new Object[3];
                            v457[0] = v420;
                            v462 = Long.valueOf();
                            v457[1] = v462;
                            v463 = Long.valueOf();
                            v457[2] = v463;
                            v467 = InternalUtil.invokeSpread();
                            if (v467 != 0) {
                                // goto LABEL_127;
                            }
                            // goto LABEL_158;
                        }
                        // goto LABEL_430;
                        v420 = NativeSupport.raw(a1);
                        // goto LABEL_386;
                    }
                    v181 = ((int)v467) == 0;
                    if (!v181) {
                        if (((int)(NativeSupport.raw(78553, v531))) != 0) {
                            // goto LABEL_166;
                        }
                        // label LABEL_339:
                        v374 = NativeSupport.exceptionOccurred();
                        // goto LABEL_341;
                        v183 = env;
                        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v183 = env;
                        NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
                        v183 = env;
                        NativeSupport.raw(a1, v340, 1, String.class);
                        v183 = env;
                        NativeSupport.raw(a1, v340, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_339;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_339;
                        }
                        // goto LABEL_339;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_339;
                        }
                        v348 = env;
                        if (self.findStatic != 0) {
                            NativeSupport.raw(a1, "a");
                            v533 = v338.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_339;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_339;
                            }
                            v355 = env;
                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v183 = env;
                            if (Class.class == 0) {
                                // goto LABEL_340;
                            }
                            v357 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v183 = env;
                            if (Object.class == 0) {
                                // goto LABEL_340;
                            }
                            NativeSupport.raw(a1, v357, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_339;
                            }
                            v355 = env;
                            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v357[1] = v363;
                            v357[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_339;
                            }
                            v366 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_339;
                            }
                            v183 = env;
                            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v346);
                            v368[0] = v338;
                            v368[1] = "\u00cf";
                            v368[2] = v366;
                            v531 = InternalUtil.invokeMethodHandle();
                            v531 = InternalUtil.spreadOf();
                            v481 = NewGlobalRef(v531);
                            v531 = sub_46EF4360ED20(a1, 78553, v481);
                            // label LABEL_166:
                            v183 = env;
                            v184 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v184[0] = arg0;
                            v190 = Long.valueOf();
                            v184[1] = v190;
                            v191 = Long.valueOf();
                            v184[2] = v191;
                            v195 = InternalUtil.invokeSpread();
                            // goto LABEL_179;
                            // goto LABEL_339;
                            // goto LABEL_340;
                            // goto LABEL_339;
                            // goto LABEL_340;
                            v374 = NativeSupport.raw(a1);
                        } else {
                            v374 = NativeSupport.raw(a1);
                        }
                        // label LABEL_341:
                        v56 = env;
                        if ((NativeSupport.raw(a1, v374, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_345;
                        }
                        // goto LABEL_460;
                        // label LABEL_344:
                        NativeSupport.raw(a1);
                        // goto LABEL_345;
                        // label LABEL_340:
                        v374 = NativeSupport.raw(a1);
                        // goto LABEL_341;
                    }
                    if (((int)(NativeSupport.raw(78551, v531))) != 0) {
                        // goto LABEL_296;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_448;
                    }
                    if (lookup == 0) {
                        // goto LABEL_448;
                    }
                    v377 = Object.lookup();
                    // goto LABEL_376;
                    v379 = env;
                    v380 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v379 = env;
                    NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
                    v379 = env;
                    NativeSupport.raw(a1, v380, 1, String.class);
                    v379 = env;
                    NativeSupport.raw(a1, v380, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_376;
                    }
                    v387 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    v389 = env;
                    if (self.findStatic == 0) {
                        v418 = NativeSupport.raw(a1);
                        // label LABEL_457:
                        v483 = env;
                        if (IllegalArgumentException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_345;
                        }
                        if ((NativeSupport.raw(a1, v418, IllegalArgumentException.class)) != 0) {
                            // label LABEL_241:
                            // goto LABEL_242;
                        }
                        if ((v418 instanceof IllegalArgumentException) == 0) {
                            // label LABEL_345:
                            Throw(v418);
                            return;
                        }
                        // label LABEL_460:
                        // goto LABEL_461;
                    }
                    NativeSupport.raw(a1, "a");
                    v377.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_376;
                    }
                    v395 = env;
                    if (Void.TYPE == 0) {
                        // label LABEL_380:
                        v418 = NativeSupport.raw(a1);
                        // goto LABEL_457;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v379 = env;
                    v397 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v379 = env;
                    NativeSupport.raw(a1, v397, 0, Object.class);
                    if (Boolean.class == 0) {
                        // goto LABEL_376;
                    }
                    v395 = env;
                    v402 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v397[1] = v402;
                    if (Long.class == 0) {
                        // goto LABEL_376;
                    }
                    v395 = env;
                    v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v397[2] = v407;
                    v397[3] = Long.TYPE;
                    v410 = MethodType.methodType();
                    v379 = env;
                    v412 = NativeSupport.raw(a1, 3, Object.class, 0, v397, v387);
                    v412[0] = v377;
                    v412[1] = "\u00cf";
                    v412[2] = v410;
                    v531 = InternalUtil.invokeMethodHandle();
                    v531 = InternalUtil.spreadOf();
                    v517 = NewGlobalRef(v531);
                    v531 = sub_46EF4360ED20(a1, 78551, v517);
                    // label LABEL_296:
                    v318 = env;
                    if (Object.class == 0) {
                        v336 = NativeSupport.raw(a1);
                        // goto LABEL_449;
                    }
                    v319 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v319[0] = v418;
                    v323 = Boolean.valueOf();
                    v319[1] = v323;
                    v329 = Long.valueOf();
                    v319[2] = v329;
                    v330 = Long.valueOf();
                    v319[3] = v330;
                    InternalUtil.invokeSpread();
                    v335 = env;
                    if (NativeSupport.hasException()) {
                        v336 = NativeSupport.raw(a1);
                        // label LABEL_449:
                        v479 = env;
                        if (IllegalArgumentException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_453;
                        }
                        if ((NativeSupport.raw(a1, v336, IllegalArgumentException.class)) == 0) {
                            v277 = v336 instanceof IllegalArgumentException;
                            // label LABEL_262:
                            if (v277 == 0) {
                                // goto LABEL_430;
                            }
                            // goto LABEL_460;
                        }
                        // goto LABEL_241;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return;
                    }
                    // label LABEL_448:
                    v336 = NativeSupport.exceptionOccurred();
                    // goto LABEL_449;
                    // goto LABEL_376;
                    // goto LABEL_377;
                    // label LABEL_376:
                    v418 = NativeSupport.exceptionOccurred();
                    // goto LABEL_457;
                    // goto LABEL_380;
                    // label LABEL_377:
                    v418 = NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                v53 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_212:
                    v203 = NativeSupport.raw(a1);
                    // label LABEL_192:
                    v129 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_429;
                    }
                    if ((NativeSupport.raw(a1, v203, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_430;
                    }
                    // label LABEL_194:
                    if (((int)(NativeSupport.raw(78550, v531))) != 0) {
                        // goto LABEL_195;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_211;
                    }
                    if (lookup == 0) {
                        // goto LABEL_211;
                    }
                    v220 = Object.lookup();
                    // goto LABEL_211;
                    v206 = env;
                    if (Class.class == 0) {
                        // goto LABEL_238;
                    }
                    v223 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v206 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_238;
                    }
                    NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
                    v206 = env;
                    if (String.class == 0) {
                        // goto LABEL_238;
                    }
                    NativeSupport.raw(a1, v223, 1, String.class);
                    v206 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_238;
                    }
                    NativeSupport.raw(a1, v223, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_211;
                    }
                    v230 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    // goto LABEL_211;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_211;
                    }
                    v232 = env;
                    if (self.findStatic == 0) {
                        v221 = NativeSupport.raw(a1);
                        // goto LABEL_239;
                    }
                    v522 = NativeSupport.raw(a1, "a");
                    v220.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    if (IllegalArgumentException.class == 0) {
                        // label LABEL_442:
                        NativeSupport.exceptionOccurred();
                        // label LABEL_453:
                        // goto LABEL_430;
                    }
                    v238 = env;
                    v239 = NativeSupport.raw(a1, 3, Class.class, 0, v522, v230, MethodHandles.Lookup.class);
                    v238 = env;
                    NativeSupport.raw(a1, v239, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_237;
                    }
                    v244 = env;
                    if (Long.TYPE == 0) {
                        v257 = NativeSupport.raw(a1);
                        // goto LABEL_436;
                    }
                    v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v239[1] = v246;
                    v239[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_237;
                    }
                    v249 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    v238 = env;
                    v251 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
                    v251[0] = v220;
                    v251[1] = "\u00ed";
                    v251[2] = v249;
                    v531 = InternalUtil.invokeMethodHandle();
                    v531 = InternalUtil.spreadOf();
                    v472 = NewGlobalRef(v531);
                    v531 = sub_46EF4360ED20(a1, 78550, v472);
                    // label LABEL_195:
                    v206 = env;
                    v207 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v207[0] = v203;
                    if (Long.class == 0) {
                        // goto LABEL_211;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_211;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_211;
                    }
                    v213 = Long.valueOf();
                    v207[1] = v213;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    v214 = Long.valueOf();
                    v207[2] = v214;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_211;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_211;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_211;
                    }
                    v218 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_211;
                    }
                    if (v218 != 0) {
                        Throw();
                        // label LABEL_211:
                        v221 = NativeSupport.exceptionOccurred();
                        // goto LABEL_239;
                    }
                    v469 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_211;
                    v221 = NativeSupport.raw(a1);
                    // label LABEL_239:
                    v129 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_429;
                    }
                    if ((NativeSupport.raw(a1, v221, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_241;
                    }
                    // label LABEL_430:
                    v142 = env;
                    // goto LABEL_431;
                    // label LABEL_238:
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_239;
                    // label LABEL_237:
                    v257 = NativeSupport.exceptionOccurred();
                    // label LABEL_436:
                    if ((v257 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_494;
                    }
                    // label LABEL_242:
                    if (((int)(NativeSupport.raw(78552, v531))) != 0) {
                        // goto LABEL_243;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_259;
                    }
                    if (lookup == 0) {
                        // goto LABEL_259;
                    }
                    v274 = Object.lookup();
                    // goto LABEL_259;
                    v281 = env;
                    v282 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v281 = env;
                    NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                    v281 = env;
                    NativeSupport.raw(a1, v282, 1, String.class);
                    v281 = env;
                    NativeSupport.raw(a1, v282, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_259;
                    }
                    v289 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_259;
                    }
                    // goto LABEL_259;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_259;
                    }
                    v291 = env;
                    if (self.findStatic == 0) {
                        v275 = NativeSupport.raw(a1);
                        // goto LABEL_260;
                    }
                    v524 = NativeSupport.raw(a1, "a");
                    v274.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_259;
                    }
                    v297 = env;
                    v298 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v289, MethodHandles.Lookup.class);
                    v297 = env;
                    NativeSupport.raw(a1, v298, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_293;
                    }
                    v303 = env;
                    if (Long.TYPE == 0) {
                        v316 = NativeSupport.raw(a1);
                        // label LABEL_444:
                        if ((v316 instanceof IllegalArgumentException) != 0) {
                            // label LABEL_461:
                            if (((int)(NativeSupport.raw(78554, v531))) != 0) {
                                // label LABEL_117:
                                v131 = new Object[3];
                                v131[0] = v316;
                                v136 = Long.valueOf();
                                v131[1] = v136;
                                v137 = Long.valueOf();
                                v131[2] = v137;
                                v141 = InternalUtil.invokeSpread();
                                if (v141 != 0) {
                                    // label LABEL_127:
                                    v142 = env;
                                    // label LABEL_431:
                                    NativeSupport.raw(a1);
                                    return;
                                }
                                // label LABEL_158:
                                return;
                            }
                            v486 = Object.lookup();
                            return;
                            v488 = new Class[3];
                            v488[0] = MethodHandles.Lookup.class;
                            v488[1] = String.class;
                            v488[2] = MethodType.class;
                            v495 = MethodType.methodType();
                            return;
                            v486.findStatic();
                            return;
                            v500 = new Class[3];
                            v500[0] = Object.class;
                            v500[1] = Long.TYPE;
                            v500[2] = Long.TYPE;
                            v509 = MethodType.methodType();
                            v511 = new Object[3];
                            v511[0] = v486;
                            v511[1] = "\u00ed";
                            v511[2] = v509;
                            v531 = InternalUtil.invokeMethodHandle();
                            v531 = InternalUtil.spreadOf();
                            v176 = NewGlobalRef(v531);
                            // label LABEL_156:
                            v531 = sub_46EF4360ED20(a1, 78554, v176);
                            // goto LABEL_117;
                        }
                        // label LABEL_494:
                        v142 = env;
                        // goto LABEL_431;
                    }
                    v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v298[1] = v305;
                    v298[2] = Long.TYPE;
                    // label LABEL_293:
                    // goto LABEL_444;
                    v297 = env;
                    v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
                    v310[0] = v274;
                    v310[1] = "\u00ed";
                    v310[2] = v308;
                    v531 = InternalUtil.invokeMethodHandle();
                    v531 = InternalUtil.spreadOf();
                    v477 = NewGlobalRef(v531);
                    v531 = sub_46EF4360ED20(a1, 78552, v477);
                    // label LABEL_243:
                    v260 = env;
                    if (Object.class != 0) {
                        v261 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v261[0] = v141;
                        if (Long.valueOf == 0) {
                            // goto LABEL_259;
                        }
                        v267 = Long.valueOf();
                        v261[1] = v267;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_259;
                        }
                        v268 = Long.valueOf();
                        v261[2] = v268;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_259;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_259;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_259;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_259;
                        }
                        v272 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_259;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_259;
                        }
                        if (v272 != 0) {
                            Throw();
                            // label LABEL_259:
                            v275 = NativeSupport.exceptionOccurred();
                            // goto LABEL_260;
                        }
                        v474 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_259;
                        v275 = NativeSupport.raw(a1);
                        // label LABEL_260:
                        v129 = env;
                        v277 = NativeSupport.raw(a1, v275, IllegalArgumentException.class);
                        // goto LABEL_262;
                        // goto LABEL_429;
                        v278 = NativeSupport.exceptionOccurred();
                    } else {
                        v278 = NativeSupport.raw(a1);
                    }
                    v129 = env;
                    if ((NativeSupport.raw(a1, v278, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_430;
                    }
                    // goto LABEL_460;
                    // label LABEL_429:
                    NativeSupport.raw(a1);
                    // goto LABEL_430;
                    // goto LABEL_293;
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_444;
                    // goto LABEL_442;
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_436;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_191:
                v203 = NativeSupport.exceptionOccurred();
                // goto LABEL_192;
                // goto LABEL_106;
                // goto LABEL_109;
                // goto LABEL_112;
                // label LABEL_106:
                v54 = NativeSupport.exceptionOccurred();
                v56 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_344;
                }
                if ((NativeSupport.raw(a1, v54, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_345;
                }
                // label LABEL_116:
                if (((int)(NativeSupport.raw(78549, v531))) != 0) {
                    // goto LABEL_117;
                }
                v145 = Object.lookup();
                return;
                v147 = new Class[3];
                v147[0] = MethodHandles.Lookup.class;
                v147[1] = String.class;
                v147[2] = MethodType.class;
                v154 = MethodType.methodType();
                return;
                v145.findStatic();
                return;
                v159 = new Class[3];
                v159[0] = Object.class;
                v159[1] = Long.TYPE;
                v159[2] = Long.TYPE;
                v168 = MethodType.methodType();
                v170 = new Object[3];
                v170[0] = v145;
                v170[1] = "\u00ed";
                v170[2] = v168;
                v531 = InternalUtil.invokeMethodHandle();
                v531 = InternalUtil.spreadOf();
                v176 = NewGlobalRef(v531);
                // goto LABEL_156;
            }
        }
        v124 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_112;
        // label LABEL_113:
        v126 = NativeSupport.raw(a1);
        // label LABEL_114:
        v129 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_429;
        }
        if ((NativeSupport.raw(a1, v126, IllegalArgumentException.class)) == 0) {
            // goto LABEL_430;
        }
        // goto LABEL_116;
    }

    // native EA: 0x46ef3bd1dae0  ((La/Yw;)V)
    // lift confidence: high
    public void r(Yw arg0) {
        if (self.r != 0) {
            self.r.clear();
            if (self == 0) {
            }
            if (self.g != 0) {
                self.g.clear();
                self.J = 0;
                return;
            }
        }
    }

    // native EA: 0x46ef3bd1de90  (()Ljava/lang/Object;)
    // lift confidence: high
    public Object b() {
            return self.J = 0;
    }

    // native EA: 0x46ef3bd1e010  ((La/CJA;)Z)
    // lift confidence: low
    public boolean q(CJA arg0) {
            long v13;
            long v17;
            long v22;
            long v25;
            long v29;
            long v30;
            long v31;
            long v35;
            long v40;
            long v49;
            long v52;
            long v54;
            long v57;
            long v60;
            long v68;
            long v75;
            long v78;
            long v82;
            long v88;
            long v89;
            long v95;
            long v96;
            long v97;
            long v99;
            long v100;
            long v101;
            long v102;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (((int)(NativeSupport.raw(78556, v96))) == 0) {
            v35 = Object.lookup();
            v40 = env;
            NativeSupport.raw(a1, Boolean.class);
            v95 = new Class[0];
            v102 = MethodType.methodType();
            v49 = new Class[1];
            v49[0] = CJA.class;
            v89 = (int)(((int)(v49 >>> 32)) >>> 32);
            v52 = MethodType.methodType();
            v89 = 5;
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v54 = new Class[0];
            v100 = MethodType.methodType();
            return false;
            v57 = new Class[6];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v57[3] = MethodType.class;
            v57[4] = MethodHandle.class;
            v57[5] = MethodType.class;
            v68 = MethodType.methodType();
            v99 = v35.findStatic();
            return false;
            v75 = new Class[2];
            v75[0] = L1.class;
            v75[1] = CJA.class;
            v78 = MethodType.methodType();
            v82 = new Object[6];
            v82[0] = v35;
            v82[1] = "getAsBoolean";
            v82[2] = v78;
            v82[3] = v102;
            v82[4] = v101;
            v82[5] = v100;
            v96 = InternalUtil.invokeMethodHandle();
            v96 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(a1, 78556, v88);
        }
        v13 = new Object[2];
        v13[0] = self;
        v13[1] = arg0;
        v17 = InternalUtil.invokeSpread();
        return false;
        v22 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (v17 == 0) {
            // label LABEL_36:
            return false;
        }
        v17[0] = /*value unresolved*/ null;
        v25 = (int)(arg0.wg());
        v29 = Boolean.valueOf(v25);
        if (((int)(arg0.wg())) == 0) {
            // goto LABEL_36;
        }
        // [invalid target] (int)(arg0.wg())[0] = /*value unresolved*/ null;
        v30 = arg0.Jy();
        v31 = arg0.Jy();
        if ((arg0.Jy()) == 0) {
            // goto LABEL_36;
        }
        v31[0] = /*value unresolved*/ null;
        v97 = self.A(arg0.Jy());
        // goto LABEL_36;
    }

    // native EA: 0x46ef3bd1f1d0  ((La/SI;Z)Z)
    // lift confidence: low
    public boolean P(SI arg0, boolean arg1) {
            long v13;
            long v17;
            long v21;
            long v25;
            long v30;
            long v37;
            long v42;
            long v47;
            long v52;
            long v55;
            long v64;
            long v65;
            long v68;
            long v72;
            long v77;
            long v80;
            long v87;
            long v93;
            long v104;
            long v106;
            long v112;
            long v114;
            long v119;
            long v121;
            long v123;
            long v124;
            long v126;
            long v127;

        if (((int)(NativeSupport.raw(78558, v123))) == 0) {
            v42 = Object.lookup();
            v47 = env;
            v121 = NativeSupport.raw(a1, Boolean.class);
            v126 = new Class[0];
            v52 = MethodType.methodType();
            v55 = new Class[3];
            v55[0] = Long.TYPE;
            v64 = env;
            v65 = NativeSupport.raw(a1, Boolean.class);
            v55[1] = v65;
            v55[2] = SI.class;
            v114 = (int)(((int)(v55 >>> 32)) >>> 32);
            v68 = MethodType.methodType();
            v114 = 5;
            v126 = MethodHandleNatives.linkMethodHandleConstant();
            v72 = new Class[0];
            v127 = MethodType.methodType();
            v77 = new Class[6];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v77[3] = MethodType.class;
            v77[4] = MethodHandle.class;
            v77[5] = MethodType.class;
            v87 = MethodType.methodType();
            v119 = v42.findStatic();
            v93 = new Class[4];
            v93[0] = L1.class;
            v93[1] = Long.TYPE;
            v93[2] = Boolean.TYPE;
            v93[3] = SI.class;
            v104 = MethodType.methodType();
            v106 = new Object[6];
            v106[0] = v42;
            v106[1] = "getAsBoolean";
            v106[2] = v104;
            v106[3] = v52;
            v106[4] = v126;
            v106[5] = v127;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 78558, v112);
        }
        v13 = new Object[4];
        v13[0] = self;
        v17 = Long.valueOf();
        v13[1] = v17;
        v21 = Boolean.valueOf();
        v13[2] = v21;
        v13[3] = arg0;
        v25 = InternalUtil.invokeSpread();
        v30 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (v25 == 0) {
            // label LABEL_89:
            return false;
        }
        v25[0] = /*value unresolved*/ null;
        v37 = Boolean.valueOf(0x65A400000000);
        if (0x65A400000000 == 0) {
            // goto LABEL_89;
        }
        0x65A400000000[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_89;
        }
        0[0] = /*value unresolved*/ null;
        v124 = self.A(0);
        return false;
        // goto LABEL_89;
    }

    // native EA: 0x46ef3bd206e0  (()Z)
    // lift confidence: low
    public boolean U() {
            long v7;
            long v13;
            long v17;
            long v22;
            long v29;
            long v35;
            long v40;
            long v56;
            long v59;
            long v67;
            long v72;
            long v74;
            long v78;
            long v84;
            long v87;
            long v92;
            long v93;
            long v95;
            long v96;
            long v97;
            long v98;
            long v100;

        v7 = L1.a ^ 0x241B4DDEF4FE;
        if (((int)(NativeSupport.raw(78559, v95))) == 0) {
            v35 = Object.lookup();
            v40 = env;
            NativeSupport.raw(a1, Boolean.class);
            new Class[0];
            v100 = MethodType.methodType();
            v97 = new Class[0];
            v87 = (int)(((int)(v97 >>> 32)) >>> 32);
            v92 = MethodType.methodType();
            v87 = 5;
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v56 = new Class[0];
            v96 = MethodType.methodType();
            return false;
            v59 = new Class[6];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v59[3] = MethodType.class;
            v59[4] = MethodHandle.class;
            v59[5] = MethodType.class;
            v67 = MethodType.methodType();
            return false;
            v92 = v35.findStatic();
            return false;
            v72 = new Class[1];
            v72[0] = CEp.class;
            v74 = MethodType.methodType();
            v78 = new Object[6];
            v78[0] = v35;
            v78[1] = "getAsBoolean";
            v78[2] = v74;
            v78[3] = v100;
            v78[4] = v98;
            v78[5] = v96;
            v95 = InternalUtil.invokeMethodHandle();
            v95 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(a1, 78559, v84);
        }
        v13 = new Object[1];
        v13[0] = self.o;
        v17 = InternalUtil.invokeSpread();
        v22 = Long.valueOf(v7);
        v7[0] = /*value unresolved*/ null;
        if (v17 == 0) {
            // label LABEL_82:
            return false;
        }
        v17[0] = /*value unresolved*/ null;
        v29 = Boolean.valueOf(0x7E8F00000000);
        if (0x7E8F00000000 == 0) {
            // goto LABEL_82;
        }
        0x7E8F00000000[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_82;
        }
        0[0] = /*value unresolved*/ null;
        v93 = self.A(0);
        return false;
        // goto LABEL_82;
    }

    // native EA: 0x46ef3bd218a0  ((La/Lf;)Z)
    // lift confidence: low
    public boolean W(Lf arg0) {
            long v12;
            long v16;
            long v21;
            long v24;
            long v28;
            long v34;
            long v39;
            long v48;
            long v51;
            long v53;
            long v56;
            long v59;
            long v67;
            long v74;
            long v77;
            long v81;
            long v87;
            long v88;
            long v94;
            long v95;
            long v96;
            long v98;
            long v99;
            long v100;
            long v101;

        if (arg0 == 0) {
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(78560, v95))) == 0) {
            v34 = Object.lookup();
            v39 = env;
            NativeSupport.raw(a1, Boolean.class);
            v94 = new Class[0];
            v101 = MethodType.methodType();
            v48 = new Class[1];
            v48[0] = Lf.class;
            v88 = (int)(((int)(v48 >>> 32)) >>> 32);
            v51 = MethodType.methodType();
            v88 = 5;
            v100 = MethodHandleNatives.linkMethodHandleConstant();
            v53 = new Class[0];
            v99 = MethodType.methodType();
            return false;
            v56 = new Class[6];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v56[3] = MethodType.class;
            v56[4] = MethodHandle.class;
            v56[5] = MethodType.class;
            v67 = MethodType.methodType();
            v98 = v34.findStatic();
            return false;
            v74 = new Class[2];
            v74[0] = L1.class;
            v74[1] = Lf.class;
            v77 = MethodType.methodType();
            v81 = new Object[6];
            v81[0] = v34;
            v81[1] = "getAsBoolean";
            v81[2] = v77;
            v81[3] = v101;
            v81[4] = v100;
            v81[5] = v99;
            v95 = InternalUtil.invokeMethodHandle();
            v95 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(a1, 78560, v87);
        }
        v12 = new Object[2];
        v12[0] = self;
        v12[1] = arg0;
        v16 = InternalUtil.invokeSpread();
        return false;
        v21 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (v16 == 0) {
            // label LABEL_34:
            return false;
        }
        v16[0] = /*value unresolved*/ null;
        v24 = (int)(arg0.LO());
        v28 = Boolean.valueOf(v24);
        if (((int)(arg0.LO())) == 0) {
            // goto LABEL_34;
        }
        // [invalid target] (int)(arg0.LO())[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_34;
        }
        0[0] = /*value unresolved*/ null;
        v96 = self.A(0);
        // goto LABEL_34;
    }

    // native EA: 0x46ef3bd22a10  ((La/eK;)Z)
    // lift confidence: low
    public boolean j(eK arg0) {
            long v12;
            long v16;
            long v21;
            long v24;
            long v28;
            long v34;
            long v39;
            long v48;
            long v51;
            long v53;
            long v56;
            long v59;
            long v67;
            long v74;
            long v77;
            long v81;
            long v87;
            long v88;
            long v94;
            long v95;
            long v96;
            long v98;
            long v99;
            long v100;
            long v101;

        if (arg0 == 0) {
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(78561, v95))) == 0) {
            v34 = Object.lookup();
            v39 = env;
            NativeSupport.raw(a1, Boolean.class);
            v94 = new Class[0];
            v101 = MethodType.methodType();
            v48 = new Class[1];
            v48[0] = eK.class;
            v88 = (int)(((int)(v48 >>> 32)) >>> 32);
            v51 = MethodType.methodType();
            v88 = 5;
            v100 = MethodHandleNatives.linkMethodHandleConstant();
            v53 = new Class[0];
            v99 = MethodType.methodType();
            return false;
            v56 = new Class[6];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v56[3] = MethodType.class;
            v56[4] = MethodHandle.class;
            v56[5] = MethodType.class;
            v67 = MethodType.methodType();
            v98 = v34.findStatic();
            return false;
            v74 = new Class[2];
            v74[0] = L1.class;
            v74[1] = eK.class;
            v77 = MethodType.methodType();
            v81 = new Object[6];
            v81[0] = v34;
            v81[1] = "getAsBoolean";
            v81[2] = v77;
            v81[3] = v101;
            v81[4] = v100;
            v81[5] = v99;
            v95 = InternalUtil.invokeMethodHandle();
            v95 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(a1, 78561, v87);
        }
        v12 = new Object[2];
        v12[0] = self;
        v12[1] = arg0;
        v16 = InternalUtil.invokeSpread();
        return false;
        v21 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (v16 == 0) {
            // label LABEL_34:
            return false;
        }
        v16[0] = /*value unresolved*/ null;
        v24 = (int)(arg0.ao());
        v28 = Boolean.valueOf(v24);
        if (((int)(arg0.ao())) == 0) {
            // goto LABEL_34;
        }
        // [invalid target] (int)(arg0.ao())[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // goto LABEL_34;
        }
        0[0] = /*value unresolved*/ null;
        v96 = self.A(0);
        // goto LABEL_34;
    }

    // native EA: 0x46ef3bd23b80  ((Ljava/lang/Object;Ljava/util/function/BooleanSupplier;)Z)
    // lift confidence: low
    public boolean e(Object arg0, BooleanSupplier arg1) {
            long v16;
            long v23;
            long v29;

        v16 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // label LABEL_24:
            return false;
        }
        arg1[0] = /*value unresolved*/ null;
        v23 = Boolean.valueOf(0xC0500000000);
        if (0xC0500000000 == 0) {
            // goto LABEL_24;
        }
        0xC0500000000[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_24;
        }
        arg0[0] = /*value unresolved*/ null;
        v29 = self.A(arg0);
        return false;
        // goto LABEL_24;
    }

    // native EA: 0x46ef3bd24050  ((Ljava/lang/Object;La/CP;)Z)
    // lift confidence: low
    public boolean t(Object arg0, CP arg1) {
            long v12;
            long v17;
            long v23;
            long v27;
            long v31;
            long v36;
            int v42;
            long v52;
            long v71;
            long v77;
            long v82;
            long v85;
            long v92;
            long v95;
            long v104;
            long v107;
            long v113;
            long v120;
            long v121;
            long v124;
            long v126;
            long v127;
            long v128;
            long v129;

        v12 = L1.a ^ 0xF472FC53913;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_45;
        }
        arg1[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_45;
        }
        v121 = self.r(arg1);
        if (((int)(NativeSupport.raw(78562, v124))) == 0) {
            v129 = Object.lookup();
            v52 = env;
            NativeSupport.raw(a1, Boolean.class);
            v126 = new Class[0];
            v126 = MethodType.methodType();
            v120 = new Class[4];
            v120[0] = Long.TYPE;
            v120[1] = Object.class;
            v120[2] = CP.class;
            v120[3] = ArrayDeque.class;
            v71 = MethodType.methodType();
            v128 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = new Class[0];
            v127 = MethodType.methodType();
            v82 = new Class[6];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v82[3] = MethodType.class;
            v82[4] = MethodHandle.class;
            v82[5] = MethodType.class;
            v92 = MethodType.methodType();
            return false;
            v120 = v129.findStatic();
            v95 = new Class[5];
            v95[0] = L1.class;
            v95[1] = Long.TYPE;
            v95[2] = Object.class;
            v95[3] = CP.class;
            v95[4] = ArrayDeque.class;
            v104 = MethodType.methodType();
            v107 = new Object[6];
            v107[0] = v129;
            v107[1] = "getAsBoolean";
            v107[2] = v104;
            v107[3] = v126;
            v107[4] = v128;
            v107[5] = v127;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 78562, v113);
        }
        v23 = new Object[5];
        v23[0] = self;
        v27 = Long.valueOf();
        v23[1] = v27;
        v23[2] = arg0;
        v23[3] = arg1;
        v23[4] = v121;
        v31 = InternalUtil.invokeSpread();
        return false;
        v36 = Long.valueOf(L1.a ^ 0x241B4DDEF4FE);
        // [invalid target] L1.a ^ 0x241B4DDEF4FE[0] = /*value unresolved*/ null;
        if (v31 == 0) {
            // label LABEL_45:
            return false;
        }
        *((v31) + 1)[0] = /*value unresolved*/ null;
        v42 = Boolean.valueOf(0);
        if (0 == 0) {
            // goto LABEL_45;
        }
        0[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_45;
        }
        arg0[0] = /*value unresolved*/ null;
        v121 = self.A(arg0);
        // goto LABEL_45;
    }

    // native EA: 0x46ef3bd25760  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean A(Object[] arg0) {
            byte v11;
            byte v18;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            int v54;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v77;
            long v82;
            long v85;
            long v90;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v114;
            long v117;
            long v122;
            long v135;
            long v137;
            long v141;
            long v145;
            long v152;
            long v153;
            long v155;
            long v157;
            long v163;
            long v167;
            long v170;
            long v175;
            long v178;
            long v180;
            long v186;
            long v187;
            long v189;
            long v190;
            long v194;
            long v196;
            long v198;
            long v205;
            long v210;
            long v219;
            long v221;
            long v227;
            long v231;
            long v233;
            long v235;
            long v236;
            long v239;
            long v244;
            long v246;
            long v250;
            long v255;
            long v257;
            long v260;
            long v262;
            long v268;
            long v270;
            long v275;
            long v276;
            long v280;
            long v281;
            int v282;
            byte v285;
            long v291;
            long v296;
            long v304;
            long v307;
            long v308;
            long v311;
            long v312;
            long v315;
            long v317;
            long v324;
            long v329;
            long v335;
            long v338;
            long v340;
            long v346;
            long v348;
            long v353;
            long v354;
            long v358;
            long v362;
            long v364;
            long v371;
            long v376;
            long v385;
            long v387;
            long v393;
            long v395;
            long v400;
            long v402;
            long v409;
            long v414;
            long v423;
            long v425;
            long v432;
            long v437;
            long v438;
            long v442;
            long v444;
            long v452;
            long v453;
            long v457;
            long v459;
            long v466;
            long v471;
            long v480;
            long v482;
            long v488;
            long v493;
            long v494;
            long v498;
            long v499;
            long v506;
            long v509;
            long v510;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            int v521;
            long v522;

        v517.m256i_i64[0] = arg0;
        v517.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_527;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_528;
        }
        v517.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // goto LABEL_80;
        }
        if (v517.m256i_i64[0] == 0) {
            // goto LABEL_527;
        }
        v517.m256i_i32[0] = (int)(v517.m256i_i64[0].booleanValue());
        v517.m256i_i64[0] = arg0;
        v517.m256i_i32[2] = 3;
        if (arg0 == 0) {
            // goto LABEL_527;
        }
        if ((v517.m256i_i32[2] >= arg0.length) || (v517.m256i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v517.m256i_i64[0] = arg0[length];
        v18 = v517.m256i_i64[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_80:
            // goto LABEL_528;
        }
        if (v517.m256i_i64[0] == 0) {
            // goto LABEL_527;
        }
        v517.m256i_i64[0] = v517.m256i_i64[0].longValue();
        v517.m256i_i64[0] = arg0;
        v517.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_527;
        }
        if ((v517.m256i_i32[2] >= arg0.length) || (v517.m256i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v23 = arg0[length];
        v517.m256i_i64[0] = v23;
        v27 = L1.a ^ v517.m256i_i64[0];
        v517.m256i_i64[1] = 0x1E503C613E2A;
        *((v521) + 1) = v27;
        v517.m256i_i64[0] = v27;
        if (((int)(NativeSupport.raw(78563, v515))) == 0) {
            v521 = Object.lookup();
            return false;
            v82 = new Class[3];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v90 = MethodType.methodType();
            v521 = self.findStatic;
            v521 = v521.method();
            return false;
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v521;
            v105[1] = "\u00ed";
            v105[2] = v103;
            v515 = InternalUtil.invokeMethodHandle();
            v515 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v515);
            v515 = sub_46EF4360ED20(a1, 78563, v111);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v517.m256i_i64[0] = 0xF4FB43DA4AD6ADD4;
        v517.m256i_i64[1] = *((v521) + 1);
        if (((int)(NativeSupport.raw(78564, v515))) == 0) {
            v521 = Object.lookup();
            return false;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v122 = MethodType.methodType();
            v519 = v521.findStatic();
            return false;
            v522 = new Class[2];
            v522[0] = Long.TYPE;
            v522[1] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v521;
            v137[1] = "\u00ed";
            v137[2] = v135;
            v515 = InternalUtil.invokeMethodHandle();
            v515 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v515);
            v515 = sub_46EF4360ED20(a1, 78564, v141);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        v517.m256i_i64[0] = v51;
        v521 = v39;
        v517.m256i_i64[0] = (*((v521) + 1)) ^ 0x1E503C613E2A;
        v517.m256i_i64[1] = v23;
        v517.m256i_i32[4] = 2;
        v517.m256i_i64[2] = new Object[v517.m256i_u32[4]];
        if (v517.m256i_i64[2] == 0) {
            return false;
        }
        *(v517.m256i_u64[2]) = *(v517.m256i_u64[1]);
        v54 = *(v517.m256i_u64[2]);
        v517.m256i_i64[1] = v517.m256i_i64[3];
        v517.m256i_i64[2] = v517.m256i_i64[3];
        v518 = 1;
        v517.m256i_i64[3] = v518;
        if (v517.m256i_i64[1] == 0) {
            // goto LABEL_452;
        }
        *((v54) + 1)[0] = /*value unresolved*/ null;
        *(v517.m256i_u64[1]) = *v517.m256i_i8;
        v517.m256i_i64[0] = v517.m256i_i64[2];
        *(v517.m256i_u64[2]) = *(v517.m256i_u64[1]);
        v517.m256i_i64[1] = v517.m256i_i64[3];
        v517.m256i_i64[2] = Long.valueOf(v517.m256i_u64[2]);
        v517.m256i_i32[6] = 0;
        v517.m256i_i64[2] = v517.m256i_i64[3];
        v517.m256i_i64[3] = v517.m256i_i64[2];
        v517.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_452;
        }
        v516 = self.D(v517);
        if (v517.m256i_i32[0] == 0) {
            // goto LABEL_135;
        }
        v517.m256i_i64[0] = v23;
        v517.m256i_i64[1] = 0xF4F8F84D6CDE9300;
        v517.m256i_i64[2] = *((v521) + 1);
        if (((int)(NativeSupport.raw(78565, v515))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_184;
            }
            if (lookup == 0) {
                // goto LABEL_184;
            }
            v155 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (CallSite.class == 0) {
                // goto LABEL_184;
            }
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v61 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v61 = env;
            if (String.class == 0) {
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, v157, 1, String.class);
            v61 = env;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, v157, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_184;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (L1.class == 0) {
                // goto LABEL_184;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_184;
            }
            v167 = env;
            if (self.findStatic == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v506 = NativeSupport.raw(a1, "a");
            v519 = v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (Priority.class == 0) {
                // goto LABEL_184;
            }
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v170 = NativeSupport.raw(a1, 2, Class.class, 0, v506, v163, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // label LABEL_184:
                v190 = NativeSupport.exceptionOccurred();
                // goto LABEL_185;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // label LABEL_290:
                v190 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v170[0] = v175;
            v170[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v61 = env;
            if (Object.class == 0) {
                // label LABEL_179:
                v190 = NativeSupport.raw(a1);
                // label LABEL_185:
                v194 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v190, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_532;
                }
                v517.m256i_i64[0] = 0xF4F90793E25B956E;
                v517.m256i_i64[1] = *((v521) + 1);
                if (((int)(NativeSupport.raw(78566, v515))) != 0) {
                    // goto LABEL_442;
                }
                v196 = Object.lookup();
                return false;
                v198 = new Class[3];
                v198[0] = MethodHandles.Lookup.class;
                v198[1] = String.class;
                v198[2] = MethodType.class;
                v205 = MethodType.methodType();
                return false;
                v196.findStatic();
                return false;
                v210 = new Class[3];
                v210[0] = Object.class;
                v210[1] = Long.TYPE;
                v210[2] = Long.TYPE;
                v219 = MethodType.methodType();
                v221 = new Object[3];
                v221[0] = v196;
                v221[1] = "\u00ed";
                v221[2] = v219;
                v515 = InternalUtil.invokeMethodHandle();
                v515 = InternalUtil.spreadOf();
                v227 = NewGlobalRef(v515);
                // goto LABEL_441;
            }
            v180 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
            v180[0] = v155;
            v180[1] = "\u00d2";
            v180[2] = v178;
            if (InternalUtil.class == 0) {
                // goto LABEL_184;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_184;
            }
            v515 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_184;
            }
            v515 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v186 = NewGlobalRef(v515);
            v515 = sub_46EF4360ED20(a1, 78565, v186);
        }
        v61 = env;
        v62 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.class == 0) {
            // goto LABEL_184;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_184;
        }
        v68 = Long.valueOf();
        v62[0] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        v69 = Long.valueOf();
        v62[1] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_184;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_184;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_184;
        }
        v73 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        v517.m256i_i64[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        if (CEb.class == 0) {
            // goto LABEL_184;
        }
        if (CEb.class == 0) {
            // goto LABEL_184;
        }
        v77 = env;
        v517.m256i_i64[2] = NativeSupport.raw(a1, CEb.class, CEb.W);
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        v517.m256i_i32[6] = 0;
        v517.m256i_i64[3] = new CEb[0];
        if (v517.m256i_i64[3] == 0) {
            // goto LABEL_184;
        }
        if (dh.class == 0) {
            // goto LABEL_184;
        }
        if (self.M == 0) {
            // goto LABEL_184;
        }
        if (v190 != 0) {
            v516 = v190.M(v517);
            // label LABEL_135:
            if (L1.class == 0) {
                v187 = NativeSupport.exceptionOccurred();
                v189 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_462;
                }
                if ((NativeSupport.raw(a1, v187, IllegalArgumentException.class)) == 0) {
                    // label LABEL_462:
                    v517.m256i_i64[1] = 1;
                    v517.m256i_i64[0] = v521;
                    if ((*((v521) + 1)) < 2) {
                        if (((long)v521) == 0) {
                            // goto LABEL_475;
                        }
                        // goto LABEL_472;
                    }
                    if (((long)v521) == 0) {
                        v517.m256i_i64[0] = 0;
                        // goto LABEL_475;
                    }
                    if (v516 == 0) {
                        // label LABEL_471:
                        v517.m256i_i64[0] = v521;
                        // label LABEL_472:
                        if (v516 == 0) {
                            // goto LABEL_479;
                        }
                        // label LABEL_475:
                        if (v516 != 0) {
                            v516.G();
                            // label LABEL_479:
                            if (v187 == 0) {
                                // goto LABEL_527;
                            }
                            // goto LABEL_532;
                        }
                        // label LABEL_527:
                        // label LABEL_528:
                        // goto LABEL_529;
                        return false;
                    }
                    if (v187 != 0) {
                        v187.G();
                        // goto LABEL_471;
                    } else {
                        v452 = env;
                        if (NullPointerException.class == 0) {
                            v453 = NativeSupport.raw(a1);
                            // label LABEL_485:
                            v194 = env;
                            if ((NativeSupport.raw(a1, v453, IllegalArgumentException.class)) != 0) {
                                v517.m256i_i64[0] = 0xF4F90793E25B956E;
                                v517.m256i_i64[1] = *((v521) + 1);
                                if (((int)(NativeSupport.raw(78577, v515))) == 0) {
                                    v457 = Object.lookup();
                                    return false;
                                    v459 = new Class[3];
                                    v459[0] = MethodHandles.Lookup.class;
                                    v459[1] = String.class;
                                    v459[2] = MethodType.class;
                                    v466 = MethodType.methodType();
                                    return false;
                                    v457.findStatic();
                                    return false;
                                    v471 = new Class[3];
                                    v471[0] = Object.class;
                                    v471[1] = Long.TYPE;
                                    v471[2] = Long.TYPE;
                                    v480 = MethodType.methodType();
                                    v482 = new Object[3];
                                    v482[0] = v457;
                                    v482[1] = "\u00ed";
                                    v482[2] = v480;
                                    v515 = InternalUtil.invokeMethodHandle();
                                    v515 = InternalUtil.spreadOf();
                                    v488 = NewGlobalRef(v515);
                                    v515 = sub_46EF4360ED20(a1, 78577, v488);
                                }
                                v395 = new Object[3];
                                v395[0] = v453;
                                // label LABEL_518:
                                v493 = Long.valueOf();
                                v395[1] = v493;
                                v494 = Long.valueOf();
                                v395[2] = v494;
                                v498 = InternalUtil.invokeSpread();
                                if (v498 == 0) {
                                    // goto LABEL_527;
                                }
                                // goto LABEL_526;
                            }
                            // goto LABEL_532;
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v453 = NativeSupport.exceptionOccurred();
                    // goto LABEL_485;
                }
                // goto LABEL_219;
            }
            if (L1.class == 0) {
                // goto LABEL_148;
            }
            v145 = env;
            if (L1.b == 0) {
                // goto LABEL_180;
            }
            v517.m256i_i64[0] = NativeSupport.raw(a1, L1.class, L1.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (CEb.class == 0) {
                // goto LABEL_148;
            }
            if (CEb.class == 0) {
                // goto LABEL_148;
            }
            v145 = env;
            if (CEb.W != 0) {
                v517.m256i_i64[1] = NativeSupport.raw(a1, CEb.class, CEb.W);
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v517.m256i_i32[4] = 0;
                v517.m256i_i64[2] = new int[0];
                if (v517.m256i_i64[2] == 0) {
                    // goto LABEL_148;
                }
                if (CP1.class == 0) {
                    // goto LABEL_148;
                }
                if (CP1.class == 0) {
                    // goto LABEL_148;
                }
                v152 = env;
                v516 = NativeSupport.raw(a1, CP1.class, CP1.r, v498);
                if (NativeSupport.hasException()) {
                    // label LABEL_148:
                    v153 = NativeSupport.exceptionOccurred();
                    // goto LABEL_217;
                }
                if (v516 <= 0) {
                    v282 = -(v516 != 0);
                }
                v517.m256i_i64[0] = v521;
                if (((long)v521) == 0) {
                    // goto LABEL_281;
                }
                if (v282 != 0) {
                    v517.m256i_i32[0] = 2;
                    if ((v517.m256i_i32[0] >= arg0.length) || (v517.m256i_i32[0] < 0)) {
                        // goto LABEL_457;
                    }
                    v516 = arg0[length];
                    if (BooleanSupplier.class == 0) {
                        // goto LABEL_460;
                    }
                    v285 = v516 instanceof BooleanSupplier;
                    if (v285 == 0) {
                        // goto LABEL_457;
                    }
                    if (BooleanSupplier.class == 0) {
                        // goto LABEL_460;
                    }
                    if (self.getAsBoolean == 0) {
                        // goto LABEL_460;
                    }
                    if (v516 == 0) {
                        // label LABEL_456:
                        // label LABEL_457:
                        v255 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_460;
                        // goto LABEL_458;
                    }
                    v516 = (int)(v516.getAsBoolean());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_460;
                    }
                    if (((int)v516) != 0) {
                        v517.m256i_i64[0] = v23;
                        if (CEb.class == 0) {
                            // goto LABEL_306;
                        }
                        if (CEb.class == 0) {
                            // goto LABEL_306;
                        }
                        v291 = env;
                        v517.m256i_i64[1] = NativeSupport.raw(a1, CEb.class, CEb.W);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_306;
                        }
                        if (dh.class == 0) {
                            // goto LABEL_306;
                        }
                        if (self.y == 0) {
                            // goto LABEL_306;
                        }
                        if (v517.m256i_i64[0] != 0) {
                            v517.m256i_i64[0].y(v517);
                            // goto LABEL_281;
                            // goto LABEL_306;
                        }
                        v291 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_306:
                        v304 = NativeSupport.exceptionOccurred();
                        // label LABEL_330:
                        v231 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_372;
                        }
                        if ((NativeSupport.raw(a1, v304, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_373;
                        }
                        v517.m256i_i64[0] = 0xF4F90793E25B956E;
                        v517.m256i_i64[1] = *((v521) + 1);
                        if (((int)(NativeSupport.raw(78572, v515))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_460;
                            }
                            if (lookup == 0) {
                                // goto LABEL_460;
                            }
                            v315 = Object.lookup();
                            // goto LABEL_460;
                            v239 = env;
                            if (Class.class == 0) {
                                // goto LABEL_455;
                            }
                            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v239 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_455;
                            }
                            NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
                            v239 = env;
                            if (String.class == 0) {
                                // goto LABEL_455;
                            }
                            NativeSupport.raw(a1, v317, 1, String.class);
                            v239 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_455;
                            }
                            NativeSupport.raw(a1, v317, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_460;
                            }
                            v324 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_460;
                            }
                            // goto LABEL_460;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_460;
                            }
                            v246 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_454;
                            }
                            v510 = NativeSupport.raw(a1, "a");
                            v315.findStatic();
                            // goto LABEL_460;
                            v239 = env;
                            if (Class.class == 0) {
                                // goto LABEL_455;
                            }
                            v329 = NativeSupport.raw(a1, 3, Class.class, 0, v510, v324, MethodHandles.Lookup.class);
                            v239 = env;
                            if (Object.class == 0) {
                                // goto LABEL_455;
                            }
                            NativeSupport.raw(a1, v329, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_460;
                            }
                            v255 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_458;
                            }
                            v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v329[1] = v335;
                            v329[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_460;
                            }
                            v338 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_460;
                            }
                            v239 = env;
                            if (Object.class == 0) {
                                // label LABEL_455:
                                v444 = NativeSupport.raw(a1);
                                // goto LABEL_461;
                            }
                            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v329);
                            v340[0] = v315;
                            v340[1] = "\u00ed";
                            v340[2] = v338;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_460;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_460;
                            }
                            v515 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_460;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_460;
                            }
                            v515 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_460;
                            }
                            v346 = NewGlobalRef(v515);
                            v515 = sub_46EF4360ED20(a1, 78572, v346);
                        }
                        v239 = env;
                        if (Object.class == 0) {
                            // goto LABEL_455;
                        }
                        v348 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v348[0] = v304;
                        if (Long.class == 0) {
                            // goto LABEL_460;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_460;
                        }
                        v353 = Long.valueOf();
                        v348[1] = v353;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_460;
                        }
                        v354 = Long.valueOf();
                        v348[2] = v354;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_460;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_460;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_460;
                        }
                        v358 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_460;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_460;
                        }
                        if (v358 != 0) {
                            Throw();
                            // goto LABEL_460;
                        }
                        // goto LABEL_456;
                        v304 = NativeSupport.raw(a1);
                        // goto LABEL_330;
                    }
                    // label LABEL_281:
                    *v517.m256i_i8 = v521;
                    if ((*((v521) + 1)) <= 0) {
                        if (((long)v521) == 0) {
                            // goto LABEL_311;
                        }
                        // goto LABEL_308;
                    }
                    if (((long)v521) == 0) {
                        v517.m256i_i64[0] = 0;
                        // goto LABEL_311;
                    }
                    if (v516 == 0) {
                        // label LABEL_288:
                        v517.m256i_i64[0] = v521;
                        // label LABEL_308:
                        if (v516 == 0) {
                            return false;
                        }
                        // label LABEL_311:
                        if (v516 != 0) {
                            v516.G();
                            return false;
                        }
                        // goto LABEL_527;
                        return false;
                    }
                    if (v516 != 0) {
                        v516.G();
                        // goto LABEL_288;
                    } else {
                        v307 = env;
                        if (NullPointerException.class == 0) {
                            v308 = NativeSupport.raw(a1);
                            // label LABEL_375:
                            v194 = env;
                            if ((NativeSupport.raw(a1, v308, IllegalArgumentException.class)) != 0) {
                                v517.m256i_i64[0] = 0xF4F90793E25B956E;
                                v517.m256i_i64[1] = *((v521) + 1);
                                if (((int)(NativeSupport.raw(78574, v515))) == 0) {
                                    v362 = Object.lookup();
                                    return false;
                                    v364 = new Class[3];
                                    v364[0] = MethodHandles.Lookup.class;
                                    v364[1] = String.class;
                                    v364[2] = MethodType.class;
                                    v371 = MethodType.methodType();
                                    return false;
                                    v362.findStatic();
                                    return false;
                                    v376 = new Class[3];
                                    v376[0] = Object.class;
                                    v376[1] = Long.TYPE;
                                    v376[2] = Long.TYPE;
                                    v385 = MethodType.methodType();
                                    v387 = new Object[3];
                                    v387[0] = v362;
                                    v387[1] = "\u00ed";
                                    v387[2] = v385;
                                    v515 = InternalUtil.invokeMethodHandle();
                                    v515 = InternalUtil.spreadOf();
                                    v393 = NewGlobalRef(v515);
                                    v515 = sub_46EF4360ED20(a1, 78574, v393);
                                }
                                v395 = new Object[3];
                                v395[0] = v308;
                                // goto LABEL_518;
                            }
                            // label LABEL_532:
                            v499 = env;
                            // goto LABEL_533;
                            // label LABEL_531:
                            NativeSupport.raw(a1);
                            // goto LABEL_532;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v308 = NativeSupport.exceptionOccurred();
                    // goto LABEL_375;
                }
                v517.m256i_i64[1] = 0;
                if (v521 < 0) {
                    // goto LABEL_321;
                }
                if (v516 == 0) {
                    // goto LABEL_321;
                }
                if (v516 != 0) {
                    v516.G();
                    // label LABEL_321:
                    v517.m256i_i64[0] = v521;
                    if (v516 == 0) {
                        return false;
                    }
                    if (v516 != 0) {
                        v516.G();
                        return false;
                    }
                    // goto LABEL_452;
                } else {
                    v311 = env;
                    if (NullPointerException.class == 0) {
                        v312 = NativeSupport.raw(a1);
                        // goto LABEL_410;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v312 = NativeSupport.exceptionOccurred();
                // label LABEL_410:
                v194 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v312, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_532;
                }
                v517.m256i_i64[0] = 0xF4F90793E25B956E;
                v517.m256i_i64[1] = *((v521) + 1);
                if (((int)(NativeSupport.raw(78569, v515))) == 0) {
                    v400 = Object.lookup();
                    return false;
                    v402 = new Class[3];
                    v402[0] = MethodHandles.Lookup.class;
                    v402[1] = String.class;
                    v402[2] = MethodType.class;
                    v409 = MethodType.methodType();
                    return false;
                    v400.findStatic();
                    return false;
                    v414 = new Class[3];
                    v414[0] = Object.class;
                    v414[1] = Long.TYPE;
                    v414[2] = Long.TYPE;
                    v423 = MethodType.methodType();
                    v425 = new Object[3];
                    v425[0] = v400;
                    v425[1] = "\u00ed";
                    v425[2] = v423;
                    v515 = InternalUtil.invokeMethodHandle();
                    v515 = InternalUtil.spreadOf();
                    v227 = NewGlobalRef(v515);
                    // label LABEL_441:
                    v515 = sub_46EF4360ED20(a1, 78569, v227);
                }
                // label LABEL_442:
                v432 = new Object[3];
                v432[0] = v312;
                v437 = Long.valueOf();
                v432[1] = v437;
                v438 = Long.valueOf();
                v432[2] = v438;
                v442 = InternalUtil.invokeSpread();
                if (v442 != 0) {
                    // label LABEL_526:
                    v499 = env;
                    // label LABEL_533:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_452:
                // label LABEL_529:
                return false;
                v153 = NativeSupport.raw(a1);
            } else {
                // label LABEL_180:
                v153 = NativeSupport.raw(a1);
            }
            // label LABEL_217:
            v231 = env;
            if ((NativeSupport.raw(a1, v153, IllegalArgumentException.class)) != 0) {
                // label LABEL_219:
                v517.m256i_i64[0] = 0xF4F90793E25B956E;
                v517.m256i_i64[1] = *((v521) + 1);
                if (((int)(NativeSupport.raw(78567, v515))) != 0) {
                    // goto LABEL_248;
                }
                if (Object.class == 0) {
                    // goto LABEL_293;
                }
                if (lookup == 0) {
                    // goto LABEL_293;
                }
                v233 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_460;
                }
                // label LABEL_293:
                v281 = NativeSupport.exceptionOccurred();
                // goto LABEL_294;
                v235 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v236 = NativeSupport.raw(a1, 3, Class.class, 0);
                v235 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
                v239 = env;
                if (String.class == 0) {
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, v236, 1, String.class);
                v239 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_455;
                }
                NativeSupport.raw(a1, v236, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_460;
                }
                v244 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_460;
                }
                // goto LABEL_460;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_460;
                }
                v246 = env;
                v509 = NativeSupport.raw(a1, "a");
                v233.findStatic();
                // goto LABEL_460;
                v239 = env;
                v250 = NativeSupport.raw(a1, 3, Class.class, 0, v509, v244, MethodHandles.Lookup.class);
                v239 = env;
                NativeSupport.raw(a1, v250, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_460;
                }
                v255 = env;
                v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v250[1] = v257;
                v250[2] = Long.TYPE;
                v260 = MethodType.methodType();
                v239 = env;
                v262 = NativeSupport.raw(a1, 3, Object.class, 0, v250);
                v262[0] = v233;
                v262[1] = "\u00ed";
                v262[2] = v260;
                v515 = InternalUtil.invokeMethodHandle();
                v515 = InternalUtil.spreadOf();
                v268 = NewGlobalRef(v515);
                v515 = sub_46EF4360ED20(a1, 78567, v268);
                // label LABEL_248:
                v235 = env;
                v270 = NativeSupport.raw(a1, 3, Object.class, 0);
                v270[0] = v153;
                v275 = Long.valueOf();
                v270[1] = v275;
                v276 = Long.valueOf();
                v270[2] = v276;
                v280 = InternalUtil.invokeSpread();
                if (v280 != 0) {
                    Throw();
                } else {
                    v296 = env;
                    if (NullPointerException.class == 0) {
                        v281 = NativeSupport.raw(a1);
                        // goto LABEL_294;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_293;
                // label LABEL_259:
                v281 = NativeSupport.raw(a1);
                // label LABEL_294:
                // goto LABEL_462;
                // goto LABEL_460;
                // goto LABEL_455;
                // label LABEL_460:
                v444 = NativeSupport.exceptionOccurred();
                // goto LABEL_461;
                // label LABEL_458:
                v444 = NativeSupport.raw(a1);
                // goto LABEL_461;
                // goto LABEL_455;
                // label LABEL_454:
                v444 = NativeSupport.raw(a1);
                // label LABEL_461:
                // goto LABEL_462;
            }
            // label LABEL_373:
            // goto LABEL_462;
            // label LABEL_372:
            NativeSupport.raw(a1);
            // goto LABEL_373;
            // goto LABEL_184;
        }
        v77 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_184;
        // goto LABEL_290;
        // goto LABEL_179;
    }

    // native EA: 0x46ef3bd2b850  (([Ljava/lang/Object;)La/zD;)
    // lift confidence: low
    private zD D(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            boolean v41;
            long v45;
            long v46;
            long v49;
            long v51;
            long v56;
            long v57;
            long v61;
            long v62;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v110;
            long v118;
            long v124;
            long v127;
            long v128;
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
            long v187;
            long v189;
            long v196;
            long v201;
            long v209;
            long v211;
            long v217;
            long v219;
            long v224;
            long v225;
            long v229;
            long v233;
            long v235;
            long v241;
            long v246;
            long v252;
            long v255;
            long v257;
            long v263;
            long v274;
            long v275;
            long v276;
            long v277;
            long v279;
            long v280;

        v277 = 1;
        if (arg0 == 0) {
            // goto LABEL_205;
        }
        if ((arg0.length <= 1) || (, , v277 = 0, arg0.length <= 0)) {
            // goto LABEL_206;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_206;
        }
        if (arg0[0] == 0) {
            // goto LABEL_205;
        }
        v276 = arg0[0].longValue();
        v15 = L1.a ^ v276;
        if (((int)(NativeSupport.raw(78579, v274))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v279 = v68.findStatic();
            return null;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "\u00ed";
            v93[2] = v91;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 78579, v99);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78580, v274))) == 0) {
            v101 = Object.lookup();
            return null;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v110 = MethodType.methodType();
            v279 = v101.findStatic();
            v118 = new Class[2];
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v101;
            v128[1] = "\u00ed";
            v128[2] = v127;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 78580, v132);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v41 = v27 == 0;
        if ((!v41) && (v39 == 0)) {
            return null;
        }
        if (G1.class == 0) {
            // goto LABEL_39;
        }
        if (G1.class == 0) {
            // goto LABEL_39;
        }
        v45 = env;
        if (G1.J == 0) {
            v46 = NativeSupport.raw(a1);
            // label LABEL_40:
            v49 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v46, IllegalArgumentException.class)) != 0) {
                    if (((int)(NativeSupport.raw(78582, v274))) == 0) {
                        v134 = Object.lookup();
                        return null;
                        v136 = new Class[3];
                        v136[0] = MethodHandles.Lookup.class;
                        v136[1] = String.class;
                        v136[2] = MethodType.class;
                        v143 = MethodType.methodType();
                        return null;
                        v134.findStatic();
                        return null;
                        v148 = new Class[3];
                        v148[0] = Object.class;
                        v148[1] = Long.TYPE;
                        v148[2] = Long.TYPE;
                        v157 = MethodType.methodType();
                        v159 = new Object[3];
                        v159[0] = v134;
                        v159[1] = "\u00ed";
                        v159[2] = v157;
                        v274 = InternalUtil.invokeMethodHandle();
                        v274 = InternalUtil.spreadOf();
                        v165 = NewGlobalRef(v274);
                        v274 = sub_46EF4360ED20(a1, 78582, v165);
                    }
                    v51 = new Object[3];
                    v51[0] = v46;
                    v56 = Long.valueOf();
                    v51[1] = v56;
                    v57 = Long.valueOf();
                    v51[2] = v57;
                    v61 = InternalUtil.invokeSpread();
                    if (v61 != 0) {
                        v62 = env;
                        // label LABEL_109:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_205;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v62 = env;
            // goto LABEL_109;
        }
        v276 = NativeSupport.raw(a1, G1.class, G1.J, &0x109A5ED81B46710D);
        if (NativeSupport.hasException()) {
            // label LABEL_39:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
        }
        if (v61 == v276) {
            return null;
        }
        if (((int)(NativeSupport.raw(78583, v274))) == 0) {
            v233 = Object.lookup();
            return null;
            v235 = new Class[3];
            v235[0] = MethodHandles.Lookup.class;
            v235[1] = String.class;
            v235[2] = MethodType.class;
            v241 = MethodType.methodType();
            return null;
            v280 = v233.findStatic();
            return null;
            v246 = new Class[2];
            v252 = GetStaticObjectField(Long.class);
            v246[0] = v252;
            v246[1] = Long.TYPE;
            v255 = MethodType.methodType();
            v257 = new Object[3];
            v257[0] = v233;
            v257[1] = "\u00ed";
            v257[2] = v255;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v263 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 78583, v263);
        }
        v167 = new Object[2];
        v172 = Long.valueOf();
        v167[0] = v172;
        v173 = Long.valueOf();
        v167[1] = v173;
        v177 = InternalUtil.invokeSpread();
        return null;
        v277 = tY.A(&CEb.W);
        if (v277 == 0) {
            // goto LABEL_205;
        }
        v277 = v277.w(v39);
        if (v277 == 0) {
            // label LABEL_205:
            // label LABEL_206:
            return null;
        }
        v277 = v277.Y();
        if (((int)(NativeSupport.raw(78584, v274))) == 0) {
            v187 = Object.lookup();
            return null;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v196 = MethodType.methodType();
            return null;
            v187.findStatic();
            return null;
            v201 = new Class[2];
            v201[0] = Long.TYPE;
            v201[1] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v187;
            v211[1] = "\u00d2";
            v211[2] = v209;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 78584, v217);
        }
        v219 = new Object[2];
        v224 = Long.valueOf();
        v219[0] = v224;
        v225 = Long.valueOf();
        v219[1] = v225;
        v229 = InternalUtil.invokeSpread();
        if (v177 != 0) {
            v275 = v177.p(arg0[1]);
            return null;
        }
        // goto LABEL_205;
    }

    // native EA: 0x46ef3bd2e830  (([Ljava/lang/Object;)Ljava/util/ArrayDeque;)
    // lift confidence: low
    private ArrayDeque r(Object[] arg0) {
            byte v11;
            long v14;
            byte v17;
            long v25;
            long v26;
            long v27;
            long v30;
            long v32;
            long v38;
            long v39;
            long v43;
            long v44;
            long v48;
            long v50;
            long v56;
            long v61;
            long v64;
            long v72;
            long v74;
            long v80;
            int v82;
            long v83;
            int v84;
            long v92;
            long v105;
            long v107;

        if (arg0 == 0) {
            // goto LABEL_99;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_100;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_35;
        }
        if (arg0[1] == 0) {
            // label LABEL_99:
            // label LABEL_100:
            return null;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof CP;
        if (v17 == 0) {
            // label LABEL_35:
            // goto LABEL_100;
        }
        if (dV.class == 0) {
            // goto LABEL_20;
        }
        if (dV.class == 0) {
            // goto LABEL_20;
        }
        v25 = env;
        if (dV.f == 0) {
            // goto LABEL_106;
        }
        v26 = NativeSupport.raw(a1, dV.class, dV.f);
        // label LABEL_20:
        v27 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        if (arg0[0] == 0) {
            // goto LABEL_81;
        }
        v82 = arg0[0].method();
        v107 = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (v26 == 0) {
            // label LABEL_81:
            // label LABEL_82:
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_20;
        }
        if ((v82 >= v26.length) || (v82 < 0)) {
            // goto LABEL_82;
        }
        v83 = GetPrimitiveArrayCritical(v26, 0);
        v84 = *(v83 + (4 * ((int)v82)));
        ReleasePrimitiveArrayCritical(v26, v83, 2);
        if (v84 == 2) {
            return null;
        }
        if (v84 != 1) {
            v92 = new IllegalArgumentException();
            if (v92 != 0) {
                if (v92 != 0) {
                    super.<init>(0);
                    v44 = env;
                    // label LABEL_38:
                    NativeSupport.raw(a1, v92);
                    return null;
                }
                // goto LABEL_99;
            }
            return null;
        }
        if (self == 0) {
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
        }
        if (L1.class == 0) {
            // goto LABEL_20;
        }
        v25 = env;
        NativeSupport.raw(a1, self, self.r);
        return null;
        // goto LABEL_20;
        // label LABEL_106:
        v27 = NativeSupport.raw(a1);
        // label LABEL_21:
        v30 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_37;
        }
        if ((NativeSupport.raw(a1, v27, IllegalArgumentException.class)) == 0) {
            // label LABEL_37:
            v44 = env;
            // goto LABEL_38;
        }
        if (((int)(NativeSupport.raw(78585, v105))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v48.findStatic();
            return null;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v48;
            v74[1] = "\u00ed";
            v74[2] = v72;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(a1, 78585, v80);
        }
        v32 = new Object[3];
        v32[0] = v27;
        v38 = Long.valueOf();
        v32[1] = v38;
        v39 = Long.valueOf();
        v32[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            v44 = env;
            // goto LABEL_38;
        }
        // goto LABEL_99;
    }

    // native EA: 0x46ef3bd2f9c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean g(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            byte v48;
            long v58;
            long v60;
            long v63;
            long v69;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v94;
            long v100;
            long v104;
            long v111;
            long v112;
            long v116;
            long v118;
            long v124;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v146;
            long v153;
            long v155;
            long v160;
            long v161;
            long v166;
            long v168;
            long v172;
            long v173;
            long v177;
            long v182;
            long v183;
            long v187;
            long v188;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v223;
            long v229;
            long v231;
            long v237;
            long v242;
            long v243;
            long v248;
            long v249;
            long v250;
            long v252;
            long v253;
            long v254;
            long v255;

        v250 = 0;
        if (arg0 == 0) {
            // goto LABEL_170;
        }
        if (arg0.length <= 0) {
            // goto LABEL_4;
        }
        v250 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_4;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // label LABEL_59:
            // goto LABEL_171;
        }
        if (arg0[3] == 0) {
            // goto LABEL_170;
        }
        v249 = arg0[3].longValue();
        v18 = L1.a ^ v249;
        if (((int)(NativeSupport.raw(78586, v253))) == 0) {
            v58 = Object.lookup();
            return false;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v69 = MethodType.methodType();
            v252 = v58.findStatic();
            return false;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00ed";
            v83[2] = v81;
            v253 = InternalUtil.invokeMethodHandle();
            v253 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 78586, v89);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78587, v253))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v91 = Object.lookup();
            // goto LABEL_89;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_114;
            }
            v94 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v94, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            NativeSupport.raw(a1, v94, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (L1.class == 0) {
                // goto LABEL_89;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v104 = env;
            if (self.findStatic == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_115;
            }
            v242 = NativeSupport.raw(a1, "a");
            v254 = v91.findStatic();
            // goto LABEL_89;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_114;
            }
            v255 = NativeSupport.raw(a1, 2, Class.class, 0, v242, v100);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v111 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_209;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[0] = v112;
            v255[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v33 = env;
            if (Object.class == 0) {
                // label LABEL_114:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_115;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
            v118[0] = v91;
            v118[1] = "\u00ed";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v253 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v253 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v124 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 78587, v124);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_114;
        }
        v34 = NativeSupport.raw(a1, 2, Object.class, 0, v20);
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v40 = Long.valueOf();
        v34[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v41 = Long.valueOf();
        v34[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_207;
        }
        if (CP.class == 0) {
            // label LABEL_89:
            v92 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        v48 = arg0[1] instanceof CP;
        if (v48 == 0) {
            // goto LABEL_207;
        }
        if (wN.class == 0) {
            // goto LABEL_89;
        }
        if (self.R == 0) {
            // goto LABEL_89;
        }
        if (v45 == 0) {
            // label LABEL_207:
            v111 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_89;
            // label LABEL_209:
            v92 = NativeSupport.raw(a1);
            // label LABEL_115:
            v127 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_174;
            }
            if ((NativeSupport.raw(a1, v92, IllegalArgumentException.class)) == 0) {
                // goto LABEL_175;
            }
            if (((int)(NativeSupport.raw(78588, v253))) != 0) {
                // label LABEL_118:
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Object.class, 0);
                v130[0] = v92;
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_134;
                }
                v136 = Long.valueOf();
                v130[1] = v136;
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v137 = Long.valueOf();
                v130[2] = v137;
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_134;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_134;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_134;
                }
                v141 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (v141 != 0) {
                    Throw();
                    // label LABEL_134:
                    v144 = NativeSupport.exceptionOccurred();
                    // goto LABEL_155;
                }
                v229 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_134;
                v144 = NativeSupport.raw(a1);
                // label LABEL_155:
                v127 = env;
                if ((NativeSupport.raw(a1, v144, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_158;
                }
                // label LABEL_175:
                v188 = env;
                // goto LABEL_176;
                // label LABEL_174:
                NativeSupport.raw(a1);
                // goto LABEL_175;
                // label LABEL_154:
                v144 = NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            if (Object.class == 0) {
                // goto LABEL_134;
            }
            if (lookup == 0) {
                // goto LABEL_134;
            }
            v143 = Object.lookup();
            // goto LABEL_134;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v129 = env;
            if (String.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v146, 1, String.class);
            v129 = env;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v146, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v155 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            v243 = NativeSupport.raw(a1, "a");
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (IllegalArgumentException.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_175;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v243, v153);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_153;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                v173 = NativeSupport.raw(a1);
                // goto LABEL_226;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            // label LABEL_153:
            // label LABEL_226:
            if ((v173 instanceof IllegalArgumentException) == 0) {
                v188 = env;
                // goto LABEL_176;
            }
            // label LABEL_158:
            if (((int)(NativeSupport.raw(78589, v253))) == 0) {
                v192 = Object.lookup();
                return false;
                v194 = new Class[3];
                v194[0] = MethodHandles.Lookup.class;
                v194[1] = String.class;
                v194[2] = MethodType.class;
                v201 = MethodType.methodType();
                return false;
                v192.findStatic();
                return false;
                v206 = new Class[3];
                v206[0] = Object.class;
                v206[1] = Long.TYPE;
                v206[2] = Long.TYPE;
                v215 = MethodType.methodType();
                v217 = new Object[3];
                v217[0] = v192;
                v217[1] = "\u00ed";
                v217[2] = v215;
                v253 = InternalUtil.invokeMethodHandle();
                v253 = InternalUtil.spreadOf();
                v223 = NewGlobalRef(v253);
                v253 = sub_46EF4360ED20(a1, 78589, v223);
            }
            v177 = new Object[3];
            v177[0] = v173;
            v182 = Long.valueOf();
            v177[1] = v182;
            v183 = Long.valueOf();
            v177[2] = v183;
            v187 = InternalUtil.invokeSpread();
            if (v187 != 0) {
                v188 = env;
                // label LABEL_176:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_170:
            // label LABEL_171:
            return false;
            v160 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v231[0] = v143;
            v231[1] = "\u00ed";
            v231[2] = v172;
            v253 = InternalUtil.invokeMethodHandle();
            v253 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 78588, v237);
            // goto LABEL_118;
            // goto LABEL_153;
            v173 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        v248 = v187.R(&0xC7841272E7E5A613);
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if ((v30 == 0) || (((int)v248) == 0)) {
            return false;
        }
        v249 = 2;
        if ((((int)v249) >= arg0.length) || (((int)v249) < 0)) {
            // label LABEL_4:
            // goto LABEL_171;
        }
        v248 = arg0[v249];
        if ((v248 instanceof ArrayDeque) == 0) {
            // goto LABEL_59;
        }
        v249 = G1.J(arg0[0]);
        if (v248 != 0) {
            v248.addLast(v249);
            return false;
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef3bd323d0  (([Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object R(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            byte v32;
            long v40;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v79;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v95;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v130;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;

        v137 = 2;
        if (arg0 == 0) {
            // goto LABEL_93;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_94;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_46;
        }
        if (arg0[2] == 0) {
            // label LABEL_93:
            // label LABEL_94:
            return null;
        }
        v136 = arg0[2].longValue();
        v17 = L1.a ^ v136;
        if (((int)(NativeSupport.raw(78590, v134))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v138 = v43.findStatic();
            return null;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "\u00ed";
            v68[2] = v66;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 78590, v74);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v137 = 0;
        if ((((int)v137) >= arg0.length) || (((int)v137) < 0)) {
            // goto LABEL_3;
        }
        v136 = arg0[v137];
        v32 = v136 instanceof ArrayDeque;
        if (v32 == 0) {
            // label LABEL_46:
            // goto LABEL_94;
        }
        if (v136 == 0) {
            // goto LABEL_93;
        }
        v136 = v136.pollFirst();
        if ((v29 == 0) || (v136 == 0)) {
            return null;
        }
        v136 = 1;
        if ((((int)v136) >= arg0.length) || (((int)v136) < 0)) {
        } else {
            v135 = arg0[v136];
            if (dh.class == 0) {
                // label LABEL_77:
                v79 = NativeSupport.exceptionOccurred();
                // goto LABEL_79;
            }
            if ((v135 instanceof dh) != 0) {
                if (CEb.class == 0) {
                    // goto LABEL_77;
                }
                if (CEb.class == 0) {
                    // goto LABEL_77;
                }
                v40 = env;
                if (CEb.W == 0) {
                    // goto LABEL_78;
                }
                v137 = NativeSupport.raw(a1, CEb.class, CEb.W);
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (dh.class == 0) {
                    // goto LABEL_77;
                }
                if (self.y == 0) {
                    // goto LABEL_77;
                }
                if (v135 != 0) {
                    v135.y(v136);
                    return null;
                    // goto LABEL_77;
                }
        }
        }
        v40 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_77;
        // label LABEL_78:
        v79 = NativeSupport.raw(a1);
        // label LABEL_79:
        v82 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if ((NativeSupport.raw(a1, v79, IllegalArgumentException.class)) == 0) {
            // label LABEL_98:
            v95 = env;
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(78592, v134))) == 0) {
            v99 = Object.lookup();
            return null;
            v101 = new Class[3];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v108 = MethodType.methodType();
            return null;
            v99.findStatic();
            return null;
            v113 = new Class[3];
            v113[0] = Object.class;
            v113[1] = Long.TYPE;
            v113[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v99;
            v124[1] = "\u00ed";
            v124[2] = v122;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 78592, v130);
        }
        v84 = new Object[3];
        v84[0] = v79;
        v89 = Long.valueOf();
        v84[1] = v89;
        v90 = Long.valueOf();
        v84[2] = v90;
        v94 = InternalUtil.invokeSpread();
        if (v94 != 0) {
            v95 = env;
            // label LABEL_99:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_93;
    }

    // native EA: 0x46ef3bd33ac0  (()La/CEp;)
    // lift confidence: high
    public CEp f() {
            return self.o;
    }

    // native EA: 0x46ef3bd33bc0  (()La/Ga;)
    // lift confidence: high
    public Ga T() {
            return self.t;
    }

    // native EA: 0x46ef3bd33cc0  (()La/Wd;)
    // lift confidence: high
    public Wd k() {
            return self.B;
    }

    // native EA: 0x46ef3bd33dc0  ((JLjava/lang/Object;La/CP;Ljava/util/ArrayDeque;)Z)
    // lift confidence: low
    private boolean lambda$simulateClick$0(long arg0, Object arg1, CP arg2, ArrayDeque arg3) {
            long v18;
            long v28;

        v18 = Long.valueOf((arg0 ^ L1.a) ^ 0x240F9606BA93);
        // [invalid target] (arg0 ^ L1.a) ^ 0x240F9606BA93[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_21;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_21;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_21;
        }
        arg1[0] = /*value unresolved*/ null;
        v28 = self.g(arg1);
        return false;
        // label LABEL_21:
    }

    // native EA: 0x46ef3bd341f0  ((La/eK;)Z)
    // lift confidence: high
    private boolean lambda$breakBlock$0(eK arg0) {
            long v12;

        if (self.t != 0) {
            v12 = self.t.Q(arg0);
        }
            return (v12 = self.t.Q(arg0) != 0);
    }

    // native EA: 0x46ef3bd343d0  ((La/Lf;)Z)
    // lift confidence: high
    private boolean lambda$useItem$0(Lf arg0) {
            long v12;

        if (self.B != 0) {
            v12 = self.B.j(arg0);
        }
            return (v12 = self.B.j(arg0) != 0);
    }

    // native EA: 0x46ef3bd345b0  ((JZLa/SI;)Z)
    // lift confidence: low
    private boolean lambda$attackEntity$0(long arg0, boolean arg1, SI arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v28;
            long v32;
            byte v37;
            long v41;
            long v44;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v78;
            long v79;
            long v97;
            long v99;
            long v104;
            long v105;
            long v107;
            long v112;
            long v120;
            long v126;
            long v129;
            long v133;
            long v139;
            long v142;
            long v144;
            long v149;
            long v150;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v191;
            long v192;
            long v194;
            long v196;
            long v197;
            long v200;
            long v203;

        v12 = L1.a ^ arg0;
        if (((int)(NativeSupport.raw(78593, v196))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v200 = v41.findStatic();
            return false;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v41;
            v68[1] = "\u00ed";
            v68[2] = v66;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 78593, v74);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v197 = arg1;
        if (v24 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(78595, v196))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v78 = Object.lookup();
            // goto LABEL_73;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v203 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (L1.class == 0) {
                // goto LABEL_73;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_73;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_73;
            }
            if (Boolean.class == 0) {
                // goto LABEL_73;
            }
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v200 = NativeSupport.raw(a1, 1, Class.class, 0);
            v27 = env;
            if (SI.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v200, 0, SI.class);
            if (MethodType.class == 0) {
                // label LABEL_73:
                v79 = NativeSupport.exceptionOccurred();
                // goto LABEL_124;
            }
            v191 = (int)(((int)(v200 >>> 32)) >>> 32);
            v97 = MethodType.methodType();
            v99 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            v194 = NativeSupport.raw(a1, "lambda$attackEntity$1");
            v191 = 5;
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v107 = NativeSupport.raw(a1, 0, Class.class, 0, v191, L1.class, v194, v97);
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (CallSite.class == 0) {
                // goto LABEL_73;
            }
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v112 = NativeSupport.raw(a1, 6, Class.class, 0, v107);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v112, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v112, 2, MethodType.class);
            v112[3] = MethodType.class;
            v27 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v112, 4, MethodHandle.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v112, 5, MethodType.class);
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_73;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v99 = env;
            if (self.findStatic == 0) {
                // label LABEL_90:
                v79 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v192 = NativeSupport.raw(a1, "metafactory");
            v78.findStatic();
            // goto LABEL_73;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v126 = NativeSupport.raw(a1, 2, Class.class, 0, v192, v120);
            v126[0] = L1.class;
            v27 = env;
            if (SI.class == 0) {
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, v126, 1, SI.class);
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v27 = env;
            if (Object.class == 0) {
                // label LABEL_123:
                v79 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v133 = NativeSupport.raw(a1, 6, Object.class, 0, v126);
            v133[0] = v78;
            v133[1] = "get";
            v133[2] = v129;
            v133[3] = v203;
            v133[4] = v105;
            v133[5] = v200;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v196 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v196 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v139 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 78595, v139);
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        v28[0] = self;
        v28[1] = arg2;
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (XG.class == 0) {
            // goto LABEL_73;
        }
        if (XG.class == 0) {
            // goto LABEL_73;
        }
        v27 = env;
        v197 = NativeSupport.raw(a1, XG.class, XG.y, v32);
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Boolean.class == 0) {
            // goto LABEL_73;
        }
        v37 = v197 instanceof Boolean;
        if (v37 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_73;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_73;
            }
            if (v197 != 0) {
                v197 = (int)(v197.booleanValue());
                return false;
                // goto LABEL_73;
            }
        }
        v104 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_73;
        v79 = NativeSupport.raw(a1);
        // label LABEL_124:
        v142 = env;
        if (IllegalArgumentException.class != 0) {
            if ((NativeSupport.raw(a1, v79, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(78596, v196))) == 0) {
                    v156 = Object.lookup();
                    return false;
                    v158 = new Class[3];
                    v158[0] = MethodHandles.Lookup.class;
                    v158[1] = String.class;
                    v158[2] = MethodType.class;
                    v165 = MethodType.methodType();
                    return false;
                    v156.findStatic();
                    return false;
                    v170 = new Class[3];
                    v170[0] = Object.class;
                    v170[1] = Long.TYPE;
                    v170[2] = Long.TYPE;
                    v179 = MethodType.methodType();
                    v181 = new Object[3];
                    v181[0] = v156;
                    v181[1] = "\u00ed";
                    v181[2] = v179;
                    v196 = InternalUtil.invokeMethodHandle();
                    v196 = InternalUtil.spreadOf();
                    v187 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(a1, 78596, v187);
                }
                v144 = new Object[3];
                v144[0] = v79;
                v149 = Long.valueOf();
                v144[1] = v149;
                v150 = Long.valueOf();
                v144[2] = v150;
                v154 = InternalUtil.invokeSpread();
                if (v154 != 0) {
                    Throw();
                    return false;
                }
                // label LABEL_168:
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v79);
        return false;
        // goto LABEL_123;
        if (v154.o != 0) {
            v197 = v154.o.y(&0);
            return false;
        }
        // goto LABEL_168;
    }

    // native EA: 0x46ef3bd36710  ((La/SI;)Ljava/lang/Boolean;)
    // lift confidence: high
    private Boolean lambda$attackEntity$1(SI arg0) {
            long v15;

        if (self.o != 0) {
            v15 = self.o.y(0, arg0);
            v15 = Boolean.valueOf(v15);
        }
            return v15 = Boolean.valueOf(v15);
    }

    // native EA: 0x46ef3bd36980  ((La/CJA;)Z)
    // lift confidence: high
    private boolean lambda$performAttack$0(CJA arg0) {
            long v12;

        if (self.o != 0) {
            v12 = self.o.R(arg0);
        }
            return (v12 = self.o.R(arg0) != 0);
    }

    public static void u(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] s() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bd36b60  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bd36b70  ((JJ)I)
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
        if (L1.class == 0) {
            // goto LABEL_138;
        }
        if (L1.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (L1.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= L1.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (L1.d[0] != 0) {
            // goto LABEL_7;
        }
        if (L1.class == 0) {
            // goto LABEL_138;
        }
        if (L1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (L1.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= L1.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((L1.c[0] != 0) && ((L1.c[0] instanceof String) != 0)) {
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
                    v62 = ((-51) + ((v5 >> 35) & 0x7F)) + ((((-51) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = L1.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (L1.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = L1.c[0].toCharArray();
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
                        if (L1.class == 0) {
                            break;
                        }
                        if (L1.d == 0) {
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
                        if (L1.d == 0) {
                            // goto LABEL_135;
                        }
                        L1.d[(int)v6] = v50;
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

    // native EA: 0x46ef3bd37a30  (()V)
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
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            Object[] v172 = new Object[31];
            Object[] v182 = new Object[2];
            Object[] v184 = new Object[3];
            Object[] v186 = new Object[4];
            Object[] v188 = new Object[5];
            Object[] v191 = new Object[8];
            Object[] v194 = new Object[8];
            Object[] v197 = new Object[8];
            Object[] v200 = new Object[8];
            Object[] v203 = new Object[4];
            Object[] v204 = new Object[8];
            Object[] v206 = new Object[8];
            Object[] v208 = new Object[8];
            Object[] v210 = new Object[6];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[6];
            Object[] v214 = new Object[6];
            Object[] v215 = new Object[6];
            Object[] v216 = new Object[11];

        if (((int)(NativeSupport.raw(78597, v170))) != 0) {
            if (L1.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x20050004E0024);
            v170 = v35.intern();
            v37 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(env, 78597, v37);
            if (L1.c == 0) {
                // goto LABEL_70;
            }
        }
        L1.c[0] = v170;
        if (((int)(NativeSupport.raw(78598, v169))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v169 = v39.intern();
            v41 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(env, 78598, v41);
        }
        L1.c[1] = v169;
        if (((int)(NativeSupport.raw(78599, v168))) != 0) {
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
            v42 = NativeSupport.newString(stack);
            v168 = v42.intern();
            v44 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 78599, v44);
        }
        L1.c[2] = v168;
        if (((int)(NativeSupport.raw(78600, v167))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0xC005200370013);
            v167 = v45.intern();
            v47 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 78600, v47);
        }
        L1.c[3] = v167;
        if (((int)(NativeSupport.raw(78601, v166))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x1F001100140000);
            v166 = v48.intern();
            v50 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(env, 78601, v50);
        }
        L1.c[4] = v166;
        if (((int)(NativeSupport.raw(78602, v165))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x4C005400110003);
            v165 = v51.intern();
            v53 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 78602, v53);
        }
        L1.c[5] = v165;
        if (((int)(NativeSupport.raw(78603, v164))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v164 = v54.intern();
            v56 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(env, 78603, v56);
        }
        L1.c[6] = v164;
        if (((int)(NativeSupport.raw(78604, v163))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v163 = v57.intern();
            v59 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(env, 78604, v59);
        }
        L1.c[7] = v163;
        if (((int)(NativeSupport.raw(78605, v162))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&6488152);
            v162 = v60.intern();
            v62 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(env, 78605, v62);
        }
        L1.c[8] = v162;
        L1.c[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(78606, v161))) != 0) {
            if (L1.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v161 = v63.intern();
            v65 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(env, 78606, v65);
            if (L1.d == 0) {
                // goto LABEL_70;
            }
        }
        L1.d[9] = v161;
        if (((int)(NativeSupport.raw(78607, v160))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x1007200210064);
            v160 = v66.intern();
            v68 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(env, 78607, v68);
        }
        L1.c[10] = v160;
        L1.c[11] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(78608, v159))) != 0) {
            if (L1.d != 0) {
                // goto LABEL_54;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v159 = v69.intern();
            v71 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(env, 78608, v71);
            if (L1.d != 0) {
                // label LABEL_54:
                L1.d[11] = v159;
                if (((int)(NativeSupport.raw(78609, v158))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x350045000B0037);
                    v158 = v72.intern();
                    v74 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 78609, v74);
                }
                L1.c[12] = v158;
                if (((int)(NativeSupport.raw(78610, v157))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x2A0038002C005F);
                    v157 = v75.intern();
                    v77 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 78610, v77);
                }
                L1.c[13] = v157;
                if (((int)(NativeSupport.raw(78611, v156))) != 0) {
                } else {
                    __rdtsc();
                    v78 = NativeSupport.newString(&0x40079004D0047);
                    v156 = v78.intern();
                    v80 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 78611, v80);
                }
                L1.c[14] = v156;
                if (((int)(NativeSupport.raw(78612, v155))) != 0) {
                } else {
                    __rdtsc();
                    v81 = NativeSupport.newString(&0x38001B0071007F);
                    v155 = v81.intern();
                    v83 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 78612, v83);
                }
                L1.c[15] = v155;
                if (((int)(NativeSupport.raw(78613, v154))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v154 = v85.intern();
                    v87 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 78613, v87);
                }
                L1.c[16] = v154;
                if (((int)(NativeSupport.raw(78614, v153))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v153 = v89.intern();
                    v91 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 78614, v91);
                }
                L1.c[17] = v153;
                if (((int)(NativeSupport.raw(78615, v152))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v152 = v93.intern();
                    v95 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 78615, v95);
                }
                L1.c[18] = v152;
                if (((int)(NativeSupport.raw(78616, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v151 = v97.intern();
                    v99 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 78616, v99);
                }
                L1.c[19] = v151;
                if (((int)(NativeSupport.raw(78617, v150))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v150 = v101.intern();
                    v103 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 78617, v103);
                }
                L1.c[20] = v150;
                if (((int)(NativeSupport.raw(78618, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v149 = v105.intern();
                    v107 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 78618, v107);
                }
                L1.c[21] = v149;
                if (((int)(NativeSupport.raw(78619, v148))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v148 = v109.intern();
                    v111 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 78619, v111);
                }
                L1.c[22] = v148;
                if (((int)(NativeSupport.raw(78620, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v147 = v113.intern();
                    v115 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 78620, v115);
                }
                L1.c[23] = v147;
                if (((int)(NativeSupport.raw(78621, v146))) != 0) {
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
                    v117 = NativeSupport.newString(stack);
                    v146 = v117.intern();
                    v119 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 78621, v119);
                }
                L1.c[24] = v146;
                if (((int)(NativeSupport.raw(78622, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v145 = v121.intern();
                    v123 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 78622, v123);
                }
                L1.c[25] = v145;
                if (((int)(NativeSupport.raw(78623, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v125 = NativeSupport.newString(stack);
                    v144 = v125.intern();
                    v127 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 78623, v127);
                }
                L1.c[26] = v144;
                if (((int)(NativeSupport.raw(78624, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v129 = NativeSupport.newString(stack);
                    v143 = v129.intern();
                    v131 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 78624, v131);
                }
                L1.c[27] = v143;
                if (((int)(NativeSupport.raw(78625, v142))) != 0) {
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
                    v133 = NativeSupport.newString(stack);
                    v142 = v133.intern();
                    v135 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 78625, v135);
                }
                L1.c[28] = v142;
                if (((int)(NativeSupport.raw(78626, v141))) != 0) {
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
                    v137 = NativeSupport.newString(stack);
                    v141 = v137.intern();
                    v139 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 78626, v139);
                }
                L1.c[29] = v141;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3bd3ab90  ((JJ)Ljava/lang/Class;)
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

        v53 = L1.a(arg0);
        v54 = v53;
        if (L1.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= L1.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((L1.c[0] == 0) || (v15 = L1.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((L1.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (L1.class == 0) {
            // goto LABEL_41;
        }
        if (L1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (L1.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, L1.class, L1.d);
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
        if (L1.class == 0) {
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
        if (L1.class == 0) {
            // goto LABEL_41;
        }
        if (L1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, L1.class, L1.c);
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

    // native EA: 0x46ef3bd3b370  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bd3b7f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        v30 = L1.a(arg0);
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
                if (L1.class == 0) {
                    // goto LABEL_4;
                }
                if (L1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = L1.b(v30);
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

    // native EA: 0x46ef3bd3bbd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        v150 = L1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (L1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (L1.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= L1.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (L1.c[0] != 0) {
            v16 = L1.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (L1.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (L1.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < L1.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (L1.d[0] != 0) {
                        v150 = L1.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (L1.d[0] != 0) {
                            v150 = L1.d[0].substring(v151);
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
                            if (L1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (L1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = L1.b(v150);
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
                            if (L1.d[0] != 0) {
                                v150 = L1.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (L1.d[0] != 0) {
                                    v150 = L1.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (L1.d[0] != 0) {
                                        v150 = L1.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = L1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (L1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = L1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (L1.c == 0) {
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
                                                if (L1.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                L1.c[(int)v151] = v124;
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
                                                        if (L1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (L1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = L1.b(v150);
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
                                            if (L1.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = L1.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(78627, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 78627, v94);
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
                                                if (((int)(NativeSupport.raw(78628, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 78628, v148);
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
                                            if (L1.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = L1.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = L1.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (L1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (L1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = L1.b(&0x18EA8A6D3F5A8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = L1.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (L1.class == 0) {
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
        v108 = L1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (L1.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = L1.c[0].getKey();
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

    // native EA: 0x46ef3bd3dbe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bd3e360  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        v37 = L1.a(arg0);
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
                if (L1.class == 0) {
                    // goto LABEL_4;
                }
                if (L1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = L1.b(v37);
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

    // native EA: 0x46ef3bd3e7c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        v315 = L1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (L1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (L1.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= L1.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((L1.c[0] == 0) || (v16 = L1.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = L1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (L1.c[0] != 0) {
                v315 = L1.c[0].getKey();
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
        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.b == 0) {
            // goto LABEL_4;
        }
        v315 = L1.b(v315);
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
                if (L1.class == 0) {
                    // goto LABEL_4;
                }
                if (L1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = L1.b(v315);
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
        if (L1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (L1.a == 0) {
                // goto LABEL_4;
            }
            v315 = L1.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(78629, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 78629, v105);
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
                v315 = L1.b(&0x18EA8A6D3F5A8);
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
                            if (L1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (L1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = L1.b(v315);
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
                        if (L1.c == 0) {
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
                        if (L1.c == 0) {
                            // goto LABEL_289;
                        }
                        L1.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(78630, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 78630, v172);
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
                        if (((int)(NativeSupport.raw(78631, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 78631, v197);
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
                        if (L1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = L1.c[0].getName();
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
                        if (L1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = L1.c[0].getName();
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
                                if (((int)(NativeSupport.raw(78632, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 78632, v223);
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
                        if (L1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (L1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = L1.b(&0x18EA8A6D3F5A8);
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
            if (L1.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bd41ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 210)) > 0x1A) || (, !(_bittest(&67109889, (int)(v139 + 46))))) {
            if (((int)v139) != 115) {
                if (L1.class == 0) {
                    // goto LABEL_19;
                }
                if (L1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (L1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, L1.class, L1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (L1.c == 0) {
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
                v139 = NativeSupport.raw(a1, L1.class, L1.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (L1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, L1.class, L1.a, arg4);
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
                                    if (v139 == 237) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 207) {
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
        if (L1.class == 0) {
            // goto LABEL_19;
        }
        if (L1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, L1.class, L1.c, arg4);
        v20 = env;
        if (L1.c == 0) {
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
        v139 = NativeSupport.raw(a1, L1.class, L1.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (L1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, L1.class, L1.a, arg4);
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
                            case 115:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 220:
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
        if (((int)(NativeSupport.raw(78633, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 78633, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(78634, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 78634, v111);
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
        if (((int)(NativeSupport.raw(78635, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 78635, v114);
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

    // native EA: 0x46ef3bd43af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = L1.a(arg0);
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

    // native EA: 0x46ef3bd44170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (L1.class == 0) {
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
        if (L1.class == 0) {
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
        if (((int)(NativeSupport.raw(78636, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 78636, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(78637, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 78637, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(78638, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 78638, v79);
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
            super.<init>(v86, L1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bd45320  (()V)
    // lift confidence: low
    private static void _19fb54f0d92beee4e50ad1551d69f014() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v40;
            long v44;
            long v46;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v99;
            long v101;
            long v103;
            long v110;
            long v118;
            long v125;
            long v128;
            long v130;
            long v136;
            long v137;
            long v139;
            int v141;
            long v151;
            long v157;
            long v165;
            long v168;
            long v171;
            long v174;
            long v180;
            int v181;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v209;
            byte v217;
            byte v218;
            byte v219;
            long v222;
            long v224;
            long v225;
            long v226;
            long v232;
            int v233;
            Object[] v235 = new Object[4];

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
            // goto LABEL_198;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Yh == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (L1.class == 0) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        L1.a = odd.Yh(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = L1.a ^ 0x216FD445BF8B;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (L1.c == 0) {
            // goto LABEL_4;
        }
        L1.c = new Object[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (L1.d == 0) {
            // goto LABEL_4;
        }
        L1.d = new String[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (L1.a == 0) {
            // goto LABEL_4;
        }
        L1.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(78639, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v54 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v56[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v226 = v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00ed";
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v85 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 78639, v85);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(78640, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v101 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v103 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v103[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v103[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v103[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v110 = MethodType.methodType();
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
            v101.findStatic();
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
            v118 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v125 = GetStaticObjectField(Long.class);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v130 = new Object[3];
            v130[0] = v101;
            v130[1] = "\u00ed";
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 78640, v136);
        }
        v87 = new Object[3];
        v87[0] = new int[1];
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        InternalUtil.invokeSpread();
        // label LABEL_39:
        if (((int)(NativeSupport.raw(78641, v225))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v225 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v225);
            v35 = sub_46EF4360ED20(env, 78641, v99);
        }
        v39 = Cipher.getInstance(v35);
        if (((int)(NativeSupport.raw(78642, v224))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v224 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v224);
            v40 = sub_46EF4360ED20(env, 78642, v139);
        }
        v44 = new byte[8];
        if (v44 != 0) {
            v46 = HIBYTE(L1.a);
            v209 = (int)(((int)(v46 >>> 32)) >>> 32);
            v209 = (byte)v46;
            if ((((int)0) >= v44.length) || (((int)0) < 0)) {
                // label LABEL_201:
                // label LABEL_199:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v44, (int)0, 1, v209);
            while (1) {
                v209 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v44 == 0) {
                    break;
                }
                if ((((int)1) >= v44.length) || (((int)1) < 0)) {
                    // goto LABEL_201;
                }
                NativeSupport.setByteArrayRegion(v44, (int)1, 1, v209);
                if (0 >= 0xFF) {
                    v232 = Cipher.getInstance(v35);
                    v233 = SecretKeyFactory.getInstance(v40);
                    SecretKeyFactory.getInstance(v40) = v233;
                } else {
                    v141 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v44 == 0) {
                        break;
                    }
                    super.<init>(v44);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v40)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v151 = new IvParameterSpec();
                    if (v151 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v151 == 0) {
                        break;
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
                    if (v232 == 0) {
                        break;
                    }
                    v232.init(2, SecretKeyFactory.getInstance(v40).generateSecret(v44), v151);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v157 = new byte[8];
                    if (v157 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_201;
                    }
                    v219 = (int)(SHIBYTE(0xBFA5CE1869927A76));
                    NativeSupport.setByteArrayRegion(v157, (int)0, 1, v219);
                    if (((int)1) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_201;
                    }
                    v218 = (int)(SBYTE6(0xBFA5CE1869927A76));
                    NativeSupport.setByteArrayRegion(v157, (int)1, 1, v218);
                    if (((int)2) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_201;
                    }
                    v217 = (int)(SBYTE5(0xBFA5CE1869927A76));
                    NativeSupport.setByteArrayRegion(v157, (int)2, 1, v217);
                    v165 = (int)(0xBFA5CE1869927A76 >>> 32);
                    v165 = SBYTE4(0xBFA5CE1869927A76);
                    if (((int)3) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)3, 1, v165);
                    v168 = 0xBFA5CE1869927A76 >> 24;
                    v168 = SBYTE3(0xBFA5CE1869927A76);
                    if (((int)4) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)4, 1, v168);
                    v171 = 0xBFA5CE1869927A76 >> 16;
                    v171 = SBYTE2(0xBFA5CE1869927A76);
                    if (((int)5) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)5, 1, v171);
                    v174 = 0xBFA5CE1869927A76 >> 8;
                    v174 = SBYTE1(0xBFA5CE1869927A76);
                    if (((int)6) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)6, 1, v174);
                    if ((((int)7) >= v157.length) || (((int)7) < 0)) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)7, 1, &0xBFA5CE1869927A76);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v39 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v180 = v39.doFinal(v157);
                    if ((v39.doFinal(v157)) == 0) {
                        break;
                    }
                    v181 = v39.doFinal(v157).length;
                    if ((((int)0) < v181) && (((int)0) >= 0)) {
                        v182 = GetPrimitiveArrayCritical(v180, 0);
                        ReleasePrimitiveArrayCritical(v180, v182, 2);
                        if ((((int)1) < v180.length) && (((int)1) >= 0)) {
                            v184 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v184, 2);
                            if ((((int)2) < v180.length) && (((int)2) >= 0)) {
                                v186 = GetPrimitiveArrayCritical(v180, 0);
                                ReleasePrimitiveArrayCritical(v180, v186, 2);
                                if ((((int)3) < v180.length) && (((int)3) >= 0)) {
                                    v188 = GetPrimitiveArrayCritical(v180, 0);
                                    ReleasePrimitiveArrayCritical(v180, v188, 2);
                                    if ((((int)4) < v180.length) && (((int)4) >= 0)) {
                                        v190 = GetPrimitiveArrayCritical(v180, 0);
                                        ReleasePrimitiveArrayCritical(v180, v190, 2);
                                        if ((((int)5) < v180.length) && (((int)5) >= 0)) {
                                            v192 = GetPrimitiveArrayCritical(v180, 0);
                                            ReleasePrimitiveArrayCritical(v180, v192, 2);
                                            if ((((int)6) < v180.length) && (((int)6) >= 0)) {
                                                v194 = GetPrimitiveArrayCritical(v180, 0);
                                                ReleasePrimitiveArrayCritical(v180, v194, 2);
                                                if ((((int)7) < v180.length) && (((int)7) >= 0)) {
                                                    v196 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v196, 2);
                                                    if ((v141 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    L1.b = 0xBFA5CE1869927A76;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_201;
                }
            }
            // label LABEL_198:
            // goto LABEL_199;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
