package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ok
public class ok extends Enum {

    public static ok x; // La/ok;
    public static ok f; // La/ok;
    public static ok C; // La/ok;
    private static ok[] A; // [La/ok;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef3dca3430  (()[La/ok;)
    // lift confidence: medium
    public static ok[] values() {
            long v7;

        if (ok.A == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = ok.A.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3dca35f0  ((Ljava/lang/String;)La/ok;)
    // lift confidence: high
    public static ok valueOf(String arg0) {
        if ((ok.class != 0) && ((Enum.valueOf(ok.class, arg0) instanceof ok) == 0)) {
        }
            return null;
    }

    public ok(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3dca3740  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean H(Object[] arg0) {
            byte v11;
            long v14;
            byte v18;
            byte v21;
            byte v23;
            long v28;
            long v33;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            long v44;
            long v49;
            long v52;
            long v57;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v79;
            long v80;
            long v82;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v101;
            long v105;
            long v106;
            long v108;
            long v110;
            long v113;
            long v117;
            long v119;
            long v124;
            long v125;
            long v130;
            long v132;
            long v136;
            long v137;
            long v140;
            long v141;
            long v147;
            long v148;
            long v152;
            long v154;
            long v155;
            long v157;
            long v160;
            long v161;
            long v167;
            long v168;
            long v169;
            byte v171;
            long v173;
            long v174;
            long v177;
            long v178;
            long v181;
            long v185;
            long v187;
            long v192;
            long v193;
            long v198;
            long v200;
            long v204;
            long v205;
            long v207;
            long v210;
            long v214;
            long v216;
            long v221;
            long v222;
            long v227;
            long v229;
            long v233;
            long v234;
            long v237;
            long v238;
            long v244;
            long v245;
            long v249;
            long v251;
            long v252;
            long v254;
            byte v256;
            long v258;
            long v260;
            long v265;
            long v268;
            long v272;
            long v274;
            long v279;
            long v280;
            long v285;
            long v287;
            long v291;
            long v292;
            long v296;
            long v298;
            byte v299;
            long v301;
            long v303;
            long v304;
            long v306;
            long v309;
            long v311;
            long v318;
            long v323;
            long v326;
            long v334;
            long v336;
            long v342;
            long v346;
            long v348;
            long v350;
            long v352;
            long v355;
            long v356;
            long v362;
            long v363;
            long v367;
            long v369;
            long v370;
            long v372;
            long v374;
            long v381;
            long v383;
            long v388;
            long v389;
            long v394;
            long v396;
            long v400;
            long v402;
            long v408;
            long v411;
            long v417;
            long v418;
            long v422;
            long v424;
            long v428;
            long v430;
            long v437;
            long v442;
            long v445;
            long v453;
            long v455;
            long v462;
            long v464;
            long v470;
            long v474;
            long v480;
            long v483;
            long v489;
            long v492;
            long v498;
            long v500;
            long v504;
            long v506;
            long v508;
            long v510;
            long v514;
            long v520;
            long v521;

        if (arg0 == 0) {
            // goto LABEL_374;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_375;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_40;
        }
        if (arg0[1] == 0) {
            // label LABEL_374:
            // label LABEL_375:
            return false;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v18 = arg0[2] instanceof Boolean;
        if (v18 == 0) {
            // label LABEL_40:
            // label LABEL_41:
            // goto LABEL_375;
        }
        if (arg0[2] == 0) {
            // goto LABEL_374;
        }
        v21 = arg0[2].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Boolean) == 0) {
            // goto LABEL_41;
        }
        if (arg0[0] == 0) {
            // goto LABEL_374;
        }
        v23 = arg0[0].booleanValue();
        if (((int)(NativeSupport.raw(24808, v520))) == 0) {
            v521 = Object.lookup();
            return false;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v521 = v521.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v521;
            v72[1] = "r";
            v72[2] = v70;
            v520 = InternalUtil.invokeMethodHandle();
            v520 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v520);
            v520 = sub_46EF4360ED20(a1, 24808, v78);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = v14 ^ ok.a;
        v35 = Long.valueOf();
        v28[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v79 = NativeSupport.exceptionOccurred();
        // goto LABEL_72;
        v43 = env;
        if (InternalUtil.x == 0) {
            // goto LABEL_71;
        }
        v44 = NativeSupport.raw(a1, v41, InternalUtil.x);
        v43 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_71:
            v79 = NativeSupport.raw(a1);
            // label LABEL_72:
            v82 = env;
            if (Pl.class == 0) {
                // goto LABEL_378;
            }
            if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                // goto LABEL_379;
            }
            if (((int)(NativeSupport.raw(24810, v520))) != 0) {
                // label LABEL_75:
                v84 = env;
                v85 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
                v85[0] = v79;
                v91 = Long.valueOf();
                v85[1] = v91;
                v92 = Long.valueOf();
                v85[2] = v92;
                v96 = InternalUtil.invokeSpread();
                v98 = env;
                if (NativeSupport.hasException()) {
                    v99 = NativeSupport.raw(a1);
                    // label LABEL_118:
                    v82 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_378;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_379;
                    }
                    // label LABEL_120:
                    if (((int)(NativeSupport.raw(24814, v520))) != 0) {
                        // goto LABEL_121;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_135;
                    }
                    if (lookup == 0) {
                        // goto LABEL_135;
                    }
                    v157 = Object.lookup();
                    // goto LABEL_135;
                    v177 = env;
                    if (Class.class == 0) {
                        // goto LABEL_176;
                    }
                    v178 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v177 = env;
                    // label LABEL_176:
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                    NativeSupport.raw(a1, v178, 2, v181);
                    if (methodType == 0) {
                        // goto LABEL_135;
                    }
                    v185 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    // goto LABEL_135;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_135;
                    }
                    v187 = env;
                    if (self.findStatic == 0) {
                        v155 = NativeSupport.raw(a1);
                        // goto LABEL_136;
                    }
                    v506 = NativeSupport.raw(a1, "a");
                    v157.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_410;
                    }
                    v192 = env;
                    v193 = NativeSupport.raw(a1, 3, Class.class, 0, v506, v185);
                    v192 = env;
                    NativeSupport.raw(a1, v193, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_175:
                        v205 = NativeSupport.exceptionOccurred();
                        // goto LABEL_444;
                    }
                    v198 = env;
                    if (Long.TYPE == 0) {
                        v205 = NativeSupport.raw(a1);
                        // goto LABEL_444;
                    }
                    v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v193[1] = v200;
                    v193[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_175;
                    }
                    v204 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_175;
                    }
                    v192 = env;
                    v474 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
                    v474[0] = v157;
                    v474[1] = "r";
                    v474[2] = v204;
                    v520 = InternalUtil.invokeMethodHandle();
                    v520 = InternalUtil.spreadOf();
                    v480 = NewGlobalRef(v520);
                    v520 = sub_46EF4360ED20(a1, 24814, v480);
                    // label LABEL_121:
                    v140 = env;
                    if (Object.class == 0) {
                        v80 = NativeSupport.raw(a1);
                        v82 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_378;
                        }
                        if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_138;
                    }
                    v141 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v141[0] = v80;
                    v147 = Long.valueOf();
                    v141[1] = v147;
                    v148 = Long.valueOf();
                    v141[2] = v148;
                    v152 = InternalUtil.invokeSpread();
                    v154 = env;
                    if (NativeSupport.hasException()) {
                        v155 = NativeSupport.raw(a1);
                        // label LABEL_136:
                        v82 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_378;
                        }
                        if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                            // goto LABEL_379;
                        }
                        // label LABEL_138:
                        if (((int)(NativeSupport.raw(24818, v520))) != 0) {
                            // goto LABEL_139;
                        }
                        v174 = NativeSupport.exceptionOccurred();
                        // label LABEL_197:
                        v82 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_378;
                        }
                        if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_199;
                        v160 = env;
                        if (Class.class == 0) {
                            // goto LABEL_196;
                        }
                        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v160 = env;
                        // label LABEL_196:
                        v174 = NativeSupport.raw(a1);
                        // goto LABEL_197;
                        NativeSupport.raw(a1, v207, 2, v210);
                        if (methodType == 0) {
                            // goto LABEL_145;
                        }
                        v214 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_145;
                        }
                        // goto LABEL_145;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_145;
                        }
                        v216 = env;
                        if (self.findStatic == 0) {
                            v169 = NativeSupport.raw(a1);
                            // goto LABEL_146;
                        }
                        v508 = NativeSupport.raw(a1, "a");
                        v173.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_145;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_410;
                        }
                        v221 = env;
                        v222 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v214);
                        v221 = env;
                        NativeSupport.raw(a1, v222, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_195;
                        }
                        v227 = env;
                        if (Long.TYPE == 0) {
                            v234 = NativeSupport.raw(a1);
                            // goto LABEL_455;
                        }
                        v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v222[1] = v229;
                        v222[2] = Long.TYPE;
                        // label LABEL_195:
                        // label LABEL_455:
                        v171 = v234 instanceof Pl;
                        // label LABEL_148:
                        if (v171 == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_199;
                        v221 = env;
                        v483 = NativeSupport.raw(a1, 3, Object.class, 0, v222);
                        v483[0] = v173;
                        v483[1] = "r";
                        v483[2] = v233;
                        v520 = InternalUtil.invokeMethodHandle();
                        v520 = InternalUtil.spreadOf();
                        v489 = NewGlobalRef(v520);
                        v520 = sub_46EF4360ED20(a1, 24818, v489);
                        // label LABEL_139:
                        v160 = env;
                        v161 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v161[0] = v234;
                        v167 = Long.valueOf();
                        v161[1] = v167;
                        v168 = Long.valueOf();
                        v161[2] = v168;
                        v296 = InternalUtil.invokeSpread();
                        v298 = env;
                        if (NativeSupport.hasException()) {
                            v169 = NativeSupport.raw(a1);
                            // goto LABEL_146;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v296 != 0) {
                                Throw(v296);
                            } else {
                                v350 = env;
                                if (NullPointerException.class == 0) {
                                    v169 = NativeSupport.raw(a1);
                                    // goto LABEL_146;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_145:
                        v169 = NativeSupport.exceptionOccurred();
                        // label LABEL_146:
                        v82 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_378;
                        }
                        v171 = NativeSupport.raw(a1, v169, Pl.class);
                        // goto LABEL_148;
                        // goto LABEL_196;
                        // goto LABEL_195;
                        v234 = NativeSupport.raw(a1);
                        // goto LABEL_455;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v152 != 0) {
                            Throw(v152);
                        } else {
                            v348 = env;
                            if (NullPointerException.class == 0) {
                                v155 = NativeSupport.raw(a1);
                                // goto LABEL_136;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_135:
                    v155 = NativeSupport.exceptionOccurred();
                    // goto LABEL_136;
                    // goto LABEL_175;
                    v205 = NativeSupport.raw(a1);
                    // label LABEL_444:
                    if ((v205 instanceof Pl) == 0) {
                        // goto LABEL_379;
                    }
                    // goto LABEL_138;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v96 != 0) {
                        Throw(v96);
                    } else {
                        v346 = env;
                        if (NullPointerException.class == 0) {
                            v99 = NativeSupport.raw(a1);
                            // goto LABEL_118;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_89:
                v99 = NativeSupport.exceptionOccurred();
                // goto LABEL_118;
                // goto LABEL_117;
            }
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v101 = Object.lookup();
            // goto LABEL_89;
            v84 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v84 = env;
            // label LABEL_117:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_118;
            NativeSupport.raw(a1, v110, 2, v113);
            if (methodType == 0) {
                // goto LABEL_89;
            }
            v117 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v119 = env;
            if (self.findStatic == 0) {
                v99 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            v504 = NativeSupport.raw(a1, "a");
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Class.class, 0, v504, v117);
            v124 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_116:
                v137 = NativeSupport.exceptionOccurred();
                // goto LABEL_428;
            }
            v130 = env;
            if (Long.TYPE == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v132;
            v125[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v136 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v124 = env;
            v464 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
            v464[0] = v101;
            v464[1] = "r";
            v464[2] = v136;
            v520 = InternalUtil.invokeMethodHandle();
            v520 = InternalUtil.spreadOf();
            v470 = NewGlobalRef(v520);
            v520 = sub_46EF4360ED20(a1, 24810, v470);
            // goto LABEL_75;
            // goto LABEL_116;
            v137 = NativeSupport.raw(a1);
            // label LABEL_428:
            if ((v137 instanceof Pl) == 0) {
                // goto LABEL_379;
            }
            // goto LABEL_120;
        }
        if ((((NativeSupport.raw(a1, self, v44)) != 0) || (v39 != 0)) || (v23 == 0)) {
            return false;
        }
        if (v34 > 0) {
            v108 = NativeSupport.exceptionOccurred();
            // label LABEL_217:
            v258 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_379;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                v260 = env;
                // label LABEL_220:
                v256 = NativeSupport.raw(a1, v108, Pl.class);
                // label LABEL_221:
                if (v256 == 0) {
                    // goto LABEL_379;
                }
                // goto LABEL_319;
            }
            // label LABEL_199:
            if (((int)(NativeSupport.raw(24822, v520))) != 0) {
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            if (lookup == 0) {
                // goto LABEL_316;
            }
            v254 = Object.lookup();
            // goto LABEL_316;
            v237 = env;
            if (Class.class == 0) {
                // goto LABEL_243;
            }
            v265 = NativeSupport.raw(a1, 3, Class.class, 0);
            v237 = env;
            // label LABEL_243:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_317;
            NativeSupport.raw(a1, v265, 2, v268);
            if (methodType == 0) {
                // goto LABEL_316;
            }
            v272 = Object.methodType();
            // goto LABEL_316;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            v274 = env;
            if (self.findStatic == 0) {
                v252 = NativeSupport.raw(a1);
                // goto LABEL_317;
            }
            v510 = NativeSupport.raw(a1, "a");
            v254.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_410;
            }
            v279 = env;
            v280 = NativeSupport.raw(a1, 3, Class.class, 0, v510, v272);
            v279 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_242;
            }
            v285 = env;
            if (Long.TYPE == 0) {
                v292 = NativeSupport.raw(a1);
                // goto LABEL_465;
            }
            v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v280[1] = v287;
            v280[2] = Long.TYPE;
            // label LABEL_242:
            // label LABEL_465:
            v260 = env;
            // goto LABEL_220;
            v279 = env;
            v492 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
            v492[0] = v254;
            v492[1] = "r";
            v492[2] = v291;
            v520 = InternalUtil.invokeMethodHandle();
            v520 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v520);
            v520 = sub_46EF4360ED20(a1, 24822, v498);
            // label LABEL_200:
            v237 = env;
            v238 = NativeSupport.raw(a1, 3, Object.class, 0);
            v238[0] = v292;
            v244 = Long.valueOf();
            v238[1] = v244;
            v245 = Long.valueOf();
            v238[2] = v245;
            v249 = InternalUtil.invokeSpread();
            v251 = env;
            if (NativeSupport.hasException()) {
                v252 = NativeSupport.raw(a1);
                // label LABEL_317:
                v82 = env;
                if (Pl.class == 0) {
                    // goto LABEL_378;
                }
                if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
                    // goto LABEL_379;
                }
                // label LABEL_319:
                if (((int)(NativeSupport.raw(24825, v520))) != 0) {
                    // goto LABEL_320;
                }
                if (Object.class == 0) {
                    // goto LABEL_334;
                }
                if (lookup == 0) {
                    // goto LABEL_334;
                }
                v372 = Object.lookup();
                // goto LABEL_334;
                v355 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v374 = NativeSupport.raw(a1, 3, Class.class, 0);
                v355 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
                v355 = env;
                if (String.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v374, 1, String.class);
                v355 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v374, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_334;
                }
                v381 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                // goto LABEL_334;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_334;
                }
                v383 = env;
                if (self.findStatic == 0) {
                    v370 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                v514 = NativeSupport.raw(a1, "a");
                v372.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_334:
                    v370 = NativeSupport.exceptionOccurred();
                    // goto LABEL_361;
                }
                v388 = env;
                v389 = NativeSupport.raw(a1, 3, Class.class, 0, v514, v381);
                v388 = env;
                NativeSupport.raw(a1, v389, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_359;
                }
                v394 = env;
                if (Long.TYPE == 0) {
                    v408 = NativeSupport.raw(a1);
                    // label LABEL_433:
                    if ((v408 instanceof Pl) == 0) {
                        // goto LABEL_379;
                    }
                    // goto LABEL_363;
                }
                v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v389[1] = v396;
                v389[2] = Long.TYPE;
                // label LABEL_359:
                // goto LABEL_433;
                v388 = env;
                v402 = NativeSupport.raw(a1, 3, Object.class, 0, v389);
                v402[0] = v372;
                v402[1] = "r";
                v402[2] = v400;
                v520 = InternalUtil.invokeMethodHandle();
                v520 = InternalUtil.spreadOf();
                v500 = NewGlobalRef(v520);
                v520 = sub_46EF4360ED20(a1, 24825, v500);
                // label LABEL_320:
                v355 = env;
                v356 = NativeSupport.raw(a1, 3, Object.class, 0);
                v356[0] = v408;
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_334;
                }
                v362 = Long.valueOf();
                v356[1] = v362;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v363 = Long.valueOf();
                v356[2] = v363;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_334;
                }
                v367 = InternalUtil.invokeSpread();
                v369 = env;
                if (NativeSupport.hasException()) {
                    v370 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_334;
                }
                if (v367 != 0) {
                    Throw(v367);
                    // goto LABEL_334;
                }
                v462 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_334;
                v370 = NativeSupport.raw(a1);
                // label LABEL_361:
                v82 = env;
                if ((NativeSupport.raw(a1, v370, Pl.class)) != 0) {
                    // label LABEL_363:
                    if (((int)(NativeSupport.raw(24828, v520))) != 0) {
                        // goto LABEL_364;
                    }
                    v428 = Object.lookup();
                    return false;
                    v430 = new Class[3];
                    v430[0] = MethodHandles.Lookup.class;
                    v430[1] = String.class;
                    v430[2] = MethodType.class;
                    v437 = MethodType.methodType();
                    return false;
                    v428.findStatic();
                    return false;
                    v442 = new Class[3];
                    v445 = env;
                    NativeSupport.raw(a1, v442, 0, Object.class);
                    v442[1] = Long.TYPE;
                    v442[2] = Long.TYPE;
                    v453 = MethodType.methodType();
                    v455 = new Object[3];
                    v455[0] = v428;
                    v455[1] = "r";
                    v455[2] = v453;
                    v520 = InternalUtil.invokeMethodHandle();
                    v520 = InternalUtil.spreadOf();
                    v342 = NewGlobalRef(v520);
                    // label LABEL_409:
                    v520 = sub_46EF4360ED20(a1, 24828, v342);
                    // goto LABEL_364;
                }
                // label LABEL_379:
                v424 = env;
                // label LABEL_380:
                NativeSupport.raw(a1, v370);
                return false;
                // label LABEL_378:
                NativeSupport.raw(a1);
                // goto LABEL_379;
                // label LABEL_360:
                v370 = NativeSupport.raw(a1);
                // goto LABEL_361;
                // goto LABEL_359;
                v408 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // label LABEL_410:
                v422 = NativeSupport.exceptionOccurred();
                // goto LABEL_411;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v249 != 0) {
                    Throw(v249);
                } else {
                    v352 = env;
                    if (NullPointerException.class == 0) {
                        v252 = NativeSupport.raw(a1);
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_316:
            v252 = NativeSupport.exceptionOccurred();
            // goto LABEL_317;
            // goto LABEL_243;
            // goto LABEL_242;
            v292 = NativeSupport.raw(a1);
            // goto LABEL_465;
            v80 = NativeSupport.exceptionOccurred();
            v82 = env;
            if (Pl.class == 0) {
                // goto LABEL_378;
            }
            v256 = NativeSupport.raw(a1, v80, Pl.class);
            // goto LABEL_221;
            v105 = env;
            // goto LABEL_217;
            v299 = NativeSupport.raw(a1, self, v106);
            if ((v21 != 0) && (v299 != 0)) {
                return false;
            }
        }
        v303 = env;
        v304 = NativeSupport.raw(a1, v301, InternalUtil.C);
        v303 = env;
        NativeSupport.raw(a1, self, v304);
        return false;
        v306 = NativeSupport.raw(a1);
        v82 = env;
        if (Pl.class == 0) {
            // goto LABEL_378;
        }
        if ((NativeSupport.raw(a1, v306, Pl.class)) == 0) {
            // goto LABEL_379;
        }
        if (((int)(NativeSupport.raw(24831, v520))) == 0) {
            v309 = Object.lookup();
            return false;
            v311 = new Class[3];
            v311[0] = MethodHandles.Lookup.class;
            v311[1] = String.class;
            v311[2] = MethodType.class;
            v318 = MethodType.methodType();
            return false;
            v309.findStatic();
            return false;
            v323 = new Class[3];
            v326 = env;
            NativeSupport.raw(a1, v323, 0, Object.class);
            v323[1] = Long.TYPE;
            v323[2] = Long.TYPE;
            v334 = MethodType.methodType();
            v336 = new Object[3];
            v336[0] = v309;
            v336[1] = "r";
            v336[2] = v334;
            v520 = InternalUtil.invokeMethodHandle();
            v520 = InternalUtil.spreadOf();
            v342 = NewGlobalRef(v520);
            // goto LABEL_409;
        }
        // label LABEL_364:
        v411 = new Object[3];
        v411[0] = v306;
        v417 = Long.valueOf();
        v411[1] = v417;
        v418 = Long.valueOf();
        v411[2] = v418;
        v422 = InternalUtil.invokeSpread();
        if (v422 == 0) {
            // goto LABEL_374;
        }
        // label LABEL_411:
        v424 = env;
        // goto LABEL_380;
    }

    // native EA: 0x46ef3dca8900  (([Ljava/lang/Object;)[La/ok;)
    // lift confidence: high
    private static ok[] K(Object[] arg0) {
            long v4;

        v4 = new ok[3];
        if (v4 != 0) {
            v4[0] = ok.x;
            v4[1] = ok.f;
            v4[2] = ok.C;
        }
            return v4[2] = ok.C;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3dca8c70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3dca8c80  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3dca9410  ((JJ)I)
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
        if (ok.class == 0) {
            // goto LABEL_138;
        }
        if (ok.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ok.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ok.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ok.c[0] != 0) {
            // goto LABEL_7;
        }
        if (ok.class == 0) {
            // goto LABEL_138;
        }
        if (ok.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ok.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ok.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ok.b[0] != 0) && ((ok.b[0] instanceof String) != 0)) {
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
                    v62 = ((-40) + ((v5 >> 35) & 0x7F)) + ((((-40) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ok.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ok.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ok.b[0].toCharArray();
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
                        if (ok.class == 0) {
                            break;
                        }
                        if (ok.c == 0) {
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
                        if (ok.c == 0) {
                            // goto LABEL_135;
                        }
                        ok.c[(int)v6] = v50;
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

    // native EA: 0x46ef3dcaa2d0  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v42 = new Object[8];
            Object[] v46 = new Object[5];
            Object[] v49 = new Object[8];
            Object[] v52 = new Object[7];

        if (((int)(NativeSupport.raw(24846, v41))) != 0) {
            if (ok.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x250021005A0002);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 24846, v14);
            if (ok.b != 0) {
                // label LABEL_7:
                ok.b[0] = v41;
                if (((int)(NativeSupport.raw(24848, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 24848, v18);
                }
                ok.b[1] = v40;
                if (((int)(NativeSupport.raw(24849, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x2000510038002E);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 24849, v21);
                }
                ok.b[2] = v39;
                if (((int)(NativeSupport.raw(24851, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(&0x570022005D0032);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 24851, v24);
                }
                ok.b[3] = v38;
                if (((int)(NativeSupport.raw(24852, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 24852, v27);
                }
                ok.b[4] = v37;
                if (((int)(NativeSupport.raw(24854, v36))) != 0) {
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
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 24854, v30);
                }
                ok.b[5] = v36;
                if (((int)(NativeSupport.raw(24857, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 24857, v33);
                }
                ok.b[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef3dcaad50  ((JJ)Ljava/lang/Class;)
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

        v53 = ok.a(arg0);
        v54 = v53;
        if (ok.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ok.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ok.b[0] == 0) || (v15 = ok.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ok.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ok.class == 0) {
            // goto LABEL_41;
        }
        if (ok.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ok.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ok.class, ok.c);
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
        if (ok.class == 0) {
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
        if (ok.class == 0) {
            // goto LABEL_41;
        }
        if (ok.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ok.class, ok.b);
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

    // native EA: 0x46ef3dcab530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3dcab9b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        v30 = ok.a(arg0);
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
                if (ok.class == 0) {
                    // goto LABEL_4;
                }
                if (ok.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ok.b(v30);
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

    // native EA: 0x46ef3dcabd90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        v150 = ok.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ok.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ok.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ok.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ok.b[0] != 0) {
            v16 = ok.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ok.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ok.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ok.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ok.c[0] != 0) {
                        v150 = ok.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ok.c[0] != 0) {
                            v150 = ok.c[0].substring(v151);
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
                            if (ok.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ok.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ok.b(v150);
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
                            if (ok.c[0] != 0) {
                                v150 = ok.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ok.c[0] != 0) {
                                    v150 = ok.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ok.c[0] != 0) {
                                        v150 = ok.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ok.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ok.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ok.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ok.b == 0) {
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
                                                if (ok.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ok.b[(int)v151] = v124;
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
                                                        if (ok.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ok.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ok.b(v150);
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
                                            if (ok.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ok.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24865, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24865, v94);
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
                                                if (((int)(NativeSupport.raw(24868, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24868, v148);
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
                                            if (ok.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ok.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ok.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ok.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ok.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ok.b(&0x120AB7903598D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ok.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ok.class == 0) {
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
        v108 = ok.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ok.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ok.b[0].getKey();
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

    // native EA: 0x46ef3dcadda0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3dcae520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        v37 = ok.a(arg0);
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
                if (ok.class == 0) {
                    // goto LABEL_4;
                }
                if (ok.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ok.b(v37);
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

    // native EA: 0x46ef3dcae980  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        v315 = ok.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ok.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ok.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ok.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ok.b[0] == 0) || (v16 = ok.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ok.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ok.b[0] != 0) {
                v315 = ok.b[0].getKey();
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
        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.b == 0) {
            // goto LABEL_4;
        }
        v315 = ok.b(v315);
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
                if (ok.class == 0) {
                    // goto LABEL_4;
                }
                if (ok.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ok.b(v315);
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
        if (ok.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ok.a == 0) {
                // goto LABEL_4;
            }
            v315 = ok.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(24874, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24874, v105);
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
                v315 = ok.b(&0x120AB7903598D);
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
                            if (ok.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ok.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ok.b(v315);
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
                        if (ok.b == 0) {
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
                        if (ok.b == 0) {
                            // goto LABEL_289;
                        }
                        ok.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24877, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24877, v172);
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
                        if (((int)(NativeSupport.raw(24880, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24880, v197);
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
                        if (ok.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ok.b[0].getName();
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
                        if (ok.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ok.b[0].getName();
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
                                if (((int)(NativeSupport.raw(24884, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24884, v223);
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
                        if (ok.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ok.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ok.b(&0x120AB7903598D);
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
            if (ok.class == 0) {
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

    // native EA: 0x46ef3dcb1ea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 210) {
            if ((((int)v138) != 107) && (((int)v138) != 110)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 211)) {
            // label LABEL_11:
            if (ok.class == 0) {
                // goto LABEL_22;
            }
            if (ok.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ok.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ok.class, ok.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ok.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ok.class, ok.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ok.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ok.class, ok.a, arg4);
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
                        case 107:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 211:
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
        if (ok.class == 0) {
            // goto LABEL_22;
        }
        if (ok.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ok.class, ok.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ok.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ok.class, ok.b);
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
        if (ok.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ok.class, ok.a, arg4);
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
                                if (v138 == 114) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 232) {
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
        if (((int)(NativeSupport.raw(24894, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 24894, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24897, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 24897, v110);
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
        if (((int)(NativeSupport.raw(24898, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 24898, v113);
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

    // native EA: 0x46ef3dcb3cf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ok.a(arg0);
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

    // native EA: 0x46ef3dcb4370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ok.class == 0) {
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
        if (ok.class == 0) {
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
        if (((int)(NativeSupport.raw(24891, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24891, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24892, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24892, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24895, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24895, v79);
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
            super.<init>(v86, ok.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3dcb5520  (()V)
    // lift confidence: low
    private static void _c71c3e576f4d56d915a2ee9d3d503f7c() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            int v50;
            long v57;
            long v64;
            long v66;
            int v69;
            int v72;
            int v74;
            long v75;
            long v78;
            long v79;
            long v81;
            int v98;
            int v100;
            long v102;
            long v104;
            long v106;
            long v114;
            long v118;
            long v132;
            long v133;
            long v134;
            long v135;
            long v142;
            long v143;
            long v144;
            long v145;
            int v165;
            Object[] v166 = new Object[2];
            Object[] v168 = new Object[6];
            Object[] v169 = new Object[8];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v132 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v132 == 0) {
            // goto LABEL_155;
        }
        v132 = v132.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xA == 0) {
            // goto LABEL_4;
        }
        v132 = odd.xA(v132);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ok.class == 0) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        ok.a = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ok.a ^ 0x73B7738D433;
        v132 = (int)(((ok.a ^ 0x73B7738D433) >> 32) >>> 32);
        v132 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v132 = new Object[(int)v132];
        if (v132 == 0) {
            // goto LABEL_4;
        }
        if (ok.b == 0) {
            // goto LABEL_4;
        }
        ok.b = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v132 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v132 = new String[(int)v132];
        if (v132 == 0) {
            // goto LABEL_4;
        }
        if (ok.c == 0) {
            // goto LABEL_4;
        }
        ok.c = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ok.a == 0) {
            // goto LABEL_4;
        }
        ok.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(24902, v145))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v145 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v145);
            v23 = sub_46EF4360ED20(env, 24902, v43);
        }
        v132 = Cipher.getInstance(v23);
        v133 = (int)(((int)(v132 >>> 32)) >>> 32);
        v133 = 2;
        if (((int)(NativeSupport.raw(24905, v144))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v144 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v144);
            v28 = sub_46EF4360ED20(env, 24905, v46);
        }
        v134.m256i_i64[0] = v28;
        v134.m256i_i64[0] = SecretKeyFactory.getInstance(v134);
        v134.m256i_i32[2] = 8;
        v32 = new byte[8];
        v134.m256i_i64[1] = v32;
        if (v32 != 0) {
            v134.m256i_i64[2] = v32;
            v134.m256i_i32[6] = 0;
            v34 = HIBYTE(ok.a);
            v135 = (int)(((int)(v34 >>> 32)) >>> 32);
            v135 = (byte)v34;
            if ((v134.m256i_i32[6] >= v32.length) || (v134.m256i_i32[6] < 0)) {
                // label LABEL_158:
                // label LABEL_156:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, v134.m256i_u32[6], 1, v135);
            while (1) {
                v134.m256i_i64[2] = v134.m256i_i64[1];
                v134.m256i_i32[6] = 1;
                v135 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v134.m256i_i64[1] == 0) {
                    break;
                }
                v50 = v134.m256i_i64[1].length;
                if ((v134.m256i_i32[6] >= v50) || (v134.m256i_i32[6] < 0)) {
                    // goto LABEL_158;
                }
                NativeSupport.setByteArrayRegion(v134.m256i_i64[1], v134.m256i_u32[6], 1, v135);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v165 = *v134.m256i_i8;
                    *v134.m256i_i8 = v165;
                }
                v134.m256i_i32[4] = ++v38;
                v134.m256i_i32[6] = 8;
                if (8 == 64) {
                    v134.m256i_i64[2] = new DESKeySpec();
                    if (v134.m256i_i64[2] != 0) {
                        *(v134.m256i_u64[2]) = *(v134.m256i_u64[1]);
                        v134.m256i_i64[1] = v134.m256i_i64[3];
                        v134.m256i_i64[2] = v134.m256i_i64[3];
                        v134.m256i_i64[3] = v134.m256i_i64[2];
                        if (v134.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v134.m256i_u64[3]);
                        if (v134.m256i_i64[0] == 0) {
                            break;
                        }
                        v134.m256i_i64[0] = v134.m256i_i64[0].generateSecret(v134.m256i_u64[1]);
                        v57 = new IvParameterSpec();
                        v134.m256i_i64[1] = v57;
                        if (v57 != 0) {
                            v134.m256i_i64[2] = v57;
                            v134.m256i_i32[6] = 8;
                            v134.m256i_i64[3] = new byte[8];
                            if (v134.m256i_i64[3] != 0) {
                                if (v134.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v134.m256i_u64[3]);
                                if (v132 == 0) {
                                    break;
                                }
                                v132.init(v133);
                                v132 = 3;
                                v64 = new String[(int)v132];
                                if (v64 != 0) {
                                    v132 = 0;
                                    if (((int)(NativeSupport.raw(24908, v143))) != 0) {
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
                                        v102 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v143 = v102.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v104 = NewGlobalRef(v143);
                                        v66 = sub_46EF4360ED20(env, 24908, v104);
                                    }
                                    v132 = sub_46EF4360F510(env, v66);
                                    while (1) {
                                        v74 = (-1) + 1;
                                        v133 = v74;
                                        v75 = (int)(((int)(v133 >>> 32)) >>> 32);
                                        v134.m256i_i32[2] = 8;
                                        v75 = 8 + v74;
                                        v134.m256i_i64[0] = v75;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v132 = v66.substring(v133);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v133 = -1;
                                        if (((int)(NativeSupport.raw(24909, v142))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v79 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v142 = v79.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v81 = NewGlobalRef(v142);
                                            v78 = sub_46EF4360ED20(env, 24909, v81);
                                        }
                                        v134.m256i_i64[0] = v78;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v132 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v133 = v132.getBytes(v134);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v134.m256i_i64[0] = v133;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v132 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v133 = v132.doFinal(v134);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (ok.class == 0) {
                                            break;
                                        }
                                        if (ok.a == 0) {
                                            break;
                                        }
                                        v133 = ok.a(v133);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v133 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v133 = v133.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (0 < 0xFF) {
                                            v98 = 0 + 1;
        }
                                        v134.m256i_i32[0] = 0;
                                        v134.m256i_i64[0] = v133;
                                        if (v64 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v64[0] = v133;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v132 = 8 + v74;
                                        v100 = 8 + v74;
                                        v133 = __PAIR64__((int)(v132 >>> 32), v132);
                                        if ((8 + v74) >= v132) {
                                            v106 = new ok();
                                            if (v106 != 0) {
                                                v134.m256i_i64[0] = v64;
                                                v134.m256i_i32[2] = 1;
                                                if ((v134.m256i_i32[2] >= v64.length) || (v134.m256i_i32[2] < 0)) {
                                                    // goto LABEL_158;
                                                }
                                                v134.m256i_i64[0] = v64[0];
                                                v134.m256i_i32[2] = 0;
                                                if (v106 == 0) {
                                                    // goto LABEL_155;
                                                }
                                                super.<init>(v134);
                                                ok.x = v106;
                                                v114 = new ok();
                                                if (v114 != 0) {
                                                    v134.m256i_i64[0] = v64;
                                                    v134.m256i_i32[2] = 0;
                                                    if ((v134.m256i_i32[2] >= v64.length) || (v134.m256i_i32[2] < 0)) {
                                                        // goto LABEL_158;
                                                    }
                                                    v134.m256i_i64[0] = v64[0];
                                                    v134.m256i_i32[2] = 1;
                                                    if (v114 == 0) {
                                                        // goto LABEL_155;
                                                    }
                                                    super.<init>(v134);
                                                    ok.f = v114;
                                                    v118 = new ok();
                                                    if (v118 != 0) {
                                                        v134.m256i_i64[0] = v64;
                                                        v134.m256i_i32[2] = 2;
                                                        if ((v134.m256i_i32[2] >= v64.length) || (v134.m256i_i32[2] < 0)) {
                                                            // goto LABEL_158;
                                                        }
                                                        v134.m256i_i64[0] = v64[0];
                                                        v134.m256i_i32[2] = 2;
                                                        if (v118 == 0) {
                                                            // goto LABEL_155;
                                                        }
                                                        super.<init>(v134);
                                                        ok.C = v118;
                                                        v132 = 0;
                                                        v132 = new Object[(int)v132];
                                                        if (v132 != 0) {
                                                            v132 = ok.K(v132);
                                                            ok.A = v132;
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v133 = v100;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_155;
                                        }
                                        v132 = v66.charAt(v133);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v69 = 0 + 1;
                                        }
                                        v72 = 0 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_155:
            // goto LABEL_156;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
