package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uN  (readable: HighJump)
// module: High Jump
public class uN extends xC {

    private bZ j; // La/bZ;
    private ri O; // La/ri;
    private ri n; // La/ri;
    private bN v; // La/bN;
    private bN q; // La/bN;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public uN() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef413e2630  ((La/JS;)V)
    // lift confidence: low
    public void E(JS arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v23;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            byte v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v57;
            long v62;
            long v63;
            long v67;
            long v70;
            long v72;
            long v78;
            long v86;
            long v99;
            long v101;
            long v105;
            long v107;
            long v112;
            long v117;
            long v118;
            long v123;
            long v125;
            long v128;
            long v134;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v163;
            long v164;
            long v166;
            long v168;
            byte v170;
            long v172;
            long v173;
            long v175;
            long v176;
            long v178;
            long v179;
            long v181;
            long v184;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            long v200;
            long v201;
            long v203;
            long v206;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v221;
            long v222;
            long v226;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v241;
            long v243;
            long v245;
            long v248;
            long v250;
            long v257;
            long v262;
            long v265;
            long v273;
            long v275;
            long v281;
            long v285;
            byte v289;
            long v292;
            long v293;
            long v299;
            long v301;
            long v305;
            long v307;
            long v313;
            long v317;
            long v319;
            long v325;
            long v327;
            long v328;
            long v334;
            long v338;
            long v343;
            long v345;
            long v346;
            long v350;
            long v354;
            long v356;
            long v362;
            long v365;
            long v366;
            long v369;
            long v373;
            long v375;
            long v380;
            long v381;
            long v386;
            long v388;
            long v392;
            long v393;
            long v395;
            long v398;
            long v402;
            long v404;
            long v409;
            long v410;
            long v415;
            long v417;
            long v421;
            long v422;
            long v425;
            long v431;
            long v432;
            long v436;
            long v439;
            long v441;
            long v448;
            long v453;
            long v456;
            long v464;
            long v466;
            long v473;
            long v474;
            long v481;
            long v483;
            long v488;
            long v489;
            long v494;
            long v496;
            long v500;
            long v501;
            long v503;
            long v505;
            long v507;
            long v509;
            long v510;
            long v516;
            long v517;
            long v518;
            long v522;
            long v524;
            long v530;
            long v538;
            long v541;
            long v550;
            long v552;
            long v558;
            long v560;
            long v561;
            long v564;
            long v570;
            long v573;
            long v579;
            long v582;
            long v588;
            long v590;
            long v595;
            long v596;
            long v599;
            long v602;
            long v604;
            long v608;
            long v609;
            long v614;
            long v615;
            long v619;
            long v621;
            long v627;
            long v629;
            long v631;
            long v633;
            long v635;
            long v641;
            long v642;
            long v647;
            long v648;
            long v651;
            long v653;
            long v654;
            long v660;
            long v664;
            long v667;
            long v672;
            long v675;
            long v677;
            long v683;
            long v685;
            long v687;
            long v693;
            long v701;
            long v710;
            long v712;
            long v718;
            long v721;
            long v724;
            long v727;
            long v734;
            long v739;
            long v741;
            long v744;
            long v746;
            long v752;
            long v755;
            long v761;
            long v762;
            long v764;
            long v768;
            long v770;
            long v771;
            byte v774;
            long v775;
            long v784;
            long v786;
            long v790;
            long v793;
            long v797;
            long v798;
            long v805;
            long v806;
            long v807;
            long v808;
            long v809;

        if (((int)(NativeSupport.raw(14779, v805))) == 0) {
            v123 = Object.lookup();
            return;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v134 = MethodType.methodType();
            v806 = v123.findStatic();
            return;
            v137 = new Class[2];
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "\u00d5";
            v148[2] = v146;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14779, v154);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            if (((int)(NativeSupport.raw(14782, v805))) != 0) {
                // goto LABEL_134;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v178 = Object.lookup();
            // goto LABEL_159;
            v327 = env;
            if (Class.class == 0) {
                // goto LABEL_335;
            }
            v328 = NativeSupport.raw(a1, 3, Class.class, 0);
            v327 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v328, 0, MethodHandles.Lookup.class);
            v327 = env;
            if (String.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v328, 1, String.class);
            v327 = env;
            if (MethodType.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v328, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_159;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (uN.class == 0) {
                // goto LABEL_159;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v338 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v178.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_159;
                }
                v343 = env;
                v807 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v327 = env;
                // label LABEL_335:
                v179 = NativeSupport.raw(a1);
                // goto LABEL_160;
                NativeSupport.raw(a1, v345, 0, v346);
                if (Long.class == 0) {
                    // goto LABEL_159;
                }
                v343 = env;
                v350 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v345[1] = v350;
                v345[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_159;
                }
                v354 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                v327 = env;
                v356 = NativeSupport.raw(a1, 3, Object.class, 0, v345, v334);
                v356[0] = v178;
                v356[1] = "\u00e0";
                v356[2] = v354;
                if (InternalUtil.class == 0) {
                    // goto LABEL_159;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_159;
                }
                v805 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_159;
                }
                v805 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                v362 = NewGlobalRef(v805);
                v805 = sub_46EF4360ED20(a1, 14782, v362);
                // label LABEL_134:
                v156 = env;
                if (Object.class == 0) {
                    v222 = NativeSupport.raw(a1);
                    // label LABEL_200:
                    v181 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_699;
                    }
                    if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                        v285 = env;
                        // label LABEL_257:
                        v289 = NativeSupport.raw(a1, v222, Pl.class);
                        // label LABEL_359:
                        if (v289 == 0) {
                            // goto LABEL_700;
                        }
                        // goto LABEL_360;
                    }
                    // label LABEL_202:
                    if (((int)(NativeSupport.raw(14785, v805))) != 0) {
                        // goto LABEL_203;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_217;
                    }
                    if (lookup == 0) {
                        // goto LABEL_217;
                    }
                    v243 = Object.lookup();
                    // goto LABEL_217;
                    v226 = env;
                    if (Class.class == 0) {
                        // goto LABEL_356;
                    }
                    v395 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v226 = env;
                    // label LABEL_356:
                    v241 = NativeSupport.raw(a1);
                    // goto LABEL_357;
                    NativeSupport.raw(a1, v395, 2, v398);
                    if (methodType == 0) {
                        // goto LABEL_217;
                    }
                    v402 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    // goto LABEL_217;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_217;
                    }
                    v404 = env;
                    if (self.findStatic == 0) {
                        v241 = NativeSupport.raw(a1);
                        // goto LABEL_357;
                    }
                    v786 = NativeSupport.raw(a1, aBxes);
                    v243.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_440;
                    }
                    v409 = env;
                    v410 = NativeSupport.raw(a1, 3, Class.class, 0, v786, v402);
                    v409 = env;
                    NativeSupport.raw(a1, v410, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_355;
                    }
                    v415 = env;
                    if (Long.TYPE == 0) {
                        v422 = NativeSupport.raw(a1);
                        // goto LABEL_522;
                    }
                    v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v410[1] = v417;
                    v410[2] = Long.TYPE;
                    // label LABEL_355:
                    // label LABEL_522:
                    v285 = env;
                    // goto LABEL_257;
                    v409 = env;
                    v573 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
                    v573[0] = v243;
                    v573[1] = "\u00d5";
                    v573[2] = v421;
                    v805 = InternalUtil.invokeMethodHandle();
                    v805 = InternalUtil.spreadOf();
                    v579 = NewGlobalRef(v805);
                    v805 = sub_46EF4360ED20(a1, 14785, v579);
                    // label LABEL_203:
                    v226 = env;
                    v227 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v227[0] = v422;
                    v233 = Long.valueOf();
                    v227[1] = v233;
                    v234 = Long.valueOf();
                    v227[2] = v234;
                    v238 = InternalUtil.invokeSpread();
                    v240 = env;
                    if (NativeSupport.hasException()) {
                        v241 = NativeSupport.raw(a1);
                        // label LABEL_357:
                        v184 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_373;
                        }
                        v289 = NativeSupport.raw(a1, v241, Pl.class);
                        // goto LABEL_359;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v238 != 0) {
                            Throw(v238);
                        } else {
                            v505 = env;
                            if (NullPointerException.class == 0) {
                                v241 = NativeSupport.raw(a1);
                                // goto LABEL_357;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_217:
                    v241 = NativeSupport.exceptionOccurred();
                    // goto LABEL_357;
                    // goto LABEL_356;
                    // goto LABEL_355;
                    v422 = NativeSupport.raw(a1);
                    // goto LABEL_522;
                }
                v157 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
                v157[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_197;
                }
                v163 = Long.valueOf();
                v157[1] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                v164 = Long.valueOf();
                v157[2] = v164;
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                // label LABEL_197:
                v222 = NativeSupport.exceptionOccurred();
                // goto LABEL_200;
                v168 = v166.method();
                v170 = v168.booleanValue();
                if (v170 == 0) {
                    return;
                }
                // goto LABEL_16;
                // goto LABEL_159;
                // goto LABEL_197;
                // label LABEL_159:
                v179 = NativeSupport.exceptionOccurred();
                // goto LABEL_160;
                // goto LABEL_335;
                v179 = NativeSupport.raw(a1);
            } else {
                v179 = NativeSupport.raw(a1);
            }
            // label LABEL_160:
            v181 = env;
            if (Pl.class == 0) {
                // goto LABEL_699;
            }
            if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                if ((v179 instanceof Pl) == 0) {
                    // goto LABEL_700;
                }
                // label LABEL_360:
                if (((int)(NativeSupport.raw(14786, v805))) == 0) {
                    v439 = Object.lookup();
                    return;
                    v441 = new Class[3];
                    v441[0] = MethodHandles.Lookup.class;
                    v441[1] = String.class;
                    v441[2] = MethodType.class;
                    v448 = MethodType.methodType();
                    return;
                    v439.findStatic();
                    return;
                    v453 = new Class[3];
                    v456 = env;
                    NativeSupport.raw(a1, v453, 0, Object.class);
                    v453[1] = Long.TYPE;
                    v453[2] = Long.TYPE;
                    v464 = MethodType.methodType();
                    v466 = new Object[3];
                    v466[0] = v439;
                    v466[1] = "\u00d5";
                    v466[2] = v464;
                    v805 = InternalUtil.invokeMethodHandle();
                    v805 = InternalUtil.spreadOf();
                    v281 = NewGlobalRef(v805);
                    // goto LABEL_403;
                }
                // label LABEL_361:
                v425 = new Object[3];
                v425[0] = v179;
                v431 = Long.valueOf();
                v425[1] = v431;
                v432 = Long.valueOf();
                v425[2] = v432;
                v436 = InternalUtil.invokeSpread();
                if (v436 == 0) {
                    return;
                }
                // label LABEL_441:
                Throw(v436);
                return;
            }
            // goto LABEL_202;
        }
        // label LABEL_16:
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
        }
        if (uN.class == 0) {
            // label LABEL_164:
            v176 = NativeSupport.exceptionOccurred();
            // goto LABEL_165;
        }
        v22 = env;
        if (self.O == 0) {
            // label LABEL_155:
            v176 = NativeSupport.raw(a1);
            // label LABEL_165:
            v184 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                // goto LABEL_700;
            }
            // label LABEL_167:
            if (((int)(NativeSupport.raw(14796, v805))) != 0) {
                // goto LABEL_168;
            }
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v203 = Object.lookup();
            // goto LABEL_182;
            v365 = env;
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v366 = NativeSupport.raw(a1, 3, Class.class, 0);
            v365 = env;
            // label LABEL_404:
            v201 = NativeSupport.raw(a1);
            // goto LABEL_183;
            NativeSupport.raw(a1, v366, 2, v369);
            if (methodType == 0) {
                // goto LABEL_182;
            }
            v373 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v375 = env;
            if (self.findStatic == 0) {
                v201 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v784 = NativeSupport.raw(a1, aBxes);
            v203.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Pl.class == 0) {
                // goto LABEL_440;
            }
            v380 = env;
            v381 = NativeSupport.raw(a1, 3, Class.class, 0, v784, v373);
            v380 = env;
            NativeSupport.raw(a1, v381, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_334:
                v393 = NativeSupport.exceptionOccurred();
                // goto LABEL_512;
            }
            v386 = env;
            if (Long.TYPE == 0) {
                v393 = NativeSupport.raw(a1);
                // goto LABEL_512;
            }
            v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v381[1] = v388;
            v381[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_334;
            }
            v392 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            v380 = env;
            v564 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
            v564[0] = v203;
            v564[1] = "\u00d5";
            v564[2] = v392;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v570 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14796, v570);
            // label LABEL_168:
            v186 = env;
            if (Object.class == 0) {
                v173 = NativeSupport.raw(a1);
                v184 = env;
                if (Pl.class == 0) {
                    // goto LABEL_373;
                }
                if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                    // goto LABEL_700;
                }
                // goto LABEL_185;
            }
            v187 = NativeSupport.raw(a1, 3, Object.class, 0);
            v187[0] = v173;
            v193 = Long.valueOf();
            v187[1] = v193;
            v194 = Long.valueOf();
            v187[2] = v194;
            v198 = InternalUtil.invokeSpread();
            v200 = env;
            if (NativeSupport.hasException()) {
                v201 = NativeSupport.raw(a1);
                // label LABEL_183:
                v184 = env;
                if (Pl.class == 0) {
                    // goto LABEL_373;
                }
                if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
                    // goto LABEL_700;
                }
                // goto LABEL_185;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v198 != 0) {
                    Throw(v198);
                } else {
                    v503 = env;
                    if (NullPointerException.class == 0) {
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_182:
            v201 = NativeSupport.exceptionOccurred();
            // goto LABEL_183;
            // goto LABEL_334;
            v393 = NativeSupport.raw(a1);
            // label LABEL_512:
            if ((v393 instanceof Pl) == 0) {
                // goto LABEL_700;
            }
            // goto LABEL_185;
        }
        v23 = NativeSupport.raw(a1, self, self.O);
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (((int)(NativeSupport.raw(14791, v805))) != 0) {
            // goto LABEL_21;
        }
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        if (lookup == 0) {
            // goto LABEL_151;
        }
        v806 = Object.lookup();
        // goto LABEL_151;
        v292 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v293 = NativeSupport.raw(a1, 3, Class.class, 0);
        v292 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_425;
        }
        NativeSupport.raw(a1, v293, 0, MethodHandles.Lookup.class);
        v292 = env;
        if (String.class == 0) {
            // goto LABEL_425;
        }
        NativeSupport.raw(a1, v293, 1, String.class);
        v292 = env;
        if (MethodType.class == 0) {
            // goto LABEL_425;
        }
        NativeSupport.raw(a1, v293, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_151;
        }
        v299 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        // goto LABEL_151;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        v301 = env;
        if (self.findStatic == 0) {
            v172 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, aBxes);
        v808 = v806.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (Boolean.class == 0) {
            // goto LABEL_151;
        }
        v305 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_452;
        }
        v809 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v292 = env;
        if (Class.class == 0) {
            // goto LABEL_425;
        }
        v307 = NativeSupport.raw(a1, 3, Class.class, 0);
        v292 = env;
        if (Object.class == 0) {
            // goto LABEL_425;
        }
        NativeSupport.raw(a1, v307, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        v305 = env;
        if (Long.TYPE == 0) {
            // label LABEL_452:
            v172 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v307[1] = v313;
        v307[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_151;
        }
        v317 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v292 = env;
        if (Object.class == 0) {
            // label LABEL_425:
            v172 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v319 = NativeSupport.raw(a1, 3, Object.class, 0, v307, v299);
        v319[0] = v806;
        v319[1] = "\u00e0";
        v319[2] = v317;
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_151;
        }
        v805 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_151;
        }
        v805 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v325 = NewGlobalRef(v805);
        v805 = sub_46EF4360ED20(a1, 14791, v325);
        // label LABEL_21:
        v25 = env;
        if (Object.class == 0) {
            v176 = NativeSupport.raw(a1);
            // goto LABEL_165;
        }
        v27 = NativeSupport.raw(a1, 3, Object.class, 0);
        v27[0] = v23;
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_164;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v34 = Long.valueOf();
        v27[2] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_164;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_151:
            v172 = NativeSupport.exceptionOccurred();
            // label LABEL_152:
            v175 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_700;
            }
            if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
                // goto LABEL_700;
            }
            // goto LABEL_167;
        }
        if (Boolean.class == 0) {
            // goto LABEL_164;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_164;
        }
        v40 = v38.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (v40 == 0) {
            return;
        }
        if (v20 != 0) {
            // goto LABEL_36;
        }
        if (((int)(NativeSupport.raw(14800, v805))) != 0) {
            // goto LABEL_454;
        }
        if (Object.class == 0) {
            // goto LABEL_498;
        }
        if (lookup == 0) {
            // goto LABEL_498;
        }
        v560 = Object.lookup();
        // goto LABEL_498;
        v595 = env;
        if (Class.class == 0) {
            // goto LABEL_559;
        }
        v596 = NativeSupport.raw(a1, 3, Class.class, 0);
        v595 = env;
        // label LABEL_559:
        v561 = NativeSupport.raw(a1);
        // label LABEL_499:
        v181 = env;
        if ((NativeSupport.raw(a1, v561, Pl.class)) == 0) {
            // goto LABEL_501;
        }
        // goto LABEL_185;
        // goto LABEL_699;
        NativeSupport.raw(a1, v596, 2, v599);
        if (methodType == 0) {
            // label LABEL_498:
            v561 = NativeSupport.exceptionOccurred();
            // goto LABEL_499;
        }
        v602 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        // goto LABEL_460;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_460;
        }
        v604 = env;
        if (self.findStatic == 0) {
            v518 = NativeSupport.raw(a1);
            // goto LABEL_461;
        }
        v793 = NativeSupport.raw(a1, aBxes);
        v560.findStatic();
        // goto LABEL_460;
        v608 = env;
        if (Class.class == 0) {
            // goto LABEL_609;
        }
        v609 = NativeSupport.raw(a1, 3, Class.class, 0, v793, v602);
        v608 = env;
        if (Object.class == 0) {
            // goto LABEL_609;
        }
        NativeSupport.raw(a1, v609, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_460:
            v518 = NativeSupport.exceptionOccurred();
            // goto LABEL_461;
        }
        v614 = env;
        if (Long.TYPE == 0) {
            // label LABEL_639:
            v518 = NativeSupport.raw(a1);
            // label LABEL_461:
            v181 = env;
            if ((NativeSupport.raw(a1, v518, Pl.class)) == 0) {
                // goto LABEL_501;
            }
            // goto LABEL_185;
            // label LABEL_699:
            NativeSupport.raw(a1);
            // goto LABEL_700;
        }
        v615 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v609[1] = v615;
        v609[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_460;
        }
        v619 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        v608 = env;
        if (Object.class == 0) {
            // label LABEL_609:
            v518 = NativeSupport.raw(a1);
            // goto LABEL_461;
        }
        v621 = NativeSupport.raw(a1, 3, Object.class, 0, v609);
        v621[0] = v560;
        v621[1] = "\u00e0";
        v621[2] = v619;
        if (InternalUtil.class == 0) {
            // goto LABEL_460;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_460;
        }
        v805 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_460;
        }
        v805 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        v627 = NewGlobalRef(v805);
        v805 = sub_46EF4360ED20(a1, 14800, v627);
        // label LABEL_454:
        v509 = env;
        if (Object.class == 0) {
            // label LABEL_680:
            v764 = NativeSupport.raw(a1);
            // label LABEL_690:
            v181 = env;
            if (Pl.class == 0) {
                // goto LABEL_699;
            }
            if ((NativeSupport.raw(a1, v764, Pl.class)) == 0) {
                v590 = env;
                // label LABEL_532:
                if ((NativeSupport.raw(a1, v764, Pl.class)) == 0) {
                    // goto LABEL_700;
                }
                // goto LABEL_224;
            }
            // label LABEL_185:
            if (((int)(NativeSupport.raw(14813, v805))) != 0) {
                // goto LABEL_186;
            }
            if (Object.class == 0) {
                // goto LABEL_221;
            }
            if (lookup == 0) {
                // goto LABEL_221;
            }
            v245 = Object.lookup();
            // goto LABEL_221;
            v473 = env;
            v474 = NativeSupport.raw(a1, 3, Class.class, 0);
            v473 = env;
            NativeSupport.raw(a1, v474, 0, MethodHandles.Lookup.class);
            v473 = env;
            NativeSupport.raw(a1, v474, 1, String.class);
            v473 = env;
            NativeSupport.raw(a1, v474, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_221;
            }
            v481 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            // goto LABEL_221;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_221;
            }
            v483 = env;
            if (self.findStatic == 0) {
                v221 = NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            v790 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_221:
                v221 = NativeSupport.exceptionOccurred();
                // goto LABEL_222;
            }
            v488 = env;
            v489 = NativeSupport.raw(a1, 3, Class.class, 0, v790, v481);
            v488 = env;
            NativeSupport.raw(a1, v489, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_423;
            }
            v494 = env;
            if (Long.TYPE == 0) {
                v501 = NativeSupport.raw(a1);
                // goto LABEL_531;
            }
            v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v489[1] = v496;
            v489[2] = Long.TYPE;
            // label LABEL_423:
            // label LABEL_531:
            v590 = env;
            // goto LABEL_532;
            v488 = env;
            v582 = NativeSupport.raw(a1, 3, Object.class, 0, v489);
            v582[0] = v245;
            v582[1] = "\u00d5";
            v582[2] = v500;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v588 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14813, v588);
            // label LABEL_186:
            v206 = env;
            if (Object.class == 0) {
                v173 = NativeSupport.raw(a1);
                v184 = env;
                if ((NativeSupport.raw(a1, v173, Pl.class)) != 0) {
                    // goto LABEL_224;
                }
                // label LABEL_700:
                Throw(v173);
                return;
                // label LABEL_373:
                NativeSupport.raw(a1);
                // goto LABEL_700;
            }
            v207 = NativeSupport.raw(a1, 3, Object.class, 0);
            v207[0] = v173;
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_221;
            }
            v213 = Long.valueOf();
            v207[1] = v213;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v214 = Long.valueOf();
            v207[2] = v214;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_221;
            }
            v218 = InternalUtil.invokeSpread();
            v220 = env;
            if (NativeSupport.hasException()) {
                v221 = NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_221;
            }
            if (v218 != 0) {
                Throw(v218);
                // goto LABEL_221;
            }
            v507 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_221;
            v221 = NativeSupport.raw(a1);
            // label LABEL_222:
            v184 = env;
            if ((NativeSupport.raw(a1, v221, Pl.class)) != 0) {
                // goto LABEL_224;
            }
            // goto LABEL_700;
            // goto LABEL_373;
            // goto LABEL_423;
            v501 = NativeSupport.raw(a1);
            // goto LABEL_531;
            // label LABEL_440:
            v436 = NativeSupport.exceptionOccurred();
            // goto LABEL_441;
            v221 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v510 = NativeSupport.raw(a1, 3, Object.class, 0);
        v510[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_689;
        }
        v516 = Long.valueOf();
        v510[1] = v516;
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        v517 = Long.valueOf();
        v510[2] = v517;
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        // label LABEL_689:
        v764 = NativeSupport.exceptionOccurred();
        // goto LABEL_690;
        v631 = v629.method();
        v633 = env;
        if (NativeSupport.hasException()) {
            v518 = NativeSupport.raw(a1);
            // goto LABEL_461;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_460;
        }
        if (((int)(NativeSupport.raw(14805, v805))) != 0) {
            // goto LABEL_567;
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        if (lookup == 0) {
            // goto LABEL_676;
        }
        v651 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        // goto LABEL_676;
        v653 = env;
        if (Class.class == 0) {
            // goto LABEL_681;
        }
        v654 = NativeSupport.raw(a1, 3, Class.class, 0);
        v653 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_681;
        }
        NativeSupport.raw(a1, v654, 0, MethodHandles.Lookup.class);
        v653 = env;
        if (String.class == 0) {
            // goto LABEL_681;
        }
        NativeSupport.raw(a1, v654, 1, String.class);
        v653 = env;
        if (MethodType.class == 0) {
            // goto LABEL_681;
        }
        NativeSupport.raw(a1, v654, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // label LABEL_676:
            v648 = NativeSupport.exceptionOccurred();
            // goto LABEL_677;
        }
        v660 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        if (uN.class == 0) {
            // goto LABEL_676;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_676;
        }
        v664 = env;
        if (self.findStatic == 0) {
            // goto LABEL_682;
        }
        v797 = NativeSupport.raw(a1, aBxes);
        v807 = v651.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        if (mx.class == 0) {
            // goto LABEL_676;
        }
        v608 = env;
        if (Class.class == 0) {
            // goto LABEL_609;
        }
        v667 = NativeSupport.raw(a1, 2, Class.class, 0, v797, v660);
        if (Long.class == 0) {
            // goto LABEL_460;
        }
        v614 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_639;
        }
        v672 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v667[0] = v672;
        v667[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_460;
        }
        v675 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        v608 = env;
        if (Object.class == 0) {
            // goto LABEL_609;
        }
        v677 = NativeSupport.raw(a1, 3, Object.class, 0, v667);
        v677[0] = v651;
        v677[1] = "Z";
        v677[2] = v675;
        if (InternalUtil.class == 0) {
            // goto LABEL_460;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_460;
        }
        v805 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_460;
        }
        v805 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        v683 = NewGlobalRef(v805);
        v805 = sub_46EF4360ED20(a1, 14805, v683);
        // label LABEL_567:
        v509 = env;
        if (Object.class == 0) {
            // goto LABEL_680;
        }
        v635 = NativeSupport.raw(a1, 2, Object.class, 0, v510);
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_689;
        }
        v641 = Long.valueOf();
        v635[0] = v641;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v642 = Long.valueOf();
        v635[1] = v642;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_689;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_689;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_689;
        }
        v806 = InternalUtil.invokeSpread();
        v647 = env;
        if (NativeSupport.hasException()) {
            v648 = NativeSupport.raw(a1);
            // label LABEL_677:
            v181 = env;
            if (Pl.class == 0) {
                // goto LABEL_699;
            }
            if ((NativeSupport.raw(a1, v648, Pl.class)) != 0) {
                // goto LABEL_185;
            }
            // label LABEL_501:
            if ((v648 instanceof Pl) == 0) {
                // goto LABEL_700;
            }
            // label LABEL_224:
            if (((int)(NativeSupport.raw(14816, v805))) == 0) {
                v248 = Object.lookup();
                return;
                v250 = new Class[3];
                v250[0] = MethodHandles.Lookup.class;
                v250[1] = String.class;
                v250[2] = MethodType.class;
                v257 = MethodType.methodType();
                return;
                v248.findStatic();
                return;
                v262 = new Class[3];
                v265 = env;
                NativeSupport.raw(a1, v262, 0, Object.class);
                v262[1] = Long.TYPE;
                v262[2] = Long.TYPE;
                v273 = MethodType.methodType();
                v275 = new Object[3];
                v275[0] = v248;
                v275[1] = "\u00d5";
                v275[2] = v273;
                v805 = InternalUtil.invokeMethodHandle();
                v805 = InternalUtil.spreadOf();
                v281 = NewGlobalRef(v805);
                // label LABEL_403:
                v805 = sub_46EF4360ED20(a1, 14816, v281);
                // goto LABEL_361;
            }
            // goto LABEL_361;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_676;
        }
        if (((int)(NativeSupport.raw(14809, v805))) != 0) {
            // goto LABEL_670;
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        if (lookup == 0) {
            // goto LABEL_676;
        }
        v807 = Object.lookup();
        // goto LABEL_676;
        v653 = env;
        if (Class.class == 0) {
            // goto LABEL_681;
        }
        v721 = NativeSupport.raw(a1, 3, Class.class, 0);
        v653 = env;
        // label LABEL_681:
        v648 = NativeSupport.raw(a1);
        // goto LABEL_677;
        NativeSupport.raw(a1, v721, 2, v724);
        if (methodType == 0) {
            // goto LABEL_676;
        }
        v727 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (uN.class == 0) {
            // goto LABEL_676;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_676;
        }
        v664 = env;
        if (self.findStatic == 0) {
            // label LABEL_682:
            v648 = NativeSupport.raw(a1);
            // goto LABEL_677;
        }
        v798 = NativeSupport.raw(a1, aBxes);
        v807 = v807.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (z1.class == 0) {
            // goto LABEL_676;
        }
        v653 = env;
        if (Class.class == 0) {
            // goto LABEL_681;
        }
        v734 = NativeSupport.raw(a1, 3, Class.class, 0, v798, v727);
        v653 = env;
        if (Object.class == 0) {
            // goto LABEL_681;
        }
        NativeSupport.raw(a1, v734, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        v739 = env;
        if (Long.TYPE == 0) {
            v648 = NativeSupport.raw(a1);
            // goto LABEL_677;
        }
        v741 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v734[1] = v741;
        v734[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_676;
        }
        v744 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v653 = env;
        if (Object.class == 0) {
            // goto LABEL_681;
        }
        v746 = NativeSupport.raw(a1, 3, Object.class, 0, v734);
        v746[0] = v807;
        v746[1] = "\u00e0";
        v746[2] = v744;
        if (InternalUtil.class == 0) {
            // goto LABEL_676;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_676;
        }
        v805 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_676;
        }
        v805 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v752 = NewGlobalRef(v805);
        v805 = sub_46EF4360ED20(a1, 14809, v752);
        // label LABEL_670:
        v509 = env;
        if (Object.class == 0) {
            // goto LABEL_680;
        }
        v755 = NativeSupport.raw(a1, 3, Object.class, 0, v635);
        v755[0] = v262;
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.class == 0) {
            // goto LABEL_689;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_689;
        }
        v761 = Long.valueOf();
        v755[1] = v761;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v762 = Long.valueOf();
        v755[2] = v762;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_689;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_689;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_689;
        }
        v768 = InternalUtil.invokeSpread();
        v770 = env;
        if (NativeSupport.hasException()) {
            v771 = NativeSupport.raw(a1);
            // label LABEL_696:
            v181 = env;
            if (Pl.class == 0) {
                // goto LABEL_699;
            }
            if ((NativeSupport.raw(a1, v771, Pl.class)) != 0) {
                // goto LABEL_185;
            }
            // goto LABEL_501;
        }
        v774 = NativeSupport.raw(a1);
        v775 = env;
        if (v774 != 0) {
            v771 = NativeSupport.raw(a1);
            // goto LABEL_696;
        }
        if ((NativeSupport.raw(a1, v631, v768)) == 0) {
            return;
        }
        // label LABEL_36:
        if (((int)(NativeSupport.raw(14817, v805))) == 0) {
            v522 = Object.lookup();
            return;
            v524 = new Class[3];
            v524[0] = MethodHandles.Lookup.class;
            v524[1] = String.class;
            v524[2] = MethodType.class;
            v530 = MethodType.methodType();
            return;
            v522.findStatic();
            v538 = new Class[3];
            v541 = env;
            NativeSupport.raw(a1, v538, 0, Object.class);
            v538[1] = Long.TYPE;
            v538[2] = Long.TYPE;
            v550 = MethodType.methodType();
            v552 = new Object[3];
            v552[0] = v522;
            v552[1] = "\u00e0";
            v552[2] = v550;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v558 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14817, v558);
        }
        v42 = new Object[3];
        v42[0] = arg0;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        v52.floatValue();
        if (((int)(NativeSupport.raw(14820, v805))) == 0) {
            v685 = Object.lookup();
            return;
            v687 = new Class[3];
            v687[0] = MethodHandles.Lookup.class;
            v687[1] = String.class;
            v687[2] = MethodType.class;
            v693 = MethodType.methodType();
            return;
            v806 = v685.findStatic();
            v701 = new Class[3];
            v701[0] = Object.class;
            v701[1] = Long.TYPE;
            v701[2] = Long.TYPE;
            v710 = MethodType.methodType();
            v712 = new Object[3];
            v712[0] = v685;
            v712[1] = "\u00e0";
            v712[2] = v710;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v718 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14820, v718);
        }
        v57 = new Object[3];
        v57[0] = self.v;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v67 = InternalUtil.invokeSpread();
        v67.floatValue();
        if (((int)(NativeSupport.raw(14821, v805))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v78 = MethodType.methodType();
            return;
            v806 = v70.findStatic();
            v86 = new Class[4];
            v86[0] = Object.class;
            v86[1] = Float.TYPE;
            v86[2] = Long.TYPE;
            v86[3] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v70;
            v101[1] = "\u00e0";
            v101[2] = v99;
            v805 = InternalUtil.invokeMethodHandle();
            v805 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v805);
            v805 = sub_46EF4360ED20(a1, 14821, v105);
        }
        v107 = new Object[4];
        v107[0] = arg0;
        v112 = Float.valueOf();
        v107[1] = v112;
        v117 = Long.valueOf();
        v107[2] = v117;
        v118 = Long.valueOf();
        v107[3] = v118;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef413ead60  ((La/Y5;)V)
    // lift confidence: low
    public void t(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, PopLocalFrame, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray
        return arg1;
    }

    // native EA: 0x46ef41400ca0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v65;
            long v68;
            long v73;
            long v77;
            long v80;
            long v88;
            long v90;
            long v96;
            long v99;
            long v102;
            long v107;
            long v110;
            long v116;
            long v119;
            long v121;
            long v125;
            long v128;
            long v131;
            long v139;
            long v142;
            long v150;
            long v152;
            long v156;
            long v159;
            long v162;
            long v172;
            long v175;
            long v183;
            long v185;
            long v189;
            long v193;
            double v195;
            long v198;
            long v205;
            long v212;
            long v215;
            long v224;
            long v226;
            long v230;
            long v233;
            long v234;
            long v239;
            long v240;
            long v243;
            long v246;
            long v248;
            long v254;
            long v259;
            long v267;
            long v269;
            long v273;
            long v275;
            long v280;
            long v281;
            long v285;
            long v287;
            long v293;
            long v298;
            long v306;
            long v308;
            long v312;
            long v314;
            long v319;
            long v320;
            long v324;
            long v326;
            long v332;
            long v337;
            long v346;
            long v348;
            long v352;
            long v355;
            long v360;
            long v361;
            long v365;
            long v367;
            long v373;
            long v381;
            long v390;
            long v392;
            long v396;
            long v399;
            long v404;
            long v405;
            long v408;
            double v410;
            long v412;
            long v414;
            long v420;
            long v428;
            long v437;
            long v439;
            long v443;
            long v445;
            long v450;
            long v451;
            long v454;
            long v457;
            long v459;
            long v465;
            long v470;
            long v478;
            long v480;
            long v484;
            long v486;
            long v491;
            long v492;
            long v496;
            long v498;
            long v504;
            long v509;
            long v518;
            long v520;
            long v524;
            long v527;
            long v532;
            long v533;
            long v537;
            long v539;
            long v545;
            long v553;
            long v562;
            long v564;
            long v568;
            long v571;
            long v576;
            long v577;
            long v580;
            long v583;
            long v585;
            long v591;
            long v599;
            long v608;
            long v610;
            long v614;
            long v616;
            long v621;
            long v622;
            long v626;
            double v628;
            long v630;
            long v632;
            long v633;
            long v639;
            long v641;
            long v646;
            long v650;
            long v652;
            long v655;
            long v657;
            long v663;
            long v665;
            long v666;
            long v672;
            long v673;
            long v678;
            long v681;
            long v683;
            long v689;
            long v693;
            long v699;
            long v702;
            long v704;
            long v710;
            long v713;
            long v719;
            long v720;
            long v726;
            long v728;
            long v734;
            long v738;
            long v744;
            long v747;
            long v749;
            long v755;
            long v758;
            long v764;
            long v765;
            long v770;
            long v772;
            long v774;
            long v780;
            long v787;
            long v793;
            long v796;
            long v798;
            long v804;
            long v807;
            long v813;
            long v814;
            long v818;
            double v820;
            long v823;
            long v824;
            long v826;
            double v827;
            long v829;
            long v832;
            long v834;
            long v835;
            long v838;
            long v841;
            long v843;
            long v850;
            long v852;
            long v853;
            long v859;
            long v862;
            long v864;
            long v870;
            long v871;
            long v872;
            long v874;
            long v876;
            long v878;
            long v880;
            long v886;
            long v887;
            long v889;
            long v891;
            double v893;
            long v896;
            long v901;
            long v903;
            long v904;
            long v907;
            long v911;
            long v913;
            long v917;
            long v918;
            long v923;
            long v925;
            long v928;
            long v930;
            long v936;
            long v937;
            long v940;
            byte v942;
            long v943;
            long v945;
            long v950;
            long v951;
            long v955;
            long v957;
            long v959;
            long v961;
            long v963;
            long v964;
            long v970;
            long v972;
            long v976;
            long v980;
            long v982;
            long v985;
            long v987;
            long v993;
            long v995;
            long v1001;
            long v1002;
            long v1007;
            long v1010;
            long v1012;
            long v1018;
            long v1023;
            long v1029;
            long v1032;
            long v1034;
            long v1040;
            long v1043;
            long v1049;
            long v1050;
            long v1055;
            long v1100;
            long v1103;
            long v1105;
            long v1111;
            long v1119;
            long v1125;
            long v1128;
            long v1130;
            long v1136;
            long v1139;
            long v1145;
            long v1146;
            long v1150;
            double v1152;
            long v1156;
            long v1158;
            long v1159;
            long v1166;
            long v1168;
            long v1172;
            long v1173;
            long v1178;
            long v1180;
            long v1183;
            long v1185;
            long v1191;
            long v1192;
            long v1196;
            long v1198;
            long v1205;
            long v1209;
            long v1218;
            long v1220;
            long v1226;
            long v1228;
            long v1233;
            long v1234;
            long v1238;
            long v1242;
            long v1244;
            long v1250;
            long v1259;
            long v1269;
            long v1271;
            long v1277;
            long v1279;
            long v1283;
            long v1288;
            long v1289;
            long v1293;
            long v1295;
            long v1297;
            long v1299;
            long v1304;
            long v1305;
            long v1309;
            long v1311;
            long v1313;
            long v1341;
            long v1344;
            long v1347;
            long v1352;
            long v1354;
            long v1357;
            long v1360;
            long v1377;
            long v1378;
            long v1379;
            long v1380;
            long v1381;
            long v1382;
            long v1383;
            long v1384;

        if (arg0 == 0) {
            // goto LABEL_1105;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_1106;
        }
        if ((arg0[0] instanceof Kx) == 0) {
            // label LABEL_8:
            // goto LABEL_1106;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_1105:
            // label LABEL_1106:
            // goto LABEL_1107;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(14787, v1377))) == 0) {
            v1379 = Object.lookup();
            return false;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v1379.findStatic();
            return false;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v1379;
            v90[1] = "\u00e0";
            v90[2] = v88;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14787, v96);
        }
        v20 = new Object[3];
        v20[0] = arg0[0];
        v25 = Long.valueOf();
        v20[1] = v25;
        v26 = Long.valueOf();
        v20[2] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14788, v1377))) == 0) {
            v1379 = Object.lookup();
            return false;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v107 = MethodType.methodType();
            return false;
            v1380 = v1379.findStatic();
            v110 = new Class[2];
            v116 = GetStaticObjectField(Long.class);
            v110[0] = v116;
            v110[1] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v1379;
            v121[1] = "Z";
            v121[2] = v119;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14788, v125);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14789, v1377))) == 0) {
            v1379 = Object.lookup();
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v1378 = MethodType.methodType();
            return false;
            v1378 = v1379.findStatic();
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v1379;
            v152[1] = "\u00e0";
            v152[2] = v150;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14789, v156);
        }
        v44 = new Object[3];
        v44[0] = v42;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14792, v1377))) == 0) {
            v1379 = Object.lookup();
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v1378 = MethodType.methodType();
            return false;
            v1378 = v1379.findStatic();
            v172 = new Class[3];
            v175 = env;
            NativeSupport.raw(a1, v172, 0, Object.class);
            v172[1] = Long.TYPE;
            v172[2] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v1379;
            v185[1] = "\u00e0";
            v185[2] = v183;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14792, v189);
        }
        v56 = new Object[3];
        v56[0] = v54;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v193 = InternalUtil.invokeSpread();
        v195 = v193.doubleValue();
        if (((int)(NativeSupport.raw(14794, v1377))) == 0) {
            v1379 = Object.lookup();
            v198 = new Class[3];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v205 = MethodType.methodType();
            v1378 = v1379.findStatic();
            v212 = new Class[3];
            v215 = env;
            NativeSupport.raw(a1, v212, 0, Object.class);
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v1379;
            v226[1] = "\u00e0";
            v226[2] = v224;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14794, v230);
        }
        v233 = new Object[3];
        v234 = env;
        NativeSupport.raw(a1, v233, 0, v30);
        v239 = Long.valueOf();
        v233[1] = v239;
        v240 = Long.valueOf();
        v233[2] = v240;
        v243 = InternalUtil.invokeSpread();
        v1382 = v243.intValue();
        if (((int)(NativeSupport.raw(14797, v1377))) == 0) {
            v246 = Object.lookup();
            return false;
            v248 = new Class[3];
            v248[0] = MethodHandles.Lookup.class;
            v248[1] = String.class;
            v248[2] = MethodType.class;
            v254 = MethodType.methodType();
            return false;
            v1378 = v246.findStatic();
            return false;
            v259 = new Class[2];
            v259[0] = Long.TYPE;
            v259[1] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v246;
            v269[1] = "\u00d5";
            v269[2] = v267;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14797, v273);
        }
        v275 = new Object[2];
        v280 = Long.valueOf();
        v275[0] = v280;
        v281 = Long.valueOf();
        v275[1] = v281;
        v1379 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14799, v1377))) == 0) {
            v285 = Object.lookup();
            return false;
            v287 = new Class[3];
            v287[0] = MethodHandles.Lookup.class;
            v287[1] = String.class;
            v287[2] = MethodType.class;
            v293 = MethodType.methodType();
            return false;
            v1384 = v285.findStatic();
            return false;
            v298 = new Class[2];
            v298[0] = Long.TYPE;
            v298[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v285;
            v308[1] = "Z";
            v308[2] = v306;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14799, v312);
        }
        v314 = new Object[2];
        v319 = Long.valueOf();
        v314[0] = v319;
        v320 = Long.valueOf();
        v314[1] = v320;
        v1384 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14801, v1377))) == 0) {
            v324 = Object.lookup();
            return false;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v332 = MethodType.methodType();
            return false;
            v1381 = v324.findStatic();
            return false;
            v337 = new Class[3];
            v337[0] = Object.class;
            v337[1] = Long.TYPE;
            v337[2] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v324;
            v348[1] = "\u00e0";
            v348[2] = v346;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v352 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14801, v352);
        }
        v355 = new Object[3];
        v355[0] = v1384;
        v360 = Long.valueOf();
        v355[1] = v360;
        v361 = Long.valueOf();
        v355[2] = v361;
        v1384 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14802, v1377))) == 0) {
            v365 = Object.lookup();
            return false;
            v367 = new Class[3];
            v367[0] = MethodHandles.Lookup.class;
            v367[1] = String.class;
            v367[2] = MethodType.class;
            v373 = MethodType.methodType();
            return false;
            v1381 = v365.findStatic();
            v381 = new Class[3];
            v381[0] = Object.class;
            v381[1] = Long.TYPE;
            v381[2] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v365;
            v392[1] = "\u00e0";
            v392[2] = v390;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14802, v396);
        }
        v399 = new Object[3];
        v399[0] = v1384;
        v404 = Long.valueOf();
        v399[1] = v404;
        v405 = Long.valueOf();
        v399[2] = v405;
        v408 = InternalUtil.invokeSpread();
        v410 = v408.doubleValue();
        if (((int)(NativeSupport.raw(14804, v1377))) == 0) {
            v412 = Object.lookup();
            return false;
            v414 = new Class[3];
            v414[0] = MethodHandles.Lookup.class;
            v414[1] = String.class;
            v414[2] = MethodType.class;
            v420 = MethodType.methodType();
            return false;
            v1384 = v412.findStatic();
            v428 = new Class[3];
            v428[0] = Object.class;
            v428[1] = Long.TYPE;
            v428[2] = Long.TYPE;
            v437 = MethodType.methodType();
            v439 = new Object[3];
            v439[0] = v412;
            v439[1] = "\u00e0";
            v439[2] = v437;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v443 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14804, v443);
        }
        v445 = new Object[3];
        v445[0] = v30;
        v450 = Long.valueOf();
        v445[1] = v450;
        v451 = Long.valueOf();
        v445[2] = v451;
        v454 = InternalUtil.invokeSpread();
        v1384 = v454.intValue();
        if (((int)(NativeSupport.raw(14806, v1377))) == 0) {
            v457 = Object.lookup();
            return false;
            v459 = new Class[3];
            v459[0] = MethodHandles.Lookup.class;
            v459[1] = String.class;
            v459[2] = MethodType.class;
            v465 = MethodType.methodType();
            return false;
            v1381 = v457.findStatic();
            return false;
            v470 = new Class[2];
            v470[0] = Long.TYPE;
            v470[1] = Long.TYPE;
            v478 = MethodType.methodType();
            v480 = new Object[3];
            v480[0] = v457;
            v480[1] = "Z";
            v480[2] = v478;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v484 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14806, v484);
        }
        v486 = new Object[2];
        v491 = Long.valueOf();
        v486[0] = v491;
        v492 = Long.valueOf();
        v486[1] = v492;
        v1381 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14807, v1377))) == 0) {
            v496 = Object.lookup();
            return false;
            v498 = new Class[3];
            v498[0] = MethodHandles.Lookup.class;
            v498[1] = String.class;
            v498[2] = MethodType.class;
            v504 = MethodType.methodType();
            return false;
            v1383 = v496.findStatic();
            return false;
            v509 = new Class[3];
            v509[0] = Object.class;
            v509[1] = Long.TYPE;
            v509[2] = Long.TYPE;
            v518 = MethodType.methodType();
            v520 = new Object[3];
            v520[0] = v496;
            v520[1] = "\u00e0";
            v520[2] = v518;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v524 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14807, v524);
        }
        v527 = new Object[3];
        v527[0] = v1381;
        v532 = Long.valueOf();
        v527[1] = v532;
        v533 = Long.valueOf();
        v527[2] = v533;
        v1381 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14808, v1377))) == 0) {
            v537 = Object.lookup();
            return false;
            v539 = new Class[3];
            v539[0] = MethodHandles.Lookup.class;
            v539[1] = String.class;
            v539[2] = MethodType.class;
            v545 = MethodType.methodType();
            return false;
            v1383 = v537.findStatic();
            v553 = new Class[3];
            v553[0] = Object.class;
            v553[1] = Long.TYPE;
            v553[2] = Long.TYPE;
            v562 = MethodType.methodType();
            v564 = new Object[3];
            v564[0] = v537;
            v564[1] = "\u00e0";
            v564[2] = v562;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v568 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14808, v568);
        }
        v571 = new Object[3];
        v571[0] = v1381;
        v576 = Long.valueOf();
        v571[1] = v576;
        v577 = Long.valueOf();
        v571[2] = v577;
        v580 = InternalUtil.invokeSpread();
        v580.doubleValue();
        if (((int)(NativeSupport.raw(14810, v1377))) == 0) {
            v583 = Object.lookup();
            return false;
            v585 = new Class[3];
            v585[0] = MethodHandles.Lookup.class;
            v585[1] = String.class;
            v585[2] = MethodType.class;
            v591 = MethodType.methodType();
            return false;
            v1381 = v583.findStatic();
            v599 = new Class[3];
            v599[0] = Object.class;
            v599[1] = Long.TYPE;
            v599[2] = Long.TYPE;
            v608 = MethodType.methodType();
            v610 = new Object[3];
            v610[0] = v583;
            v610[1] = "\u00e0";
            v610[2] = v608;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v614 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14810, v614);
        }
        v616 = new Object[3];
        v616[0] = v30;
        v621 = Long.valueOf();
        v616[1] = v621;
        v622 = Long.valueOf();
        v616[2] = v622;
        v626 = InternalUtil.invokeSpread();
        v626.intValue();
        v628 = double(a1);
        if (((int)(NativeSupport.raw(14812, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_717;
            }
            if (lookup == 0) {
                // goto LABEL_717;
            }
            v630 = Object.lookup();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v633 = NativeSupport.raw(a1, 3, Class.class, 0);
            v632 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v633, 0, MethodHandles.Lookup.class);
            v632 = env;
            if (String.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v633, 1, String.class);
            v632 = env;
            if (MethodType.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v633, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_717;
            }
            v639 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            // goto LABEL_717;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_717;
            }
            v641 = env;
            if (self.findStatic == 0) {
                // goto LABEL_718;
            }
            v1341 = NativeSupport.raw(a1, aBxes);
            v1378 = v630.findStatic();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v646 = NativeSupport.raw(a1, 2, Class.class, 0, v1341, v639);
            if (Long.class == 0) {
                // goto LABEL_717;
            }
            v650 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_719;
            }
            v652 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v646[0] = v652;
            v646[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_717;
            }
            v655 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            v657 = NativeSupport.raw(a1, 3, Object.class, 0, v646);
            v657[0] = v630;
            v657[1] = "Z";
            v657[2] = v655;
            if (InternalUtil.class == 0) {
                // goto LABEL_717;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v663 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14812, v663);
        }
        v665 = env;
        if (Object.class == 0) {
            // goto LABEL_725;
        }
        v666 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_726;
        }
        v672 = Long.valueOf();
        v666[0] = v672;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v673 = Long.valueOf();
        v666[1] = v673;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_726;
        }
        v1378 = InternalUtil.invokeSpread();
        v678 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_672;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_717;
        }
        if (((int)(NativeSupport.raw(14815, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_717;
            }
            if (lookup == 0) {
                // goto LABEL_717;
            }
            v681 = Object.lookup();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v683 = NativeSupport.raw(a1, 3, Class.class, 0);
            v632 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v683, 0, MethodHandles.Lookup.class);
            v632 = env;
            if (String.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v683, 1, String.class);
            v632 = env;
            if (MethodType.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v683, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_717;
            }
            v689 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            // goto LABEL_717;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_717;
            }
            v641 = env;
            if (self.findStatic == 0) {
                // goto LABEL_718;
            }
            v1344 = NativeSupport.raw(a1, aBxes);
            v1380 = v681.findStatic();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v693 = NativeSupport.raw(a1, 3, Class.class, 0, v1344, v689);
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v693, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_717;
            }
            v650 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_719;
            }
            v699 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v693[1] = v699;
            v693[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_717;
            }
            v702 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            v704 = NativeSupport.raw(a1, 3, Object.class, 0, v693);
            v704[0] = v681;
            v704[1] = "\u00e0";
            v704[2] = v702;
            if (InternalUtil.class == 0) {
                // goto LABEL_717;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v710 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14815, v710);
        }
        v665 = env;
        if (Object.class == 0) {
            // goto LABEL_725;
        }
        v713 = NativeSupport.raw(a1, 3, Object.class, 0, v666);
        v713[0] = v1378;
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_726;
        }
        v719 = Long.valueOf();
        v713[1] = v719;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v720 = Long.valueOf();
        v713[2] = v720;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_726;
        }
        v1378 = InternalUtil.invokeSpread();
        v678 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_672:
            v770 = NativeSupport.raw(a1);
            // label LABEL_721:
            v823 = env;
            if ((NativeSupport.raw(a1, v770, Pl.class)) == 0) {
                // goto LABEL_796;
            }
            // label LABEL_801:
            if (((int)(NativeSupport.raw(14826, v1377))) != 0) {
                // goto LABEL_839;
            }
            if (Object.class == 0) {
                // goto LABEL_861;
            }
            if (lookup == 0) {
                // goto LABEL_861;
            }
            v901 = Object.lookup();
            // goto LABEL_861;
            v903 = env;
            if (Class.class == 0) {
                // goto LABEL_853;
            }
            v904 = NativeSupport.raw(a1, 3, Class.class, 0);
            v903 = env;
            // label LABEL_853:
            v940 = NativeSupport.raw(a1);
            // goto LABEL_943;
            NativeSupport.raw(a1, v904, 2, v907);
            if (methodType == 0) {
                // goto LABEL_861;
            }
            v911 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_861;
            }
            // goto LABEL_861;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_861;
            }
            v913 = env;
            if (self.findStatic == 0) {
                v940 = NativeSupport.raw(a1);
                // goto LABEL_943;
            }
            v1352 = NativeSupport.raw(a1, aBxes);
            v1378 = v901.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_861;
            }
            v917 = env;
            v918 = NativeSupport.raw(a1, 3, Class.class, 0, v1352, v911);
            v917 = env;
            NativeSupport.raw(a1, v918, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_829;
            }
            v923 = env;
            if (Long.TYPE == 0) {
                v936 = NativeSupport.raw(a1);
                // goto LABEL_836;
            }
            v925 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v918[1] = v925;
            v918[2] = Long.TYPE;
            // label LABEL_829:
            // label LABEL_836:
            v937 = env;
            // goto LABEL_837;
            v917 = env;
            v930 = NativeSupport.raw(a1, 3, Object.class, 0, v918);
            v930[0] = v901;
            v930[1] = "\u00d5";
            v930[2] = v928;
            if (InternalUtil.class == 0) {
                // goto LABEL_829;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_829;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_829;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_829;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_829;
            }
            v943 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14826, v943);
            // label LABEL_839:
            v903 = env;
            v945 = NativeSupport.raw(a1, 3, Object.class, 0);
            v945[0] = v770;
            v950 = Long.valueOf();
            v945[1] = v950;
            v951 = Long.valueOf();
            v945[2] = v951;
            v955 = InternalUtil.invokeSpread();
            v957 = env;
            if (NativeSupport.hasException()) {
                v940 = NativeSupport.raw(a1);
                // goto LABEL_943;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v955 != 0) {
                    Throw(v955);
                } else {
                    v959 = env;
                    if (NullPointerException.class == 0) {
                        v940 = NativeSupport.raw(a1);
                        // label LABEL_943:
                        v826 = env;
                        v942 = NativeSupport.raw(a1, v940, Pl.class);
                        // label LABEL_945:
                        if (v942 != 0) {
                            // goto LABEL_946;
                        }
                        // goto LABEL_1187;
                        // label LABEL_1186:
                        NativeSupport.raw(a1);
                        // goto LABEL_1187;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_861:
            v940 = NativeSupport.exceptionOccurred();
            // goto LABEL_943;
            // goto LABEL_853;
            v936 = NativeSupport.raw(a1);
            // goto LABEL_836;
            // label LABEL_1113:
            v1100 = NativeSupport.exceptionOccurred();
            // label LABEL_1114:
            v1238 = env;
            // label LABEL_1188:
            NativeSupport.raw(a1, v1100);
            return false;
            NativeSupport.raw(a1);
            // goto LABEL_796;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_717;
        }
        if (((int)(NativeSupport.raw(14818, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_717;
            }
            if (lookup == 0) {
                // goto LABEL_717;
            }
            v726 = Object.lookup();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v728 = NativeSupport.raw(a1, 3, Class.class, 0);
            v632 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v728, 0, MethodHandles.Lookup.class);
            v632 = env;
            if (String.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v728, 1, String.class);
            v632 = env;
            if (MethodType.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v728, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_717;
            }
            v734 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            // goto LABEL_717;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_717;
            }
            v641 = env;
            if (self.findStatic == 0) {
                // goto LABEL_718;
            }
            v1347 = NativeSupport.raw(a1, aBxes);
            v1380 = v726.findStatic();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v738 = NativeSupport.raw(a1, 3, Class.class, 0, v1347, v734);
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v738, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_717;
            }
            v650 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_719;
            }
            v744 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v738[1] = v744;
            v738[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_717;
            }
            v747 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            v749 = NativeSupport.raw(a1, 3, Object.class, 0, v738);
            v749[0] = v726;
            v749[1] = "\u00e0";
            v749[2] = v747;
            if (InternalUtil.class == 0) {
                // goto LABEL_717;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v755 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14818, v755);
        }
        v665 = env;
        if (Object.class == 0) {
            // label LABEL_725:
            v824 = NativeSupport.raw(a1);
            // label LABEL_727:
            v826 = env;
            if (Pl.class == 0) {
                // goto LABEL_1186;
            }
            if ((NativeSupport.raw(a1, v824, Pl.class)) == 0) {
                // goto LABEL_1187;
            }
            // goto LABEL_801;
        }
        v758 = NativeSupport.raw(a1, 3, Object.class, 0, v713);
        v758[0] = v1378;
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_726;
        }
        v764 = Long.valueOf();
        v758[1] = v764;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v765 = Long.valueOf();
        v758[2] = v765;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_726;
        }
        v1378 = InternalUtil.invokeSpread();
        v678 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_672;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_717:
            v770 = NativeSupport.exceptionOccurred();
            // goto LABEL_721;
        }
        if (((int)(NativeSupport.raw(14822, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_717;
            }
            if (lookup == 0) {
                // goto LABEL_717;
            }
            v772 = Object.lookup();
            // goto LABEL_717;
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v774 = NativeSupport.raw(a1, 3, Class.class, 0);
            v632 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v774, 0, MethodHandles.Lookup.class);
            v632 = env;
            if (String.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v774, 1, String.class);
            v632 = env;
            if (MethodType.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v774, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_717;
            }
            v780 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            // goto LABEL_717;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_717;
            }
            v641 = env;
            NativeSupport.raw(a1, aBxes);
            v1380 = v772.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            if (Double.class == 0) {
                // goto LABEL_717;
            }
            v650 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v632 = env;
            if (Class.class == 0) {
                // goto LABEL_720;
            }
            v787 = NativeSupport.raw(a1, 3, Class.class, 0);
            v632 = env;
            if (Object.class == 0) {
                // goto LABEL_720;
            }
            NativeSupport.raw(a1, v787, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_717;
            }
            v650 = env;
            v793 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v787[1] = v793;
            v787[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_717;
            }
            v796 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v632 = env;
            v798 = NativeSupport.raw(a1, 3, Object.class, 0, v787, v780);
            v798[0] = v772;
            v798[1] = "\u00f9";
            v798[2] = v796;
            if (InternalUtil.class == 0) {
                // goto LABEL_717;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_717;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
            v804 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14822, v804);
            // goto LABEL_704;
            // label LABEL_720:
            v770 = NativeSupport.raw(a1);
            // goto LABEL_721;
            // label LABEL_719:
            v770 = NativeSupport.raw(a1);
            // goto LABEL_721;
            // label LABEL_718:
            v770 = NativeSupport.raw(a1);
            // goto LABEL_721;
        }
        // label LABEL_704:
        v665 = env;
        if (Object.class == 0) {
            // goto LABEL_725;
        }
        v807 = NativeSupport.raw(a1, 3, Object.class, 0, v758);
        v807[0] = v1378;
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.class == 0) {
            // goto LABEL_726;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_726;
        }
        v813 = Long.valueOf();
        v807[1] = v813;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v814 = Long.valueOf();
        v807[2] = v814;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_726;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_726;
        }
        v818 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        // label LABEL_726:
        v824 = NativeSupport.exceptionOccurred();
        // goto LABEL_727;
        v820 = v818.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v827 = ((v410 - (((double)((int)v1384)) + 0.5)) * (v410 - (((double)((int)v1384)) + 0.5))) + ((v195 - (((double)((int)v1382)) + 0.5)) * (v195 - (((double)((int)v1382)) + 0.5)));
        if (v770 != 0) {
            return false;
        }
        if (self == 0) {
            v829 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_767;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_766;
            }
        }
        if (uN.class == 0) {
            // goto LABEL_798;
        }
        v829 = env;
        if (self.q == 0) {
            // label LABEL_767:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_799;
        }
        v1378 = NativeSupport.raw(a1, self, self.q);
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        if (((int)(NativeSupport.raw(14824, v1377))) != 0) {
            // goto LABEL_777;
        }
        if (Object.class == 0) {
            // goto LABEL_790;
        }
        if (lookup == 0) {
            // goto LABEL_790;
        }
        v832 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        // goto LABEL_790;
        v834 = env;
        if (Class.class == 0) {
            // goto LABEL_768;
        }
        v835 = NativeSupport.raw(a1, 3, Class.class, 0);
        v834 = env;
        // label LABEL_768:
        v872 = NativeSupport.raw(a1);
        // goto LABEL_791;
        NativeSupport.raw(a1, v835, 2, v838);
        v841 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        // goto LABEL_766;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_766;
        }
        v843 = env;
        if (self.findStatic == 0) {
            v870 = NativeSupport.raw(a1);
            // goto LABEL_772;
        }
        NativeSupport.raw(a1, aBxes);
        v1380 = v832.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        if (Float.class == 0) {
            // goto LABEL_766;
        }
        v850 = env;
        if (Float.TYPE == 0) {
            // label LABEL_770:
            v870 = NativeSupport.raw(a1);
            // goto LABEL_772;
        }
        NativeSupport.raw(a1, Float.class, Float.TYPE);
        v852 = env;
        if (Class.class == 0) {
            // goto LABEL_771;
        }
        v853 = NativeSupport.raw(a1, 3, Class.class, 0);
        v852 = env;
        if (Object.class == 0) {
            // goto LABEL_771;
        }
        NativeSupport.raw(a1, v853, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_766:
            v870 = NativeSupport.exceptionOccurred();
            // label LABEL_772:
            v874 = env;
            if ((NativeSupport.raw(a1, v870, Pl.class)) == 0) {
                if ((v870 instanceof Pl) == 0) {
                    // goto LABEL_796;
                }
                // goto LABEL_946;
            }
            // goto LABEL_801;
            NativeSupport.raw(a1);
            // label LABEL_796:
            Throw(v870);
            return false;
        }
        v850 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_770;
        }
        v859 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v853[1] = v859;
        v853[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_766;
        }
        v862 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        v852 = env;
        if (Object.class == 0) {
            // label LABEL_771:
            v870 = NativeSupport.raw(a1);
            // goto LABEL_772;
        }
        v864 = NativeSupport.raw(a1, 3, Object.class, 0, v853, v841);
        v864[0] = v832;
        v864[1] = "\u00e0";
        v864[2] = v862;
        if (InternalUtil.class == 0) {
            // goto LABEL_766;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_766;
        }
        v1377 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_766;
        }
        v1377 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_766;
        }
        v876 = NewGlobalRef(v1377);
        v1377 = sub_46EF4360ED20(a1, 14824, v876);
        // label LABEL_777:
        v878 = env;
        if (Object.class == 0) {
            v871 = NativeSupport.raw(a1);
            // goto LABEL_799;
        }
        v880 = NativeSupport.raw(a1, 3, Object.class, 0);
        v880[0] = v1378;
        if (Long.class == 0) {
            // goto LABEL_798;
        }
        if (Long.class == 0) {
            // goto LABEL_798;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_798;
        }
        v886 = Long.valueOf();
        v880[1] = v886;
        if (NativeSupport.hasException()) {
            // goto LABEL_790;
        }
        v887 = Long.valueOf();
        v880[2] = v887;
        if (NativeSupport.hasException()) {
            // goto LABEL_790;
        }
        // label LABEL_798:
        v871 = NativeSupport.exceptionOccurred();
        // label LABEL_799:
        v896 = env;
        if ((NativeSupport.raw(a1, v871, Pl.class)) == 0) {
            v937 = env;
            // label LABEL_837:
            v942 = NativeSupport.raw(a1, v871, Pl.class);
            // goto LABEL_945;
        }
        // goto LABEL_801;
        // goto LABEL_1112;
        v891 = v889.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_790;
        }
        if (Float.class == 0) {
            // goto LABEL_798;
        }
        if (self.floatValue == 0) {
            // goto LABEL_798;
        }
        v893 = v891.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_790;
        }
        if (v827 > 1.0) {
            return false;
        }
        if (v827 >= 1.0) {
            if (v770 != 0) {
                return false;
            }
        } else {
            if (v770 != 0) {
                return false;
            }
        }
        if (v628 > (dbl_46EF43BC5C50[v820 <= v893])) {
            return false;
        }
        if (((int)(NativeSupport.raw(14838, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1031;
            }
            if (lookup == 0) {
                // goto LABEL_1031;
            }
            v961 = Object.lookup();
            // goto LABEL_1031;
            v963 = env;
            if (Class.class == 0) {
                // goto LABEL_1032;
            }
            v964 = NativeSupport.raw(a1, 3, Class.class, 0);
            v963 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v964, 0, MethodHandles.Lookup.class);
            v963 = env;
            if (String.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v964, 1, String.class);
            v963 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v964, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1031;
            }
            v970 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            // goto LABEL_1031;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1031;
            }
            v972 = env;
            if (self.findStatic == 0) {
                // goto LABEL_1110;
            }
            v1354 = NativeSupport.raw(a1, aBxes);
            v1379 = v961.findStatic();
            // goto LABEL_1031;
            v963 = env;
            if (Class.class == 0) {
                // goto LABEL_1032;
            }
            v976 = NativeSupport.raw(a1, 2, Class.class, 0, v1354, v970);
            if (Long.class == 0) {
                // goto LABEL_1031;
            }
            v980 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_1109;
            }
            v982 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v976[0] = v982;
            v976[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1031;
            }
            v985 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            v963 = env;
            if (Object.class == 0) {
                // goto LABEL_1032;
            }
            v987 = NativeSupport.raw(a1, 3, Object.class, 0, v976);
            v987[0] = v961;
            v987[1] = "Z";
            v987[2] = v985;
            if (InternalUtil.class == 0) {
                // goto LABEL_1031;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1031;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1031;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            v993 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14838, v993);
        }
        v963 = env;
        if (Object.class == 0) {
            // label LABEL_1032:
            v1055 = NativeSupport.raw(a1);
            // goto LABEL_1033;
        }
        v995 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1031;
        }
        v1001 = Long.valueOf();
        v995[0] = v1001;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        v1002 = Long.valueOf();
        v995[1] = v1002;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1031;
        }
        v1379 = InternalUtil.invokeSpread();
        v1007 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_941:
            v1055 = NativeSupport.raw(a1);
            // goto LABEL_1033;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_1031;
        }
        if (((int)(NativeSupport.raw(14840, v1377))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1031;
            }
            if (lookup == 0) {
                // goto LABEL_1031;
            }
            v1010 = Object.lookup();
            // goto LABEL_1031;
            v963 = env;
            if (Class.class == 0) {
                // goto LABEL_1032;
            }
            v1012 = NativeSupport.raw(a1, 3, Class.class, 0);
            v963 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v1012, 0, MethodHandles.Lookup.class);
            v963 = env;
            if (String.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v1012, 1, String.class);
            v963 = env;
            if (MethodType.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v1012, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1031;
            }
            v1018 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            // goto LABEL_1031;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1031;
            }
            v972 = env;
            v1357 = NativeSupport.raw(a1, aBxes);
            v1378 = v1010.findStatic();
            // goto LABEL_1031;
            v963 = env;
            if (Class.class == 0) {
                // goto LABEL_1032;
            }
            v1023 = NativeSupport.raw(a1, 3, Class.class, 0, v1357, v1018);
            v963 = env;
            if (Object.class == 0) {
                // goto LABEL_1032;
            }
            NativeSupport.raw(a1, v1023, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1031;
            }
            v980 = env;
            v1029 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1023[1] = v1029;
            v1023[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1031;
            }
            v1032 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            v963 = env;
            if (Object.class == 0) {
                // goto LABEL_1032;
            }
            v1034 = NativeSupport.raw(a1, 3, Object.class, 0, v1023);
            v1034[0] = v1010;
            v1034[1] = "\u00e0";
            v1034[2] = v1032;
            if (InternalUtil.class == 0) {
                // goto LABEL_1031;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1031;
            }
            v1377 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1031;
            }
            v1377 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1031;
            }
            v1040 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14840, v1040);
            // goto LABEL_931;
            // label LABEL_1109:
            v1055 = NativeSupport.raw(a1);
            // goto LABEL_1033;
            // label LABEL_1110:
            v1055 = NativeSupport.raw(a1);
            // label LABEL_1033:
            v896 = env;
            if (Pl.class == 0) {
                // goto LABEL_1112;
            }
            if ((NativeSupport.raw(a1, v1055, Pl.class)) == 0) {
                v1192 = env;
                // goto LABEL_1065;
            }
            if (((int)(NativeSupport.raw(14847, v1377))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1182;
                }
                if (lookup == 0) {
                    // goto LABEL_1182;
                }
                v1156 = Object.lookup();
                // goto LABEL_1182;
                v1158 = env;
                if (Class.class == 0) {
                    // goto LABEL_1176;
                }
                v1159 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1158 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1176;
                }
                NativeSupport.raw(a1, v1159, 0, MethodHandles.Lookup.class);
                v1158 = env;
                if (String.class == 0) {
                    // goto LABEL_1176;
                }
                NativeSupport.raw(a1, v1159, 1, String.class);
                v1158 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1176;
                }
                NativeSupport.raw(a1, v1159, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1182;
                }
                v1166 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1182;
                }
                // goto LABEL_1182;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1182;
                }
                v1168 = env;
                if (self.findStatic == 0) {
                    v1295 = NativeSupport.raw(a1);
                    // label LABEL_1183:
                    v826 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1186;
                    }
                    if ((NativeSupport.raw(a1, v1295, Pl.class)) == 0) {
                        // goto LABEL_1187;
                    }
                    // goto LABEL_1066;
                }
                v1360 = NativeSupport.raw(a1, aBxes);
                v1378 = v1156.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_1182:
                    v1295 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1183;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1113;
                }
                v1172 = env;
                if (Class.class == 0) {
                    // goto LABEL_1111;
                }
                v1173 = NativeSupport.raw(a1, 3, Class.class, 0, v1360, v1166);
                v1172 = env;
                if (Object.class == 0) {
                    // goto LABEL_1111;
                }
                NativeSupport.raw(a1, v1173, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1063;
                }
                v1178 = env;
                if (Long.TYPE == 0) {
                    v1191 = NativeSupport.raw(a1);
                    // goto LABEL_1163;
                }
                v1180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1173[1] = v1180;
                v1173[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1063;
                }
                v1183 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1063;
                }
                v1172 = env;
                if (Object.class == 0) {
                    // label LABEL_1111:
                    v1191 = NativeSupport.raw(a1);
                    // goto LABEL_1163;
                }
                v1185 = NativeSupport.raw(a1, 3, Object.class, 0, v1173);
                v1185[0] = v1156;
                v1185[1] = "\u00d5";
                v1185[2] = v1183;
                // label LABEL_1063:
                v1191 = NativeSupport.exceptionOccurred();
                // label LABEL_1163:
                v1192 = env;
                // label LABEL_1065:
                if ((NativeSupport.raw(a1, v1191, Pl.class)) == 0) {
                    // goto LABEL_1187;
                }
                // label LABEL_1066:
                if (((int)(NativeSupport.raw(14848, v1377))) == 0) {
                    v1196 = Object.lookup();
                    return false;
                    v1198 = new Class[3];
                    v1198[0] = MethodHandles.Lookup.class;
                    v1198[1] = String.class;
                    v1198[2] = MethodType.class;
                    v1205 = MethodType.methodType();
                    return false;
                    v1378 = v1196.findStatic();
                    return false;
                    v1209 = new Class[3];
                    v1209[0] = Object.class;
                    v1209[1] = Long.TYPE;
                    v1209[2] = Long.TYPE;
                    v1218 = MethodType.methodType();
                    v1220 = new Object[3];
                    v1220[0] = v1196;
                    v1220[1] = "\u00d5";
                    v1220[2] = v1218;
                    v1377 = InternalUtil.invokeMethodHandle();
                    v1377 = InternalUtil.spreadOf();
                    v1226 = NewGlobalRef(v1377);
                    v1377 = sub_46EF4360ED20(a1, 14848, v1226);
                }
                v1228 = new Object[3];
                v1228[0] = v1191;
                v1233 = Long.valueOf();
                v1228[1] = v1233;
                v1234 = Long.valueOf();
                v1228[2] = v1234;
                v1100 = InternalUtil.invokeSpread();
                if (v1100 != 0) {
                    // goto LABEL_1114;
                }
                // goto LABEL_1105;
                v1297 = NewGlobalRef(v1377);
                v1377 = sub_46EF4360ED20(a1, 14847, v1297);
            }
            v1158 = env;
            v1299 = NativeSupport.raw(a1, 3, Object.class, 0);
            v1299[0] = v1191;
            v1304 = Long.valueOf();
            v1299[1] = v1304;
            v1305 = Long.valueOf();
            v1299[2] = v1305;
            v1309 = InternalUtil.invokeSpread();
            v1311 = env;
            if (NativeSupport.hasException()) {
                v1295 = NativeSupport.raw(a1);
                // goto LABEL_1183;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v1309 != 0) {
                    Throw(v1309);
                } else {
                    v1313 = env;
                    if (NullPointerException.class == 0) {
                        v1295 = NativeSupport.raw(a1);
                        // goto LABEL_1183;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_1182;
            // label LABEL_1176:
            v1295 = NativeSupport.raw(a1);
            // goto LABEL_1183;
        }
        // label LABEL_931:
        v963 = env;
        if (Object.class == 0) {
            // goto LABEL_1032;
        }
        v1043 = NativeSupport.raw(a1, 3, Object.class, 0, v995);
        v1043[0] = v1191;
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1031;
        }
        v1049 = Long.valueOf();
        v1043[1] = v1049;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        v1050 = Long.valueOf();
        v1043[2] = v1050;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1031;
        }
        v1379 = InternalUtil.invokeSpread();
        v1007 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_941;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_1031;
        }
        if (((int)(NativeSupport.raw(14845, v1377))) != 0) {
            // goto LABEL_1018;
        }
        if (Object.class == 0) {
            // goto LABEL_1031;
        }
        if (lookup == 0) {
            // goto LABEL_1031;
        }
        v1103 = Object.lookup();
        // goto LABEL_1031;
        v963 = env;
        if (Class.class == 0) {
            // goto LABEL_1032;
        }
        v1105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v963 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_1032;
        }
        NativeSupport.raw(a1, v1105, 0, MethodHandles.Lookup.class);
        v963 = env;
        if (String.class == 0) {
            // goto LABEL_1032;
        }
        NativeSupport.raw(a1, v1105, 1, String.class);
        v963 = env;
        if (MethodType.class == 0) {
            // goto LABEL_1032;
        }
        NativeSupport.raw(a1, v1105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_1031;
        }
        v1111 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        // goto LABEL_1031;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_1031;
        }
        v972 = env;
        if (self.findStatic == 0) {
            // goto LABEL_1110;
        }
        NativeSupport.raw(a1, aBxes);
        v1378 = v1103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (Double.class == 0) {
            // goto LABEL_1031;
        }
        v980 = env;
        if (Double.TYPE == 0) {
            // goto LABEL_1109;
        }
        NativeSupport.raw(a1, Double.class, Double.TYPE);
        v963 = env;
        if (Class.class == 0) {
            // goto LABEL_1032;
        }
        v1119 = NativeSupport.raw(a1, 3, Class.class, 0);
        v963 = env;
        if (Object.class == 0) {
            // goto LABEL_1032;
        }
        NativeSupport.raw(a1, v1119, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_1031:
            v1055 = NativeSupport.exceptionOccurred();
            // goto LABEL_1033;
        }
        v980 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_1109;
        }
        v1125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v1119[1] = v1125;
        v1119[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_1031;
        }
        v1128 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        v963 = env;
        if (Object.class == 0) {
            // goto LABEL_1032;
        }
        v1130 = NativeSupport.raw(a1, 3, Object.class, 0, v1119, v1111);
        v1130[0] = v1103;
        v1130[1] = "\u00e0";
        v1130[2] = v1128;
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_1031;
        }
        v1377 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_1031;
        }
        v1377 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        v1136 = NewGlobalRef(v1377);
        v1377 = sub_46EF4360ED20(a1, 14845, v1136);
        // label LABEL_1018:
        v963 = env;
        if (Object.class == 0) {
            // goto LABEL_1032;
        }
        v1139 = NativeSupport.raw(a1, 3, Object.class, 0, v1043);
        v1139[0] = v1379;
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.class == 0) {
            // goto LABEL_1031;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1031;
        }
        v1145 = Long.valueOf();
        v1139[1] = v1145;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        v1146 = Long.valueOf();
        v1139[2] = v1146;
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1031;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1031;
        }
        v1150 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (Double.class == 0) {
            // goto LABEL_1031;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_1031;
        }
        v1152 = v1150.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_1031;
        }
        if (v1152 != 0.0) {
            return false;
        }
        if (((int)(NativeSupport.raw(14849, v1377))) == 0) {
            v1242 = Object.lookup();
            return false;
            v1244 = new Class[3];
            v1244[0] = MethodHandles.Lookup.class;
            v1244[1] = String.class;
            v1244[2] = MethodType.class;
            v1250 = MethodType.methodType();
            return false;
            v1379 = v1242.findStatic();
            v1259 = new Class[4];
            v1259[0] = Object.class;
            v1259[1] = Float.TYPE;
            v1259[2] = Long.TYPE;
            v1259[3] = Long.TYPE;
            v1269 = MethodType.methodType();
            v1271 = new Object[3];
            v1271[0] = v1242;
            v1271[1] = "\u00e0";
            v1271[2] = v1269;
            v1377 = InternalUtil.invokeMethodHandle();
            v1377 = InternalUtil.spreadOf();
            v1277 = NewGlobalRef(v1377);
            v1377 = sub_46EF4360ED20(a1, 14849, v1277);
        }
        v1279 = new Object[4];
        v1279[0] = arg0[0];
        v1283 = Float.valueOf();
        v1279[1] = v1283;
        v1288 = Long.valueOf();
        v1279[2] = v1288;
        v1289 = Long.valueOf();
        v1279[3] = v1289;
        v1293 = InternalUtil.invokeSpread();
        v1293.floatValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef414102a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef414102b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xBC0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uN.c == 0) {
            // goto LABEL_206;
        }
        v158 = uN.c.get(v9);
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
        if (uN.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uN.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uN.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uN.b, v40, 2);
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
        if (uN.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uN.d.get(v158);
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
            if (((int)(NativeSupport.raw(14827, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 14827, v119);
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
            if (((int)(NativeSupport.raw(14829, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 14829, v125);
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
                        if (((int)(NativeSupport.raw(14834, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 14834, v155);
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
            if (uN.class == 0) {
                // goto LABEL_185;
            }
            if (uN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uN.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uN.class, uN.d);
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
        if (uN.c == 0) {
            // goto LABEL_206;
        }
        v158 = uN.c.putIfAbsent(v9);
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

    // native EA: 0x46ef41412590  ((IJIIJ)I)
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

    // native EA: 0x46ef41412690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uN.a(v73);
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

    // native EA: 0x46ef41413290  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uN.class == 0) {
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
        if (((int)(NativeSupport.raw(14841, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 14841, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(14842, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 14842, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(14843, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 14843, v86);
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

    // native EA: 0x46ef41414500  ((JJ)I)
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
        if (uN.class == 0) {
            // goto LABEL_138;
        }
        if (uN.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uN.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uN.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uN.g[0] != 0) {
            // goto LABEL_7;
        }
        if (uN.class == 0) {
            // goto LABEL_138;
        }
        if (uN.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uN.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uN.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uN.f[0] != 0) && ((uN.f[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uN.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uN.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uN.f[0].toCharArray();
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
                        if (uN.class == 0) {
                            break;
                        }
                        if (uN.g == 0) {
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
                        if (uN.g == 0) {
                            // goto LABEL_135;
                        }
                        uN.g[(int)v6] = v50;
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

    // native EA: 0x46ef414153c0  (()V)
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
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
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
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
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
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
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
            Object[] v467 = new Object[3];
            Object[] v470 = new Object[3];
            Object[] v472 = new Object[3];
            Object[] v474 = new Object[4];
            Object[] v476 = new Object[4];
            Object[] v478 = new Object[5];
            Object[] v481 = new Object[5];
            Object[] v484 = new Object[5];
            Object[] v487 = new Object[5];
            Object[] v490 = new Object[5];
            Object[] v493 = new Object[5];
            Object[] v495 = new Object[6];
            Object[] v498 = new Object[6];
            Object[] v500 = new Object[6];
            Object[] v512 = new Object[8];
            Object[] v555 = new Object[8];
            Object[] v558 = new Object[8];
            Object[] v561 = new Object[8];
            Object[] v564 = new Object[8];
            Object[] v567 = new Object[4];
            Object[] v568 = new Object[4];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[6];
            Object[] v582 = new Object[6];
            Object[] v583 = new Object[6];
            Object[] v584 = new Object[6];
            Object[] v585 = new Object[6];
            Object[] v586 = new Object[11];
            Object[] v588 = new Object[11];
            Object[] v590 = new Object[14];

        if (((int)(NativeSupport.raw(14853, v376))) != 0) {
            if (uN.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2E007B002B0020);
            v376 = v38.intern();
            v40 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 14853, v40);
            if (uN.f != 0) {
                // label LABEL_7:
                uN.f[0] = v376;
                if (((int)(NativeSupport.raw(14854, v375))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x5B003200590018);
                    v375 = v42.intern();
                    v44 = NewGlobalRef(v375);
                    v375 = sub_46EF4360ED20(env, 14854, v44);
                }
                uN.f[1] = v375;
                if (((int)(NativeSupport.raw(14855, v374))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x3B00080078005F);
                    v374 = v45.intern();
                    v47 = NewGlobalRef(v374);
                    v374 = sub_46EF4360ED20(env, 14855, v47);
                }
                uN.f[2] = v374;
                if (((int)(NativeSupport.raw(14857, v373))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x18005C0071005B);
                    v373 = v48.intern();
                    v50 = NewGlobalRef(v373);
                    v373 = sub_46EF4360ED20(env, 14857, v50);
                }
                uN.f[3] = v373;
                uN.f[4] = Integer.TYPE;
                if (((int)(NativeSupport.raw(14858, v372))) != 0) {
                    if (uN.g != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v372 = v51.intern();
                    v53 = NewGlobalRef(v372);
                    v372 = sub_46EF4360ED20(env, 14858, v53);
                    if (uN.g != 0) {
                        // label LABEL_26:
                        uN.g[4] = v372;
                        if (((int)(NativeSupport.raw(14859, v371))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x3A0055001A007C);
                            v371 = v54.intern();
                            v56 = NewGlobalRef(v371);
                            v371 = sub_46EF4360ED20(env, 14859, v56);
                        }
                        uN.f[5] = v371;
                        if (((int)(NativeSupport.raw(14860, v370))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&7667752);
                            v370 = v57.intern();
                            v59 = NewGlobalRef(v370);
                            v370 = sub_46EF4360ED20(env, 14860, v59);
                        }
                        uN.f[6] = v370;
                        if (((int)(NativeSupport.raw(14861, v369))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x350050000F0043);
                            v369 = v60.intern();
                            v62 = NewGlobalRef(v369);
                            v369 = sub_46EF4360ED20(env, 14861, v62);
                        }
                        uN.f[7] = v369;
                        uN.f[8] = Float.TYPE;
                        if (((int)(NativeSupport.raw(14862, v368))) != 0) {
                            if (uN.g != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v368 = v63.intern();
                            v65 = NewGlobalRef(v368);
                            v368 = sub_46EF4360ED20(env, 14862, v65);
                            if (uN.g != 0) {
                                // label LABEL_45:
                                uN.g[8] = v368;
                                if (((int)(NativeSupport.raw(14864, v367))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x67001B007B003F);
                                    v367 = v66.intern();
                                    v68 = NewGlobalRef(v367);
                                    v367 = sub_46EF4360ED20(env, 14864, v68);
                                }
                                uN.f[9] = v367;
                                uN.f[10] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(14865, v366))) != 0) {
                                    if (uN.g != 0) {
                                        // label LABEL_58:
                                        uN.g[10] = v366;
                                        if (((int)(NativeSupport.raw(14866, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x6A000A0071001E);
                                            v365 = v72.intern();
                                            v74 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 14866, v74);
                                        }
                                        uN.f[11] = v365;
                                        uN.f[12] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(14867, v364))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v364 = v83.intern();
                                            v85 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 14867, v85);
                                        }
                                        if (uN.g != 0) {
                                            uN.g[12] = v364;
                                            if (((int)(NativeSupport.raw(14868, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0xB002E006F004F);
                                                v363 = v87.intern();
                                                v89 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 14868, v89);
                                            }
                                            uN.f[13] = v363;
                                            if (((int)(NativeSupport.raw(14869, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&4063296);
                                                v362 = v91.intern();
                                                v93 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 14869, v93);
                                            }
                                            uN.f[14] = v362;
                                            uN.f[15] = Void.TYPE;
                                            if (((int)(NativeSupport.raw(14870, v361))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v102 = NativeSupport.newString(stack);
                                                v361 = v102.intern();
                                                v104 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 14870, v104);
                                            }
                                            if (uN.g != 0) {
                                                uN.g[15] = v361;
                                                if (((int)(NativeSupport.raw(14871, v360))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x77004D00600068);
                                                    v360 = v106.intern();
                                                    v108 = NewGlobalRef(v360);
                                                    v360 = sub_46EF4360ED20(env, 14871, v108);
                                                }
                                                uN.f[16] = v360;
                                                if (((int)(NativeSupport.raw(14872, v359))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(stack);
                                                    v359 = v110.intern();
                                                    v112 = NewGlobalRef(v359);
                                                    v359 = sub_46EF4360ED20(env, 14872, v112);
                                                }
                                                uN.f[17] = v359;
                                                if (((int)(NativeSupport.raw(14874, v358))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x26000400310036);
                                                    v358 = v114.intern();
                                                    v116 = NewGlobalRef(v358);
                                                    v358 = sub_46EF4360ED20(env, 14874, v116);
                                                }
                                                uN.f[18] = v358;
                                                if (((int)(NativeSupport.raw(14876, v357))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0x61000E0033003A);
                                                    v357 = v118.intern();
                                                    v120 = NewGlobalRef(v357);
                                                    v357 = sub_46EF4360ED20(env, 14876, v120);
                                                }
                                                uN.f[19] = v357;
                                                if (((int)(NativeSupport.raw(14877, v356))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x4C001800630013);
                                                    v356 = v122.intern();
                                                    v124 = NewGlobalRef(v356);
                                                    v356 = sub_46EF4360ED20(env, 14877, v124);
                                                }
                                                uN.f[20] = v356;
                                                if (((int)(NativeSupport.raw(14878, v355))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x460040005A0055);
                                                    v355 = v126.intern();
                                                    v128 = NewGlobalRef(v355);
                                                    v355 = sub_46EF4360ED20(env, 14878, v128);
                                                }
                                                uN.f[21] = v355;
                                                if (((int)(NativeSupport.raw(14879, v354))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x21000A00720029);
                                                    v354 = v130.intern();
                                                    v132 = NewGlobalRef(v354);
                                                    v354 = sub_46EF4360ED20(env, 14879, v132);
                                                }
                                                uN.f[22] = v354;
                                                if (((int)(NativeSupport.raw(14881, v353))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x35002600610008);
                                                    v353 = v134.intern();
                                                    v136 = NewGlobalRef(v353);
                                                    v353 = sub_46EF4360ED20(env, 14881, v136);
                                                }
                                                uN.f[23] = v353;
                                                if (((int)(NativeSupport.raw(14882, v352))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v352 = v138.intern();
                                                    v140 = NewGlobalRef(v352);
                                                    v352 = sub_46EF4360ED20(env, 14882, v140);
                                                }
                                                uN.f[24] = v352;
                                                if (((int)(NativeSupport.raw(14883, v351))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(&0x5000110001002F);
                                                    v351 = v142.intern();
                                                    v144 = NewGlobalRef(v351);
                                                    v351 = sub_46EF4360ED20(env, 14883, v144);
                                                }
                                                uN.f[25] = v351;
                                                if (((int)(NativeSupport.raw(14884, v350))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(&0x750029001F003E);
                                                    v350 = v146.intern();
                                                    v148 = NewGlobalRef(v350);
                                                    v350 = sub_46EF4360ED20(env, 14884, v148);
                                                }
                                                uN.f[26] = v350;
                                                if (((int)(NativeSupport.raw(14885, v349))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(&1835061);
                                                    v349 = v150.intern();
                                                    v152 = NewGlobalRef(v349);
                                                    v349 = sub_46EF4360ED20(env, 14885, v152);
                                                }
                                                uN.f[27] = v349;
                                                if (((int)(NativeSupport.raw(14886, v348))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v348 = v154.intern();
                                                    v156 = NewGlobalRef(v348);
                                                    v348 = sub_46EF4360ED20(env, 14886, v156);
                                                }
                                                uN.f[28] = v348;
                                                if (((int)(NativeSupport.raw(14887, v347))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    v347 = v158.intern();
                                                    v160 = NewGlobalRef(v347);
                                                    v347 = sub_46EF4360ED20(env, 14887, v160);
                                                }
                                                uN.f[29] = v347;
                                                if (((int)(NativeSupport.raw(14889, v346))) != 0) {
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
                                                    v162 = NativeSupport.newString(stack);
                                                    v346 = v162.intern();
                                                    v164 = NewGlobalRef(v346);
                                                    v346 = sub_46EF4360ED20(env, 14889, v164);
                                                }
                                                uN.f[30] = v346;
                                                if (((int)(NativeSupport.raw(14890, v345))) != 0) {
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
                                                    v166 = NativeSupport.newString(stack);
                                                    v345 = v166.intern();
                                                    v168 = NewGlobalRef(v345);
                                                    v345 = sub_46EF4360ED20(env, 14890, v168);
                                                }
                                                uN.f[31] = v345;
                                                if (((int)(NativeSupport.raw(14891, v344))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v344 = v170.intern();
                                                    v172 = NewGlobalRef(v344);
                                                    v344 = sub_46EF4360ED20(env, 14891, v172);
                                                }
                                                uN.f[32] = v344;
                                                if (((int)(NativeSupport.raw(14892, v343))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(stack);
                                                    v343 = v174.intern();
                                                    v176 = NewGlobalRef(v343);
                                                    v343 = sub_46EF4360ED20(env, 14892, v176);
                                                }
                                                uN.f[33] = v343;
                                                if (((int)(NativeSupport.raw(14893, v342))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(stack);
                                                    v342 = v178.intern();
                                                    v180 = NewGlobalRef(v342);
                                                    v342 = sub_46EF4360ED20(env, 14893, v180);
                                                }
                                                uN.f[34] = v342;
                                                if (((int)(NativeSupport.raw(14896, v341))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v182 = NativeSupport.newString(stack);
                                                    v341 = v182.intern();
                                                    v184 = NewGlobalRef(v341);
                                                    v341 = sub_46EF4360ED20(env, 14896, v184);
                                                }
                                                uN.f[35] = v341;
                                                if (((int)(NativeSupport.raw(14897, v340))) != 0) {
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
                                                    v340 = v186.intern();
                                                    v188 = NewGlobalRef(v340);
                                                    v340 = sub_46EF4360ED20(env, 14897, v188);
                                                }
                                                uN.f[36] = v340;
                                                if (((int)(NativeSupport.raw(14900, v339))) != 0) {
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
                                                    v190 = NativeSupport.newString(stack);
                                                    v339 = v190.intern();
                                                    v192 = NewGlobalRef(v339);
                                                    v339 = sub_46EF4360ED20(env, 14900, v192);
                                                }
                                                uN.f[37] = v339;
                                                if (((int)(NativeSupport.raw(14902, v338))) != 0) {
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
                                                    v194 = NativeSupport.newString(stack);
                                                    v338 = v194.intern();
                                                    v196 = NewGlobalRef(v338);
                                                    v338 = sub_46EF4360ED20(env, 14902, v196);
                                                }
                                                uN.f[38] = v338;
                                                if (((int)(NativeSupport.raw(14908, v337))) != 0) {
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
                                                    v198 = NativeSupport.newString(stack);
                                                    v337 = v198.intern();
                                                    v200 = NewGlobalRef(v337);
                                                    v337 = sub_46EF4360ED20(env, 14908, v200);
                                                }
                                                uN.f[39] = v337;
                                                if (((int)(NativeSupport.raw(14909, v336))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(stack);
                                                    v336 = v202.intern();
                                                    v204 = NewGlobalRef(v336);
                                                    v336 = sub_46EF4360ED20(env, 14909, v204);
                                                }
                                                uN.f[40] = v336;
                                                if (((int)(NativeSupport.raw(14910, v335))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    v335 = v206.intern();
                                                    v208 = NewGlobalRef(v335);
                                                    v335 = sub_46EF4360ED20(env, 14910, v208);
                                                }
                                                uN.f[41] = v335;
                                                if (((int)(NativeSupport.raw(14911, v334))) != 0) {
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
                                                    v210 = NativeSupport.newString(&0xC005C0037007F);
                                                    v334 = v210.intern();
                                                    v212 = NewGlobalRef(v334);
                                                    v334 = sub_46EF4360ED20(env, 14911, v212);
                                                }
                                                uN.f[42] = v334;
                                                if (((int)(NativeSupport.raw(14913, v333))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v333 = v214.intern();
                                                    v216 = NewGlobalRef(v333);
                                                    v333 = sub_46EF4360ED20(env, 14913, v216);
                                                }
                                                uN.f[43] = v333;
                                                if (((int)(NativeSupport.raw(14915, v332))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v218 = NativeSupport.newString(stack);
                                                    v332 = v218.intern();
                                                    v220 = NewGlobalRef(v332);
                                                    v332 = sub_46EF4360ED20(env, 14915, v220);
                                                }
                                                uN.f[44] = v332;
                                                if (((int)(NativeSupport.raw(14918, v331))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    v331 = v222.intern();
                                                    v224 = NewGlobalRef(v331);
                                                    v331 = sub_46EF4360ED20(env, 14918, v224);
                                                }
                                                uN.f[45] = v331;
                                                if (((int)(NativeSupport.raw(14919, v330))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(stack);
                                                    v330 = v226.intern();
                                                    v228 = NewGlobalRef(v330);
                                                    v330 = sub_46EF4360ED20(env, 14919, v228);
                                                }
                                                uN.f[46] = v330;
                                                if (((int)(NativeSupport.raw(14920, v329))) != 0) {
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
                                                    v230 = NativeSupport.newString(&0x53000C00160078);
                                                    v329 = v230.intern();
                                                    v232 = NewGlobalRef(v329);
                                                    v329 = sub_46EF4360ED20(env, 14920, v232);
                                                }
                                                uN.f[47] = v329;
                                                if (((int)(NativeSupport.raw(14921, v328))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(stack);
                                                    v328 = v234.intern();
                                                    v236 = NewGlobalRef(v328);
                                                    v328 = sub_46EF4360ED20(env, 14921, v236);
                                                }
                                                uN.f[48] = v328;
                                                if (((int)(NativeSupport.raw(14922, v327))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(stack);
                                                    v327 = v238.intern();
                                                    v240 = NewGlobalRef(v327);
                                                    v327 = sub_46EF4360ED20(env, 14922, v240);
                                                }
                                                uN.f[49] = v327;
                                                if (((int)(NativeSupport.raw(14924, v326))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v242 = NativeSupport.newString(stack);
                                                    v326 = v242.intern();
                                                    v244 = NewGlobalRef(v326);
                                                    v326 = sub_46EF4360ED20(env, 14924, v244);
                                                }
                                                uN.f[50] = v326;
                                                if (((int)(NativeSupport.raw(14927, v325))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v325 = v246.intern();
                                                    v248 = NewGlobalRef(v325);
                                                    v325 = sub_46EF4360ED20(env, 14927, v248);
                                                }
                                                uN.f[51] = v325;
                                                if (((int)(NativeSupport.raw(14928, v324))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v250 = NativeSupport.newString(stack);
                                                    v324 = v250.intern();
                                                    v252 = NewGlobalRef(v324);
                                                    v324 = sub_46EF4360ED20(env, 14928, v252);
                                                }
                                                uN.f[52] = v324;
                                                if (((int)(NativeSupport.raw(14929, v323))) != 0) {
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
                                                    v254 = NativeSupport.newString(stack);
                                                    v323 = v254.intern();
                                                    v256 = NewGlobalRef(v323);
                                                    v323 = sub_46EF4360ED20(env, 14929, v256);
                                                }
                                                uN.f[53] = v323;
                                                if (((int)(NativeSupport.raw(14930, v322))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v258 = NativeSupport.newString(stack);
                                                    v322 = v258.intern();
                                                    v260 = NewGlobalRef(v322);
                                                    v322 = sub_46EF4360ED20(env, 14930, v260);
                                                }
                                                uN.f[54] = v322;
                                                if (((int)(NativeSupport.raw(14931, v321))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v262 = NativeSupport.newString(stack);
                                                    v321 = v262.intern();
                                                    v264 = NewGlobalRef(v321);
                                                    v321 = sub_46EF4360ED20(env, 14931, v264);
                                                }
                                                uN.f[55] = v321;
                                                if (((int)(NativeSupport.raw(14932, v320))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v266 = NativeSupport.newString(stack);
                                                    v320 = v266.intern();
                                                    v268 = NewGlobalRef(v320);
                                                    v320 = sub_46EF4360ED20(env, 14932, v268);
                                                }
                                                uN.f[56] = v320;
                                                if (((int)(NativeSupport.raw(14936, v319))) != 0) {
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
                                                    v270 = NativeSupport.newString(&0x2D006900440045);
                                                    v319 = v270.intern();
                                                    v272 = NewGlobalRef(v319);
                                                    v319 = sub_46EF4360ED20(env, 14936, v272);
                                                }
                                                uN.f[57] = v319;
                                                if (((int)(NativeSupport.raw(14939, v318))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v274 = NativeSupport.newString(stack);
                                                    v318 = v274.intern();
                                                    v276 = NewGlobalRef(v318);
                                                    v318 = sub_46EF4360ED20(env, 14939, v276);
                                                }
                                                uN.f[58] = v318;
                                                if (((int)(NativeSupport.raw(14941, v317))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v278 = NativeSupport.newString(stack);
                                                    v317 = v278.intern();
                                                    v280 = NewGlobalRef(v317);
                                                    v317 = sub_46EF4360ED20(env, 14941, v280);
                                                }
                                                uN.f[59] = v317;
                                                if (((int)(NativeSupport.raw(14942, v316))) != 0) {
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
                                                    v282 = NativeSupport.newString(&0x3600720070004C);
                                                    v316 = v282.intern();
                                                    v284 = NewGlobalRef(v316);
                                                    v316 = sub_46EF4360ED20(env, 14942, v284);
                                                }
                                                uN.f[60] = v316;
                                                if (((int)(NativeSupport.raw(14944, v315))) != 0) {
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
                                                    v286 = NativeSupport.newString(stack);
                                                    v315 = v286.intern();
                                                    v288 = NewGlobalRef(v315);
                                                    v315 = sub_46EF4360ED20(env, 14944, v288);
                                                }
                                                uN.f[61] = v315;
                                                if (((int)(NativeSupport.raw(14971, v314))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v290 = NativeSupport.newString(stack);
                                                    v314 = v290.intern();
                                                    v292 = NewGlobalRef(v314);
                                                    v314 = sub_46EF4360ED20(env, 14971, v292);
                                                }
                                                uN.f[62] = v314;
                                                if (((int)(NativeSupport.raw(14973, v313))) != 0) {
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
                                                    v294 = NativeSupport.newString(&0x1300340069006B);
                                                    v313 = v294.intern();
                                                    v296 = NewGlobalRef(v313);
                                                    v313 = sub_46EF4360ED20(env, 14973, v296);
                                                }
                                                uN.f[63] = v313;
                                                if (((int)(NativeSupport.raw(14975, v312))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v298 = NativeSupport.newString(stack);
                                                    v312 = v298.intern();
                                                    v300 = NewGlobalRef(v312);
                                                    v312 = sub_46EF4360ED20(env, 14975, v300);
                                                }
                                                uN.f[64] = v312;
                                                if (((int)(NativeSupport.raw(14976, v311))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v302 = NativeSupport.newString(stack);
                                                    v311 = v302.intern();
                                                    v304 = NewGlobalRef(v311);
                                                    v311 = sub_46EF4360ED20(env, 14976, v304);
                                                }
                                                uN.f[65] = v311;
                                                if (((int)(NativeSupport.raw(14978, v310))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v306 = NativeSupport.newString(stack);
                                                    v310 = v306.intern();
                                                    v308 = NewGlobalRef(v310);
                                                    v310 = sub_46EF4360ED20(env, 14978, v308);
                                                }
                                                uN.f[66] = v310;
                                                return;
                                            }
        }
                                        // label LABEL_165:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v366 = v69.intern();
                                    v71 = NewGlobalRef(v366);
                                    v366 = sub_46EF4360ED20(env, 14865, v71);
                                    if (uN.g != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_165;
                            }
                        }
                        // goto LABEL_165;
                    }
                }
                // goto LABEL_165;
            }
        }
        // goto LABEL_165;
    }

    // native EA: 0x46ef4141c510  ((JJ)Ljava/lang/Class;)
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

        v53 = uN.a(arg0);
        v54 = v53;
        if (uN.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uN.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uN.f[0] == 0) || (v15 = uN.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uN.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uN.class == 0) {
            // goto LABEL_41;
        }
        if (uN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uN.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uN.class, uN.g);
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
        if (uN.class == 0) {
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
        if (uN.class == 0) {
            // goto LABEL_41;
        }
        if (uN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uN.class, uN.f);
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

    // native EA: 0x46ef4141ccf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4141d170  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        v30 = uN.a(arg0);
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
                if (uN.class == 0) {
                    // goto LABEL_4;
                }
                if (uN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uN.b(v30);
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

    // native EA: 0x46ef4141d550  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        v150 = uN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uN.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uN.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uN.f[0] != 0) {
            v16 = uN.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uN.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uN.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uN.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uN.g[0] != 0) {
                        v150 = uN.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uN.g[0] != 0) {
                            v150 = uN.g[0].substring(v151);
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
                            if (uN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uN.b(v150);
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
                            if (uN.g[0] != 0) {
                                v150 = uN.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uN.g[0] != 0) {
                                    v150 = uN.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uN.g[0] != 0) {
                                        v150 = uN.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uN.f == 0) {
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
                                                if (uN.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uN.f[(int)v151] = v124;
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
                                                        if (uN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uN.b(v150);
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
                                            if (uN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uN.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(14875, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 14875, v94);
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
                                                if (((int)(NativeSupport.raw(14880, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 14880, v148);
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
                                            if (uN.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uN.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uN.b(&0x738B763A2FE7E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uN.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uN.class == 0) {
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
        v108 = uN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uN.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uN.f[0].getKey();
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

    // native EA: 0x46ef4141f530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4141fcb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        v37 = uN.a(arg0);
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
                if (uN.class == 0) {
                    // goto LABEL_4;
                }
                if (uN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uN.b(v37);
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

    // native EA: 0x46ef41420110  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        v315 = uN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uN.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uN.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uN.f[0] == 0) || (v16 = uN.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uN.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uN.f[0] != 0) {
                v315 = uN.f[0].getKey();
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
        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.b == 0) {
            // goto LABEL_4;
        }
        v315 = uN.b(v315);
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
                if (uN.class == 0) {
                    // goto LABEL_4;
                }
                if (uN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uN.b(v315);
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
        if (uN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uN.a == 0) {
                // goto LABEL_4;
            }
            v315 = uN.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(14894, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 14894, v105);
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
                v315 = uN.b(&0x738B763A2FE7E);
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
                            if (uN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uN.b(v315);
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
                        if (uN.f == 0) {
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
                        if (uN.f == 0) {
                            // goto LABEL_289;
                        }
                        uN.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(14898, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 14898, v172);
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
                        if (((int)(NativeSupport.raw(14901, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 14901, v197);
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
                        if (uN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uN.f[0].getName();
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
                        if (uN.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uN.f[0].getName();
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
                                if (((int)(NativeSupport.raw(14904, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 14904, v223);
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
                        if (uN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uN.b(&0x738B763A2FE7E);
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
            if (uN.class == 0) {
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

    // native EA: 0x46ef41423630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
            if ((((int)v138) != 90) && (((int)v138) != 109)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 249) || (((int)v138) == 240)) {
            // label LABEL_11:
            if (uN.class == 0) {
                // goto LABEL_22;
            }
            if (uN.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (uN.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, uN.class, uN.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (uN.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, uN.class, uN.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (uN.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, uN.class, uN.a, arg4);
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
                        case 90:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 109:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 249:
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
        if (uN.class == 0) {
            // goto LABEL_22;
        }
        if (uN.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, uN.class, uN.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (uN.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, uN.class, uN.f);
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
        if (uN.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, uN.class, uN.a, arg4);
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
                                if (v138 == 213) {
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
        if (((int)(NativeSupport.raw(14914, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 14914, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(14916, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 14916, v110);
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
        if (((int)(NativeSupport.raw(14917, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 14917, v113);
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

    // native EA: 0x46ef41425450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uN.a(arg0);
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

    // native EA: 0x46ef41425ad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uN.class == 0) {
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
        if (uN.class == 0) {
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
        if (((int)(NativeSupport.raw(14923, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 14923, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(14925, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 14925, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(14926, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 14926, v79);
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
            super.<init>(v86, uN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41426c80  (()V)
    // lift confidence: low
    private static void _cada772e55b9bb5ee0a648c842117312() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v116;
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v197;
            int v199;
            long v208;
            long v215;
            long v216;
            long v217;
            long v218;
            long v234;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            int v270;
            Object[] v271 = new Object[2];
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[83];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v215 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v215 == 0) {
            // goto LABEL_235;
        }
        v215 = v215.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.sA == 0) {
            // goto LABEL_4;
        }
        v215 = odd.sA(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        uN.a = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 67;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (uN.f == 0) {
            // goto LABEL_4;
        }
        uN.f = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 67;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (uN.g == 0) {
            // goto LABEL_4;
        }
        uN.g = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        uN.a();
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
        v217.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.class == 0) {
            // goto LABEL_4;
        }
        if (uN.d == 0) {
            // goto LABEL_4;
        }
        uN.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = uN.a ^ 0x24D745A0E263;
        if (((int)(NativeSupport.raw(14933, v241))) != 0) {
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
            v241 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v241);
            v31 = sub_46EF4360ED20(env, 14933, v51);
        }
        v215 = Cipher.getInstance(v31);
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(14935, v240))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v240 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v240);
            v36 = sub_46EF4360ED20(env, 14935, v54);
        }
        v217.m256i_i64[0] = v36;
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        v217.m256i_i32[2] = 8;
        v40 = new byte[8];
        v217.m256i_i64[1] = v40;
        if (v40 != 0) {
            v217.m256i_i64[2] = v40;
            v217.m256i_i32[6] = 0;
            v42 = HIBYTE(uN.a);
            v218 = (int)(((int)(v42 >>> 32)) >>> 32);
            v218 = (byte)v42;
            if ((v217.m256i_i32[6] >= v40.length) || (v217.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v217.m256i_u32[6], 1, v218);
            do {
                v217.m256i_i64[2] = v217.m256i_i64[1];
                v217.m256i_i32[6] = 1;
                v218 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v217.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v217.m256i_i64[1].length;
                if ((v217.m256i_i32[6] >= v59) || (v217.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                if (0 >= 0xFF) {
                    v270 = *v217.m256i_i8;
                    *v217.m256i_i8 = v270;
                } else {
                    v56 = 0 + 1;
                }
                v217.m256i_i32[4] = ++v46;
                v217.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = new DESKeySpec();
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v217.m256i_u64[2]) = *(v217.m256i_u64[1]);
            v217.m256i_i64[1] = v217.m256i_i64[3];
            v217.m256i_i64[2] = v217.m256i_i64[3];
            v217.m256i_i64[3] = v217.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v217.m256i_i64[0] = v217.m256i_i64[0].generateSecret(v217.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v217.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = v66;
            v217.m256i_i32[6] = 8;
            v217.m256i_i64[3] = new byte[8];
            if (v217.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v215 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v215.init(v216);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v215 = 39;
            v71 = new long[39];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v215 = 0;
            if (((int)(NativeSupport.raw(14938, v239))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v239 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v239);
                v73 = sub_46EF4360ED20(env, 14938, v76);
            }
            v215 = sub_46EF4360F510(env, v73);
            v216 = 0;
            v217.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v215 = v73.substring(v216);
            if (((int)(NativeSupport.raw(14946, v238))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v238);
                v85 = sub_46EF4360ED20(env, 14946, v88);
            }
            if (v215 != 0) {
                v215 = v215.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v216 = 0;
                v217.m256i_i64[0] = v215;
                v217.m256i_i32[2] = 0;
                if (v215 != 0) {
                    if ((v217.m256i_i32[2] < v215.length) && (v217.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v215, 0);
                        v217.m256i_i32[0] = *(v92 + v217.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v215, v92, 2);
                        v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                        v217.m256i_i64[1] = v215;
                        v217.m256i_i32[4] = 1;
                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v215, 0);
                            v217.m256i_i32[2] = *(v94 + v217.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v215, v94, 2);
                            v217.m256i_i64[2] = 2;
                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                            v217.m256i_i64[1] = v215;
                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v215, 0);
                                v217.m256i_i32[2] = *(v96 + v217.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v215, v96, 2);
                                v217.m256i_i64[2] = 3;
                                v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                v217.m256i_i64[1] = v215;
                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v215, 0);
                                    v217.m256i_i32[2] = *(v98 + v217.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v215, v98, 2);
                                    v217.m256i_i64[2] = 4;
                                    v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                    v217.m256i_i64[1] = v215;
                                    if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v215, 0);
                                        v217.m256i_i32[2] = *(v100 + v217.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v215, v100, 2);
                                        v217.m256i_i64[2] = 5;
                                        v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                        v217.m256i_i64[1] = v215;
                                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v215, 0);
                                            v217.m256i_i32[2] = *(v102 + v217.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v215, v102, 2);
                                            v217.m256i_i64[2] = 6;
                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                            v217.m256i_i64[1] = v215;
                                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v215, 0);
                                                v217.m256i_i32[2] = *(v104 + v217.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v215, v104, 2);
                                                v217.m256i_i64[2] = 7;
                                                v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                v217.m256i_i64[1] = v215;
                                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v215, 0);
                                                    v217.m256i_i32[2] = *(v106 + v217.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v215, v106, 2);
                                                    v217.m256i_i64[0] = v217.m256i_u8[8];
                                                    v217.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                    v217.m256i_i64[0] = v217.m256i_i64[2];
                                                    v217.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v217.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v234 = v215;
                                                            v217.m256i_i64[2] = v108;
                                                            v217.m256i_i32[6] = 0;
                                                            v218 = (int)(SHIBYTE(v217.m256i_u64[1]));
                                                            v120 = jni_558(env);
                                                            if (v217.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v217.m256i_u32[6], 1, v218, String.class);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v218 = (int)(SBYTE6(v217.m256i_u64[1]));
                                                            v122 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 2;
                                                            v218 = (int)(SBYTE5(v217.m256i_u64[1]));
                                                            v124 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 3;
                                                            v126 = (int)(v217.m256i_u64[1] >>> 32);
                                                            v126 = SBYTE4(v217.m256i_u64[1]);
                                                            v127 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v126);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 4;
                                                            v129 = v217.m256i_u64[1] >> 24;
                                                            v129 = SBYTE3(v217.m256i_u64[1]);
                                                            v130 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v129);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 5;
                                                            v132 = v217.m256i_u64[1] >> 16;
                                                            v132 = SBYTE2(v217.m256i_u64[1]);
                                                            v133 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v132);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 6;
                                                            v135 = v217.m256i_u64[1] >> 8;
                                                            v135 = SBYTE1(v217.m256i_u64[1]);
                                                            v136 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v135);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 7;
                                                            v218 = (int)(((int)(v217.m256i_u64[1] >>> 32)) >>> 32);
                                                            v218 = (byte)v217.m256i_u64[1];
                                                            v138 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v138) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v217.m256i_i64[1] = v217.m256i_i64[1].doFinal(v217.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v217.m256i_i32[4] = 0;
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v142 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[2] = *(v143 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v143, 2);
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u32[2]) << 56;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v144 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v145 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v145, 2);
                                                            v217.m256i_i64[3] = 2;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 48;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v146 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v147 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v147, 2);
                                                            v217.m256i_i64[3] = 3;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 40;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v148 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v149 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v149, 2);
                                                            v217.m256i_i64[3] = 4;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 32;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v150 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v151 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v151, 2);
                                                            v217.m256i_i64[3] = 5;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i32[4] << 24);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v152 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v153 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v153, 2);
                                                            v217.m256i_i64[3] = 6;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16] << 16;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v154 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v155 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v155, 2);
                                                            v217.m256i_i64[3] = 7;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i16[8] << 8);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v156 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v156) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v157 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v157, 2);
                                                            v217.m256i_i64[3] = 255;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16];
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v158 = v56 + 1;
                                                            }
                                                            if (v217.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v216) >= v71.length) || (((int)v216) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v216, 1, v217.m256i_i64[0], Cipher.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 < ((int)v234)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v197 = v158 + 1;
                                                                    }
                                                                    v216 = 8;
                                                                    v199 = 8 + 8;
                                                                    v217.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(14949, v237))) != 0) {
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
                                                                    v237 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v237);
                                                                    v165 = sub_46EF4360ED20(env, 14949, v172);
                                                                }
                                                                v215 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v215 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v165) >= v215.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v165, 1, v217.m256i_i64[0], String.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 >= ((int)v234)) {
                                                                    uN.b = v71;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        uN.c = v208;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v216 = 8;
                                                            v116 = 8 + 8;
                                                            v217.m256i_i32[0] = v116;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v165.substring(v216);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(14950, v236))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v236 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v236);
                                                                v175 = sub_46EF4360ED20(env, 14950, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v215.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216 = v109;
                                                            v217.m256i_i64[0] = v215;
                                                            v217.m256i_i32[2] = 0;
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v217.m256i_i32[2] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[0] = *(v181 + v217.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v215, v181, 2);
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i32[4] = 1;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v183 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v183, 2);
                                                            v217.m256i_i64[2] = 2;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v185 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v185, 2);
                                                            v217.m256i_i64[2] = 3;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v187 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v187, 2);
                                                            v217.m256i_i64[2] = 4;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v189 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v189, 2);
                                                            v217.m256i_i64[2] = 5;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v191 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v191, 2);
                                                            v217.m256i_i64[2] = 6;
                                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v193 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v193, 2);
                                                            v217.m256i_i64[2] = 7;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                            v217.m256i_i64[1] = v215;
                                                            if ((v217.m256i_i32[4] >= v215.length) || (v217.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v195 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v195, 2);
                                                            *v217.m256i_i8 = v217.m256i_u8[8] | ((int)v217.m256i_u64[0]);
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            v217.m256i_i32[2] = 8;
                                                            v217.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v217.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
