package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rJ
public class rJ {

    private static fT[] u; // [La/fT;
    private int T; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public rJ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fdeec20  (([Ljava/lang/Object;)La/fT;)
    // lift confidence: low
     fT M(Object[] arg0) {
            byte v13;
            double v17;
            int v18;
            double v21;
            int v22;
            byte v26;
            byte v31;
            int v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            byte v52;
            int v56;
            boolean v59;
            long v62;
            long v65;
            long v70;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v92;
            long v97;
            long v98;
            long v101;
            long v102;
            long v105;
            long v107;
            long v108;
            long v114;
            long v115;
            long v119;
            long v120;
            long v122;
            byte v124;
            long v126;
            long v130;
            long v131;
            long v133;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v152;
            long v155;
            long v159;
            long v161;
            long v167;
            long v168;
            long v173;
            long v175;
            long v178;
            long v180;
            long v186;
            long v187;
            long v193;
            int v197;
            int v202;
            long v208;
            long v212;
            long v213;
            long v215;
            long v218;
            long v222;
            long v224;
            long v230;
            long v231;
            long v236;
            long v238;
            long v241;
            long v243;
            long v249;
            long v253;
            long v254;
            long v260;
            long v261;
            long v265;
            long v267;
            long v268;
            long v273;
            long v275;
            long v276;
            long v283;
            long v285;
            long v291;
            long v294;
            long v299;
            long v301;
            long v303;
            long v309;
            long v311;
            long v315;
            long v319;
            long v323;
            long v327;
            long v329;
            long v332;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v357;
            long v363;
            long v366;
            long v368;
            long v372;
            long v374;
            long v377;
            long v378;
            long v384;
            long v385;
            long v389;
            long v391;
            long v392;
            long v394;
            long v397;
            long v401;
            long v403;
            long v409;
            long v410;
            long v415;
            long v417;
            long v420;
            long v422;
            long v428;
            long v431;
            long v436;
            long v437;
            long v441;
            long v444;
            long v446;
            long v453;
            long v458;
            long v467;
            long v469;
            long v475;
            long v478;
            long v482;
            long v484;
            long v491;
            long v496;
            long v505;
            long v507;
            long v513;
            long v515;
            long v521;
            long v523;
            long v529;
            long v530;
            long v536;
            long v537;
            long v541;
            long v543;
            long v545;
            long v548;
            long v552;
            long v554;
            long v560;
            long v561;
            long v566;
            long v568;
            long v571;
            long v573;
            long v579;
            long v580;
            long v581;
            long v583;
            long v586;
            long v588;
            long v594;
            long v595;
            long v599;
            long v600;
            long v603;
            long v605;
            long v612;
            long v617;
            long v626;
            long v628;
            long v634;
            long v637;
            long v639;
            long v641;
            long v643;
            long v645;
            long v649;
            long v654;
            Object[] v655 = new Object[6];
            long v656;
            long v658;

        if (arg0 == 0) {
            // goto LABEL_438;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_439;
        }
        if ((arg0[3] instanceof mz) == 0) {
            // goto LABEL_66;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v13 = arg0[4] instanceof Float;
        if (v13 == 0) {
            // goto LABEL_68;
        }
        if (arg0[4] == 0) {
            // goto LABEL_438;
        }
        v17 = arg0[4].floatValue();
        v18 = (int)v17;
        if (arg0 == 0) {
            // goto LABEL_438;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[5] instanceof Float) == 0) {
            // label LABEL_66:
            // label LABEL_67:
            // goto LABEL_439;
        }
        if (arg0[5] == 0) {
            // goto LABEL_438;
        }
        v21 = arg0[5].floatValue();
        v22 = (int)v21;
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v26 = arg0[0] instanceof Long;
        if (v26 == 0) {
            // goto LABEL_68;
        }
        if (arg0[0] == 0) {
            // goto LABEL_438;
        }
        if (arg0 == 0) {
            // goto LABEL_438;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        v31 = arg0[2] instanceof Boolean;
        if (v31 == 0) {
            // label LABEL_68:
            // goto LABEL_67;
        }
        if (arg0[2] == 0) {
            // goto LABEL_438;
        }
        v33 = (int)(arg0[2].booleanValue());
        v37 = rJ.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(21241, v654))) == 0) {
            v658 = Object.lookup();
            return null;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v658 = v658.findStatic();
            return null;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v658;
            v85[1] = "P";
            v85[2] = v83;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 21241, v91);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v52 = arg0[1] instanceof tS;
        if (v52 == 0) {
            // goto LABEL_68;
        }
        v56 = yt.F(arg0[1]);
        if (v49 == 0) {
            // goto LABEL_96;
            v126 = env;
            if (NullPointerException.class == 0) {
                v120 = NativeSupport.raw(a1);
                v133 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                        // goto LABEL_147;
                    }
                    if ((v120 instanceof Pl) != 0) {
                        // label LABEL_379:
                        // goto LABEL_380;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v120);
                return null;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_96:
            v120 = NativeSupport.exceptionOccurred();
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_527;
            }
            if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                v124 = v120 instanceof Pl;
                // label LABEL_378:
                if (v124 == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_379;
            }
            // label LABEL_147:
            if (((int)(NativeSupport.raw(21242, v654))) != 0) {
                // goto LABEL_148;
            }
            // label LABEL_375:
            v187 = NativeSupport.exceptionOccurred();
            // goto LABEL_376;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            // label LABEL_189:
            v187 = NativeSupport.raw(a1);
            // label LABEL_376:
            v105 = env;
            if (Pl.class == 0) {
                // goto LABEL_611;
            }
            v124 = NativeSupport.raw(a1, v187, Pl.class);
            // goto LABEL_378;
            NativeSupport.raw(a1, v152, 2, v155);
            if (methodType == 0) {
                // goto LABEL_375;
            }
            v159 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            v161 = env;
            if (self.findStatic == 0) {
                v187 = NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            v639 = NativeSupport.raw(a1, aBxes);
            v150.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (Pl.class == 0) {
                // goto LABEL_579;
            }
            v167 = env;
            v168 = NativeSupport.raw(a1, 3, Class.class, 0, v639, v159, MethodHandles.Lookup.class, v654);
            v167 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_188;
            }
            v173 = env;
            if (Long.TYPE == 0) {
                v186 = NativeSupport.raw(a1);
                // goto LABEL_472;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[1] = v175;
            v168[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_188;
            }
            v178 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            v167 = env;
            v180 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
            v180[0] = v150;
            v180[1] = "P";
            v180[2] = v178;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v478 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 21242, v478);
            // label LABEL_148:
            v136 = env;
            v137 = NativeSupport.raw(a1, 3, Object.class, 0);
            v137[0] = v120;
            v143 = Long.valueOf();
            v137[1] = v143;
            v144 = Long.valueOf();
            v137[2] = v144;
            v148 = InternalUtil.invokeSpread();
            if (v148 != 0) {
                Throw();
            } else {
                v374 = env;
                if (NullPointerException.class == 0) {
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_375;
            // goto LABEL_189;
            // label LABEL_188:
            v186 = NativeSupport.exceptionOccurred();
            // label LABEL_472:
            if ((v186 instanceof Pl) == 0) {
                // goto LABEL_649;
            }
            // label LABEL_380:
            if (((int)(NativeSupport.raw(21243, v654))) != 0) {
                // goto LABEL_381;
            }
            // label LABEL_397:
            v392 = NativeSupport.exceptionOccurred();
            // label LABEL_424:
            v105 = env;
            if (Pl.class == 0) {
                // goto LABEL_611;
            }
            if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                // goto LABEL_612;
            }
            // goto LABEL_426;
            v377 = env;
            if (Class.class == 0) {
                // goto LABEL_423;
            }
            v394 = NativeSupport.raw(a1, 3, Class.class, 0);
            v377 = env;
            // label LABEL_423:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_424;
            NativeSupport.raw(a1, v394, 2, v397);
            if (methodType == 0) {
                // goto LABEL_397;
            }
            v401 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_397;
            }
            // goto LABEL_397;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_397;
            }
            v403 = env;
            if (self.findStatic == 0) {
                v392 = NativeSupport.raw(a1);
                // goto LABEL_424;
            }
            v645 = NativeSupport.raw(a1, aBxes);
            v391.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_397;
            }
            if (Pl.class == 0) {
                // goto LABEL_579;
            }
            v409 = env;
            v410 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v401, MethodHandles.Lookup.class);
            v409 = env;
            NativeSupport.raw(a1, v410, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_422;
            }
            v415 = env;
            if (Long.TYPE == 0) {
                v428 = NativeSupport.raw(a1);
                // goto LABEL_589;
            }
            v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v410[1] = v417;
            v410[2] = Long.TYPE;
            // label LABEL_422:
            // label LABEL_589:
            if ((v428 instanceof Pl) == 0) {
                // goto LABEL_649;
            }
            // goto LABEL_427;
            v409 = env;
            v422 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
            v422[0] = v391;
            v422[1] = "P";
            v422[2] = v420;
            v654 = InternalUtil.invokeMethodHandle();
            v654 = InternalUtil.spreadOf();
            v586 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 21243, v586);
            // label LABEL_381:
            v377 = env;
            v378 = NativeSupport.raw(a1, 3, Object.class, 0);
            v378[0] = v428;
            v384 = Long.valueOf();
            v378[1] = v384;
            v385 = Long.valueOf();
            v378[2] = v385;
            v389 = InternalUtil.invokeSpread();
            if (v389 != 0) {
                Throw();
            } else {
                v583 = env;
                if (NullPointerException.class == 0) {
                    v392 = NativeSupport.raw(a1);
                    // goto LABEL_424;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_397;
            // goto LABEL_423;
            // goto LABEL_422;
            v428 = NativeSupport.raw(a1);
            // goto LABEL_589;
            v186 = NativeSupport.raw(a1);
            // goto LABEL_472;
            v59 = ((int)(NativeSupport.getField(v389, v92))) == 2;
            if (!v59) {
                // goto LABEL_58;
            }
            v97 = env;
            if (Long.valueOf == 0) {
                v366 = NativeSupport.raw(a1);
                // goto LABEL_367;
            }
            v98 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v37 ^ 0x68BC8BF56511[0] = /*value unresolved*/ null;
            if (self != 0) {
                self.N(v37 ^ 0x68BC8BF56511);
                // goto LABEL_531;
            } else {
                v368 = env;
                if (NullPointerException.class == 0) {
                    v366 = NativeSupport.raw(a1);
                    // label LABEL_367:
                    v122 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_527;
                    }
                    if ((NativeSupport.raw(a1, v366, Pl.class)) == 0) {
                        if ((v366 instanceof Pl) == 0) {
                            // goto LABEL_612;
                        }
                        // label LABEL_426:
                        // label LABEL_427:
                        if (((int)(NativeSupport.raw(21244, v654))) == 0) {
                            v444 = Object.lookup();
                            return null;
                            v446 = new Class[3];
                            v446[0] = MethodHandles.Lookup.class;
                            v446[1] = String.class;
                            v446[2] = MethodType.class;
                            v453 = MethodType.methodType();
                            return null;
                            v444.findStatic();
                            return null;
                            v458 = new Class[3];
                            v458[0] = Object.class;
                            v458[1] = Long.TYPE;
                            v458[2] = Long.TYPE;
                            v467 = MethodType.methodType();
                            v469 = new Object[3];
                            v469[0] = v444;
                            v469[1] = "P";
                            v469[2] = v467;
                            v654 = InternalUtil.invokeMethodHandle();
                            v654 = InternalUtil.spreadOf();
                            v475 = NewGlobalRef(v654);
                            v654 = sub_46EF4360ED20(a1, 21244, v475);
                        }
                        v431 = new Object[3];
                        v431[0] = v366;
                        v436 = Long.valueOf();
                        v431[1] = v436;
                        v437 = Long.valueOf();
                        v431[2] = v437;
                        v441 = InternalUtil.invokeSpread();
                        if (v441 != 0) {
                            // goto LABEL_610;
                        }
                        // goto LABEL_438;
                    }
                    // goto LABEL_379;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v366 = NativeSupport.exceptionOccurred();
            // goto LABEL_367;
            v120 = NativeSupport.exceptionOccurred();
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_527;
            }
            if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                if ((v120 instanceof Pl) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_379;
            }
            // goto LABEL_147;
        }
        // label LABEL_58:
        if (self == 0) {
            v101 = env;
            if (NullPointerException.class == 0) {
                v102 = NativeSupport.raw(a1);
                // label LABEL_115:
                v105 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                if (((int)(NativeSupport.raw(21245, v654))) != 0) {
                    // label LABEL_118:
                    v107 = env;
                    v108 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v108[0] = v102;
                    v114 = Long.valueOf();
                    v108[1] = v114;
                    v115 = Long.valueOf();
                    v108[2] = v115;
                    v119 = InternalUtil.invokeSpread();
                    if (v119 != 0) {
                        Throw();
                    } else {
                        v372 = env;
                        if (NullPointerException.class == 0) {
                            v131 = NativeSupport.raw(a1);
                            // goto LABEL_246;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_143;
                    // goto LABEL_245;
                }
                // label LABEL_143:
                v131 = NativeSupport.exceptionOccurred();
                // label LABEL_246:
                v105 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_249;
                v107 = env;
                if (Class.class == 0) {
                    // goto LABEL_245;
                }
                v215 = NativeSupport.raw(a1, 3, Class.class, 0);
                v107 = env;
                // label LABEL_245:
                v131 = NativeSupport.raw(a1);
                // goto LABEL_246;
                NativeSupport.raw(a1, v215, 2, v218);
                if (methodType == 0) {
                    // goto LABEL_143;
                }
                v222 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                // goto LABEL_143;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_143;
                }
                v224 = env;
                if (self.findStatic == 0) {
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                v641 = NativeSupport.raw(a1, aBxes);
                v658 = v130.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (Pl.class == 0) {
                    // goto LABEL_579;
                }
                v230 = env;
                v231 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v222, MethodHandles.Lookup.class, v654);
                v230 = env;
                NativeSupport.raw(a1, v231, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_244;
                }
                v236 = env;
                if (Long.TYPE == 0) {
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_518;
                }
                v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v231[1] = v238;
                v231[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                v241 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_244;
                }
                v230 = env;
                v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                v243[0] = v130;
                v243[1] = "P";
                v243[2] = v241;
                v654 = InternalUtil.invokeMethodHandle();
                v654 = InternalUtil.spreadOf();
                v521 = NewGlobalRef(v654);
                v654 = sub_46EF4360ED20(a1, 21245, v521);
                // goto LABEL_118;
                // label LABEL_244:
                v249 = NativeSupport.exceptionOccurred();
                // label LABEL_518:
                if ((v249 instanceof Pl) == 0) {
                    // goto LABEL_649;
                }
                // label LABEL_249:
                if (((int)(NativeSupport.raw(21246, v654))) != 0) {
                    // goto LABEL_250;
                }
                // label LABEL_266:
                v268 = NativeSupport.exceptionOccurred();
                // label LABEL_356:
                v105 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // label LABEL_526:
                // goto LABEL_536;
                v253 = env;
                if (Class.class == 0) {
                    // goto LABEL_355;
                }
                v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                v253 = env;
                // label LABEL_355:
                v268 = NativeSupport.raw(a1);
                // goto LABEL_356;
                NativeSupport.raw(a1, v329, 2, v332);
                if (methodType == 0) {
                    // goto LABEL_266;
                }
                v336 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                // goto LABEL_266;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_266;
                }
                v338 = env;
                if (self.findStatic == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_356;
                }
                v643 = NativeSupport.raw(a1, aBxes);
                v267.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v344 = env;
                v345 = NativeSupport.raw(a1, 3, Class.class, 0, v643, v336, MethodHandles.Lookup.class);
                v344 = env;
                NativeSupport.raw(a1, v345, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                v350 = env;
                if (Long.TYPE == 0) {
                    v363 = NativeSupport.raw(a1);
                    // goto LABEL_534;
                }
                v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v345[1] = v352;
                v345[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_354;
                }
                v355 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v344 = env;
                v357 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                v357[0] = v267;
                v357[1] = "P";
                v357[2] = v355;
                v654 = InternalUtil.invokeMethodHandle();
                v654 = InternalUtil.spreadOf();
                v581 = NewGlobalRef(v654);
                v654 = sub_46EF4360ED20(a1, 21246, v581);
                // label LABEL_250:
                v253 = env;
                v254 = NativeSupport.raw(a1, 3, Object.class, 0);
                v254[0] = v268;
                v260 = Long.valueOf();
                v254[1] = v260;
                v261 = Long.valueOf();
                v254[2] = v261;
                v265 = InternalUtil.invokeSpread();
                if (v265 != 0) {
                    Throw();
                } else {
                    v523 = env;
                    if (NullPointerException.class == 0) {
                        v268 = NativeSupport.raw(a1);
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_266;
                // goto LABEL_355;
                // label LABEL_354:
                v363 = NativeSupport.exceptionOccurred();
                // label LABEL_534:
                if ((v363 instanceof Pl) == 0) {
                    // goto LABEL_649;
                }
                // label LABEL_536:
                if (((int)(NativeSupport.raw(21248, v654))) != 0) {
                    // goto LABEL_537;
                }
                // label LABEL_595:
                v580 = NativeSupport.exceptionOccurred();
                // goto LABEL_596;
                v529 = env;
                if (Class.class == 0) {
                    // goto LABEL_578;
                }
                v545 = NativeSupport.raw(a1, 3, Class.class, 0);
                v529 = env;
                // label LABEL_578:
                v580 = NativeSupport.raw(a1);
                // label LABEL_596:
                v105 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v580, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_598;
                NativeSupport.raw(a1, v545, 2, v548);
                if (methodType == 0) {
                    // goto LABEL_595;
                }
                v552 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_595;
                }
                // goto LABEL_595;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                v554 = env;
                if (self.findStatic == 0) {
                    v580 = NativeSupport.raw(a1);
                    // goto LABEL_596;
                }
                v649 = NativeSupport.raw(a1, aBxes);
                v543.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_595;
                }
                v560 = env;
                v561 = NativeSupport.raw(a1, 3, Class.class, 0, v649, v552, MethodHandles.Lookup.class);
                v560 = env;
                NativeSupport.raw(a1, v561, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_577;
                }
                v566 = env;
                if (Long.TYPE == 0) {
                    v579 = NativeSupport.raw(a1);
                    // goto LABEL_647;
                }
                v568 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v561[1] = v568;
                v561[2] = Long.TYPE;
                // label LABEL_577:
                // goto LABEL_647;
                v560 = env;
                v573 = NativeSupport.raw(a1, 3, Object.class, 0, v561);
                v573[0] = v543;
                v573[1] = "P";
                v573[2] = v571;
                v654 = InternalUtil.invokeMethodHandle();
                v654 = InternalUtil.spreadOf();
                v637 = NewGlobalRef(v654);
                v654 = sub_46EF4360ED20(a1, 21248, v637);
                // label LABEL_537:
                v529 = env;
                v530 = NativeSupport.raw(a1, 3, Object.class, 0);
                v530[0] = v363;
                v536 = Long.valueOf();
                v530[1] = v536;
                v537 = Long.valueOf();
                v530[2] = v537;
                v541 = InternalUtil.invokeSpread();
                if (v541 != 0) {
                    Throw();
                } else {
                    v588 = env;
                    if (NullPointerException.class == 0) {
                        v580 = NativeSupport.raw(a1);
                        // goto LABEL_596;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_595;
                // goto LABEL_578;
                // goto LABEL_577;
                v579 = NativeSupport.raw(a1);
                // label LABEL_647:
                if ((v579 instanceof Pl) != 0) {
                    // goto LABEL_599;
                }
                // label LABEL_649:
                v600 = env;
                // goto LABEL_613;
                // goto LABEL_579;
                v363 = NativeSupport.raw(a1);
                // goto LABEL_534;
                // label LABEL_579:
                NativeSupport.exceptionOccurred();
                // goto LABEL_528;
                v249 = NativeSupport.raw(a1);
                // goto LABEL_518;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
        }
        // label LABEL_114:
        v102 = NativeSupport.exceptionOccurred();
        // goto LABEL_115;
        if (v37 <= 0) {
            if (v49 == 0) {
                // goto LABEL_270;
            }
            // label LABEL_191:
            if (((int)v579) == 0) {
                // goto LABEL_271;
            }
            // goto LABEL_192;
        }
        if (v49 != 0) {
            // goto LABEL_191;
        }
        v59 = ((int)v579) == 0;
        if (v59) {
            if (v579 == 0) {
                // goto LABEL_271;
            }
            if (((int)(NativeSupport.raw(21247, v654))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                if (lookup == 0) {
                    // goto LABEL_328;
                }
                v273 = Object.lookup();
                // goto LABEL_328;
                v275 = env;
                if (Class.class == 0) {
                    // goto LABEL_329;
                }
                v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                v275 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_329;
                }
                NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
                v275 = env;
                if (String.class == 0) {
                    // goto LABEL_329;
                }
                NativeSupport.raw(a1, v276, 1, String.class);
                v275 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_329;
                }
                NativeSupport.raw(a1, v276, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_328;
                }
                v283 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                // goto LABEL_328;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_328;
                }
                v285 = env;
                if (self.findStatic == 0) {
                    v327 = NativeSupport.raw(a1);
                    // label LABEL_524:
                    v122 = env;
                    if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                        if ((v327 instanceof Pl) == 0) {
                            // goto LABEL_612;
                        }
                        // label LABEL_598:
                        // label LABEL_599:
                        if (((int)(NativeSupport.raw(21249, v654))) == 0) {
                            v603 = Object.lookup();
                            return null;
                            v605 = new Class[3];
                            v605[0] = MethodHandles.Lookup.class;
                            v605[1] = String.class;
                            v605[2] = MethodType.class;
                            v612 = MethodType.methodType();
                            return null;
                            v603.findStatic();
                            return null;
                            v617 = new Class[3];
                            v617[0] = Object.class;
                            v617[1] = Long.TYPE;
                            v617[2] = Long.TYPE;
                            v626 = MethodType.methodType();
                            v628 = new Object[3];
                            v628[0] = v603;
                            v628[1] = "P";
                            v628[2] = v626;
                            v654 = InternalUtil.invokeMethodHandle();
                            v654 = InternalUtil.spreadOf();
                            v634 = NewGlobalRef(v654);
                            v654 = sub_46EF4360ED20(a1, 21249, v634);
                        }
                        v515 = new Object[3];
                        v515[0] = v327;
                        // label LABEL_602:
                        v594 = Long.valueOf();
                        v515[1] = v594;
                        v595 = Long.valueOf();
                        v515[2] = v595;
                        v599 = InternalUtil.invokeSpread();
                        if (v599 != 0) {
                            // label LABEL_610:
                            v600 = env;
                            // label LABEL_613:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_642;
                    }
                    // goto LABEL_526;
                    // label LABEL_527:
                    NativeSupport.raw(a1);
                    // label LABEL_528:
                    // goto LABEL_612;
                }
                NativeSupport.raw(a1, "a");
                v273.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (Integer.class == 0) {
                    // goto LABEL_328;
                }
                v291 = env;
                if (Integer.TYPE == 0) {
                    // label LABEL_362:
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v275 = env;
                if (Class.class == 0) {
                    // goto LABEL_329;
                }
                v294 = NativeSupport.raw(a1, 2, Class.class, 0);
                v294[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_328;
                }
                v291 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_362;
                }
                v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v294[1] = v299;
                if (MethodType.class == 0) {
                    // goto LABEL_328;
                }
                v301 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                v275 = env;
                if (Object.class == 0) {
                    // label LABEL_329:
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                }
                v303 = NativeSupport.raw(a1, 3, Object.class, 0, v294, v283);
                v303[0] = v273;
                v303[1] = "o";
                v303[2] = v301;
                if (InternalUtil.class == 0) {
                    // goto LABEL_328;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_328;
                }
                v654 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_328;
                }
                v654 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                v309 = NewGlobalRef(v654);
                v654 = sub_46EF4360ED20(a1, 21247, v309);
            }
            v275 = env;
            v311 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_328;
            }
            if (Integer.class == 0) {
                // goto LABEL_328;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_328;
            }
            v315 = Integer.valueOf();
            v311[0] = v315;
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (Long.class == 0) {
                // goto LABEL_328;
            }
            if (Long.class == 0) {
                // goto LABEL_328;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_328;
            }
            v319 = Long.valueOf();
            v311[1] = v319;
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_328;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_328;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_328;
            }
            v323 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (Integer.class == 0) {
                // goto LABEL_328;
            }
            if (self.intValue == 0) {
                // goto LABEL_328;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_328;
            }
            if (v599 != 0) {
                // label LABEL_325:
                if (rJ.class == 0) {
                    // goto LABEL_328;
                }
                if (self.T == 0) {
                    // goto LABEL_328;
                }
                v599.T = (int)(v323.intValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                // label LABEL_531:
                // goto LABEL_271;
            }
            v291 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_325;
            // label LABEL_328:
            v327 = NativeSupport.exceptionOccurred();
            // goto LABEL_524;
            // goto LABEL_362;
            // goto LABEL_329;
        }
        // label LABEL_270:
        if ((v579 != 0) || (, v33 == 0)) {
            // label LABEL_271:
            return null;
        }
        // label LABEL_192:
        return null;
        v656 = 3;
        v193 = Float.valueOf(v22);
        if (v22 != 0) {
            v22[0] = /*value unresolved*/ null;
            v197 = v37 ^ 0x1F5841029A82;
            v197[0] = /*value unresolved*/ null;
            v202 = Float.valueOf(v18);
            if (v18 != 0) {
                v18[0] = /*value unresolved*/ null;
                if (arg0[3] != 0) {
                    arg0[3][0] = /*value unresolved*/ null;
                    v208 = rJ.c(arg0[3]);
                    v212 = env;
                    if (fT.L == 0) {
                        v213 = NativeSupport.raw(a1);
                        // label LABEL_476:
                        v105 = env;
                        if ((NativeSupport.raw(a1, v213, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(21251, v654))) == 0) {
                                v482 = Object.lookup();
                                return null;
                                v484 = new Class[3];
                                v484[0] = MethodHandles.Lookup.class;
                                v484[1] = String.class;
                                v484[2] = MethodType.class;
                                v491 = MethodType.methodType();
                                return null;
                                v482.findStatic();
                                return null;
                                v496 = new Class[3];
                                v496[0] = Object.class;
                                v496[1] = Long.TYPE;
                                v496[2] = Long.TYPE;
                                v505 = MethodType.methodType();
                                v507 = new Object[3];
                                v507[0] = v482;
                                v507[1] = "P";
                                v507[2] = v505;
                                v654 = InternalUtil.invokeMethodHandle();
                                v654 = InternalUtil.spreadOf();
                                v513 = NewGlobalRef(v654);
                                v654 = sub_46EF4360ED20(a1, 21251, v513);
                            }
                            v515 = new Object[3];
                            v515[0] = v213;
                            // goto LABEL_602;
                        }
                        // label LABEL_612:
                        v600 = env;
                        // goto LABEL_613;
                        // label LABEL_611:
                        NativeSupport.raw(a1);
                        // goto LABEL_612;
                    }
                    v213.T = (int)(2 * (0x5B32D97D40496C1E != NativeSupport.raw(a1, fT.class, fT.L)));
                    return null;
                    v213 = NativeSupport.exceptionOccurred();
                    // goto LABEL_476;
                }
            }
        }
        // label LABEL_642:
        // label LABEL_440:
    }

    // native EA: 0x46ef3fdf62a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v8;
            long v15;
            int v16;
            long v25;
            long v29;
            long v30;
            long v35;
            long v41;
            long v42;
            long v47;
            long v49;
            long v51;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v101;
            long v105;
            long v106;
            long v111;
            long v113;
            long v120;
            long v125;
            long v128;
            long v136;
            long v138;
            long v144;
            long v149;
            long v150;

        if (arg0 == 0) {
            // goto LABEL_24;
        }
        if (arg0.length <= 0) {
            // goto LABEL_24;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_24:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_94:
            return;
        }
        arg0[0].longValue();
        if (self == 0) {
            v15 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_79;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
        }
        if (rJ.class == 0) {
            // goto LABEL_28;
        }
        v15 = env;
        if (self.T == 0) {
            // goto LABEL_79;
        }
        v16 = NativeSupport.raw(a1, self, self.T);
        if (NativeSupport.hasException()) {
            // label LABEL_28:
            v25 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        if (v16 != 2) {
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_19;
        }
        v15 = env;
        if (YN.class == 0) {
            // goto LABEL_79;
        }
        if ((NativeSupport.raw(a1, arg0[1], YN.class)) == 0) {
            // label LABEL_19:
            v15 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_28;
            // goto LABEL_79;
        }
        if (((int)(NativeSupport.raw(21252, v149))) != 0) {
            // goto LABEL_32;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v49 = Object.lookup();
        // goto LABEL_28;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v51 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
        v29 = env;
        if (String.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v51, 1, String.class);
        v29 = env;
        if (MethodType.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v51, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_28;
        }
        v58 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        // goto LABEL_28;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v60 = env;
        if (self.findStatic == 0) {
            v25 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        NativeSupport.raw(a1, aBxes);
        v49.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Void.class == 0) {
            // goto LABEL_28;
        }
        v15 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_79;
        }
        v150 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v67 = NativeSupport.raw(a1, 4, Class.class, 0);
        v29 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v67, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        v15 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_79;
        }
        v72 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v67[1] = v72;
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v15 = env;
        if (Long.TYPE == 0) {
            // label LABEL_79:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        v78 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v67[2] = v78;
        v67[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v81 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v29 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        v83 = NativeSupport.raw(a1, 3, Object.class, 0, v67, v58);
        v83[0] = v49;
        v83[1] = "\u00d1";
        v83[2] = v81;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v149 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v149 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v89 = NewGlobalRef(v149);
        v149 = sub_46EF4360ED20(a1, 21252, v89);
        // label LABEL_32:
        v29 = env;
        if (Object.class == 0) {
            // label LABEL_128:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        v30 = NativeSupport.raw(a1, 4, Object.class, 0);
        v30[0] = arg0[1];
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        if (Boolean.class == 0) {
            // goto LABEL_28;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_28;
        }
        v35 = Boolean.valueOf();
        v30[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_28;
        }
        v41 = Long.valueOf();
        v30[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v42 = Long.valueOf();
        v30[3] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_28;
        }
        InternalUtil.invokeSpread();
        v47 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // goto LABEL_28;
        v25 = NativeSupport.raw(a1);
        // label LABEL_80:
        v92 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
            // label LABEL_98:
            v106 = env;
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(21254, v149))) == 0) {
            v111 = Object.lookup();
            return;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            return;
            v111.findStatic();
            return;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v111;
            v138[1] = "P";
            v138[2] = v136;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 21254, v144);
        }
        v94 = new Object[3];
        v94[0] = v25;
        v100 = Long.valueOf();
        v94[1] = v100;
        v101 = Long.valueOf();
        v94[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 != 0) {
            v106 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v105);
            return;
        }
        // goto LABEL_94;
    }

    // native EA: 0x46ef3fdf7a30  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void N(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v36;
            long v38;
            long v41;
            long v46;
            long v54;
            long v61;
            long v63;
            long v69;
            long v73;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_33;
        }
        if (arg0.length <= 0) {
            // goto LABEL_33;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_33:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(21253, v73))) == 0) {
                v36 = Object.lookup();
                return;
                v38 = new Class[3];
                v41 = env;
                NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v46 = MethodType.methodType();
                v76 = v36.findStatic();
                v54 = new Class[2];
                v54[0] = Integer.TYPE;
                v54[1] = Long.TYPE;
                v61 = MethodType.methodType();
                v63 = new Object[3];
                v63[0] = v36;
                v63[1] = "o";
                v63[2] = v61;
                v73 = InternalUtil.invokeMethodHandle();
                v73 = InternalUtil.spreadOf();
                v69 = NewGlobalRef(v73);
                v73 = sub_46EF4360ED20(a1, 21253, v69);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.T = v29;
        }
    }

    // native EA: 0x46ef3fdf8690  (([Ljava/lang/Object;)La/fT;)
    // lift confidence: low
    static fT c(Object[] arg0) {
            long v5;
            long v10;
            byte v12;
            int v18;
            int v19;
            int v21;
            byte v23;
            double v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v56;
            long v61;
            long v62;
            long v66;
            long v69;
            long v71;
            long v76;
            long v77;
            long v86;
            long v95;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v110;
            long v112;
            long v115;
            long v117;
            long v122;
            long v123;
            long v130;
            long v139;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            long v159;
            float v165;
            float v168;
            int v174;
            long v179;
            float v183;
            float v186;
            double v188;
            long v191;
            long v193;
            long v200;
            long v209;
            long v216;
            long v218;
            long v224;
            long v226;
            long v230;
            long v234;
            long v238;
            float v243;
            long v245;
            long v247;
            long v254;
            long v262;
            long v271;
            long v273;
            long v279;
            long v281;
            long v286;
            long v287;
            long v290;
            float v292;
            float v293;
            float v294;
            double v295;
            long v297;
            long v299;
            long v306;
            long v314;
            long v323;
            long v325;
            long v329;
            long v331;
            long v336;
            long v337;
            long v341;
            long v343;
            int v348;
            int v349;
            double v350;
            long v354;
            long v356;
            long v363;
            long v368;
            long v374;
            long v377;
            long v379;
            long v385;
            long v387;
            long v389;
            long v394;
            long v395;
            long v403;
            long v406;
            long v415;
            long v417;
            long v421;
            long v423;
            long v425;
            long v430;
            long v431;
            long v439;
            long v448;
            long v450;
            long v454;
            long v467;
            long v468;
            double v469;
            double v470;
            double v471;
            double v472;
            long v476;
            long v477;
            int v481;
            double v489;
            double v493;
            long v494;

        v471 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_316;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_319;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        if (mz.class == 0) {
            // goto LABEL_321;
        }
        if ((v5 instanceof mz) == 0) {
            // goto LABEL_317;
        }
        v471 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v10 = COERCE_DOUBLE(arg0[1]);
        if (Float.class == 0) {
            // goto LABEL_321;
        }
        v12 = v10 instanceof Float;
        if (v12 == 0) {
            // goto LABEL_324;
        }
        if (Float.class == 0) {
            // goto LABEL_321;
        }
        if (self.floatValue == 0) {
            // goto LABEL_321;
        }
        if (v10 == 0.0) {
            // goto LABEL_316;
        }
        v470 = v10.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v471 = 3;
        if (arg0 == 0.0) {
            // label LABEL_316:
            // goto LABEL_319;
        }
        v18 = COERCE_DOUBLE(arg0).length;
        if ((((int)v471) >= v18) || (((int)v471) < 0)) {
            // goto LABEL_6;
        }
        v470 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if ((COERCE_DOUBLE(v470) instanceof Float) == 0) {
            // label LABEL_317:
            // label LABEL_318:
            // label LABEL_319:
            // goto LABEL_321;
        }
        if (v470 == 0.0) {
            // goto LABEL_316;
        }
        v470 = v470.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v19 = (int)v470;
        v471 = 2;
        if (arg0 == 0.0) {
            // goto LABEL_316;
        }
        v21 = COERCE_DOUBLE(arg0).length;
        if ((((int)v471) >= v21) || (((int)v471) < 0)) {
            // goto LABEL_6;
        }
        v470 = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        v23 = COERCE_DOUBLE(v470) instanceof Long;
        if (v23 == 0) {
            // label LABEL_324:
            // goto LABEL_318;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (self.longValue == 0) {
            // goto LABEL_321;
        }
        if (v470 == 0.0) {
            // goto LABEL_316;
        }
        v470 = COERCE_DOUBLE(v470.longValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (rJ.class == 0) {
            // goto LABEL_321;
        }
        if (rJ.a == 0) {
            // goto LABEL_321;
        }
        v469 = COERCE_DOUBLE(rJ.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v29 = v469 ^ v470;
        v469 = -1.092468736600644e60;
        v477 = v29;
        if (((int)(NativeSupport.raw(21255, v467))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v354 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v356 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v356[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_321;
            }
            v356[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v356[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_321;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v468 = COERCE_DOUBLE(v354.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v368 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_321;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_321;
            }
            v374 = GetStaticObjectField(Long.class);
            v368[0] = v374;
            v368[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v379 = new Object[3];
            v379[0] = v354;
            v379[1] = "P";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_321;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            v385 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 21255, v385);
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v31 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v36 = Long.valueOf();
        v31[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v41 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v471 = -1.0174977196423778e60;
        if (((int)(NativeSupport.raw(21256, v467))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v387 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v389 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v389[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_321;
            }
            v389[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v389[2] = MethodType.class;
            v394 = COERCE_DOUBLE(MethodType.methodType);
            if (v394 == 0.0) {
                // goto LABEL_321;
            }
            v395 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v387.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Double.class == 0) {
                // goto LABEL_321;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_321;
            }
            v476 = COERCE_DOUBLE(Double.TYPE);
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v403 = COERCE_DOUBLE(new Class[3]);
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v406 = env;
            NativeSupport.raw(a1, v403, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_321;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_321;
            }
            COERCE_DOUBLE(v403)[1] = Long.TYPE;
            COERCE_DOUBLE(v403)[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v415 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v417 = new Object[3];
            v417[0] = v387;
            v417[1] = "\u00d8";
            v417[2] = v415;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            v421 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 21256, v421);
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v43 = new Object[3];
        v43[0] = COERCE_DOUBLE(v5);
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v48 = Long.valueOf();
        v43[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v49 = Long.valueOf();
        v43[2] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Double.class == 0) {
            // goto LABEL_321;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_321;
        }
        v470 = v53.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v472 = -1.0174977196423778e60;
        if (((int)(NativeSupport.raw(21257, v467))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v423 = COERCE_DOUBLE(Object.lookup());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v425 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v425[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_321;
            }
            v425[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v425[2] = MethodType.class;
            v430 = COERCE_DOUBLE(MethodType.methodType);
            if (v430 == 0.0) {
                // goto LABEL_321;
            }
            v431 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v476 = COERCE_DOUBLE(v423.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Double.class == 0) {
                // goto LABEL_321;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_321;
            }
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v439 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v439[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_321;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_321;
            }
            v439[1] = Long.TYPE;
            v439[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v448 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v450 = new Object[3];
            v450[0] = COERCE_DOUBLE(v423);
            v450[1] = "\u00d8";
            v450[2] = v448;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            v454 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 21257, v454);
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v56 = new Object[3];
        v56[0] = COERCE_DOUBLE(v5);
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v61 = Long.valueOf();
        v56[1] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v62 = Long.valueOf();
        v56[2] = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v66 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Double.class == 0) {
            // goto LABEL_321;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_321;
        }
        v471 = v66.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v470 = v470 * v471;
        v472 = -1.092046171885855e60;
        if (((int)(NativeSupport.raw(21258, v467))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v69 = COERCE_DOUBLE(Object.lookup());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_321;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v71[2] = MethodType.class;
            v76 = COERCE_DOUBLE(MethodType.methodType);
            if (v76 == 0.0) {
                // goto LABEL_321;
            }
            v77 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v430 = COERCE_DOUBLE(v69.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Double.class == 0) {
                // goto LABEL_321;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_321;
            }
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v86 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v86[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_321;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_321;
            }
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v95 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v97 = new Object[3];
            v97[0] = COERCE_DOUBLE(v69);
            v97[1] = "\u00d8";
            v97[2] = v95;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_321;
            }
            v467 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            v101 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 21258, v101);
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v103 = new Object[3];
        v103[0] = COERCE_DOUBLE(v5);
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v108 = Long.valueOf();
        v103[1] = v108;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v109 = Long.valueOf();
        v103[2] = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v110 = COERCE_DOUBLE(InternalUtil.class);
        if (v110 == 0.0) {
            // goto LABEL_321;
        }
        if (invokeSpread == 0) {
            // goto LABEL_321;
        }
        v112 = Object.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Double.class == 0) {
            // goto LABEL_321;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_321;
        }
        v471 = v112.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (((int)(NativeSupport.raw(21260, v467))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v115 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v117 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v117[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_321;
            }
            v117[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v117[2] = MethodType.class;
            v122 = COERCE_DOUBLE(MethodType.methodType);
            if (v122 == 0.0) {
                // goto LABEL_321;
            }
            v123 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            // goto LABEL_321;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            if (self.findStatic == 0) {
                // goto LABEL_321;
            }
            v76 = COERCE_DOUBLE(v115.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Double.class == 0) {
                // goto LABEL_321;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_321;
            }
            if (Class.class == 0) {
                // goto LABEL_321;
            }
            v130 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v130[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_321;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_321;
            }
            v130[1] = Long.TYPE;
            v130[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_321;
            }
            v139 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            v141 = new Object[3];
            v141[0] = v115;
            v141[1] = "\u00d8";
            v141[2] = v139;
            if (invokeMethodHandle == 0) {
                // goto LABEL_321;
            }
            v467 = Object.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (spreadOf == 0) {
                // goto LABEL_321;
            }
            v467 = Object.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            v145 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 21260, v145);
        }
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v147 = new Object[3];
        v147[0] = COERCE_DOUBLE(v5);
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v152 = Long.valueOf();
        v147[1] = v152;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v153 = Long.valueOf();
        v147[2] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v157 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Double.class == 0) {
            // goto LABEL_321;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_321;
        }
        v472 = v157.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v471 = v471 * v472;
        v159.m128d_f64[0] = v471 + v470;
        v470 = v471 + v470;
        if (fT.class == 0) {
            // goto LABEL_321;
        }
        if (fT.L == 0) {
            // goto LABEL_321;
        }
        v469 = COERCE_DOUBLE(fT.L);
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v470 = 180.0;
        v165 = (v470 * 3.141592653589793) / 180.0;
        v469 = double(a1);
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v469 = double(a1);
        // label LABEL_321:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v469 == 0.0) {
            // goto LABEL_316;
        }
        v470 = COERCE_DOUBLE(v469).length;
        v481 = (int)v470;
        if (((int)v470) > 0) {
            v174 = -(v477 != 0xE8533541E683F91C);
            if (v477 < 0xE8533541E683F91C) {
            }
            v494 = v477 ^ 0x495705FA0E99C479;
            while (1) {
                v470 = 0;
                v110 = v469;
                if (v469 == 0.0) {
                    // goto LABEL_316;
                }
                if ((((int)v470) >= v110.length) || (((int)v470) < 0)) {
                    // goto LABEL_6;
                }
                v179 = COERCE_DOUBLE(v110[v470]);
                if (v41 != 0.0) {
                    // goto LABEL_410;
                }
                if (v179 == 0.0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_321;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                }
                if (fT.class == 0) {
                    // goto LABEL_321;
                }
                if (self.p == 0) {
                    // goto LABEL_321;
                }
                v469 = COERCE_DOUBLE(v179).p;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v183 = ((float)((int)v469)) * 0.98;
                v469 = 0.0;
                if (v179 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_321;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                }
                if (self.I == 0) {
                    // goto LABEL_321;
                }
                v470 = COERCE_DOUBLE(v179).I;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v186 = ((float)((int)v470)) * 0.98;
                v470 = 1065353216;
                0xCC65BF22C0C03FCF = v183;
                v472 = v183 * v183;
                v471 = (float)(((float)(v183 * v183)) + ((float)(v186 * v186)));
                v471 = double(a1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v471 = v471;
                v188 = sub_46EF4360F760(a1);
                v470 = (int)v188;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v470 = v19;
                v471 = 8113;
                if (((int)(NativeSupport.raw(21272, v467))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    if (lookup == 0) {
                        // goto LABEL_321;
                    }
                    v191 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v193 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    v193[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_321;
                    }
                    v193[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v193[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_321;
                    }
                    v200 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_321;
                    }
                    v191.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v209 = new Class[2];
                    v209[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    v209[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v216 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    v218 = new Object[3];
                    v218[0] = v191;
                    v218[1] = "o";
                    v218[2] = v216;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_321;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    v224 = NewGlobalRef(v467);
                    v467 = sub_46EF4360ED20(a1, 21272, v224);
                }
                if (Object.class == 0) {
                    // goto LABEL_321;
                }
                v226 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_321;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_321;
                }
                v230 = Integer.valueOf();
                v226[0] = v230;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Long.class == 0) {
                    // goto LABEL_321;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_321;
                }
                v234 = Long.valueOf();
                v226[1] = v234;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_321;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_321;
                }
                v238 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Integer.class == 0) {
                    // goto LABEL_321;
                }
                if (self.intValue == 0) {
                    // goto LABEL_321;
                }
                v471 = v238.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Float.class == 0) {
                    // goto LABEL_321;
                }
                if (Float.intBitsToFloat == 0) {
                    // goto LABEL_321;
                }
                v471 = Float.intBitsToFloat(v471);
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v243 = v470 * v471;
                v471 = -1.0174977196423778e60;
                if (((int)(NativeSupport.raw(21275, v467))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    if (lookup == 0) {
                        // goto LABEL_321;
                    }
                    v245 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v247 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    v247[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_321;
                    }
                    v247[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v247[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_321;
                    }
                    v254 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_321;
                    }
                    v245.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v262 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    v262[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    v262[1] = Long.TYPE;
                    v262[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v271 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    v273 = new Object[3];
                    v273[0] = v245;
                    v273[1] = "\u00d8";
                    v273[2] = v271;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_321;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    v279 = NewGlobalRef(v467);
                    v467 = sub_46EF4360ED20(a1, 21275, v279);
                }
                if (Object.class == 0) {
                    // goto LABEL_321;
                }
                v281 = new Object[3];
                v281[0] = COERCE_DOUBLE(v5);
                if (Long.class == 0) {
                    // goto LABEL_321;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_321;
                }
                v286 = Long.valueOf();
                v281[1] = v286;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v287 = Long.valueOf();
                v281[2] = v287;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_321;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_321;
                }
                v290 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Double.class == 0) {
                    // goto LABEL_321;
                }
                if (self.doubleValue == 0) {
                    // goto LABEL_321;
                }
                v470 = v290.doubleValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v292 = v243 / v470;
                v293 = v186 * v292;
                v294 = v183 * v292;
                v477 = v469;
                v295 = ((float)(((float)(v293 * v168)) - ((float)(((float)(v183 * v292)) * v469)))) + v470;
                v471 = -1.092046171885855e60;
                if (((int)(NativeSupport.raw(21277, v467))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    if (lookup == 0) {
                        // goto LABEL_321;
                    }
                    v297 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v299 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    v299[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_321;
                    }
                    v299[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v299[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_321;
                    }
                    v306 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    // goto LABEL_321;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_321;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_321;
                    }
                    v297.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v314 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    v314[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_321;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_321;
                    }
                    v314[1] = Long.TYPE;
                    v314[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_321;
                    }
                    v323 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_321;
                    }
                    v325 = new Object[3];
                    v325[0] = v297;
                    v325[1] = "\u00d8";
                    v325[2] = v323;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_321;
                    }
                    v467 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_321;
                    }
                    v329 = NewGlobalRef(v467);
                    v467 = sub_46EF4360ED20(a1, 21277, v329);
                }
                if (Object.class == 0) {
                    // goto LABEL_321;
                }
                v331 = new Object[3];
                v331[0] = COERCE_DOUBLE(v5);
                if (Long.class == 0) {
                    // goto LABEL_321;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_321;
                }
                v336 = Long.valueOf();
                v331[1] = v336;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v337 = Long.valueOf();
                v331[2] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_321;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_321;
                }
                v341 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Double.class == 0) {
                    // goto LABEL_321;
                }
                if (self.doubleValue == 0) {
                    // goto LABEL_321;
                }
                v470 = v341.doubleValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                v477 = v469;
                v343.m128d_f64[0] = ((float)(((float)(v293 * v469)) + ((float)(v294 * v168)))) + v470;
                v470 = 1 | 0xE853354100000000;
                if (v477 >= 0xE8533541E683F91C) {
                    if (v469 == 0.0) {
                        v343.m128d_f64[0] = (v343.m128d_f64[0] * v343.m128d_f64[0]) + (v295 * v295);
                        if (v159.m128d_f64[0] <= v343.m128d_f64[0]) {
                            v469 = (int)((_mm_cmpneq_sd(v343, v159).m128d_f64)[0]);
                        } else {
                            v159.m128d_f64[0] = v343.m128d_f64[0];
                        }
                        v348 = 0 + 1;
        }
                    v469 = 0.0;
                } else {
                    if (v469 != 0.0) {
                        // goto LABEL_408;
                    }
                }
                if (0 >= 0xFF) {
                    v489 = 0.0;
                    v493 = 0.0;
                } else {
                    v349 = 0 + 1;
                    v350 = 0.0;
                }
                v469 = 0;
                v470 = v481;
                if (0 >= v481) {
                    // goto LABEL_408;
                }
            }
        }
        // label LABEL_408:
        // label LABEL_410:
        if (0 != 0) {
            PopLocalFrame(COERCE_DOUBLE(v469));
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fdfdda0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fdfddb0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x17AE;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (rJ.c == 0) {
            // goto LABEL_206;
        }
        v158 = rJ.c.get(v9);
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
        if (rJ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= rJ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(rJ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(rJ.b, v40, 2);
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
        if (rJ.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = rJ.d.get(v158);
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
            if (((int)(NativeSupport.raw(21259, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 21259, v119);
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
            if (((int)(NativeSupport.raw(21261, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 21261, v125);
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
                        if (((int)(NativeSupport.raw(21262, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0072002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 21262, v155);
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
            if (rJ.class == 0) {
                // goto LABEL_185;
            }
            if (rJ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (rJ.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, rJ.class, rJ.d);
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
        if (rJ.c == 0) {
            // goto LABEL_206;
        }
        v158 = rJ.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3fe00090  ((IJIIJ)I)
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

    // native EA: 0x46ef3fe00190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = rJ.a(v73);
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

    // native EA: 0x46ef3fe00d90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rJ.class == 0) {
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
        if (((int)(NativeSupport.raw(21263, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 21263, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(21264, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 21264, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(21265, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 21265, v86);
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

    // native EA: 0x46ef3fe02000  ((JJ)I)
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
        if (rJ.class == 0) {
            // goto LABEL_138;
        }
        if (rJ.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rJ.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rJ.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rJ.f[0] != 0) {
            // goto LABEL_7;
        }
        if (rJ.class == 0) {
            // goto LABEL_138;
        }
        if (rJ.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rJ.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rJ.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rJ.e[0] != 0) && ((rJ.e[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rJ.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rJ.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rJ.e[0].toCharArray();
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
                        if (rJ.class == 0) {
                            break;
                        }
                        if (rJ.f == 0) {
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
                        if (rJ.f == 0) {
                            // goto LABEL_135;
                        }
                        rJ.f[(int)v6] = v50;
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

    // native EA: 0x46ef3fe02ec0  (()V)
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
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            Object[] v103 = new Object[16];
            Object[] v109 = new Object[3];
            Object[] v111 = new Object[4];
            Object[] v113 = new Object[5];
            Object[] v116 = new Object[5];
            Object[] v119 = new Object[5];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[8];
            Object[] v127 = new Object[4];
            Object[] v128 = new Object[9];

        if (((int)(NativeSupport.raw(21266, v102))) != 0) {
            if (rJ.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x4500680040001A);
            v102 = v38.intern();
            v40 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 21266, v40);
            if (rJ.e == 0) {
                // goto LABEL_65;
            }
        }
        rJ.e[0] = v102;
        if (((int)(NativeSupport.raw(21267, v101))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v101 = v42.intern();
            v44 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 21267, v44);
        }
        rJ.e[1] = v101;
        if (((int)(NativeSupport.raw(21268, v100))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x46006F00780033);
            v100 = v45.intern();
            v47 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 21268, v47);
        }
        rJ.e[2] = v100;
        if (((int)(NativeSupport.raw(21269, v99))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x10008003C0026);
            v99 = v48.intern();
            v50 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 21269, v50);
        }
        rJ.e[3] = v99;
        if (((int)(NativeSupport.raw(21270, v98))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x7200540014006D);
            v98 = v51.intern();
            v53 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 21270, v53);
        }
        rJ.e[4] = v98;
        rJ.e[5] = Double.TYPE;
        if (((int)(NativeSupport.raw(21271, v97))) != 0) {
            if (rJ.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v97 = v54.intern();
            v56 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 21271, v56);
            if (rJ.f == 0) {
                // goto LABEL_65;
            }
        }
        rJ.f[5] = v97;
        if (((int)(NativeSupport.raw(21273, v96))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x380019001A0064);
            v96 = v57.intern();
            v59 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 21273, v59);
        }
        rJ.e[6] = v96;
        rJ.e[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(21274, v95))) != 0) {
            if (rJ.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v95 = v60.intern();
            v62 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 21274, v62);
            if (rJ.f == 0) {
                // goto LABEL_65;
            }
        }
        rJ.f[7] = v95;
        rJ.e[8] = Void.TYPE;
        if (((int)(NativeSupport.raw(21276, v94))) != 0) {
            if (rJ.f != 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v94 = v63.intern();
            v65 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 21276, v65);
            if (rJ.f != 0) {
                // label LABEL_52:
                rJ.f[8] = v94;
                if (((int)(NativeSupport.raw(21278, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v93 = v66.intern();
                    v68 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 21278, v68);
                }
                rJ.e[9] = v93;
                if (((int)(NativeSupport.raw(21280, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v92 = v69.intern();
                    v71 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 21280, v71);
                }
                rJ.e[10] = v92;
                if (((int)(NativeSupport.raw(21281, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v91 = v72.intern();
                    v74 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 21281, v74);
                }
                rJ.e[11] = v91;
                if (((int)(NativeSupport.raw(21282, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v90 = v76.intern();
                    v78 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 21282, v78);
                }
                rJ.e[12] = v90;
                if (((int)(NativeSupport.raw(21283, v89))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v89 = v80.intern();
                    v82 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 21283, v82);
                }
                rJ.e[13] = v89;
                if (((int)(NativeSupport.raw(21284, v88))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v88 = v84.intern();
                    v86 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 21284, v86);
                }
                rJ.e[14] = v88;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3fe04970  ((JJ)Ljava/lang/Class;)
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

        v53 = rJ.a(arg0);
        v54 = v53;
        if (rJ.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rJ.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rJ.e[0] == 0) || (v15 = rJ.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rJ.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rJ.class == 0) {
            // goto LABEL_41;
        }
        if (rJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rJ.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rJ.class, rJ.f);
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
        if (rJ.class == 0) {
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
        if (rJ.class == 0) {
            // goto LABEL_41;
        }
        if (rJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rJ.class, rJ.e);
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

    // native EA: 0x46ef3fe05150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fe055d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = rJ.a(arg0);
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
                if (rJ.class == 0) {
                    // goto LABEL_4;
                }
                if (rJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rJ.b(v30);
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

    // native EA: 0x46ef3fe059b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = rJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (rJ.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= rJ.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.e[0] != 0) {
            v16 = rJ.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (rJ.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (rJ.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < rJ.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (rJ.f[0] != 0) {
                        v150 = rJ.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (rJ.f[0] != 0) {
                            v150 = rJ.f[0].substring(v151);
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
                            if (rJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = rJ.b(v150);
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
                            if (rJ.f[0] != 0) {
                                v150 = rJ.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (rJ.f[0] != 0) {
                                    v150 = rJ.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (rJ.f[0] != 0) {
                                        v150 = rJ.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = rJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (rJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = rJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (rJ.e == 0) {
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
                                                if (rJ.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                rJ.e[(int)v151] = v124;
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
                                                        if (rJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (rJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = rJ.b(v150);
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
                                            if (rJ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rJ.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21285, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 21285, v94);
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
                                                if (((int)(NativeSupport.raw(21286, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 21286, v148);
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
                                            if (rJ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rJ.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = rJ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (rJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (rJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = rJ.b(&0x259007E10AC54);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = rJ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (rJ.class == 0) {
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
        v108 = rJ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (rJ.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = rJ.e[0].getKey();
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

    // native EA: 0x46ef3fe07990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fe08110  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = rJ.a(arg0);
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
                if (rJ.class == 0) {
                    // goto LABEL_4;
                }
                if (rJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rJ.b(v37);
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

    // native EA: 0x46ef3fe08570  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = rJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rJ.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rJ.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rJ.e[0] == 0) || (v16 = rJ.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rJ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rJ.e[0] != 0) {
                v315 = rJ.e[0].getKey();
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
        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = rJ.b(v315);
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
                if (rJ.class == 0) {
                    // goto LABEL_4;
                }
                if (rJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rJ.b(v315);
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
        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = rJ.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(21287, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21287, v105);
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
                v315 = rJ.b(&0x259007E10AC54);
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
                            if (rJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rJ.b(v315);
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
                        if (rJ.e == 0) {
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
                        if (rJ.e == 0) {
                            // goto LABEL_289;
                        }
                        rJ.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21288, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21288, v172);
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
                        if (((int)(NativeSupport.raw(21289, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21289, v197);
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
                        if (rJ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rJ.e[0].getName();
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
                        if (rJ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rJ.e[0].getName();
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
                                if (((int)(NativeSupport.raw(21290, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21290, v223);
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
                        if (rJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rJ.b(&0x259007E10AC54);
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
            if (rJ.class == 0) {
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

    // native EA: 0x46ef3fe0ba90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 66) && (((int)v138) != 164)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 249) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (rJ.class == 0) {
                // goto LABEL_22;
            }
            if (rJ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (rJ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, rJ.class, rJ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (rJ.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, rJ.class, rJ.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (rJ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, rJ.class, rJ.a, arg4);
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
                        case 249:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 216:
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
        if (rJ.class == 0) {
            // goto LABEL_22;
        }
        if (rJ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, rJ.class, rJ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (rJ.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, rJ.class, rJ.e);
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
        if (rJ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, rJ.class, rJ.a, arg4);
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
                                if (v138 == 80) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 209) {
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
        if (((int)(NativeSupport.raw(21294, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 21294, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21295, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 21295, v110);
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
        if (((int)(NativeSupport.raw(21296, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 21296, v113);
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

    // native EA: 0x46ef3fe0d8b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rJ.a(arg0);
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

    // native EA: 0x46ef3fe0df30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rJ.class == 0) {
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
        if (rJ.class == 0) {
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
        if (((int)(NativeSupport.raw(21291, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21291, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21292, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21292, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21293, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21293, v79);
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
            super.<init>(v86, rJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fe0f0e0  (()V)
    // lift confidence: low
    private static void _bb64c95d7577725c764d757a695fcc47() {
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
            int v78;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v178;
            long v179;
            long v180;
            long v181;
            long v198;
            long v199;
            long v200;
            long v201;
            int v223;
            Object[] v224 = new Object[2];
            Object[] v226 = new Object[4];
            Object[] v228 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v178 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v178 == 0) {
            // goto LABEL_192;
        }
        v178 = v178.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.uA == 0) {
            // goto LABEL_4;
        }
        v178 = odd.uA(v178);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        rJ.a = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v178 = 15;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v178 = new Object[(int)v178];
        if (v178 == 0) {
            // goto LABEL_4;
        }
        if (rJ.e == 0) {
            // goto LABEL_4;
        }
        rJ.e = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v178 = 15;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v178 = new String[(int)v178];
        if (v178 == 0) {
            // goto LABEL_4;
        }
        if (rJ.f == 0) {
            // goto LABEL_4;
        }
        rJ.f = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        rJ.a();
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
        v180.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_192;
        }
        super.<init>(v180);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.class == 0) {
            // goto LABEL_4;
        }
        if (rJ.d == 0) {
            // goto LABEL_4;
        }
        rJ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = rJ.a ^ 0x2B3755ABA3A2;
        if (((int)(NativeSupport.raw(21297, v201))) != 0) {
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
            v201 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v201);
            v31 = sub_46EF4360ED20(env, 21297, v51);
        }
        v178 = Cipher.getInstance(v31);
        v179 = (int)(((int)(v178 >>> 32)) >>> 32);
        v179 = 2;
        if (((int)(NativeSupport.raw(21298, v200))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v200 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v200);
            v36 = sub_46EF4360ED20(env, 21298, v54);
        }
        v180.m256i_i64[0] = v36;
        v180.m256i_i64[0] = SecretKeyFactory.getInstance(v180);
        v180.m256i_i32[2] = 8;
        v40 = new byte[8];
        v180.m256i_i64[1] = v40;
        if (v40 != 0) {
            v180.m256i_i64[2] = v40;
            v180.m256i_i32[6] = 0;
            v42 = HIBYTE(rJ.a);
            v181 = (int)(((int)(v42 >>> 32)) >>> 32);
            v181 = (byte)v42;
            if ((v180.m256i_i32[6] >= v40.length) || (v180.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_193;
            }
            NativeSupport.setByteArrayRegion(v40, v180.m256i_u32[6], 1, v181);
            while (1) {
                v180.m256i_i64[2] = v180.m256i_i64[1];
                v180.m256i_i32[6] = 1;
                v181 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v180.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v180.m256i_i64[1].length;
                if ((v180.m256i_i32[6] >= v59) || (v180.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                if (0 >= 0xFF) {
                    v223 = *v180.m256i_i8;
                    *v180.m256i_i8 = v223;
                } else {
                    v56 = 0 + 1;
                }
                v180.m256i_i32[4] = ++v46;
                v180.m256i_i32[6] = 8;
                if (8 == 64) {
                    v180.m256i_i64[2] = new DESKeySpec();
                    if (v180.m256i_i64[2] != 0) {
                        *(v180.m256i_u64[2]) = *(v180.m256i_u64[1]);
                        v180.m256i_i64[1] = v180.m256i_i64[3];
                        v180.m256i_i64[2] = v180.m256i_i64[3];
                        v180.m256i_i64[3] = v180.m256i_i64[2];
                        if (v180.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v180.m256i_u64[3]);
                        if (v180.m256i_i64[0] == 0) {
                            break;
                        }
                        v180.m256i_i64[0] = v180.m256i_i64[0].generateSecret(v180.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v180.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v180.m256i_i64[2] = v66;
                            v180.m256i_i32[6] = 8;
                            v180.m256i_i64[3] = new byte[8];
                            if (v180.m256i_i64[3] != 0) {
                                if (v180.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v180.m256i_u64[3]);
                                if (v178 == 0) {
                                    break;
                                }
                                v178.init(v179);
                                v178 = 3;
                                v71 = new long[3];
                                if (v71 != 0) {
                                    v178 = 0;
                                    if (((int)(NativeSupport.raw(21299, v199))) != 0) {
                                    } else {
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
                                        v199 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v199);
                                        v73 = sub_46EF4360ED20(env, 21299, v76);
                                    }
                                    v178 = sub_46EF4360F510(env, v73);
                                    v179 = 0;
                                    v180.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_192;
                                        }
                                        v178 = v73.substring(v179);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(21300, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v198 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v198);
                                            v83 = sub_46EF4360ED20(env, 21300, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v178 == 0) {
                                            // goto LABEL_192;
                                        }
                                        v178 = v178.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v179 = 0;
                                        v180.m256i_i64[0] = v178;
                                        v180.m256i_i32[2] = 0;
                                        if (v178 == 0) {
                                            // goto LABEL_192;
                                        }
                                        if (v180.m256i_i32[2] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[0] = *(v90 + v180.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v178, v90, 2);
                                        v180.m256i_i64[0] = ((long)v180.m256i_u32[0]) << 56;
                                        v180.m256i_i64[1] = v178;
                                        v180.m256i_i32[4] = 1;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v92 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v92, 2);
                                        v180.m256i_i64[2] = 2;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 48;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v94 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v94, 2);
                                        v180.m256i_i64[2] = 3;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 40;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v96 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v96, 2);
                                        v180.m256i_i64[2] = 4;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 32;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v98 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v98, 2);
                                        v180.m256i_i64[2] = 5;
                                        v180.m256i_i64[0] = (int)(v180.m256i_i32[2] << 24);
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v100 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v100, 2);
                                        v180.m256i_i64[2] = 6;
                                        v180.m256i_i64[0] = v180.m256i_u8[8] << 16;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v102 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v102, 2);
                                        v180.m256i_i64[2] = 7;
                                        v180.m256i_i64[0] = (int)(v180.m256i_i16[4] << 8);
                                        v180.m256i_i64[1] = v178;
                                        if ((v180.m256i_i32[4] >= v178.length) || (v180.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v104 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v104, 2);
                                        v180.m256i_i64[0] = v180.m256i_u8[8];
                                        v180.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v180.m256i_u64[1]) = *v180.m256i_i8;
                                        v180.m256i_i64[0] = v180.m256i_i64[2];
                                        v180.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v180.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v180.m256i_i64[2] = v106;
                                        v180.m256i_i32[6] = 0;
                                        v181 = (int)(SHIBYTE(v180.m256i_u64[1]));
                                        if (v180.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v180.m256i_u32[6], 1, v181, String.class);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 1;
                                        v181 = (int)(SBYTE6(v180.m256i_u64[1]));
                                        v110 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 2;
                                        v181 = (int)(SBYTE5(v180.m256i_u64[1]));
                                        v112 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 3;
                                        v114 = (int)(v180.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v180.m256i_u64[1]);
                                        v115 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v114);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 4;
                                        v117 = v180.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v180.m256i_u64[1]);
                                        v118 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v117);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 5;
                                        v120 = v180.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v180.m256i_u64[1]);
                                        v121 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v120);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 6;
                                        v123 = v180.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v180.m256i_u64[1]);
                                        v124 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v123);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 7;
                                        v181 = (int)(((int)(v180.m256i_u64[1] >>> 32)) >>> 32);
                                        v181 = (byte)v180.m256i_u64[1];
                                        v126 = v180.m256i_i64[1].length;
                                        if ((v180.m256i_i32[6] >= v126) || (v180.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[1] = v178;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v180.m256i_i64[1] == 0) {
                                            // goto LABEL_192;
                                        }
                                        v180.m256i_i64[1] = v180.m256i_i64[1].doFinal(v180.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v180.m256i_i32[4] = 0;
                                        if (v180.m256i_i64[1] == 0) {
                                            // goto LABEL_192;
                                        }
                                        v130 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[2] = *(v131 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v131, 2);
                                        v180.m256i_i64[1] = ((long)v180.m256i_u32[2]) << 56;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 1;
                                        v132 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v133 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v133, 2);
                                        v180.m256i_i64[3] = 2;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 48;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v134 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v135 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v135, 2);
                                        v180.m256i_i64[3] = 3;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 40;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v136 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v137 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v137, 2);
                                        v180.m256i_i64[3] = 4;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 32;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v138 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v139 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v139, 2);
                                        v180.m256i_i64[3] = 5;
                                        v180.m256i_i64[1] = (int)(v180.m256i_i32[4] << 24);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v140 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v141 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v141, 2);
                                        v180.m256i_i64[3] = 6;
                                        v180.m256i_i64[1] = v180.m256i_u8[16] << 16;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v142 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v143 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v143, 2);
                                        v180.m256i_i64[3] = 7;
                                        v180.m256i_i64[1] = (int)(v180.m256i_i16[8] << 8);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v144 = v180.m256i_i64[1].length;
                                        if ((v180.m256i_i32[6] >= v144) || (v180.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v145 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v145, 2);
                                        v180.m256i_i64[3] = 255;
                                        v180.m256i_i64[1] = v180.m256i_u8[16];
                                        *(v180.m256i_u64[1]) = *v180.m256i_i8;
                                        v180.m256i_i64[0] = v180.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_192;
                                        }
                                        if ((((int)v179) >= v71.length) || (((int)v179) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v179, 1, v180.m256i_i64[0], Cipher.class);
                                        v178 = 8;
                                        v179 = v178;
                                        if (8 >= v178) {
                                            rJ.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_192;
                                                }
                                                super.<init>();
                                                rJ.c = v165;
                                                v178 = fT.values();
                                                rJ.u = v178;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v179 = 8;
                                        v156 = 8 + 8;
                                        v180.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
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
            // label LABEL_192:
            // label LABEL_193:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
