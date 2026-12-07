package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hT  (readable: ShieldDrain)
// module: Shield Drain
public class hT extends xC {

    private bN U; // La/bN;
    private bZ a; // La/bZ;
    private ri r; // La/ri;
    private ri R; // La/ri;
    private bN h; // La/bN;
    private zD j; // La/zD;
    private static long b; // J
    private static String c; // Ljava/lang/String;
    private static long[] d; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public hT() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3aba2960  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(hT.b ^ 0xF33958B5160);
        // [invalid target] hT.b ^ 0xF33958B5160[0] = /*value unresolved*/ null;
        self.s(hT.b ^ 0xF33958B5160);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3ab9cbb0  ((La/Y4;)V)
    // lift confidence: low
    public void l(Y4 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v63;
            long v64;
            long v68;
            long v76;
            long v78;
            long v85;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v113;
            long v114;
            long v116;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v134;
            byte v135;
            long v139;
            long v140;
            long v146;
            long v148;
            long v154;
            long v156;
            long v162;
            long v166;
            long v168;
            long v174;
            long v176;
            long v179;
            long v183;
            long v185;
            long v191;
            long v192;
            long v197;
            long v199;
            long v202;
            long v203;
            long v205;
            long v207;
            long v212;
            long v213;
            long v217;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v255;
            long v257;
            long v260;
            long v262;
            long v269;
            long v274;
            long v282;
            long v284;
            long v290;
            long v292;
            long v293;
            long v297;
            long v298;
            long v304;
            long v305;
            long v309;
            long v311;
            long v313;
            long v318;
            long v319;
            long v323;
            byte v325;
            long v327;
            long v328;
            long v330;
            long v332;
            long v339;
            long v344;
            long v353;
            long v355;
            long v361;
            long v363;
            long v365;
            long v372;
            long v374;
            long v380;
            long v381;
            long v386;
            long v388;
            long v391;
            long v392;
            long v395;
            long v400;
            long v401;
            long v405;
            long v407;
            long v409;
            long v416;
            long v421;
            long v430;
            long v432;
            long v438;
            long v441;
            long v447;
            long v451;
            long v453;
            long v455;
            long v462;
            long v467;
            long v473;
            long v476;
            long v478;
            long v482;
            long v484;
            long v486;
            long v492;
            long v497;
            long v502;
            long v509;
            long v510;
            long v511;
            long v512;
            long v514;
            long v516;

        v8 = hT.b ^ 0x1B77672200C3;
        v511.m256i_i64[1] = 0x11F8E405273;
        v511.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(42526, v509))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            v76.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v76;
            v104[1] = "T";
            v104[2] = v102;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 42526, v110);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v510 = (int)(v20.booleanValue());
        if (v510 == 0) {
            // goto LABEL_34;
        }
        v511.m256i_i64[0] = 0xC547A847C8792210;
        v511.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(42527, v509))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            if (lookup == 0) {
                // goto LABEL_115;
            }
            v112 = Object.lookup();
            // goto LABEL_115;
            v139 = env;
            v140 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v139 = env;
            NativeSupport.raw(a1, v140, 1, String.class);
            v139 = env;
            NativeSupport.raw(a1, v140, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_115;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            v148 = env;
            if (self.findStatic == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            NativeSupport.raw(a1, aBxes);
            v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (Boolean.class == 0) {
                // goto LABEL_115;
            }
            v154 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_348:
                v113 = NativeSupport.raw(a1);
                // label LABEL_116:
                v116 = env;
                if (Pl.class == 0) {
                    // goto LABEL_290;
                }
                if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                    v135 = v113 instanceof Pl;
                    // label LABEL_190:
                    if (v135 == 0) {
                        // goto LABEL_347;
                    }
                    // label LABEL_191:
                    // goto LABEL_192;
                }
                // label LABEL_118:
                v511.m256i_i64[0] = 0xC54036240A52B58F;
                v511.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42528, v509))) != 0) {
                    // goto LABEL_119;
                }
                // label LABEL_135:
                v134 = NativeSupport.exceptionOccurred();
                // label LABEL_188:
                v205 = env;
                if (Pl.class == 0) {
                    // goto LABEL_386;
                }
                v135 = NativeSupport.raw(a1, v134, Pl.class);
                // goto LABEL_190;
                v119 = env;
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v176 = NativeSupport.raw(a1, 3, Class.class, 0);
                v119 = env;
                // label LABEL_187:
                v134 = NativeSupport.raw(a1);
                // goto LABEL_188;
                NativeSupport.raw(a1, v176, 2, v179);
                if (methodType == 0) {
                    // goto LABEL_135;
                }
                v183 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                // goto LABEL_135;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_135;
                }
                v185 = env;
                if (self.findStatic == 0) {
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                v497 = NativeSupport.raw(a1, aBxes);
                v133.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (Pl.class == 0) {
                    // label LABEL_416:
                    v114 = NativeSupport.exceptionOccurred();
                    // goto LABEL_291;
                }
                v191 = env;
                v192 = NativeSupport.raw(a1, 3, Class.class, 0, v497, v183, MethodHandles.Lookup.class);
                v191 = env;
                NativeSupport.raw(a1, v192, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_186;
                }
                v197 = env;
                if (Long.TYPE == 0) {
                    v203 = NativeSupport.raw(a1);
                    // goto LABEL_431;
                }
                v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v192[1] = v199;
                v192[2] = Long.TYPE;
                // label LABEL_186:
                // label LABEL_431:
                if ((v203 instanceof Pl) == 0) {
                    // goto LABEL_477;
                }
                // label LABEL_192:
                v511.m256i_i64[0] = 0xC54036240A52B58F;
                v511.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(42529, v509))) == 0) {
                    v219 = Object.lookup();
                    return;
                    v221 = new Class[3];
                    v221[0] = MethodHandles.Lookup.class;
                    v221[1] = String.class;
                    v221[2] = MethodType.class;
                    v228 = MethodType.methodType();
                    return;
                    v219.findStatic();
                    return;
                    v233 = new Class[3];
                    v233[0] = Object.class;
                    v233[1] = Long.TYPE;
                    v233[2] = Long.TYPE;
                    v242 = MethodType.methodType();
                    v244 = new Object[3];
                    v244[0] = v219;
                    v244[1] = "T";
                    v244[2] = v242;
                    v509 = InternalUtil.invokeMethodHandle();
                    v509 = InternalUtil.spreadOf();
                    v250 = NewGlobalRef(v509);
                    v509 = sub_46EF4360ED20(a1, 42529, v250);
                }
                v207 = new Object[3];
                v207[0] = v203;
                v212 = Long.valueOf();
                v207[1] = v212;
                v213 = Long.valueOf();
                v207[2] = v213;
                v217 = InternalUtil.invokeSpread();
                // label LABEL_202:
                if (v217 == 0) {
                    // label LABEL_306:
                    return;
                }
                // goto LABEL_203;
                v191 = env;
                v441 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
                v441[0] = v133;
                v441[1] = "T";
                v441[2] = v202;
                v509 = InternalUtil.invokeMethodHandle();
                v509 = InternalUtil.spreadOf();
                v447 = NewGlobalRef(v509);
                v509 = sub_46EF4360ED20(a1, 42528, v447);
                // label LABEL_119:
                v119 = env;
                v120 = NativeSupport.raw(a1, 3, Object.class, 0);
                v120[0] = v217;
                v126 = Long.valueOf();
                v120[1] = v126;
                v127 = Long.valueOf();
                v120[2] = v127;
                v131 = InternalUtil.invokeSpread();
                if (v131 != 0) {
                    Throw();
                } else {
                    v363 = env;
                    if (NullPointerException.class == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_135;
                // goto LABEL_187;
                // goto LABEL_186;
                v203 = NativeSupport.raw(a1);
                // goto LABEL_431;
            }
            v516 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v139 = env;
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            v154 = env;
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[1] = v162;
            v156[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v139 = env;
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156, v146);
            v168[0] = v112;
            v168[1] = "\u00f1";
            v168[2] = v166;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 42527, v174);
            // goto LABEL_19;
            // label LABEL_115:
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
            // goto LABEL_167;
            // goto LABEL_348;
            // label LABEL_167:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v114 = NativeSupport.raw(a1);
            v116 = env;
            if (Pl.class == 0) {
                // goto LABEL_290;
            }
            if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                if ((v114 instanceof Pl) == 0) {
                    // goto LABEL_347;
                }
                // goto LABEL_191;
            }
            // goto LABEL_118;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v131;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Boolean.class == 0) {
            // goto LABEL_115;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_115;
        }
        v510 = (int)(v36.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (((int)v510) == 0) {
            // goto LABEL_232;
        }
        // label LABEL_34:
        v511.m256i_i64[0] = hT.b ^ 0x1A68E96252B0;
        v511.m256i_i32[2] = 1;
        v511.m256i_i64[1] = new Object[v511.m256i_u32[2]];
        if (v511.m256i_i64[1] == 0) {
            return;
        }
        *(v511.m256i_u64[1]) = *v511.m256i_i8;
        v511.m256i_i64[0] = v511.m256i_i64[2];
        *(v511.m256i_u64[2]) = *(v511.m256i_u64[1]);
        v511.m256i_i64[1] = v511.m256i_i64[3];
        v511.m256i_i64[2] = Long.valueOf(v511.m256i_u64[2]);
        v511.m256i_i32[6] = 0;
        v511.m256i_i64[2] = v511.m256i_i64[3];
        v511.m256i_i64[3] = v511.m256i_i64[2];
        v511.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_305;
        }
        v510 = self.Y(v511);
        if (v510 != 0) {
            if (v510 != 0) {
                v511.m256i_i32[0] = v510;
                // goto LABEL_47;
                v292 = env;
                if (NullPointerException.class == 0) {
                    v293 = NativeSupport.raw(a1);
                    // label LABEL_274:
                    v116 = env;
                    if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
                        v325 = v293 instanceof Pl;
                        // goto LABEL_373;
                    }
                    v511.m256i_i64[0] = 0xC54036240A52B58F;
                    v511.m256i_i64[1] = v8;
                    if (((int)(NativeSupport.raw(42658, v509))) != 0) {
                        // label LABEL_277:
                        v297 = env;
                        v298 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v298[0] = v293;
                        if (Long.class == 0) {
                            // goto LABEL_314;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_314;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_314;
                        }
                        v304 = Long.valueOf();
                        v298[1] = v304;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        v305 = Long.valueOf();
                        v298[2] = v305;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_314;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_314;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_314;
                        }
                        v309 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (v309 != 0) {
                            Throw();
                            // label LABEL_314:
                            v328 = NativeSupport.exceptionOccurred();
                            // goto LABEL_371;
                        }
                        v484 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_314;
                        v328 = NativeSupport.raw(a1);
                        // label LABEL_371:
                        v205 = env;
                        v325 = NativeSupport.raw(a1, v328, Pl.class);
                        // label LABEL_373:
                        if (v325 != 0) {
                            // label LABEL_375:
                            v511.m256i_i64[0] = 0xC54036240A52B58F;
                            v511.m256i_i64[1] = v8;
                            if (((int)(NativeSupport.raw(42659, v509))) == 0) {
                                v407 = Object.lookup();
                                return;
                                v409 = new Class[3];
                                v409[0] = MethodHandles.Lookup.class;
                                v409[1] = String.class;
                                v409[2] = MethodType.class;
                                v416 = MethodType.methodType();
                                return;
                                v407.findStatic();
                                return;
                                v421 = new Class[3];
                                v421[0] = Object.class;
                                v421[1] = Long.TYPE;
                                v421[2] = Long.TYPE;
                                v430 = MethodType.methodType();
                                v432 = new Object[3];
                                v432[0] = v407;
                                v432[1] = "T";
                                v432[2] = v430;
                                v509 = InternalUtil.invokeMethodHandle();
                                v509 = InternalUtil.spreadOf();
                                v438 = NewGlobalRef(v509);
                                v509 = sub_46EF4360ED20(a1, 42659, v438);
                            }
                            v395 = new Object[3];
                            v395[0] = v328;
                            v400 = Long.valueOf();
                            v395[1] = v400;
                            v401 = Long.valueOf();
                            v395[2] = v401;
                            v405 = InternalUtil.invokeSpread();
                            // goto LABEL_202;
                        }
                        // goto LABEL_347;
                        // label LABEL_386:
                        NativeSupport.raw(a1);
                        // goto LABEL_347;
                        // label LABEL_370:
                        v328 = NativeSupport.raw(a1);
                        // goto LABEL_371;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_314;
                    }
                    if (lookup == 0) {
                        // goto LABEL_314;
                    }
                    v327 = Object.lookup();
                    // goto LABEL_314;
                    v297 = env;
                    if (Class.class == 0) {
                        // goto LABEL_370;
                    }
                    v365 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v297 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v365, 0, MethodHandles.Lookup.class);
                    v297 = env;
                    if (String.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v365, 1, String.class);
                    v297 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_370;
                    }
                    NativeSupport.raw(a1, v365, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_314;
                    }
                    v372 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    // goto LABEL_314;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_314;
                    }
                    v374 = env;
                    if (self.findStatic == 0) {
                        v328 = NativeSupport.raw(a1);
                        // goto LABEL_371;
                    }
                    v502 = NativeSupport.raw(a1, aBxes);
                    v327.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    v380 = env;
                    v381 = NativeSupport.raw(a1, 3, Class.class, 0, v502, v372, MethodHandles.Lookup.class, v509);
                    v380 = env;
                    NativeSupport.raw(a1, v381, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_369:
                        v392 = NativeSupport.exceptionOccurred();
                        // goto LABEL_475;
                    }
                    v386 = env;
                    if (Long.TYPE == 0) {
                        v392 = NativeSupport.raw(a1);
                        // goto LABEL_475;
                    }
                    v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v381[1] = v388;
                    v381[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_369;
                    }
                    v391 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_369;
                    }
                    v380 = env;
                    v486 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
                    v486[0] = v327;
                    v486[1] = "T";
                    v486[2] = v391;
                    v509 = InternalUtil.invokeMethodHandle();
                    v509 = InternalUtil.spreadOf();
                    v492 = NewGlobalRef(v509);
                    v509 = sub_46EF4360ED20(a1, 42658, v492);
                    // goto LABEL_277;
                    // goto LABEL_369;
                    v392 = NativeSupport.raw(a1);
                    // label LABEL_475:
                    if ((v392 instanceof Pl) != 0) {
                        // goto LABEL_375;
                    }
                    // label LABEL_477:
                    Throw(v392);
                    return;
                    // goto LABEL_416;
                    // label LABEL_290:
                    NativeSupport.raw(a1);
                    // label LABEL_291:
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_47:
                if (v392.j != 0) {
                    return;
                }
                // goto LABEL_51;
                v293 = NativeSupport.exceptionOccurred();
                // goto LABEL_274;
            }
            // label LABEL_232:
            v511.m256i_i64[0] = hT.b ^ 0xF33958B5160;
            v511.m256i_i32[2] = 1;
            if (Object.class == 0) {
                v114 = NativeSupport.exceptionOccurred();
                v311 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_347;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    // label LABEL_347:
                    Throw(v114);
                    return;
                }
                // goto LABEL_294;
            }
            v511.m256i_i64[1] = new Object[v511.m256i_u32[2]];
            if (v511.m256i_i64[1] != 0) {
                *(v511.m256i_u64[1]) = *v511.m256i_i8;
                v511.m256i_i64[0] = v511.m256i_i64[2];
                *(v511.m256i_u64[2]) = *(v511.m256i_u64[1]);
                v511.m256i_i64[1] = v511.m256i_i64[3];
                v255 = env;
                if (Long.valueOf == 0) {
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_240;
                }
                v511.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v511.m256i_u64[2]);
                v511.m256i_i32[6] = 0;
                v511.m256i_i64[2] = v511.m256i_i64[3];
                v511.m256i_i64[3] = v511.m256i_i64[2];
                v511.m256i_i64[1][0] = /*value unresolved*/ null;
                if (self != 0) {
                    self.s(v511);
                    return;
                } else {
                    v451 = env;
                    if (NullPointerException.class == 0) {
                        v257 = NativeSupport.raw(a1);
                        // goto LABEL_240;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v257 = NativeSupport.exceptionOccurred();
            // label LABEL_240:
            v205 = env;
            if (Pl.class == 0) {
                // goto LABEL_386;
            }
            if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                // goto LABEL_347;
            }
            // label LABEL_294:
            v511.m256i_i64[0] = 0xC54036240A52B58F;
            v511.m256i_i64[1] = v8;
            if (((int)(NativeSupport.raw(42531, v509))) == 0) {
                v330 = Object.lookup();
                return;
                v332 = new Class[3];
                v332[0] = MethodHandles.Lookup.class;
                v332[1] = String.class;
                v332[2] = MethodType.class;
                v339 = MethodType.methodType();
                return;
                v330.findStatic();
                return;
                v344 = new Class[3];
                v344[0] = Object.class;
                v344[1] = Long.TYPE;
                v344[2] = Long.TYPE;
                v353 = MethodType.methodType();
                v355 = new Object[3];
                v355[0] = v330;
                v355[1] = "T";
                v355[2] = v353;
                v509 = InternalUtil.invokeMethodHandle();
                v509 = InternalUtil.spreadOf();
                v361 = NewGlobalRef(v509);
                v509 = sub_46EF4360ED20(a1, 42531, v361);
            }
            v313 = new Object[3];
            v313[0] = v257;
            v318 = Long.valueOf();
            v313[1] = v318;
            v319 = Long.valueOf();
            v313[2] = v319;
            v323 = InternalUtil.invokeSpread();
            if (v323 == 0) {
                // goto LABEL_305;
            }
            // label LABEL_203:
            Throw();
            return;
        }
        // label LABEL_51:
        v511.m256i_i64[0] = 0xC54B1EBF0B64547A;
        v511.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(42660, v509))) == 0) {
            v260 = Object.lookup();
            return;
            v262 = new Class[3];
            v262[0] = MethodHandles.Lookup.class;
            v262[1] = String.class;
            v262[2] = MethodType.class;
            v269 = MethodType.methodType();
            return;
            v514 = v260.findStatic();
            return;
            v274 = new Class[2];
            v274[0] = Long.TYPE;
            v274[1] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v260;
            v284[1] = "T";
            v284[2] = v282;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 42660, v290);
        }
        v46 = new Object[2];
        v51 = Long.valueOf();
        v46[0] = v51;
        v52 = Long.valueOf();
        v46[1] = v52;
        v56 = InternalUtil.invokeSpread();
        v511.m256i_i64[0] = v56;
        v511.m256i_i64[1] = self;
        v511.m256i_i64[2] = 0xC54613257F0FC2B4;
        v511.m256i_i64[3] = v8;
        if (((int)(NativeSupport.raw(42661, v509))) == 0) {
            v453 = Object.lookup();
            return;
            v455 = new Class[3];
            v455[0] = MethodHandles.Lookup.class;
            v455[1] = String.class;
            v455[2] = MethodType.class;
            v462 = MethodType.methodType();
            return;
            v453.findStatic();
            return;
            v467 = new Class[2];
            v473 = GetStaticObjectField(Long.class);
            v467[0] = v473;
            v467[1] = Long.TYPE;
            v476 = MethodType.methodType();
            v478 = new Object[3];
            v478[0] = v453;
            v478[1] = "c";
            v478[2] = v476;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v482 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 42661, v482);
        }
        v58 = new Object[2];
        v63 = Long.valueOf();
        v58[0] = v63;
        v64 = Long.valueOf();
        v58[1] = v64;
        v68 = InternalUtil.invokeSpread();
        v511.m256i_i64[2] = v68;
        v511.m256i_i64[3] = CEb.W;
        v512 = 0;
        v512 = new CEb[0];
        if (v512 == 0) {
            return;
        }
        if (v511.m256i_i64[0] == 0) {
            // label LABEL_305:
            // goto LABEL_306;
        }
        v511.m256i_i64[0] = v511.m256i_i64[0].M(v511.m256i_u64[1]);
        self.j = v511.m256i_i64[0];
    }

    // native EA: 0x46ef3aba2ce0  ((La/Y5;)V)
    // lift confidence: low
    public void i(Y5 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v42;
            long v46;
            long v50;
            long v54;
            long v56;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v98;
            long v106;
            long v109;
            long v118;
            long v120;
            long v124;
            int v125;
            long v127;
            long v128;
            long v130;
            long v132;
            long v136;
            long v140;
            long v143;
            long v145;
            long v151;
            long v159;
            long v166;
            long v168;
            long v174;
            long v176;
            long v177;
            long v178;
            long v180;
            long v181;
            long v183;
            long v185;
            long v190;
            long v191;
            long v195;
            long v197;
            long v199;
            long v206;
            long v211;
            long v220;
            long v222;
            long v228;
            long v230;
            long v231;
            long v238;
            long v240;
            long v245;
            long v248;
            long v253;
            long v255;
            long v257;
            long v263;
            long v266;
            long v267;
            long v269;
            long v271;
            long v272;
            long v275;
            long v279;
            long v281;
            long v284;
            long v288;
            long v290;
            long v293;
            long v295;
            long v301;
            long v303;
            long v304;
            long v310;
            long v311;
            long v315;
            long v319;
            long v322;
            long v324;
            long v325;
            long v332;
            long v334;
            long v339;
            long v342;
            long v347;
            long v349;
            long v351;
            long v357;
            long v359;
            long v363;
            long v367;
            long v371;
            long v374;
            long v377;
            long v382;
            long v383;
            long v387;
            long v388;
            byte v390;
            long v392;
            long v394;
            long v401;
            long v409;
            long v416;
            long v418;
            long v424;
            long v426;
            long v430;
            long v434;
            long v438;
            long v443;
            long v445;
            long v452;
            long v460;
            long v467;
            long v469;
            long v475;
            long v477;
            long v481;
            long v485;
            long v489;
            int v491;
            int v492;
            long v494;
            long v496;
            byte v498;
            long v503;
            long v508;
            long v509;
            long v515;
            long v516;
            long v520;
            long v527;
            long v533;
            long v543;
            long v552;
            long v554;
            long v560;
            long v562;
            long v567;
            long v568;
            long v572;
            int v575;
            long v577;
            long v579;
            long v586;
            long v590;
            long v598;
            long v600;
            long v606;
            long v608;
            long v613;
            long v614;
            long v618;
            long v621;
            long v624;
            long v630;
            long v631;
            long v635;
            long v637;
            long v639;
            long v646;
            long v651;
            long v660;
            long v662;
            long v668;
            long v670;
            long v672;
            long v679;
            long v681;
            long v687;
            long v688;
            long v693;
            long v695;
            long v698;
            long v699;
            long v700;
            long v704;
            long v709;
            long v710;
            long v714;
            long v716;
            long v718;
            long v725;
            long v730;
            long v739;
            long v741;
            long v747;
            long v750;
            byte v753;
            long v755;
            long v756;
            long v762;
            long v763;
            long v769;
            long v770;
            long v774;
            long v776;
            long v777;
            long v779;
            long v781;
            long v782;
            long v788;
            long v792;
            long v797;
            long v799;
            long v800;
            long v805;
            long v808;
            long v810;
            long v816;
            long v818;
            long v825;
            long v827;
            long v833;
            long v834;
            long v839;
            long v841;
            long v844;
            long v846;
            long v852;
            long v855;
            long v857;
            long v864;
            long v869;
            long v878;
            long v880;
            long v887;
            long v893;
            long v897;
            long v899;
            long v902;
            long v905;
            long v908;
            long v916;
            long v917;
            long v919;
            long v920;
            long v921;
            long v924;
            long v926;
            long v927;

        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = hT.b ^ 0x7115086CD99B;
        if (((int)(NativeSupport.raw(42533, v916))) == 0) {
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
            v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "T";
            v82[2] = v80;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v88 = NewGlobalRef(v916);
            v916 = sub_46EF4360ED20(a1, 42533, v88);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v917 = (int)(v21.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v926 = v917;
        if (((int)(NativeSupport.raw(42534, v916))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v90 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v92[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v92[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v92[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v98 = MethodType.methodType();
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
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v120 = new Object[3];
            v120[0] = v90;
            v120[1] = "\u00f1";
            v120[2] = v118;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v124 = NewGlobalRef(v916);
            v916 = sub_46EF4360ED20(a1, 42534, v124);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v24 = new Object[3];
        v24[0] = self;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v29 = Long.valueOf();
        v24[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Long.valueOf();
        v24[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v917 = (int)(v34.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v924 = hT.b ^ 0x1A68E96252B0;
        if (((int)v926) == 0) {
            // goto LABEL_232;
        }
        if (((int)v917) != 0) {
            if (((int)(NativeSupport.raw(42536, v916))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v143 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v145 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v145[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v145[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v145[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v151 = MethodType.methodType();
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
                v143.findStatic();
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
                v159 = new Class[2];
                v159[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v159[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v166 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v168 = new Object[3];
                v168[0] = v143;
                v168[1] = "y";
                v168[2] = v166;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v916 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v916 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v174 = NewGlobalRef(v916);
                v916 = sub_46EF4360ED20(a1, 42536, v174);
            }
            v38 = new Object[2];
            v42 = Integer.valueOf();
            v38[0] = v42;
            v46 = Long.valueOf();
            v38[1] = v46;
            v50 = InternalUtil.invokeSpread();
            // goto LABEL_398;
            // goto LABEL_4;
        }
        v917 = 0;
        if (((int)(NativeSupport.raw(42537, v916))) != 0) {
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_153;
        }
        if (lookup == 0) {
            // goto LABEL_153;
        }
        v176 = Object.lookup();
        // goto LABEL_153;
        v230 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v231 = NativeSupport.raw(a1, 3, Class.class, 0);
        v230 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v231, 0, MethodHandles.Lookup.class);
        v230 = env;
        if (String.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v231, 1, String.class);
        v230 = env;
        if (MethodType.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v231, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_153;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // goto LABEL_153;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_153;
        }
        v240 = env;
        if (self.findStatic == 0) {
            v177 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        NativeSupport.raw(a1, "a");
        v176.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (Integer.class == 0) {
            // goto LABEL_153;
        }
        v245 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_231;
        }
        v920 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v230 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v248 = NativeSupport.raw(a1, 2, Class.class, 0);
        v248[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        v245 = env;
        if (Long.TYPE == 0) {
            // label LABEL_231:
            v177 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v253;
        if (MethodType.class == 0) {
            // goto LABEL_153;
        }
        v255 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v230 = env;
        if (Object.class == 0) {
            // label LABEL_227:
            v177 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v257 = NativeSupport.raw(a1, 3, Object.class, 0, v248, v238);
        v257[0] = v176;
        v257[1] = "y";
        v257[2] = v255;
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_153;
        }
        v916 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_153;
        }
        v916 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v263 = NewGlobalRef(v916);
        v916 = sub_46EF4360ED20(a1, 42537, v263);
        // label LABEL_105:
        v127 = env;
        if (Object.class == 0) {
            v181 = NativeSupport.raw(a1);
            // label LABEL_160:
            v183 = env;
            if (Pl.class == 0) {
                // label LABEL_354:
                NativeSupport.raw(a1);
                // goto LABEL_832;
            }
            if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
                // label LABEL_832:
                Throw(v181);
                // goto LABEL_4;
            }
            // goto LABEL_162;
        }
        v128 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_157:
        v181 = NativeSupport.exceptionOccurred();
        // goto LABEL_160;
        v132 = v130.method();
        v128[0] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_157;
        }
        v136 = Long.valueOf();
        v128[1] = v136;
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_157;
        }
        v140 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_153:
            v177 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v180 = env;
            if (Pl.class == 0) {
                // goto LABEL_831;
            }
            if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                // goto LABEL_832;
            }
            // label LABEL_162:
            if (((int)(NativeSupport.raw(42538, v916))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v197 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v199 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v199[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v199[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v199[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v206 = MethodType.methodType();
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
                v197.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v211 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v211[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v211[1] = Long.TYPE;
                v211[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v220 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v222 = new Object[3];
                v222[0] = v197;
                v222[1] = "T";
                v222[2] = v220;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v916 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v916 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v228 = NewGlobalRef(v916);
                v916 = sub_46EF4360ED20(a1, 42538, v228);
            }
            v185 = new Object[3];
            v185[0] = v177;
            v190 = Long.valueOf();
            v185[1] = v190;
            v191 = Long.valueOf();
            v185[2] = v191;
            v195 = InternalUtil.invokeSpread();
            if (v195 != 0) {
                // label LABEL_668:
                Throw();
            } else {
                // goto LABEL_648;
            }
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        if (self.intValue == 0) {
            // goto LABEL_153;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        while (1) {
            while (1) {
                // label LABEL_398:
                v917 = (0 ^ v195) ^ ((int)(v140.intValue()));
                if (((int)(NativeSupport.raw(42551, v916))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v443 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v445 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v445[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v445[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v445[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v452 = MethodType.methodType();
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
                    v443.findStatic();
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
                    v460 = new Class[2];
                    v460[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v460[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v467 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v469 = new Object[3];
                    v469[0] = v443;
                    v469[1] = "y";
                    v469[2] = v467;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v916 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v916 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v475 = NewGlobalRef(v916);
                    v916 = sub_46EF4360ED20(a1, 42551, v475);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v477 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v481 = Integer.valueOf();
                v477[0] = v481;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v485 = Long.valueOf();
                v477[1] = v485;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v489 = InternalUtil.invokeSpread();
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
                v491 = v917 ^ ((int)(v489.intValue()));
                v917 = v917 ^ ((int)(v489.intValue()));
                v492 = 0 + 1;
                if (v492 < 0x100) {
        }
                if (v917 != 0) {
                    if ((v917 == 1) || (v917 == 3)) {
                        // goto LABEL_4;
                    }
                    if (v917 != 2) {
                        // goto LABEL_647;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v503 = Long.valueOf(v924);
                    v924[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (hT.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.Y == 0) {
                        // goto LABEL_4;
                    }
                    if (self == 0) {
                        // goto LABEL_647;
                    }
                    v917 = self.Y(v924);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v917 == 0) {
                        // goto LABEL_4;
                    }
                    if (self == 0) {
                        v755 = env;
                        if (NullPointerException.class == 0) {
                            v178 = NativeSupport.raw(a1);
                            v496 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_733;
                            }
                            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                                if ((v178 instanceof Pl) == 0) {
                                    // goto LABEL_832;
                                }
                                // goto LABEL_800;
                            }
                            // goto LABEL_719;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_711:
                            v756 = NativeSupport.exceptionOccurred();
                            // goto LABEL_712;
                        }
                    }
                    if (hT.class == 0) {
                        // goto LABEL_705;
                    }
                    if (self.r == 0) {
                        // goto LABEL_705;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    if (((int)(NativeSupport.raw(42546, v916))) != 0) {
                        // label LABEL_469:
                        v508 = env;
                        if (Object.class == 0) {
                            v750 = NativeSupport.raw(a1);
                            // label LABEL_706:
                            v496 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_733;
                            }
                            if ((NativeSupport.raw(a1, v750, Pl.class)) == 0) {
                                v753 = v750 instanceof Pl;
                                // goto LABEL_799;
                            }
                            // label LABEL_719:
                            if (((int)(NativeSupport.raw(42547, v916))) != 0) {
                                // goto LABEL_720;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_738;
                            }
                            if (lookup == 0) {
                                // goto LABEL_738;
                            }
                            v776 = Object.lookup();
                            // goto LABEL_738;
                            v762 = env;
                            if (Class.class == 0) {
                                // goto LABEL_796;
                            }
                            v818 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v762 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_796;
                            }
                            NativeSupport.raw(a1, v818, 0, MethodHandles.Lookup.class);
                            v762 = env;
                            if (String.class == 0) {
                                // goto LABEL_796;
                            }
                            NativeSupport.raw(a1, v818, 1, String.class);
                            v762 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_796;
                            }
                            NativeSupport.raw(a1, v818, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_738;
                            }
                            v825 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            // goto LABEL_738;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_738;
                            }
                            v827 = env;
                            if (self.findStatic == 0) {
                                v777 = NativeSupport.raw(a1);
                                // goto LABEL_797;
                            }
                            v908 = NativeSupport.raw(a1, aBxes);
                            v776.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            if (Pl.class == 0) {
                                // label LABEL_795:
                                v178 = NativeSupport.exceptionOccurred();
                                // goto LABEL_734;
                            }
                            v833 = env;
                            v834 = NativeSupport.raw(a1, 3, Class.class, 0, v908, v825, MethodHandles.Lookup.class);
                            v833 = env;
                            NativeSupport.raw(a1, v834, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_794;
                            }
                            v839 = env;
                            if (Long.TYPE == 0) {
                                v852 = NativeSupport.raw(a1);
                                // goto LABEL_853;
                            }
                            v841 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v834[1] = v841;
                            v834[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_794;
                            }
                            v844 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_794;
                            }
                            v833 = env;
                            v846 = NativeSupport.raw(a1, 3, Object.class, 0, v834);
                            v846[0] = v776;
                            v846[1] = "T";
                            v846[2] = v844;
                            v916 = InternalUtil.invokeMethodHandle();
                            v916 = InternalUtil.spreadOf();
                            v899 = NewGlobalRef(v916);
                            v916 = sub_46EF4360ED20(a1, 42547, v899);
                            // label LABEL_720:
                            v762 = env;
                            v763 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v763[0] = v750;
                            if (Long.class == 0) {
                                // goto LABEL_738;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_738;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_738;
                            }
                            v769 = Long.valueOf();
                            v763[1] = v769;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            v770 = Long.valueOf();
                            v763[2] = v770;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_738;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_738;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_738;
                            }
                            v774 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_738;
                            }
                            if (v774 != 0) {
                                Throw();
                                // label LABEL_738:
                                v777 = NativeSupport.exceptionOccurred();
                                // goto LABEL_797;
                            }
                            v897 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_738;
                            v777 = NativeSupport.raw(a1);
                            // label LABEL_797:
                            v180 = env;
                            v753 = NativeSupport.raw(a1, v777, Pl.class);
                            // label LABEL_799:
                            if (v753 == 0) {
                                // goto LABEL_832;
                            }
                            // goto LABEL_800;
                            // label LABEL_831:
                            NativeSupport.raw(a1);
                            // goto LABEL_832;
                            // label LABEL_796:
                            v777 = NativeSupport.raw(a1);
                            // goto LABEL_797;
                            // label LABEL_794:
                            v852 = NativeSupport.exceptionOccurred();
                            // label LABEL_853:
                            if ((v852 instanceof Pl) == 0) {
                                // label LABEL_855:
                                Throw(v852);
                                // goto LABEL_4;
                            }
                            // label LABEL_801:
                            if (((int)(NativeSupport.raw(42548, v916))) != 0) {
                                // goto LABEL_658;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v855 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v857 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v857[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v857[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v857[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v864 = MethodType.methodType();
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
                            v855.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v869 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v869[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v869[1] = Long.TYPE;
                            v869[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v878 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v880 = new Object[3];
                            v880[0] = v855;
                            v880[1] = "T";
                            v880[2] = v878;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v916 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v916 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v747 = NewGlobalRef(v916);
                            // goto LABEL_830;
                            v852 = NativeSupport.raw(a1);
                            // goto LABEL_853;
                        }
                        v509 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v509[0] = v852;
                        v515 = Long.valueOf();
                        v509[1] = v515;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v516 = Long.valueOf();
                        v509[2] = v516;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v520 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v917 = (int)(v520.booleanValue());
                        if (((int)v917) != 0) {
                            // goto LABEL_531;
                        }
                        if (((int)(NativeSupport.raw(42549, v916))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v919 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v527 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v527[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v527[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v527[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v533 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (hT.class == 0) {
                                // goto LABEL_4;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_4;
                            }
                            v919 = v919.findStatic();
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
                            v543 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v543[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v543[1] = Long.TYPE;
                            v543[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v552 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v554 = new Object[3];
                            v554[0] = v919;
                            v554[1] = "\u00f1";
                            v554[2] = v552;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v916 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v916 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v560 = NewGlobalRef(v916);
                            v916 = sub_46EF4360ED20(a1, 42549, v560);
                        }
                        v562 = new Object[3];
                        v562[0] = self.h;
                        v567 = Long.valueOf();
                        v562[1] = v567;
                        v568 = Long.valueOf();
                        v562[2] = v568;
                        v572 = InternalUtil.invokeSpread();
                        v917 = v572.intValue();
                        v917 = 0;
                        if (v917 > 0) {
                            // label LABEL_531:
                            v927 = (int)(-v917);
                            do {
                                v921 = 0;
                                if (((int)(NativeSupport.raw(42550, v916))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v577 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v579 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v579[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v579[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v579[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v586 = MethodType.methodType();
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
                                    v577.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v590 = new Class[2];
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v590[0] = Long.TYPE;
                                    v590[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v598 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600 = new Object[3];
                                    v600[0] = v577;
                                    v600[1] = "T";
                                    v600[2] = v598;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v916 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v916 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v606 = NewGlobalRef(v916);
                                    v916 = sub_46EF4360ED20(a1, 42550, v606);
                                }
                                if (Object.class == 0) {
                                    break;
                                }
                                v608 = new Object[2];
                                if (Long.class == 0) {
                                    break;
                                }
                                if (Long.valueOf == 0) {
                                    break;
                                }
                                v613 = Long.valueOf();
                                v608[0] = v613;
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v614 = Long.valueOf();
                                v608[1] = v614;
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (InternalUtil.class == 0) {
                                    break;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    break;
                                }
                                v618 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (L1.class == 0) {
                                    break;
                                }
                                if (self.P == 0) {
                                    break;
                                }
                                if (v618 == 0) {
                                    // goto LABEL_647;
                                }
                                v917 = v618.P(v917, 0);
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v917 = v926;
                                if (((int)v921) >= 0xFF) {
                                } else {
                                    v125 = v921 + 1;
                                }
                                v917 = 1;
                                v575 = 1 + 1;
                            } while ((1 + ((int)v927)) != 0);
                        }
                        // goto LABEL_4;
                        // goto LABEL_711;
                        // label LABEL_705:
                        v750 = NativeSupport.exceptionOccurred();
                        // goto LABEL_706;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_711;
                    }
                    if (lookup == 0) {
                        // goto LABEL_711;
                    }
                    v779 = Object.lookup();
                    // goto LABEL_711;
                    v781 = env;
                    if (Class.class == 0) {
                        // goto LABEL_845;
                    }
                    v782 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v781 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_845;
                    }
                    NativeSupport.raw(a1, v782, 0, MethodHandles.Lookup.class);
                    v781 = env;
                    if (String.class == 0) {
                        // goto LABEL_845;
                    }
                    NativeSupport.raw(a1, v782, 1, String.class);
                    v781 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_845;
                    }
                    NativeSupport.raw(a1, v782, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_711;
                    }
                    v788 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    if (hT.class == 0) {
                        // goto LABEL_711;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_711;
                    }
                    v792 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, aBxes);
                        v919 = v779.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_711;
                        }
                        v797 = env;
                        v921 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v781 = env;
                        // label LABEL_845:
                        v756 = NativeSupport.raw(a1);
                        // goto LABEL_712;
                        NativeSupport.raw(a1, v799, 0, v800);
                        if (Long.class == 0) {
                            // goto LABEL_711;
                        }
                        v797 = env;
                        v805 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v799[1] = v805;
                        v799[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_711;
                        }
                        v808 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v781 = env;
                        v810 = NativeSupport.raw(a1, 3, Object.class, 0, v799, v788);
                        v810[0] = v779;
                        v810[1] = "\u00f1";
                        v810[2] = v808;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_711;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_711;
                        }
                        v916 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_711;
                        }
                        v916 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v816 = NewGlobalRef(v916);
                        v916 = sub_46EF4360ED20(a1, 42546, v816);
                        // goto LABEL_469;
                        // goto LABEL_845;
                        v756 = NativeSupport.raw(a1);
                    } else {
                        v756 = NativeSupport.raw(a1);
                    }
                    // label LABEL_712:
                    v621 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_716;
                    }
                    if ((NativeSupport.raw(a1, v756, Pl.class)) == 0) {
                        if ((v756 instanceof Pl) == 0) {
                            // goto LABEL_832;
                        }
                        // label LABEL_800:
                        // goto LABEL_801;
                    }
                    // goto LABEL_719;
                }
                // label LABEL_232:
                if (self == 0) {
                    v266 = env;
                    if (NullPointerException.class == 0) {
                        v494 = NativeSupport.raw(a1);
                        // label LABEL_447:
                        v496 = env;
                        if ((NativeSupport.raw(a1, v494, Pl.class)) == 0) {
                            v498 = v494 instanceof Pl;
                            // goto LABEL_655;
                        }
                        // label LABEL_580:
                        if (((int)(NativeSupport.raw(42539, v916))) != 0) {
                            // goto LABEL_581;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_652;
                        }
                        if (lookup == 0) {
                            // goto LABEL_652;
                        }
                        v670 = Object.lookup();
                        // goto LABEL_652;
                        v303 = env;
                        if (Class.class == 0) {
                            // goto LABEL_644;
                        }
                        v672 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v303 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        NativeSupport.raw(a1, v672, 0, MethodHandles.Lookup.class);
                        v303 = env;
                        if (String.class == 0) {
                            // goto LABEL_644;
                        }
                        NativeSupport.raw(a1, v672, 1, String.class);
                        v303 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_644;
                        }
                        NativeSupport.raw(a1, v672, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_652;
                        }
                        v679 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_652;
                        }
                        // goto LABEL_652;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_652;
                        }
                        v681 = env;
                        if (self.findStatic == 0) {
                            v700 = NativeSupport.raw(a1);
                            // goto LABEL_653;
                        }
                        v905 = NativeSupport.raw(a1, aBxes);
                        v670.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_652:
                            v700 = NativeSupport.exceptionOccurred();
                            // goto LABEL_653;
                        }
                        v687 = env;
                        v688 = NativeSupport.raw(a1, 3, Class.class, 0, v905, v679, MethodHandles.Lookup.class, v916);
                        v687 = env;
                        NativeSupport.raw(a1, v688, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_643:
                            v699 = NativeSupport.exceptionOccurred();
                            // goto LABEL_843;
                        }
                        v693 = env;
                        if (Long.TYPE == 0) {
                            v699 = NativeSupport.raw(a1);
                            // goto LABEL_843;
                        }
                        v695 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v688[1] = v695;
                        v688[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_643;
                        }
                        v698 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_643;
                        }
                        v687 = env;
                        v887 = NativeSupport.raw(a1, 3, Object.class, 0, v688);
                        v887[0] = v670;
                        v887[1] = "T";
                        v887[2] = v698;
                        v916 = InternalUtil.invokeMethodHandle();
                        v916 = InternalUtil.spreadOf();
                        v893 = NewGlobalRef(v916);
                        v916 = sub_46EF4360ED20(a1, 42539, v893);
                        // label LABEL_581:
                        v303 = env;
                        v624 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v624[0] = v494;
                        v630 = Long.valueOf();
                        v624[1] = v630;
                        v631 = Long.valueOf();
                        v624[2] = v631;
                        v635 = InternalUtil.invokeSpread();
                        if (v635 != 0) {
                            Throw();
                        } else {
                            // label LABEL_650:
                            v319 = env;
                            if (NullPointerException.class == 0) {
                                // label LABEL_697:
                                v700 = NativeSupport.raw(a1);
                                // goto LABEL_653;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_652;
                        // label LABEL_644:
                        v700 = NativeSupport.raw(a1);
                        // label LABEL_653:
                        v180 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_831;
                        }
                        v498 = NativeSupport.raw(a1, v700, Pl.class);
                        // label LABEL_655:
                        if (v498 == 0) {
                            // goto LABEL_832;
                        }
                        // goto LABEL_656;
                        // goto LABEL_643;
                        v699 = NativeSupport.raw(a1);
                        // label LABEL_843:
                        if ((v699 instanceof Pl) != 0) {
                            // goto LABEL_657;
                        }
                        // goto LABEL_855;
                        // goto LABEL_795;
                        // label LABEL_733:
                        NativeSupport.raw(a1);
                        // label LABEL_734:
                        // goto LABEL_832;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_578;
                    }
                }
                v494 = NativeSupport.exceptionOccurred();
                // goto LABEL_447;
                v917 = NativeSupport.getField(v699, v267);
                if (NativeSupport.hasException()) {
                    // label LABEL_578:
                    v178 = NativeSupport.exceptionOccurred();
                    v621 = env;
                    if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                        v390 = v178 instanceof Pl;
                        // goto LABEL_352;
                    }
                    // goto LABEL_580;
                    // label LABEL_716:
                    NativeSupport.raw(a1);
                    // goto LABEL_832;
                }
                if (v917 == 0) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(42540, v916))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_349;
                    }
                    if (lookup == 0) {
                        // goto LABEL_349;
                    }
                    v269 = Object.lookup();
                    // goto LABEL_349;
                    v271 = env;
                    if (Class.class == 0) {
                        // goto LABEL_445;
                    }
                    v272 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v271 = env;
                    // label LABEL_445:
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                    NativeSupport.raw(a1, v272, 2, v275);
                    if (methodType == 0) {
                        // goto LABEL_349;
                    }
                    v279 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_349;
                    }
                    // goto LABEL_349;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_349;
                    }
                    v281 = env;
                    if (self.findStatic == 0) {
                        v388 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    v902 = NativeSupport.raw(a1, aBxes);
                    v269.findStatic();
                    // goto LABEL_349;
                    v271 = env;
                    if (Class.class == 0) {
                        // goto LABEL_445;
                    }
                    v284 = NativeSupport.raw(a1, 2, Class.class, 0, v902, v279, MethodHandles.Lookup.class, v916);
                    if (Long.class == 0) {
                        // goto LABEL_349;
                    }
                    v288 = env;
                    if (Long.TYPE == 0) {
                        v388 = NativeSupport.raw(a1);
                        // label LABEL_350:
                        v183 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_354;
                        }
                        v390 = NativeSupport.raw(a1, v388, Pl.class);
                        // label LABEL_352:
                        if (v390 == 0) {
                            // goto LABEL_832;
                        }
                        // label LABEL_656:
                        // label LABEL_657:
                        if (((int)(NativeSupport.raw(42541, v916))) != 0) {
                            // label LABEL_658:
                            v704 = new Object[3];
                            v704[0] = v388;
                            v709 = Long.valueOf();
                            v704[1] = v709;
                            v710 = Long.valueOf();
                            v704[2] = v710;
                            v714 = InternalUtil.invokeSpread();
                            if (v714 != 0) {
                                // goto LABEL_668;
                            }
                            // label LABEL_647:
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                            // label LABEL_648:
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v716 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v718 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v718[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v718[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v718[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v725 = MethodType.methodType();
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
                        v716.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v730 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v730[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v730[1] = Long.TYPE;
                        v730[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v739 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v741 = new Object[3];
                        v741[0] = v716;
                        v741[1] = "T";
                        v741[2] = v739;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v916 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v916 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v747 = NewGlobalRef(v916);
                        // label LABEL_830:
                        v916 = sub_46EF4360ED20(a1, 42541, v747);
                        // goto LABEL_658;
                    }
                    v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v284[0] = v290;
                    v284[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_349;
                    }
                    v293 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_349;
                    }
                    v271 = env;
                    if (Object.class == 0) {
                        // goto LABEL_445;
                    }
                    v295 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
                    v295[0] = v269;
                    v295[1] = "T";
                    v295[2] = v293;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_349;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_349;
                    }
                    v916 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_349;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_349;
                    }
                    v916 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_349;
                    }
                    v301 = NewGlobalRef(v916);
                    v916 = sub_46EF4360ED20(a1, 42540, v301);
                }
                v303 = env;
                if (Object.class == 0) {
                    // goto LABEL_644;
                }
                v304 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_652;
                }
                if (Long.class == 0) {
                    // goto LABEL_652;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_652;
                }
                v310 = Long.valueOf();
                v304[0] = v310;
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v311 = Long.valueOf();
                v304[1] = v311;
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_652;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_652;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_652;
                }
                v315 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (CEb.class == 0) {
                    // goto LABEL_652;
                }
                if (CEb.class == 0) {
                    // goto LABEL_652;
                }
                v319 = env;
                if (CEb.W == 0) {
                    // goto LABEL_697;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (dh.class == 0) {
                    // goto LABEL_652;
                }
                if (self.w == 0) {
                    // goto LABEL_652;
                }
                if (v315 == 0) {
                    // goto LABEL_650;
                }
                v917 = v315.w(self, NativeSupport.raw(a1, CEb.class, CEb.W));
                if (NativeSupport.hasException()) {
                    // label LABEL_349:
                    v388 = NativeSupport.exceptionOccurred();
                    // goto LABEL_350;
                }
                if (((int)v926) == 0) {
                    v917 = 0;
                    // goto LABEL_4;
                }
                v927 = v917;
                if (((int)v917) != 0) {
                    break;
                }
                v917 = 0;
                if (((int)(NativeSupport.raw(42542, v916))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v392 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v394 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v394[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v394[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v394[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v401 = MethodType.methodType();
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
                    v392.findStatic();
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
                    v409 = new Class[2];
                    v409[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v409[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v416 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v418 = new Object[3];
                    v418[0] = v392;
                    v418[1] = "y";
                    v418[2] = v416;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v916 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v916 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v424 = NewGlobalRef(v916);
                    v916 = sub_46EF4360ED20(a1, 42542, v424);
                }
                v426 = new Object[2];
                v430 = Integer.valueOf();
                v426[0] = v430;
                v434 = Long.valueOf();
                v426[1] = v434;
                v438 = InternalUtil.invokeSpread();
                continue;
                // goto LABEL_4;
            }
            v917 = v927;
            if (((int)(NativeSupport.raw(42543, v916))) != 0) {
                // goto LABEL_317;
            }
            if (Object.class == 0) {
                // goto LABEL_333;
            }
            if (lookup == 0) {
                // goto LABEL_333;
            }
            v322 = Object.lookup();
            // goto LABEL_333;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_645;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v324 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_645;
            }
            NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
            v324 = env;
            if (String.class == 0) {
                // goto LABEL_645;
            }
            NativeSupport.raw(a1, v325, 1, String.class);
            v324 = env;
            if (MethodType.class == 0) {
                // goto LABEL_645;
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
                break;
            }
            NativeSupport.raw(a1, "a");
            v322.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (Integer.class == 0) {
                // goto LABEL_333;
            }
            v339 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_702;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v324 = env;
            if (Class.class == 0) {
                // label LABEL_645:
                v374 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v342 = NativeSupport.raw(a1, 2, Class.class, 0);
            v342[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            v339 = env;
            if (Long.TYPE == 0) {
                // label LABEL_702:
                v374 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v342[1] = v347;
            if (MethodType.class == 0) {
                // goto LABEL_333;
            }
            v349 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_645;
            }
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v342, v332);
            v351[0] = v322;
            v351[1] = "y";
            v351[2] = v349;
            v916 = InternalUtil.invokeMethodHandle();
            v916 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v916);
            v916 = sub_46EF4360ED20(a1, 42543, v357);
            // label LABEL_317:
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_645;
            }
            v359 = NativeSupport.raw(a1, 2, Object.class, 0);
            v363 = Integer.valueOf();
            v359[0] = v363;
            v367 = Long.valueOf();
            v359[1] = v367;
            v371 = InternalUtil.invokeSpread();
            continue;
            // label LABEL_333:
            v374 = NativeSupport.exceptionOccurred();
            // goto LABEL_334;
        }
        v374 = NativeSupport.raw(a1);
        // label LABEL_334:
        v183 = env;
        if (Pl.class == 0) {
            // goto LABEL_354;
        }
        if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
            // goto LABEL_832;
        }
        if (((int)(NativeSupport.raw(42544, v916))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v637 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v639 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v639[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v639[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v639[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v646 = MethodType.methodType();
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
            v637.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v651 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v651[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v651[1] = Long.TYPE;
            v651[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v660 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v662 = new Object[3];
            v662[0] = v637;
            v662[1] = "T";
            v662[2] = v660;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v916 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v668 = NewGlobalRef(v916);
            v916 = sub_46EF4360ED20(a1, 42544, v668);
        }
        v377 = new Object[3];
        v377[0] = v374;
        v382 = Long.valueOf();
        v377[1] = v382;
        v383 = Long.valueOf();
        v377[2] = v383;
        v387 = InternalUtil.invokeSpread();
        if (v387 != 0) {
            // goto LABEL_668;
        }
        // goto LABEL_648;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3abad650  (([Ljava/lang/Object;)La/CEs;)
    // lift confidence: low
    private CEs Y(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            int v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v57;
            long v58;
            long v60;
            long v62;
            long v64;
            long v71;
            long v76;
            long v85;
            long v87;
            long v93;
            long v100;
            long v102;
            long v105;
            long v110;
            long v117;
            long v123;
            long v126;
            long v128;
            long v134;
            long v136;
            long v138;
            long v141;
            long v146;
            long v152;
            long v159;
            long v162;
            long v164;
            long v170;
            long v173;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            byte v189;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v198;
            long v199;
            long v202;
            long v204;
            long v207;
            long v211;
            long v213;
            long v218;
            long v219;
            long v224;
            long v226;
            long v229;
            long v231;
            long v237;
            long v240;
            long v245;
            long v246;
            long v250;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v285;
            long v288;
            long v292;
            long v297;
            long v299;
            Object[] v300 = new Object[6];
            long v301;
            long v302;

        if (arg0 == 0) {
            // goto LABEL_226;
        }
        if (arg0.length <= 0) {
            // goto LABEL_227;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_82;
        }
        if (arg0[0] == 0) {
            // label LABEL_226:
            // label LABEL_227:
            return null;
        }
        v11 = arg0[0].longValue();
        v15 = hT.b ^ v11;
        v16 = v15 ^ 0x392A7626;
        if (((int)(NativeSupport.raw(42552, v297))) == 0) {
            v100 = Object.lookup();
            return null;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v110 = MethodType.methodType();
            v100.findStatic();
            v117 = new Class[2];
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v100;
            v128[1] = "T";
            v128[2] = v126;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 42552, v134);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v299 = (int)(v28.booleanValue());
        v299 = F2.K();
        if ((v299 == 0) && ((F2.K()) == 0)) {
            return null;
        }
        if (((int)(NativeSupport.raw(42554, v297))) == 0) {
            v136 = Object.lookup();
            return null;
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v146 = MethodType.methodType();
            v302 = v136.findStatic();
            return null;
            v152 = new Class[3];
            v152[0] = Object.class;
            v159 = GetStaticObjectField(Long.class);
            v152[1] = v159;
            v152[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v136;
            v164[1] = "\u00f1";
            v164[2] = v162;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 42554, v170);
        }
        v35 = new Object[3];
        v35[0] = v299;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v299 != 0) {
            // label LABEL_40:
            if ((v45 instanceof CEs) != 0) {
                if (Object.class == 0) {
                    // goto LABEL_48;
                }
                // goto LABEL_48;
                v50 = (int)v16;
                if (Integer.class == 0) {
                    // goto LABEL_48;
                }
                if (Integer.class == 0) {
                    // goto LABEL_48;
                }
                v54 = env;
                if (Integer.valueOf != 0) {
                    if (NativeSupport.hasException()) {
                        // label LABEL_48:
                        v57 = NativeSupport.exceptionOccurred();
                        // goto LABEL_49;
                    }
                    v301 = 3;
                    v193 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
                    if (((int)v16) != 0) {
        // [invalid target] (int)v16[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        v194 = v16 >> 16;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        v195 = Integer.valueOf(v194);
                        if (v16 >> 16) {
                            v16 >> 16[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (v45 != 0) {
                                v45[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                v198 = (v15 ^ 0x3CC5392A7626) >> 32;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                v199 = Integer.valueOf(v198);
                                if ((v15 ^ 0x3CC5392A7626) >> 32) {
        // [invalid target] (v15 ^ 0x3CC5392A7626) >> 32[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (hT.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (self.y == 0) {
                                        // goto LABEL_48;
                                    }
                                    v299 = self.y((v15 ^ 0x3CC5392A7626) >> 32);
                                    return null;
                                    // goto LABEL_48;
                                }
                            }
                        }
                    }
                    v202 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    v57 = NativeSupport.raw(a1);
                } else {
                    v57 = NativeSupport.raw(a1);
                }
                // label LABEL_49:
                v60 = env;
                if ((NativeSupport.raw(a1, v57, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(42557, v297))) == 0) {
                        v62 = Object.lookup();
                        return null;
                        v64 = new Class[3];
                        v64[0] = MethodHandles.Lookup.class;
                        v64[1] = String.class;
                        v64[2] = MethodType.class;
                        v71 = MethodType.methodType();
                        return null;
                        v62.findStatic();
                        return null;
                        v76 = new Class[3];
                        v76[0] = Object.class;
                        v76[1] = Long.TYPE;
                        v76[2] = Long.TYPE;
                        v85 = MethodType.methodType();
                        v87 = new Object[3];
                        v87[0] = v62;
                        v87[1] = "T";
                        v87[2] = v85;
                        v297 = InternalUtil.invokeMethodHandle();
                        v297 = InternalUtil.spreadOf();
                        v93 = NewGlobalRef(v297);
                        // label LABEL_260:
                        v297 = sub_46EF4360ED20(a1, 42557, v93);
                        // goto LABEL_215;
                    }
                    // goto LABEL_215;
                }
                // label LABEL_231:
                Throw(v57);
                return null;
                // label LABEL_230:
                NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            // label LABEL_82:
            // goto LABEL_227;
        }
        if ((v57 == 0) || ((v57 instanceof CEs) == 0)) {
            return null;
        }
        // goto LABEL_40;
        v58 = NativeSupport.exceptionOccurred();
        v173 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(42555, v297))) != 0) {
                // goto LABEL_146;
            }
            // label LABEL_165:
            v192 = NativeSupport.exceptionOccurred();
            // label LABEL_210:
            v60 = env;
            if (Pl.class == 0) {
                // goto LABEL_230;
            }
            v189 = NativeSupport.raw(a1, v192, Pl.class);
            // goto LABEL_212;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            // label LABEL_209:
            v192 = NativeSupport.raw(a1);
            // goto LABEL_210;
            NativeSupport.raw(a1, v204, 2, v207);
            if (methodType == 0) {
                // goto LABEL_165;
            }
            v211 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v213 = env;
            if (self.findStatic == 0) {
                v192 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v292 = NativeSupport.raw(a1, aBxes);
            v191.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v218 = env;
            v219 = NativeSupport.raw(a1, 3, Class.class, 0, v292, v211);
            v218 = env;
            NativeSupport.raw(a1, v219, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_208;
            }
            v224 = env;
            if (Long.TYPE == 0) {
                v237 = NativeSupport.raw(a1);
                // goto LABEL_269;
            }
            v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[1] = v226;
            v219[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            v229 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v218 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
            v231[0] = v191;
            v231[1] = "T";
            v231[2] = v229;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 42555, v288);
            // label LABEL_146:
            v176 = env;
            v177 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
            v177[0] = v58;
            v183 = Long.valueOf();
            v177[1] = v183;
            v184 = Long.valueOf();
            v177[2] = v184;
            v188 = InternalUtil.invokeSpread();
            if (v188 != 0) {
                Throw();
            } else {
                v285 = env;
                if (NullPointerException.class == 0) {
                    v192 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_165;
            // goto LABEL_209;
            // label LABEL_208:
            v237 = NativeSupport.exceptionOccurred();
            // label LABEL_269:
            if ((v237 instanceof Pl) == 0) {
                Throw(v237);
                return null;
            }
            // goto LABEL_214;
            v237 = NativeSupport.raw(a1);
            // goto LABEL_269;
            v58 = NativeSupport.exceptionOccurred();
            // label LABEL_160:
            // goto LABEL_231;
        }
        v189 = v58 instanceof Pl;
        // label LABEL_212:
        if (v189 == 0) {
            // goto LABEL_231;
        }
        // label LABEL_214:
        if (((int)(NativeSupport.raw(42556, v297))) == 0) {
            v253 = Object.lookup();
            return null;
            v255 = new Class[3];
            v255[0] = MethodHandles.Lookup.class;
            v255[1] = String.class;
            v255[2] = MethodType.class;
            v262 = MethodType.methodType();
            return null;
            v253.findStatic();
            return null;
            v267 = new Class[3];
            v267[0] = Object.class;
            v267[1] = Long.TYPE;
            v267[2] = Long.TYPE;
            v276 = MethodType.methodType();
            v278 = new Object[3];
            v278[0] = v253;
            v278[1] = "T";
            v278[2] = v276;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v297);
            // goto LABEL_260;
        }
        // label LABEL_215:
        v240 = new Object[3];
        v240[0] = v58;
        v245 = Long.valueOf();
        v240[1] = v245;
        v246 = Long.valueOf();
        v240[2] = v246;
        v250 = InternalUtil.invokeSpread();
        if (v250 != 0) {
            Throw();
            return null;
        }
        // goto LABEL_226;
    }

    // native EA: 0x46ef3abb0a90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean y(Object[] arg0) {
            byte v11;
            int v18;
            long v24;
            long v30;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v56;
            long v59;
            long v62;
            long v73;
            long v78;
            long v80;
            long v82;
            long v87;
            long v89;
            long v91;
            long v93;
            long v94;
            long v100;
            long v102;
            long v104;
            long v108;
            long v111;
            long v114;
            long v116;
            long v122;
            long v124;
            long v130;
            long v131;
            long v132;
            long v139;
            long v145;
            long v152;
            long v158;
            long v162;
            long v164;
            long v170;
            long v173;
            long v179;
            long v180;
            long v181;
            long v185;
            byte v187;
            long v190;
            long v191;
            long v197;
            long v201;
            long v205;
            long v209;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v225;
            long v230;
            long v231;
            long v236;
            long v240;
            long v246;
            long v253;
            long v259;
            long v262;
            long v264;
            long v270;
            long v273;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v290;
            long v291;
            long v297;
            long v298;
            long v302;
            long v304;
            long v305;
            long v307;
            long v310;
            long v313;
            long v317;
            long v319;
            long v324;
            long v325;
            long v330;
            long v332;
            long v336;
            long v337;
            long v340;
            long v348;
            long v350;
            long v355;
            long v359;
            long v361;
            long v366;
            long v368;
            long v371;
            long v372;
            long v378;
            long v379;
            long v383;
            long v385;
            long v386;
            long v388;
            long v390;
            long v397;
            long v399;
            long v404;
            long v405;
            long v410;
            long v412;
            long v416;
            long v417;
            long v420;
            long v421;
            long v427;
            long v428;
            long v432;
            long v434;
            long v435;
            long v437;
            long v439;
            long v446;
            long v448;
            long v453;
            long v454;
            long v459;
            long v461;
            long v465;
            long v467;
            long v473;
            long v476;
            long v482;
            long v483;
            long v487;
            long v490;
            long v492;
            long v499;
            long v504;
            long v507;
            long v515;
            long v517;
            long v523;
            long v525;
            long v527;
            long v530;
            long v536;
            long v538;
            long v540;
            long v542;
            long v547;
            long v553;
            long v556;
            long v558;
            long v560;
            long v562;
            long v563;
            long v569;
            long v571;
            long v576;
            long v578;
            long v584;
            long v587;
            long v589;
            long v595;
            long v597;
            long v602;
            long v603;
            long v607;
            byte v609;
            long v610;
            long v611;
            long v615;
            long v617;
            long v623;
            long v629;
            long v637;
            long v639;
            long v645;
            long v647;
            long v652;
            long v653;
            long v657;
            long v659;
            long v665;
            long v669;
            long v678;
            long v680;
            long v684;
            long v687;
            long v692;
            long v693;
            long v698;
            long v700;
            long v701;
            long v707;
            long v709;
            long v715;
            long v717;
            long v723;
            long v726;
            long v728;
            long v734;
            long v736;
            long v737;
            long v743;
            long v744;
            long v748;
            double v750;
            long v752;
            long v755;
            long v757;
            long v763;
            long v771;
            long v777;
            long v780;
            long v782;
            long v788;
            long v791;
            long v797;
            long v798;
            long v802;
            double v804;
            long v806;
            long v809;
            long v813;
            long v815;
            long v816;
            long v823;
            long v825;
            long v830;
            long v831;
            long v836;
            long v838;
            long v841;
            long v843;
            long v849;
            long v851;
            long v853;
            long v854;
            long v860;
            long v862;
            long v868;
            long v870;
            long v876;
            long v879;
            long v881;
            long v887;
            long v889;
            long v890;
            long v892;
            long v896;
            long v897;
            long v901;
            long v903;
            long v904;
            long v908;
            byte v910;
            long v911;
            long v913;
            long v919;
            long v920;
            long v924;
            long v926;
            long v928;
            long v931;
            long v933;
            long v934;
            long v941;
            long v943;
            long v948;
            long v949;
            long v954;
            long v956;
            long v959;
            long v961;
            long v967;
            long v968;
            long v971;
            byte v973;
            long v974;
            long v976;
            long v982;
            long v983;
            long v987;
            long v989;
            long v991;
            long v1025;
            long v1029;
            long v1032;
            long v1034;
            long v1041;
            long v1046;
            long v1055;
            long v1057;
            long v1077;
            long v1081;
            long v1083;
            long v1085;
            long v1089;
            long v1091;
            long v1099;
            long v1101;
            long v1115;
            long v1116;
            long v1117;
            long v1118;
            long v1121;

        if (arg0 == 0) {
            // goto LABEL_420;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_421;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_49:
            // goto LABEL_421;
        }
        if (arg0[2] == 0) {
            // goto LABEL_420;
        }
        arg0[2].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof CEs) == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_50;
        }
        if (arg0[0] == 0) {
            // label LABEL_420:
            // label LABEL_421:
            return false;
        }
        v18 = arg0[0].intValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_50:
            // goto LABEL_49;
        }
        if (arg0[3] == 0) {
            // goto LABEL_420;
        }
        arg0[3].intValue();
        if (((int)(NativeSupport.raw(42558, v1115))) == 0) {
            v1117 = Object.lookup();
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v1118 = MethodType.methodType();
            v1117.findStatic();
            v73 = new Class[2];
            v73[0] = Long.TYPE;
            v78 = env;
            NativeSupport.raw(a1, v73, 1, Long.TYPE);
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v1117;
            v82[1] = "T";
            v82[2] = v80;
            v1115 = InternalUtil.invokeMethodHandle();
            v1115 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42558, v87);
        }
        v24 = new Object[2];
        v30 = Long.valueOf();
        v31 = env;
        NativeSupport.raw(a1, v24, 0, v30);
        v32 = Long.valueOf();
        v24[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.booleanValue();
        if (((int)(NativeSupport.raw(42559, v1115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v1116 = Object.lookup();
            // goto LABEL_81;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v94 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v94, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v94, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            // goto LABEL_81;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_320;
            }
            v1077 = NativeSupport.raw(a1, aBxes);
            v1118 = v1116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (mx.class == 0) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v104 = NativeSupport.raw(a1, 2, Class.class, 0, v1077, v100, MethodHandles.Lookup.class, v1115);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v108 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_463;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[0] = v111;
            v104[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_319;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
            v116[0] = v1116;
            v116[1] = "c";
            v116[2] = v114;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v122 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42559, v122);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v41 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_246;
        }
        v47 = Long.valueOf();
        v41[0] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v48 = Long.valueOf();
        v41[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_246;
        }
        v52 = InternalUtil.invokeSpread();
        v54 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_47:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(42560, v1115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v1116 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (CallSite.class == 0) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v340 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v340, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v340, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v1117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (hT.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_320;
            }
            v348 = NativeSupport.raw(a1, aBxes);
            v1116 = v1116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (z1.class == 0) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v350 = NativeSupport.raw(a1, 3, Class.class, 0, v348, v1117, MethodHandles.Lookup.class);
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v350, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v108 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_463;
            }
            v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v350[1] = v355;
            v350[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v359 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_319;
            }
            v361 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
            v361[0] = v1116;
            v361[1] = "\u00f1";
            v361[2] = v359;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v366 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42560, v366);
        }
        v40 = env;
        if (Object.class == 0) {
            // label LABEL_247:
            v286 = NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        v124 = NativeSupport.raw(a1, 3, Object.class, 0, v41);
        v124[0] = v52;
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_246;
        }
        v130 = Long.valueOf();
        v131 = env;
        NativeSupport.raw(a1, v124, 1, v130);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v132 = Long.valueOf();
        v124[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_246;
        }
        v1116 = InternalUtil.invokeSpread();
        v54 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_47;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(42561, v1115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v1117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (CallSite.class == 0) {
                // goto LABEL_81;
            }
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_319;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v139, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, v139, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (hT.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v102 = env;
            NativeSupport.raw(a1, aBxes);
            v1118 = v1117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Boolean.class == 0) {
                // goto LABEL_81;
            }
            v108 = env;
            v1121 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v93 = env;
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v108 = env;
            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v152[1] = v158;
            v152[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v93 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v145);
            v164[0] = v1117;
            v164[1] = "\u00f1";
            v164[2] = v162;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v170 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42561, v170);
            // goto LABEL_152;
            // goto LABEL_319;
            // goto LABEL_463;
            // label LABEL_319:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_82;
            // label LABEL_463:
            v56 = NativeSupport.raw(a1);
            // label LABEL_82:
            v91 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // goto LABEL_844;
            }
            // goto LABEL_250;
            // goto LABEL_843;
            // label LABEL_320:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        // label LABEL_152:
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v173 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
        v173[0] = v1116;
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.class == 0) {
            // goto LABEL_246;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_246;
        }
        v179 = Long.valueOf();
        v180 = env;
        NativeSupport.raw(a1, v173, 1, v179);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v181 = Long.valueOf();
        v173[2] = v181;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_246;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_246;
        }
        v185 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        // label LABEL_246:
        v286 = NativeSupport.exceptionOccurred();
        // label LABEL_248:
        v288 = env;
        if (Pl.class == 0) {
            // goto LABEL_990;
        }
        if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
            // goto LABEL_991;
        }
        // label LABEL_250:
        if (((int)(NativeSupport.raw(42562, v1115))) != 0) {
            // goto LABEL_251;
        }
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        if (lookup == 0) {
            // goto LABEL_324;
        }
        v307 = Object.lookup();
        // goto LABEL_324;
        v290 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v310 = NativeSupport.raw(a1, 3, Class.class, 0);
        v290 = env;
        // label LABEL_287:
        v305 = NativeSupport.raw(a1);
        // goto LABEL_325;
        NativeSupport.raw(a1, v310, 2, v313);
        if (methodType == 0) {
            // goto LABEL_324;
        }
        v317 = Object.methodType();
        // goto LABEL_324;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        v319 = env;
        if (self.findStatic == 0) {
            v305 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        v1085 = NativeSupport.raw(a1, aBxes);
        v307.findStatic();
        if (Pl.class == 0) {
            // goto LABEL_878;
        }
        v324 = env;
        v325 = NativeSupport.raw(a1, 3, Class.class, 0, v1085, v317, MethodHandles.Lookup.class);
        v324 = env;
        NativeSupport.raw(a1, v325, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_286:
            v337 = NativeSupport.exceptionOccurred();
            // goto LABEL_480;
        }
        v330 = env;
        if (Long.TYPE == 0) {
            v337 = NativeSupport.raw(a1);
            // goto LABEL_480;
        }
        v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v325[1] = v332;
        v325[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_286;
        }
        v336 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        v324 = env;
        v530 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
        v530[0] = v307;
        v530[1] = "T";
        v530[2] = v336;
        v1115 = InternalUtil.invokeMethodHandle();
        v1115 = InternalUtil.spreadOf();
        v536 = NewGlobalRef(v1115);
        v1115 = sub_46EF4360ED20(a1, 42562, v536);
        // label LABEL_251:
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Object.class, 0);
        v291[0] = v286;
        v297 = Long.valueOf();
        v291[1] = v297;
        v298 = Long.valueOf();
        v291[2] = v298;
        v302 = InternalUtil.invokeSpread();
        v304 = env;
        if (NativeSupport.hasException()) {
            v305 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v302 != 0) {
                Throw(v302);
            } else {
                v368 = env;
                if (NullPointerException.class == 0) {
                    v305 = NativeSupport.raw(a1);
                    // label LABEL_325:
                    v288 = env;
                    if ((NativeSupport.raw(a1, v305, Pl.class)) == 0) {
                        // goto LABEL_991;
                    }
                    // goto LABEL_327;
                    // label LABEL_990:
                    NativeSupport.raw(a1);
                    // goto LABEL_991;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_324:
        v305 = NativeSupport.exceptionOccurred();
        // goto LABEL_325;
        // goto LABEL_287;
        // goto LABEL_286;
        v337 = NativeSupport.raw(a1);
        // label LABEL_480:
        if ((v337 instanceof Pl) == 0) {
            // goto LABEL_991;
        }
        // goto LABEL_327;
        v89 = NativeSupport.exceptionOccurred();
        v288 = env;
        if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
            // goto LABEL_991;
        }
        // goto LABEL_327;
        // goto LABEL_990;
        v187 = v185.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if ((v38 != 0) || (v187 != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(42563, v1115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_504;
            }
            if (lookup == 0) {
                // goto LABEL_504;
            }
            v1116 = Object.lookup();
            // goto LABEL_504;
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v191 = NativeSupport.raw(a1, 3, Class.class, 0);
            v190 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
            v190 = env;
            if (String.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v191, 1, String.class);
            v190 = env;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v191, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_504;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (hT.class == 0) {
                // goto LABEL_504;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_504;
            }
            v201 = env;
            if (self.findStatic == 0) {
                // goto LABEL_500;
            }
            v1081 = NativeSupport.raw(a1, aBxes);
            v1116 = v1116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (mx.class == 0) {
                // goto LABEL_504;
            }
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v205 = NativeSupport.raw(a1, 2, Class.class, 0, v1081, v197, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_504;
            }
            v209 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_501;
            }
            v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[0] = v211;
            v205[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_504;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            v190 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
            v216[0] = v1116;
            v216[1] = "c";
            v216[2] = v214;
            if (InternalUtil.class == 0) {
                // goto LABEL_504;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_504;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_504;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            v222 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42563, v222);
        }
        v224 = env;
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        v225 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_483;
        }
        if (Long.class == 0) {
            // goto LABEL_483;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_483;
        }
        v230 = Long.valueOf();
        v225[0] = v230;
        if (NativeSupport.hasException()) {
            // goto LABEL_504;
        }
        v231 = Long.valueOf();
        v225[1] = v231;
        if (NativeSupport.hasException()) {
            // goto LABEL_504;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_483;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_483;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_483;
        }
        v1116 = InternalUtil.invokeSpread();
        v236 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_245:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_505;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_504;
        }
        if (((int)(NativeSupport.raw(42564, v1115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_504;
            }
            if (lookup == 0) {
                // goto LABEL_504;
            }
            v1117 = Object.lookup();
            // goto LABEL_504;
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v240 = NativeSupport.raw(a1, 3, Class.class, 0);
            v190 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
            v190 = env;
            if (String.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v240, 1, String.class);
            v190 = env;
            if (MethodType.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v240, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_504;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (hT.class == 0) {
                // goto LABEL_504;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_504;
            }
            v201 = env;
            v1083 = NativeSupport.raw(a1, aBxes);
            v1117 = v1117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (z1.class == 0) {
                // goto LABEL_504;
            }
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_502;
            }
            v253 = NativeSupport.raw(a1, 3, Class.class, 0, v1083, v246, MethodHandles.Lookup.class);
            v190 = env;
            if (Object.class == 0) {
                // goto LABEL_502;
            }
            NativeSupport.raw(a1, v253, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_504;
            }
            v209 = env;
            v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v253[1] = v259;
            v253[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_504;
            }
            v262 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            v190 = env;
            v264 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
            v264[0] = v1117;
            v264[1] = "\u00f1";
            v264[2] = v262;
            if (InternalUtil.class == 0) {
                // goto LABEL_504;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_504;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_504;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_504;
            }
            v270 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42564, v270);
            // goto LABEL_235;
            // label LABEL_502:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_505;
            // label LABEL_501:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_505;
            // label LABEL_500:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_505;
        }
        // label LABEL_235:
        v224 = env;
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
        v273[0] = v1116;
        v278 = Long.valueOf();
        v273[1] = v278;
        v279 = Long.valueOf();
        v273[2] = v279;
        v283 = InternalUtil.invokeSpread();
        v236 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_245;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_504;
        }
        if (v18 < 0) {
            // goto LABEL_638;
        }
        if (((int)(NativeSupport.raw(42566, v1115))) != 0) {
            // goto LABEL_541;
        }
        if (Object.class == 0) {
            // goto LABEL_554;
        }
        if (lookup == 0) {
            // goto LABEL_554;
        }
        v560 = Object.lookup();
        // goto LABEL_554;
        v562 = env;
        v563 = NativeSupport.raw(a1, 3, Class.class, 0);
        v562 = env;
        NativeSupport.raw(a1, v563, 0, MethodHandles.Lookup.class);
        v562 = env;
        NativeSupport.raw(a1, v563, 1, String.class);
        v562 = env;
        NativeSupport.raw(a1, v563, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_554;
        }
        v569 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_554;
        }
        // goto LABEL_554;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_554;
        }
        v571 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v1117 = v560.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            if (Boolean.class == 0) {
                // goto LABEL_554;
            }
            v576 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v562 = env;
            if (Class.class == 0) {
                // goto LABEL_555;
            }
            v578 = NativeSupport.raw(a1, 3, Class.class, 0);
            v562 = env;
            if (Object.class == 0) {
                // goto LABEL_555;
            }
            NativeSupport.raw(a1, v578, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_554:
                v610 = NativeSupport.exceptionOccurred();
                // goto LABEL_559;
            }
            v576 = env;
            v584 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v578[1] = v584;
            v578[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_554;
            }
            v587 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            v562 = env;
            v589 = NativeSupport.raw(a1, 3, Object.class, 0, v578, v569);
            v589[0] = v560;
            v589[1] = "\u00f1";
            v589[2] = v587;
            if (InternalUtil.class == 0) {
                // goto LABEL_554;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_554;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_554;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            v595 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42566, v595);
            // label LABEL_541:
            v562 = env;
            v597 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
            v597[0] = v283;
            if (Long.class == 0) {
                // goto LABEL_554;
            }
            if (Long.class == 0) {
                // goto LABEL_554;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_554;
            }
            v602 = Long.valueOf();
            v597[1] = v602;
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            v603 = Long.valueOf();
            v597[2] = v603;
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_554;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_554;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_554;
            }
            v607 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            if (Boolean.class == 0) {
                // goto LABEL_554;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_554;
            }
            v609 = v607.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_554;
            }
            if (v609 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(42569, v1115))) == 0) {
                v615 = Object.lookup();
                return false;
                v617 = new Class[3];
                v617[0] = MethodHandles.Lookup.class;
                v617[1] = String.class;
                v617[2] = MethodType.class;
                v623 = MethodType.methodType();
                return false;
                v1116 = v615.findStatic();
                return false;
                v629 = new Class[2];
                v629[0] = Long.TYPE;
                v629[1] = Long.TYPE;
                v637 = MethodType.methodType();
                v639 = new Object[3];
                v639[0] = v615;
                v639[1] = "c";
                v639[2] = v637;
                v1115 = InternalUtil.invokeMethodHandle();
                v1115 = InternalUtil.spreadOf();
                v645 = NewGlobalRef(v1115);
                v1115 = sub_46EF4360ED20(a1, 42569, v645);
            }
            v647 = new Object[2];
            v652 = Long.valueOf();
            v647[0] = v652;
            v653 = Long.valueOf();
            v647[1] = v653;
            v1117 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(42570, v1115))) == 0) {
                v657 = Object.lookup();
                return false;
                v659 = new Class[3];
                v659[0] = MethodHandles.Lookup.class;
                v659[1] = String.class;
                v659[2] = MethodType.class;
                v665 = MethodType.methodType();
                return false;
                v1118 = v657.findStatic();
                return false;
                v669 = new Class[3];
                v669[0] = Object.class;
                v669[1] = Long.TYPE;
                v669[2] = Long.TYPE;
                v678 = MethodType.methodType();
                v680 = new Object[3];
                v680[0] = v657;
                v680[1] = "\u00f1";
                v680[2] = v678;
                v1115 = InternalUtil.invokeMethodHandle();
                v1115 = InternalUtil.spreadOf();
                v684 = NewGlobalRef(v1115);
                v1115 = sub_46EF4360ED20(a1, 42570, v684);
            }
            v687 = new Object[3];
            v687[0] = v1117;
            v692 = Long.valueOf();
            v687[1] = v692;
            v693 = Long.valueOf();
            v687[2] = v693;
            v611 = InternalUtil.invokeSpread();
            // label LABEL_638:
            if (((int)(NativeSupport.raw(42571, v1115))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_730;
                }
                if (lookup == 0) {
                    // goto LABEL_730;
                }
                v698 = Object.lookup();
                // goto LABEL_730;
                v700 = env;
                if (Class.class == 0) {
                    // goto LABEL_733;
                }
                v701 = NativeSupport.raw(a1, 3, Class.class, 0);
                v700 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_733;
                }
                NativeSupport.raw(a1, v701, 0, MethodHandles.Lookup.class);
                v700 = env;
                if (String.class == 0) {
                    // goto LABEL_733;
                }
                NativeSupport.raw(a1, v701, 1, String.class);
                v700 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_733;
                }
                NativeSupport.raw(a1, v701, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_730;
                }
                v707 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                // goto LABEL_730;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_730;
                }
                v709 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_731;
                }
                NativeSupport.raw(a1, aBxes);
                v1117 = v698.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                if (Double.class == 0) {
                    // goto LABEL_730;
                }
                v715 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_732;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v700 = env;
                if (Class.class == 0) {
                    // goto LABEL_733;
                }
                v717 = NativeSupport.raw(a1, 3, Class.class, 0);
                v700 = env;
                if (Object.class == 0) {
                    // goto LABEL_733;
                }
                NativeSupport.raw(a1, v717, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_730;
                }
                v715 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_732;
                }
                v723 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v717[1] = v723;
                v717[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_730;
                }
                v726 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                v700 = env;
                v728 = NativeSupport.raw(a1, 3, Object.class, 0, v717, v707);
                v728[0] = v698;
                v728[1] = "\u00f1";
                v728[2] = v726;
                if (InternalUtil.class == 0) {
                    // goto LABEL_730;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_730;
                }
                v1115 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_730;
                }
                v1115 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                v734 = NewGlobalRef(v1115);
                v1115 = sub_46EF4360ED20(a1, 42571, v734);
            }
            v736 = env;
            if (Object.class == 0) {
                // goto LABEL_740;
            }
            v737 = NativeSupport.raw(a1, 3, Object.class, 0);
            v737[0] = v611;
            if (Long.class == 0) {
                // goto LABEL_741;
            }
            if (Long.class == 0) {
                // goto LABEL_741;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_741;
            }
            v743 = Long.valueOf();
            v737[1] = v743;
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            v744 = Long.valueOf();
            v737[2] = v744;
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_741;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_741;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_741;
            }
            v748 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (Double.class == 0) {
                // goto LABEL_741;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_741;
            }
            v750 = v748.doubleValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (self == 0) {
                v752 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_739;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
            }
            if (hT.class == 0) {
                // goto LABEL_741;
            }
            v752 = env;
            v1116 = NativeSupport.raw(a1, self, self.U);
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (((int)(NativeSupport.raw(42572, v1115))) != 0) {
                // label LABEL_717:
                v736 = env;
                v791 = NativeSupport.raw(a1, 3, Object.class, 0);
                v791[0] = v1116;
                v797 = Long.valueOf();
                v791[1] = v797;
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                v798 = Long.valueOf();
                v791[2] = v798;
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                v802 = InternalUtil.invokeSpread();
                v804 = v802.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_730;
                }
                if (v804 > v750) {
                    return false;
                }
                if (((int)(NativeSupport.raw(42575, v1115))) != 0) {
                    // label LABEL_804:
                    v889 = env;
                    if (Object.class == 0) {
                        v928 = NativeSupport.raw(a1);
                        // label LABEL_847:
                        v288 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_990;
                        }
                        if ((NativeSupport.raw(a1, v928, Pl.class)) == 0) {
                            // goto LABEL_991;
                        }
                        // goto LABEL_849;
                    }
                    v890 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v890[0] = arg0[1];
                    // label LABEL_846:
                    v928 = NativeSupport.exceptionOccurred();
                    // goto LABEL_847;
                    v896 = v892.method();
                    v890[1] = v896;
                    v897 = Float.class.method();
                    v890[2] = v897;
                    v901 = InternalUtil.invokeSpread();
                    v901.booleanValue();
                    return false;
                    // goto LABEL_817;
                    // goto LABEL_846;
                    // label LABEL_817:
                    v903 = NativeSupport.exceptionOccurred();
                    // label LABEL_840:
                    v91 = env;
                    if (Pl.class == 0) {
                        // label LABEL_843:
                        NativeSupport.raw(a1);
                        // goto LABEL_844;
                    }
                    if ((NativeSupport.raw(a1, v903, Pl.class)) == 0) {
                        // goto LABEL_844;
                    }
                    // label LABEL_849:
                    if (((int)(NativeSupport.raw(42576, v1115))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_943;
                        }
                        if (lookup == 0) {
                            // goto LABEL_943;
                        }
                        v931 = Object.lookup();
                        // goto LABEL_943;
                        v933 = env;
                        if (Class.class == 0) {
                            // goto LABEL_904;
                        }
                        v934 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v933 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_904;
                        }
                        NativeSupport.raw(a1, v934, 0, MethodHandles.Lookup.class);
                        v933 = env;
                        if (String.class == 0) {
                            // goto LABEL_904;
                        }
                        NativeSupport.raw(a1, v934, 1, String.class);
                        v933 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_904;
                        }
                        NativeSupport.raw(a1, v934, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_943;
                        }
                        v941 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_943;
                        }
                        // goto LABEL_943;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_943;
                        }
                        v943 = env;
                        if (self.findStatic == 0) {
                            v971 = NativeSupport.raw(a1);
                            // label LABEL_945:
                            v288 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_990;
                            }
                            v973 = NativeSupport.raw(a1, v971, Pl.class);
                            // goto LABEL_947;
                        }
                        v1101 = NativeSupport.raw(a1, aBxes);
                        v1117 = v931.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_943:
                            v971 = NativeSupport.exceptionOccurred();
                            // goto LABEL_945;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_878;
                        }
                        v948 = env;
                        if (Class.class == 0) {
                            // goto LABEL_887;
                        }
                        v949 = NativeSupport.raw(a1, 3, Class.class, 0, v1101, v941, MethodHandles.Lookup.class);
                        v948 = env;
                        if (Object.class == 0) {
                            // goto LABEL_887;
                        }
                        NativeSupport.raw(a1, v949, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_877;
                        }
                        v954 = env;
                        if (Long.TYPE == 0) {
                            v967 = NativeSupport.raw(a1);
                            // goto LABEL_888;
                        }
                        v956 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v949[1] = v956;
                        v949[2] = Long.TYPE;
                        // label LABEL_877:
                        // label LABEL_888:
                        v973 = v967 instanceof Pl;
                        // label LABEL_947:
                        if (v973 == 0) {
                            // goto LABEL_991;
                        }
                        if (((int)(NativeSupport.raw(42577, v1115))) != 0) {
                            // goto LABEL_978;
                        }
                        v1032 = Object.lookup();
                        return false;
                        v1034 = new Class[3];
                        v1034[0] = MethodHandles.Lookup.class;
                        v1034[1] = String.class;
                        v1034[2] = MethodType.class;
                        v1041 = MethodType.methodType();
                        return false;
                        v1117 = v1032.findStatic();
                        return false;
                        v1046 = new Class[3];
                        v1046[0] = Object.class;
                        v1046[1] = Long.TYPE;
                        v1046[2] = Long.TYPE;
                        v1055 = MethodType.methodType();
                        v1057 = new Object[3];
                        v1057[0] = v1032;
                        v1057[1] = "T";
                        v1057[2] = v1055;
                        v1115 = InternalUtil.invokeMethodHandle();
                        v1115 = InternalUtil.spreadOf();
                        v1025 = NewGlobalRef(v1115);
                        // goto LABEL_977;
                        v948 = env;
                        if (Object.class == 0) {
                            // label LABEL_887:
                            v967 = NativeSupport.raw(a1);
                            // goto LABEL_888;
                        }
                        v961 = NativeSupport.raw(a1, 3, Object.class, 0, v949);
                        v961[0] = v931;
                        v961[1] = "T";
                        v961[2] = v959;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_877;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_877;
                        }
                        v1115 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_877;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_877;
                        }
                        v1115 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_877;
                        }
                        v974 = NewGlobalRef(v1115);
                        v1115 = sub_46EF4360ED20(a1, 42576, v974);
                    }
                    v933 = env;
                    v976 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v976[0] = v967;
                    v982 = Long.valueOf();
                    v976[1] = v982;
                    v983 = Long.valueOf();
                    v976[2] = v983;
                    v987 = InternalUtil.invokeSpread();
                    v989 = env;
                    if (NativeSupport.hasException()) {
                        v971 = NativeSupport.raw(a1);
                        // goto LABEL_945;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v987 != 0) {
                            Throw(v987);
                        } else {
                            v1029 = env;
                            if (NullPointerException.class == 0) {
                                v971 = NativeSupport.raw(a1);
                                // goto LABEL_945;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // goto LABEL_943;
                    // label LABEL_904:
                    v971 = NativeSupport.raw(a1);
                    // goto LABEL_945;
                }
                if (Object.class == 0) {
                    // goto LABEL_817;
                }
                if (lookup == 0) {
                    // goto LABEL_817;
                }
                v851 = Object.lookup();
                // goto LABEL_817;
                v853 = env;
                v854 = NativeSupport.raw(a1, 3, Class.class, 0);
                v853 = env;
                NativeSupport.raw(a1, v854, 0, MethodHandles.Lookup.class);
                v853 = env;
                NativeSupport.raw(a1, v854, 1, String.class);
                v853 = env;
                NativeSupport.raw(a1, v854, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_817;
                }
                v860 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_817;
                }
                // goto LABEL_817;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_817;
                }
                v862 = env;
                if (self.findStatic == 0) {
                    v903 = NativeSupport.raw(a1);
                    // goto LABEL_840;
                }
                NativeSupport.raw(a1, aBxes);
                v1116 = v851.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_817;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_817;
                }
                v868 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_838;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v853 = env;
                if (Class.class == 0) {
                    // goto LABEL_839;
                }
                v870 = NativeSupport.raw(a1, 3, Class.class, 0);
                v853 = env;
                if (Object.class == 0) {
                    // goto LABEL_839;
                }
                NativeSupport.raw(a1, v870, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_817;
                }
                v868 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_838:
                    v903 = NativeSupport.raw(a1);
                    // goto LABEL_840;
                }
                v876 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v870[1] = v876;
                v870[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_817;
                }
                v879 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_817;
                }
                v853 = env;
                v881 = NativeSupport.raw(a1, 3, Object.class, 0, v870, v860);
                v881[0] = v851;
                v881[1] = "T";
                v881[2] = v879;
                if (InternalUtil.class == 0) {
                    // goto LABEL_817;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_817;
                }
                v1115 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_817;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_817;
                }
                v1115 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_817;
                }
                v887 = NewGlobalRef(v1115);
                v1115 = sub_46EF4360ED20(a1, 42575, v887);
                // goto LABEL_804;
                // label LABEL_839:
                v903 = NativeSupport.raw(a1);
                // goto LABEL_840;
                // goto LABEL_741;
                // label LABEL_730:
                v806 = NativeSupport.exceptionOccurred();
                // goto LABEL_734;
                // label LABEL_741:
                v809 = NativeSupport.exceptionOccurred();
                // label LABEL_742:
                v540 = env;
                if ((NativeSupport.raw(a1, v809, Pl.class)) == 0) {
                    v904 = env;
                    // label LABEL_824:
                    v910 = NativeSupport.raw(a1, v809, Pl.class);
                    // label LABEL_911:
                    if (v910 == 0) {
                        // goto LABEL_991;
                    }
                    // goto LABEL_912;
                }
                // label LABEL_744:
                if (((int)(NativeSupport.raw(42573, v1115))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_903;
                    }
                    if (lookup == 0) {
                        // goto LABEL_903;
                    }
                    v813 = Object.lookup();
                    // goto LABEL_903;
                    v815 = env;
                    if (Class.class == 0) {
                        // goto LABEL_881;
                    }
                    v816 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v815 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_881;
                    }
                    NativeSupport.raw(a1, v816, 0, MethodHandles.Lookup.class);
                    v815 = env;
                    if (String.class == 0) {
                        // goto LABEL_881;
                    }
                    NativeSupport.raw(a1, v816, 1, String.class);
                    v815 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_881;
                    }
                    NativeSupport.raw(a1, v816, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_903;
                    }
                    v823 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_903;
                    }
                    // goto LABEL_903;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_903;
                    }
                    v825 = env;
                    if (self.findStatic == 0) {
                        v908 = NativeSupport.raw(a1);
                        // label LABEL_909:
                        v288 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_990;
                        }
                        v910 = NativeSupport.raw(a1, v908, Pl.class);
                        // goto LABEL_911;
                    }
                    v1099 = NativeSupport.raw(a1, aBxes);
                    v1117 = v813.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_903:
                        v908 = NativeSupport.exceptionOccurred();
                        // goto LABEL_909;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_878;
                    }
                    v830 = env;
                    if (Class.class == 0) {
                        // goto LABEL_822;
                    }
                    v831 = NativeSupport.raw(a1, 3, Class.class, 0, v1099, v823, MethodHandles.Lookup.class);
                    v830 = env;
                    if (Object.class == 0) {
                        // goto LABEL_822;
                    }
                    NativeSupport.raw(a1, v831, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_772;
                    }
                    v836 = env;
                    if (Long.TYPE == 0) {
                        v849 = NativeSupport.raw(a1);
                        // goto LABEL_823;
                    }
                    v838 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v831[1] = v838;
                    v831[2] = Long.TYPE;
                    // label LABEL_772:
                    // label LABEL_823:
                    v904 = env;
                    // goto LABEL_824;
                    v830 = env;
                    if (Object.class == 0) {
                        // label LABEL_822:
                        v849 = NativeSupport.raw(a1);
                        // goto LABEL_823;
                    }
                    v843 = NativeSupport.raw(a1, 3, Object.class, 0, v831);
                    v843[0] = v813;
                    v843[1] = "T";
                    v843[2] = v841;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_772;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_772;
                    }
                    v1115 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_772;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_772;
                    }
                    v1115 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_772;
                    }
                    v911 = NewGlobalRef(v1115);
                    v1115 = sub_46EF4360ED20(a1, 42573, v911);
                }
                v815 = env;
                v913 = NativeSupport.raw(a1, 3, Object.class, 0);
                v913[0] = v809;
                v919 = Long.valueOf();
                v913[1] = v919;
                v920 = Long.valueOf();
                v913[2] = v920;
                v924 = InternalUtil.invokeSpread();
                v926 = env;
                if (NativeSupport.hasException()) {
                    v908 = NativeSupport.raw(a1);
                    // goto LABEL_909;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v924 != 0) {
                        Throw(v924);
                    } else {
                        v991 = env;
                        if (NullPointerException.class == 0) {
                            v908 = NativeSupport.raw(a1);
                            // goto LABEL_909;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // goto LABEL_903;
                // label LABEL_881:
                v908 = NativeSupport.raw(a1);
                // goto LABEL_909;
                // label LABEL_818:
                NativeSupport.raw(a1);
                // goto LABEL_991;
                // label LABEL_740:
                v809 = NativeSupport.raw(a1);
                // goto LABEL_742;
            }
            if (Object.class == 0) {
                // goto LABEL_730;
            }
            if (lookup == 0) {
                // goto LABEL_730;
            }
            v755 = Object.lookup();
            // goto LABEL_730;
            v700 = env;
            if (Class.class == 0) {
                // goto LABEL_733;
            }
            v757 = NativeSupport.raw(a1, 3, Class.class, 0);
            v700 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_733;
            }
            NativeSupport.raw(a1, v757, 0, MethodHandles.Lookup.class);
            v700 = env;
            if (String.class == 0) {
                // goto LABEL_733;
            }
            NativeSupport.raw(a1, v757, 1, String.class);
            v700 = env;
            if (MethodType.class == 0) {
                // goto LABEL_733;
            }
            NativeSupport.raw(a1, v757, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_730;
            }
            v763 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            // goto LABEL_730;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_730;
            }
            v709 = env;
            NativeSupport.raw(a1, aBxes);
            v1117 = v755.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (Float.class == 0) {
                // goto LABEL_730;
            }
            v715 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_732;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v700 = env;
            v771 = NativeSupport.raw(a1, 3, Class.class, 0);
            v700 = env;
            NativeSupport.raw(a1, v771, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_730;
            }
            v715 = env;
            v777 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v771[1] = v777;
            v771[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_730;
            }
            v780 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            v700 = env;
            v782 = NativeSupport.raw(a1, 3, Object.class, 0, v771, v763);
            v782[0] = v755;
            v782[1] = "\u00f1";
            v782[2] = v780;
            if (InternalUtil.class == 0) {
                // goto LABEL_730;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_730;
            }
            v1115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_730;
            }
            v1115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_730;
            }
            v788 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42572, v788);
            // goto LABEL_717;
            // goto LABEL_733;
            // label LABEL_732:
            v806 = NativeSupport.raw(a1);
            // goto LABEL_734;
            // goto LABEL_733;
            // label LABEL_731:
            v806 = NativeSupport.raw(a1);
            // goto LABEL_734;
            // label LABEL_739:
            v809 = NativeSupport.raw(a1);
            // goto LABEL_742;
            // goto LABEL_555;
            // goto LABEL_555;
            v610 = NativeSupport.raw(a1);
        } else {
            v610 = NativeSupport.raw(a1);
        }
        // label LABEL_559:
        v556 = env;
        if ((NativeSupport.raw(a1, v610, Pl.class)) == 0) {
            if ((v610 instanceof Pl) == 0) {
                // goto LABEL_844;
            }
            // goto LABEL_409;
        }
        // goto LABEL_365;
        // goto LABEL_738;
        // label LABEL_555:
        v610 = NativeSupport.raw(a1);
        // goto LABEL_559;
        // goto LABEL_483;
        // label LABEL_504:
        v285 = NativeSupport.exceptionOccurred();
        // label LABEL_505:
        v556 = env;
        if ((NativeSupport.raw(a1, v285, Pl.class)) == 0) {
            if ((v285 instanceof Pl) == 0) {
                // goto LABEL_844;
            }
            // goto LABEL_365;
        }
        // goto LABEL_327;
        // label LABEL_738:
        NativeSupport.raw(a1);
        // label LABEL_844:
        Throw(v285);
        return false;
        // label LABEL_483:
        v538 = NativeSupport.exceptionOccurred();
        // goto LABEL_484;
        // label LABEL_499:
        v538 = NativeSupport.raw(a1);
        // label LABEL_484:
        v540 = env;
        if (Pl.class == 0) {
            // goto LABEL_818;
        }
        if ((NativeSupport.raw(a1, v538, Pl.class)) == 0) {
            v542 = env;
            // goto LABEL_496;
        }
        // label LABEL_327:
        if (((int)(NativeSupport.raw(42565, v1115))) != 0) {
            // goto LABEL_328;
        }
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        if (lookup == 0) {
            // goto LABEL_342;
        }
        v388 = Object.lookup();
        // goto LABEL_342;
        v371 = env;
        if (Class.class == 0) {
            // goto LABEL_362;
        }
        v390 = NativeSupport.raw(a1, 3, Class.class, 0);
        v371 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v390, 0, MethodHandles.Lookup.class);
        v371 = env;
        if (String.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v390, 1, String.class);
        v371 = env;
        if (MethodType.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v390, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_342;
        }
        v397 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_342;
        }
        // goto LABEL_342;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_342;
        }
        v399 = env;
        if (self.findStatic == 0) {
            v386 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v1089 = NativeSupport.raw(a1, aBxes);
        v388.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_342:
            v386 = NativeSupport.exceptionOccurred();
            // goto LABEL_363;
        }
        if (Pl.class == 0) {
            // label LABEL_878:
            v487 = NativeSupport.exceptionOccurred();
            // goto LABEL_879;
        }
        v404 = env;
        if (Class.class == 0) {
            // goto LABEL_494;
        }
        v405 = NativeSupport.raw(a1, 3, Class.class, 0, v1089, v397, MethodHandles.Lookup.class);
        v404 = env;
        if (Object.class == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, v405, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        v410 = env;
        if (Long.TYPE == 0) {
            v417 = NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v405[1] = v412;
        v405[2] = Long.TYPE;
        // label LABEL_361:
        // label LABEL_495:
        v542 = env;
        // label LABEL_496:
        if ((NativeSupport.raw(a1, v417, Pl.class)) == 0) {
            // goto LABEL_991;
        }
        // goto LABEL_365;
        v404 = env;
        if (Object.class == 0) {
            // label LABEL_494:
            v417 = NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        v547 = NativeSupport.raw(a1, 3, Object.class, 0, v405);
        v547[0] = v388;
        v547[1] = "T";
        v547[2] = v416;
        if (InternalUtil.class == 0) {
            // goto LABEL_361;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_361;
        }
        v1115 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_361;
        }
        v1115 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v553 = NewGlobalRef(v1115);
        v1115 = sub_46EF4360ED20(a1, 42565, v553);
        // label LABEL_328:
        v371 = env;
        if (Object.class == 0) {
            // label LABEL_362:
            v386 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v372 = NativeSupport.raw(a1, 3, Object.class, 0);
        v372[0] = v417;
        if (Long.class == 0) {
            // goto LABEL_342;
        }
        if (Long.class == 0) {
            // goto LABEL_342;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_342;
        }
        v378 = Long.valueOf();
        v372[1] = v378;
        if (NativeSupport.hasException()) {
            // goto LABEL_342;
        }
        v379 = Long.valueOf();
        v372[2] = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_342;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_342;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_342;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_342;
        }
        v383 = InternalUtil.invokeSpread();
        v385 = env;
        if (NativeSupport.hasException()) {
            v386 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_342;
        }
        if (v383 != 0) {
            Throw(v383);
            // goto LABEL_342;
        }
        v525 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_342;
        v386 = NativeSupport.raw(a1);
        // label LABEL_363:
        v288 = env;
        if (Pl.class == 0) {
            // goto LABEL_990;
        }
        if ((NativeSupport.raw(a1, v386, Pl.class)) == 0) {
            // goto LABEL_991;
        }
        // label LABEL_365:
        if (((int)(NativeSupport.raw(42567, v1115))) != 0) {
            // goto LABEL_366;
        }
        if (Object.class == 0) {
            // goto LABEL_380;
        }
        if (lookup == 0) {
            // goto LABEL_380;
        }
        v437 = Object.lookup();
        // goto LABEL_380;
        v420 = env;
        if (Class.class == 0) {
            // goto LABEL_406;
        }
        v439 = NativeSupport.raw(a1, 3, Class.class, 0);
        v420 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, v439, 0, MethodHandles.Lookup.class);
        v420 = env;
        if (String.class == 0) {
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, v439, 1, String.class);
        v420 = env;
        if (MethodType.class == 0) {
            // goto LABEL_406;
        }
        NativeSupport.raw(a1, v439, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_380;
        }
        v446 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        // goto LABEL_380;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_380;
        }
        v448 = env;
        if (self.findStatic == 0) {
            v435 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        v1091 = NativeSupport.raw(a1, aBxes);
        v437.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_380:
            v435 = NativeSupport.exceptionOccurred();
            // goto LABEL_407;
        }
        if (Pl.class == 0) {
            // goto LABEL_878;
        }
        v453 = env;
        if (Class.class == 0) {
            // goto LABEL_467;
        }
        v454 = NativeSupport.raw(a1, 3, Class.class, 0, v1091, v446, MethodHandles.Lookup.class);
        v453 = env;
        if (Object.class == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, v454, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_405:
            v473 = NativeSupport.exceptionOccurred();
            // goto LABEL_468;
        }
        v459 = env;
        if (Long.TYPE == 0) {
            v473 = NativeSupport.raw(a1);
            // label LABEL_468:
            if ((v473 instanceof Pl) != 0) {
                // goto LABEL_409;
            }
            // label LABEL_991:
            v968 = env;
            // goto LABEL_992;
        }
        v461 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v454[1] = v461;
        v454[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_405;
        }
        v465 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v453 = env;
        if (Object.class == 0) {
            // label LABEL_467:
            v473 = NativeSupport.raw(a1);
            // goto LABEL_468;
        }
        v467 = NativeSupport.raw(a1, 3, Object.class, 0, v454);
        v467[0] = v437;
        v467[1] = "T";
        v467[2] = v465;
        if (InternalUtil.class == 0) {
            // goto LABEL_405;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_405;
        }
        v1115 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_405;
        }
        v1115 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v558 = NewGlobalRef(v1115);
        v1115 = sub_46EF4360ED20(a1, 42567, v558);
        // label LABEL_366:
        v420 = env;
        if (Object.class == 0) {
            // label LABEL_406:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        v421 = NativeSupport.raw(a1, 3, Object.class, 0);
        v421[0] = v473;
        if (Long.class == 0) {
            // goto LABEL_380;
        }
        if (Long.class == 0) {
            // goto LABEL_380;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_380;
        }
        v427 = Long.valueOf();
        v421[1] = v427;
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v428 = Long.valueOf();
        v421[2] = v428;
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_380;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_380;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_380;
        }
        v432 = InternalUtil.invokeSpread();
        v434 = env;
        if (NativeSupport.hasException()) {
            v435 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_380;
        }
        if (v432 != 0) {
            Throw(v432);
            // goto LABEL_380;
        }
        v527 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_380;
        v435 = NativeSupport.raw(a1);
        // label LABEL_407:
        v288 = env;
        if (Pl.class == 0) {
            // goto LABEL_990;
        }
        if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
            // goto LABEL_991;
        }
        // label LABEL_409:
        if (((int)(NativeSupport.raw(42568, v1115))) == 0) {
            v490 = Object.lookup();
            return false;
            v492 = new Class[3];
            v492[0] = MethodHandles.Lookup.class;
            v492[1] = String.class;
            v492[2] = MethodType.class;
            v499 = MethodType.methodType();
            return false;
            v490.findStatic();
            return false;
            v504 = new Class[3];
            v507 = env;
            NativeSupport.raw(a1, v504, 0, Object.class);
            v504[1] = Long.TYPE;
            v504[2] = Long.TYPE;
            v515 = MethodType.methodType();
            v517 = new Object[3];
            v517[0] = v490;
            v517[1] = "T";
            v517[2] = v515;
            v1115 = InternalUtil.invokeMethodHandle();
            v1115 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v1115);
            v1115 = sub_46EF4360ED20(a1, 42568, v523);
        }
        v476 = new Object[3];
        v476[0] = v435;
        v482 = Long.valueOf();
        v476[1] = v482;
        v483 = Long.valueOf();
        v476[2] = v483;
        v487 = InternalUtil.invokeSpread();
        if (v487 == 0) {
            // goto LABEL_420;
        }
        // goto LABEL_879;
    }

    // native EA: 0x46ef3abbc910  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v33;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v133;
            long v134;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v187;
            long v189;
            long v195;
            long v197;
            long v204;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_147:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(42578, v204))) == 0) {
                        v33 = Object.lookup();
                        return;
                        v35 = new Class[3];
                        v38 = env;
                        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                        v35[1] = String.class;
                        v35[2] = MethodType.class;
                        v43 = MethodType.methodType();
                        v33.findStatic();
                        v50 = new Class[2];
                        v56 = GetStaticObjectField(Long.class);
                        v50[0] = v56;
                        v50[1] = Long.TYPE;
                        v59 = MethodType.methodType();
                        v61 = new Object[3];
                        v61[0] = v33;
                        v61[1] = "T";
                        v61[2] = v59;
                        v204 = InternalUtil.invokeMethodHandle();
                        v204 = InternalUtil.spreadOf();
                        v67 = NewGlobalRef(v204);
                        v204 = sub_46EF4360ED20(a1, 42578, v67);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.booleanValue();
                    if (v27 != 0) {
                        // goto LABEL_25;
                    }
                    // goto LABEL_62;
                    v69 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_81;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_62:
                    v69 = env;
                    v70 = NativeSupport.raw(a1, self, self.j);
                    if (v70 == 0) {
                        return;
                    }
                    // goto LABEL_194;
                    v72 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_194:
                    v72 = env;
                    if (self.j == 0) {
                        // goto LABEL_131;
                    }
                    v73 = NativeSupport.raw(a1, self, self.j);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_102;
                    }
                    if (self.G == 0) {
                        // goto LABEL_102;
                    }
                    if (v73 != 0) {
                        v73.G();
                        // label LABEL_25:
                        self.j = 0;
                        return;
                        // goto LABEL_102;
                    }
                    // label LABEL_129:
                    v72 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_102;
                    // label LABEL_131:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_102;
                    // goto LABEL_80;
                    // label LABEL_81:
                    v77 = NativeSupport.raw(a1);
                    // label LABEL_82:
                    v80 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                        v99 = env;
                        // label LABEL_98:
                        v103 = NativeSupport.raw(a1, v77, Pl.class);
                        // label LABEL_134:
                        if (v103 != 0) {
                            if (((int)(NativeSupport.raw(42580, v204))) == 0) {
                                v154 = Object.lookup();
                                return;
                                v156 = new Class[3];
                                v156[0] = MethodHandles.Lookup.class;
                                v156[1] = String.class;
                                v156[2] = MethodType.class;
                                v163 = MethodType.methodType();
                                return;
                                v154.findStatic();
                                return;
                                v168 = new Class[3];
                                v171 = env;
                                NativeSupport.raw(a1, v168, 0, Object.class);
                                v168[1] = Long.TYPE;
                                v168[2] = Long.TYPE;
                                v179 = MethodType.methodType();
                                v181 = new Object[3];
                                v181[0] = v154;
                                v181[1] = "T";
                                v181[2] = v179;
                                v204 = InternalUtil.invokeMethodHandle();
                                v204 = InternalUtil.spreadOf();
                                v187 = NewGlobalRef(v204);
                                v204 = sub_46EF4360ED20(a1, 42580, v187);
                            }
                            v140 = new Object[3];
                            v140[0] = v77;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v147 = Long.valueOf();
                            v140[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                // label LABEL_146:
                                Throw(v151);
                                return;
                            }
                            // goto LABEL_147;
                        }
                        // label LABEL_151:
                        Throw(v77);
                        return;
                    }
                    if (((int)(NativeSupport.raw(42579, v204))) != 0) {
                        // goto LABEL_85;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_102;
                    }
                    if (lookup == 0) {
                        // goto LABEL_102;
                    }
                    v105 = Object.lookup();
                    // goto LABEL_102;
                    v83 = env;
                    if (Class.class == 0) {
                        // goto LABEL_122;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v83 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v83 = env;
                    if (String.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v83 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_102;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    // goto LABEL_102;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_102;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v98 = NativeSupport.raw(a1);
                        // goto LABEL_132;
                    }
                    v197 = NativeSupport.raw(a1, aBxes);
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (Pl.class == 0) {
                        v151 = NativeSupport.exceptionOccurred();
                        // goto LABEL_146;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_121:
                    // label LABEL_191:
                    v99 = env;
                    // goto LABEL_98;
                    v121 = env;
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v189[0] = v105;
                    v189[1] = "T";
                    v189[2] = v133;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v195 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 42579, v195);
                    // label LABEL_85:
                    v83 = env;
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v84[0] = v134;
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    v95 = InternalUtil.invokeSpread();
                    v97 = env;
                    if (NativeSupport.hasException()) {
                        v98 = NativeSupport.raw(a1);
                        // label LABEL_132:
                        v138 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_151;
                        }
                        v103 = NativeSupport.raw(a1, v98, Pl.class);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v95 == 0) {
                            // goto LABEL_129;
                        }
                        Throw(v95);
                    }
                    // label LABEL_102:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_132;
                    // label LABEL_122:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_121;
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    // label LABEL_80:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_82;
                }
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3abbeab0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3abbeac0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3abbf250  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xEA8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hT.f == 0) {
            // goto LABEL_206;
        }
        v158 = hT.f.get(v9);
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
        if (hT.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hT.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hT.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hT.d, v40, 2);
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
        if (hT.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hT.g.get(v158);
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
            if (((int)(NativeSupport.raw(42581, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 42581, v119);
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
            if (((int)(NativeSupport.raw(42582, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 42582, v125);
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
                        if (((int)(NativeSupport.raw(42583, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x540068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 42583, v155);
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
            if (hT.class == 0) {
                // goto LABEL_185;
            }
            if (hT.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hT.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hT.class, hT.g);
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
        if (hT.f == 0) {
            // goto LABEL_206;
        }
        v158 = hT.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3abc1530  ((IJIIJ)I)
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

    // native EA: 0x46ef3abc1600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hT.a(v73);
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

    // native EA: 0x46ef3abc2200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hT.class == 0) {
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
        if (((int)(NativeSupport.raw(42584, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 42584, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(42585, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 42585, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(42586, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 42586, v86);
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

    // native EA: 0x46ef3abc3470  ((JJ)I)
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
        if (hT.class == 0) {
            // goto LABEL_138;
        }
        if (hT.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hT.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hT.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hT.l[0] != 0) {
            // goto LABEL_7;
        }
        if (hT.class == 0) {
            // goto LABEL_138;
        }
        if (hT.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hT.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hT.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hT.k[0] != 0) && ((hT.k[0] instanceof String) != 0)) {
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
                    v62 = ((-1) + ((v5 >> 35) & 0x7F)) + ((((-1) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hT.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hT.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hT.k[0].toCharArray();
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
                        if (hT.class == 0) {
                            break;
                        }
                        if (hT.l == 0) {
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
                        if (hT.l == 0) {
                            // goto LABEL_135;
                        }
                        hT.l[(int)v6] = v50;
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

    // native EA: 0x46ef3abc4330  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v83;
            long v85;
            long v86;
            long v88;
            long v89;
            long v91;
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
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            Object[] v287 = new Object[51];
            Object[] v304 = new Object[2];
            Object[] v306 = new Object[3];
            Object[] v309 = new Object[4];
            Object[] v311 = new Object[4];
            Object[] v313 = new Object[5];
            Object[] v316 = new Object[5];
            Object[] v319 = new Object[5];
            Object[] v322 = new Object[6];
            Object[] v325 = new Object[8];
            Object[] v378 = new Object[8];
            Object[] v381 = new Object[8];
            Object[] v394 = new Object[4];
            Object[] v395 = new Object[4];
            Object[] v396 = new Object[4];
            Object[] v397 = new Object[7];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[6];
            Object[] v402 = new Object[6];
            Object[] v403 = new Object[6];
            Object[] v404 = new Object[6];
            Object[] v405 = new Object[6];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[11];

        if (((int)(NativeSupport.raw(42587, v284))) != 0) {
            if (hT.k != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x26007D00650012);
            v284 = v46.intern();
            v48 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(env, 42587, v48);
            if (hT.k != 0) {
                // label LABEL_7:
                hT.k[0] = v284;
                hT.k[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(42588, v283))) != 0) {
                    if (hT.l != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v283 = v50.intern();
                    v52 = NewGlobalRef(v283);
                    v283 = sub_46EF4360ED20(env, 42588, v52);
                    if (hT.l != 0) {
                        // label LABEL_17:
                        hT.l[1] = v283;
                        if (((int)(NativeSupport.raw(42589, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x61002900090019);
                            v282 = v53.intern();
                            v55 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 42589, v55);
                        }
                        hT.k[2] = v282;
                        if (((int)(NativeSupport.raw(42590, v281))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x4A002100480008);
                            v281 = v56.intern();
                            v58 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 42590, v58);
                        }
                        hT.k[3] = v281;
                        if (((int)(NativeSupport.raw(42591, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x5200690001005F);
                            v280 = v59.intern();
                            v61 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 42591, v61);
                        }
                        hT.k[4] = v280;
                        hT.k[5] = Double.TYPE;
                        if (((int)(NativeSupport.raw(42592, v279))) != 0) {
                            if (hT.l != 0) {
                                // label LABEL_36:
                                hT.l[5] = v279;
                                if (((int)(NativeSupport.raw(42593, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v65 = NativeSupport.newString(stack);
                                    v278 = v65.intern();
                                    v67 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 42593, v67);
                                }
                                hT.k[6] = v278;
                                if (((int)(NativeSupport.raw(42594, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0xB002900770050);
                                    v277 = v68.intern();
                                    v70 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 42594, v70);
                                }
                                hT.k[7] = v277;
                                if (((int)(NativeSupport.raw(42595, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v71 = NativeSupport.newString(stack);
                                    v276 = v71.intern();
                                    v73 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 42595, v73);
                                }
                                hT.k[8] = v276;
                                if (((int)(NativeSupport.raw(42596, v275))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x19005C0010006C);
                                    v275 = v74.intern();
                                    v76 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 42596, v76);
                                }
                                hT.k[9] = v275;
                                if (((int)(NativeSupport.raw(42597, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(stack);
                                    v274 = v77.intern();
                                    v79 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 42597, v79);
                                }
                                hT.k[10] = v274;
                                if (((int)(NativeSupport.raw(42598, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    v80 = NativeSupport.newString(&0x2A0051006D006A);
                                    v273 = v80.intern();
                                    v82 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 42598, v82);
                                }
                                hT.k[11] = v273;
                                if (((int)(NativeSupport.raw(42599, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x31007B00200066);
                                    v272 = v83.intern();
                                    v85 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 42599, v85);
                                }
                                hT.k[12] = v272;
                                if (((int)(NativeSupport.raw(42600, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0x29005A0025001A);
                                    v271 = v86.intern();
                                    v88 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 42600, v88);
                                }
                                hT.k[13] = v271;
                                if (((int)(NativeSupport.raw(42601, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x26005400510044);
                                    v270 = v89.intern();
                                    v91 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 42601, v91);
                                }
                                hT.k[14] = v270;
                                hT.k[15] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(42602, v269))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v269 = v42.intern();
                                    v44 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 42602, v44);
                                }
                                if (hT.l != 0) {
                                    hT.l[15] = v269;
                                    if (((int)(NativeSupport.raw(42603, v268))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0xE007F006F005B);
                                        v268 = v92.intern();
                                        v94 = NewGlobalRef(v268);
                                        v268 = sub_46EF4360ED20(env, 42603, v94);
                                    }
                                    hT.k[16] = v268;
                                    if (((int)(NativeSupport.raw(42604, v267))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x30003400190028);
                                        v267 = v96.intern();
                                        v98 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 42604, v98);
                                    }
                                    hT.k[17] = v267;
                                    if (((int)(NativeSupport.raw(42605, v266))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x12001A003E0030);
                                        v266 = v100.intern();
                                        v102 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 42605, v102);
                                    }
                                    hT.k[18] = v266;
                                    if (((int)(NativeSupport.raw(42606, v265))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x55007F0052001B);
                                        v265 = v104.intern();
                                        v106 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 42606, v106);
                                    }
                                    hT.k[19] = v265;
                                    if (((int)(NativeSupport.raw(42607, v264))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x77007300110063);
                                        v264 = v108.intern();
                                        v110 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 42607, v110);
                                    }
                                    hT.k[20] = v264;
                                    hT.k[21] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(42608, v263))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v119 = NativeSupport.newString(stack);
                                        v263 = v119.intern();
                                        v121 = NewGlobalRef(v263);
                                        v263 = sub_46EF4360ED20(env, 42608, v121);
                                    }
                                    if (hT.l != 0) {
                                        hT.l[21] = v263;
                                        if (((int)(NativeSupport.raw(42609, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&5636208);
                                            v262 = v123.intern();
                                            v125 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 42609, v125);
                                        }
                                        hT.k[22] = v262;
                                        if (((int)(NativeSupport.raw(42610, v261))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x220069004A0047);
                                            v261 = v127.intern();
                                            v129 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 42610, v129);
                                        }
                                        hT.k[23] = v261;
                                        if (((int)(NativeSupport.raw(42611, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v260 = v131.intern();
                                            v133 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 42611, v133);
                                        }
                                        hT.k[24] = v260;
                                        if (((int)(NativeSupport.raw(42612, v259))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v259 = v135.intern();
                                            v137 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 42612, v137);
                                        }
                                        hT.k[25] = v259;
                                        if (((int)(NativeSupport.raw(42613, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v258 = v139.intern();
                                            v141 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 42613, v141);
                                        }
                                        hT.k[26] = v258;
                                        if (((int)(NativeSupport.raw(42614, v257))) != 0) {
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
                                            v143 = NativeSupport.newString(&0x57005E002E0051);
                                            v257 = v143.intern();
                                            v145 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 42614, v145);
                                        }
                                        hT.k[27] = v257;
                                        if (((int)(NativeSupport.raw(42615, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v256 = v147.intern();
                                            v149 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 42615, v149);
                                        }
                                        hT.k[28] = v256;
                                        if (((int)(NativeSupport.raw(42616, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v255 = v151.intern();
                                            v153 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 42616, v153);
                                        }
                                        hT.k[29] = v255;
                                        if (((int)(NativeSupport.raw(42617, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v254 = v155.intern();
                                            v157 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 42617, v157);
                                        }
                                        hT.k[30] = v254;
                                        if (((int)(NativeSupport.raw(42618, v253))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v253 = v159.intern();
                                            v161 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 42618, v161);
                                        }
                                        hT.k[31] = v253;
                                        if (((int)(NativeSupport.raw(42619, v252))) != 0) {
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
                                            v163 = NativeSupport.newString(stack);
                                            v252 = v163.intern();
                                            v165 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 42619, v165);
                                        }
                                        hT.k[32] = v252;
                                        if (((int)(NativeSupport.raw(42620, v251))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v251 = v167.intern();
                                            v169 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 42620, v169);
                                        }
                                        hT.k[33] = v251;
                                        if (((int)(NativeSupport.raw(42621, v250))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v250 = v171.intern();
                                            v173 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 42621, v173);
                                        }
                                        hT.k[34] = v250;
                                        if (((int)(NativeSupport.raw(42622, v249))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v249 = v175.intern();
                                            v177 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 42622, v177);
                                        }
                                        hT.k[35] = v249;
                                        if (((int)(NativeSupport.raw(42623, v248))) != 0) {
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
                                            v179 = NativeSupport.newString(&0x250015005D0023);
                                            v248 = v179.intern();
                                            v181 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 42623, v181);
                                        }
                                        hT.k[36] = v248;
                                        if (((int)(NativeSupport.raw(42624, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v247 = v183.intern();
                                            v185 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 42624, v185);
                                        }
                                        hT.k[37] = v247;
                                        if (((int)(NativeSupport.raw(42625, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v246 = v187.intern();
                                            v189 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 42625, v189);
                                        }
                                        hT.k[38] = v246;
                                        if (((int)(NativeSupport.raw(42626, v245))) != 0) {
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
                                            v191 = NativeSupport.newString(&0x25006900540032);
                                            v245 = v191.intern();
                                            v193 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 42626, v193);
                                        }
                                        hT.k[39] = v245;
                                        if (((int)(NativeSupport.raw(42627, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v244 = v195.intern();
                                            v197 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 42627, v197);
                                        }
                                        hT.k[40] = v244;
                                        if (((int)(NativeSupport.raw(42628, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v243 = v199.intern();
                                            v201 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 42628, v201);
                                        }
                                        hT.k[41] = v243;
                                        if (((int)(NativeSupport.raw(42629, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v242 = v203.intern();
                                            v205 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 42629, v205);
                                        }
                                        hT.k[42] = v242;
                                        if (((int)(NativeSupport.raw(42630, v241))) != 0) {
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
                                            v207 = NativeSupport.newString(&0x70033006E0079);
                                            v241 = v207.intern();
                                            v209 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 42630, v209);
                                        }
                                        hT.k[43] = v241;
                                        if (((int)(NativeSupport.raw(42631, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v240 = v211.intern();
                                            v213 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 42631, v213);
                                        }
                                        hT.k[44] = v240;
                                        if (((int)(NativeSupport.raw(42632, v239))) != 0) {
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
                                            v215 = NativeSupport.newString(&0x45005300370064);
                                            v239 = v215.intern();
                                            v217 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 42632, v217);
                                        }
                                        hT.k[45] = v239;
                                        if (((int)(NativeSupport.raw(42633, v238))) != 0) {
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
                                            v219 = NativeSupport.newString(&0x37002300770024);
                                            v238 = v219.intern();
                                            v221 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 42633, v221);
                                        }
                                        hT.k[46] = v238;
                                        if (((int)(NativeSupport.raw(42634, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v237 = v223.intern();
                                            v225 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 42634, v225);
                                        }
                                        hT.k[47] = v237;
                                        if (((int)(NativeSupport.raw(42635, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v236 = v227.intern();
                                            v229 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 42635, v229);
                                        }
                                        hT.k[48] = v236;
                                        if (((int)(NativeSupport.raw(42636, v235))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v235 = v231.intern();
                                            v233 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 42636, v233);
                                        }
                                        hT.k[49] = v235;
                                        return;
                                    }
        }
                                // label LABEL_198:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v279 = v62.intern();
                            v64 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 42592, v64);
                            if (hT.l != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_198;
                    }
                }
                // goto LABEL_198;
            }
        }
        // goto LABEL_198;
    }

    // native EA: 0x46ef3abc9640  ((JJ)Ljava/lang/Class;)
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

        v53 = hT.a(arg0);
        v54 = v53;
        if (hT.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hT.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hT.k[0] == 0) || (v15 = hT.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hT.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hT.class == 0) {
            // goto LABEL_41;
        }
        if (hT.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hT.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hT.class, hT.l);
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
        if (hT.class == 0) {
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
        if (hT.class == 0) {
            // goto LABEL_41;
        }
        if (hT.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hT.class, hT.k);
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

    // native EA: 0x46ef3abc9e20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3abca2a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.a == 0) {
            // goto LABEL_4;
        }
        v30 = hT.a(arg0);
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
                if (hT.class == 0) {
                    // goto LABEL_4;
                }
                if (hT.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hT.b(v30);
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

    // native EA: 0x46ef3abca680  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.a == 0) {
            // goto LABEL_4;
        }
        v150 = hT.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hT.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hT.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hT.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hT.k[0] != 0) {
            v16 = hT.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hT.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hT.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hT.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hT.l[0] != 0) {
                        v150 = hT.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hT.l[0] != 0) {
                            v150 = hT.l[0].substring(v151);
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
                            if (hT.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hT.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hT.b(v150);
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
                            if (hT.l[0] != 0) {
                                v150 = hT.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hT.l[0] != 0) {
                                    v150 = hT.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hT.l[0] != 0) {
                                        v150 = hT.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hT.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hT.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hT.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hT.k == 0) {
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
                                                if (hT.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hT.k[(int)v151] = v124;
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
                                                        if (hT.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hT.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hT.b(v150);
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
                                            if (hT.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hT.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(42637, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 42637, v94);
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
                                                if (((int)(NativeSupport.raw(42638, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 42638, v148);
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
                                            if (hT.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hT.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hT.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hT.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hT.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hT.b(&0x64FFD422A17E2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hT.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hT.class == 0) {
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
        v108 = hT.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hT.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hT.k[0].getKey();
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

    // native EA: 0x46ef3abcc660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3abccde0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.a == 0) {
            // goto LABEL_4;
        }
        v37 = hT.a(arg0);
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
                if (hT.class == 0) {
                    // goto LABEL_4;
                }
                if (hT.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hT.b(v37);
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

    // native EA: 0x46ef3abcd240  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.a == 0) {
            // goto LABEL_4;
        }
        v315 = hT.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hT.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hT.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hT.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hT.k[0] == 0) || (v16 = hT.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hT.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hT.k[0] != 0) {
                v315 = hT.k[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.b == 0) {
            // goto LABEL_4;
        }
        v315 = hT.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
                if (hT.class == 0) {
                    // goto LABEL_4;
                }
                if (hT.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hT.b(v315);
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
        if (hT.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hT.a == 0) {
                // goto LABEL_4;
            }
            v315 = hT.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42639, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 42639, v105);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hT.b(&0x64FFD422A17E2);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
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
                            if (hT.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hT.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hT.b(v315);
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
                        if (hT.k == 0) {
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
                        if (hT.k == 0) {
                            // goto LABEL_289;
                        }
                        hT.k[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(42640, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 42640, v172);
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
                        if (((int)(NativeSupport.raw(42641, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 42641, v197);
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
                        if (hT.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hT.k[0].getName();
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
                        if (hT.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hT.k[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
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
                                if (((int)(NativeSupport.raw(42642, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 42642, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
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
                        if (hT.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hT.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hT.b(&0x64FFD422A17E2);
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
            if (hT.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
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
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3abd0760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 89)) > 0x11) || (, !(_bittest(&132097, (int)(v139 - 89))))) {
            if (((int)v139) != 234) {
                if (hT.class == 0) {
                    // goto LABEL_19;
                }
                if (hT.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hT.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hT.class, hT.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hT.k == 0) {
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
                v139 = NativeSupport.raw(a1, hT.class, hT.k);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hT.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hT.class, hT.a, arg4);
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
                                    if (v139 == 84) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 241) {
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
        if (hT.class == 0) {
            // goto LABEL_19;
        }
        if (hT.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hT.class, hT.c, arg4);
        v20 = env;
        if (hT.k == 0) {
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
        v139 = NativeSupport.raw(a1, hT.class, hT.k);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hT.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hT.class, hT.a, arg4);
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
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 99:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 89:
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
        if (((int)(NativeSupport.raw(42643, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 42643, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(42644, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 42644, v111);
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
        if (((int)(NativeSupport.raw(42645, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 42645, v114);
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

    // native EA: 0x46ef3abd2570  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hT.a(arg0);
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

    // native EA: 0x46ef3abd2bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hT.class == 0) {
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
        if (hT.class == 0) {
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
        if (((int)(NativeSupport.raw(42646, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 42646, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(42647, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 42647, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(42648, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 42648, v79);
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
            super.<init>(v86, hT.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3abd3da0  (()V)
    // lift confidence: low
    private static void _6e0c1a67e4248b65a6515707c33466e1() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v124;
            long v129;
            long v131;
            long v132;
            long v134;
            long v144;
            long v145;
            long v147;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            int v168;
            int v177;
            int v182;
            int v184;
            int v186;
            long v188;
            int v189;
            long v191;
            int v192;
            long v194;
            int v195;
            long v197;
            int v198;
            int v200;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v224;
            long v231;
            long v236;
            long v238;
            long v240;
            long v241;
            long v243;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            int v264;
            int v267;
            long v276;
            long v283;
            long v284;
            long v285;
            long v286;
            long v290;
            long v291;
            long v304;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            int v363;
            int v366;
            Object[] v367 = new Object[2];
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v374 = new Object[4];
            Object[] v376 = new Object[4];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[83];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v283 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v283 == 0) {
            // goto LABEL_317;
        }
        v283 = v283.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Nz == 0) {
            // goto LABEL_4;
        }
        v283 = odd.Nz(v283);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hT.class == 0) {
            // goto LABEL_4;
        }
        if (hT.b == 0) {
            // goto LABEL_4;
        }
        hT.b = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 50;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v283 = new Object[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hT.k == 0) {
            // goto LABEL_4;
        }
        hT.k = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 50;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v283 = new String[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hT.l == 0) {
            // goto LABEL_4;
        }
        hT.l = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hT.a == 0) {
            // goto LABEL_4;
        }
        hT.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hT.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hT.b ^ 0x5CAA947D302F;
        if (((int)(NativeSupport.raw(42649, v316))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v316 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v316);
            v24 = sub_46EF4360ED20(env, 42649, v44);
        }
        v283 = Cipher.getInstance(v24);
        v284 = (int)(((int)(v283 >>> 32)) >>> 32);
        v284 = 2;
        if (((int)(NativeSupport.raw(42650, v315))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v315 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v315);
            v29 = sub_46EF4360ED20(env, 42650, v47);
        }
        v285.m256i_i64[0] = v29;
        v285.m256i_i64[0] = SecretKeyFactory.getInstance(v285);
        v285.m256i_i32[2] = 8;
        v33 = new byte[8];
        v285.m256i_i64[1] = v33;
        if (v33 != 0) {
            v285.m256i_i64[2] = v33;
            v285.m256i_i32[6] = 0;
            v35 = HIBYTE(hT.b);
            v286 = (int)(((int)(v35 >>> 32)) >>> 32);
            v304 = (byte)v35;
            v286 = (byte)v35;
            if ((v285.m256i_i32[6] >= v33.length) || (v285.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v285.m256i_u32[6], 1, v286);
            do {
                v285.m256i_i64[2] = v285.m256i_i64[1];
                v285.m256i_i32[6] = 1;
                v286 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v285.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v285.m256i_i64[1].length;
                if ((v285.m256i_i32[6] >= v52) || (v285.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                if (0 >= 0xFF) {
                    v366 = *v285.m256i_i8;
                    *v285.m256i_i8 = v366;
                } else {
                    v49 = 0 + 1;
                }
                v285.m256i_i32[4] = ++v39;
                v285.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = new DESKeySpec();
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v285.m256i_u64[2]) = *(v285.m256i_u64[1]);
            v285.m256i_i64[1] = v285.m256i_i64[3];
            v285.m256i_i64[2] = v285.m256i_i64[3];
            v285.m256i_i64[3] = v285.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v285.m256i_i64[0] = v285.m256i_i64[0].generateSecret(v285.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v285.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v59;
            v285.m256i_i32[6] = 8;
            v285.m256i_i64[3] = new byte[8];
            if (v285.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v283.init(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42651, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v314);
                v64 = sub_46EF4360ED20(env, 42651, v79);
            }
            v284 = -1;
            if (((int)(NativeSupport.raw(42652, v313))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v313);
                v65 = sub_46EF4360ED20(env, 42652, v82);
            }
            v285.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v284 = v64.getBytes(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285.m256i_i64[0] = v284;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v284 = v283.doFinal(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hT.class == 0) {
                // goto LABEL_4;
            }
            if (hT.a == 0) {
                // goto LABEL_4;
            }
            v284 = hT.a(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v284 == 0) {
                // goto LABEL_317;
            }
            v284 = v284.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (hT.class == 0) {
                // goto LABEL_4;
            }
            if (hT.c == 0) {
                // goto LABEL_4;
            }
            hT.c = v284;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hT.class == 0) {
                // goto LABEL_4;
            }
            if (hT.g == 0) {
                // goto LABEL_4;
            }
            hT.g = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42653, v312))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v312);
                v93 = sub_46EF4360ED20(env, 42653, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v283 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v284 = (int)(((int)(v283 >>> 32)) >>> 32);
            v284 = 2;
            if (((int)(NativeSupport.raw(42654, v311))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v311);
                v101 = sub_46EF4360ED20(env, 42654, v104);
            }
            v285.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[0] = SecretKeyFactory.getInstance(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285.m256i_i32[2] = 8;
            v108 = new byte[8];
            v285.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v108;
            v285.m256i_i32[6] = 0;
            v286 = __PAIR64__((int)(v35 >>> 32), v304);
            if ((v285.m256i_i32[6] >= v108.length) || (v285.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v285.m256i_u32[6], 1, v286);
            do {
                v285.m256i_i64[2] = v285.m256i_i64[1];
                v285.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v286 = (int)(((int)(v116 >>> 32)) >>> 32);
                v286 = (byte)v116;
                if (v285.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v285.m256i_i64[1].length;
                if ((v285.m256i_i32[6] >= v117) || (v285.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                if (v76 >= 0xFF) {
                    v363 = *v285.m256i_i8;
                    *v285.m256i_i8 = v363;
                } else {
                    ++v76;
                }
                v285.m256i_i32[4] = ++v112;
                v285.m256i_i32[6] = 8;
                v111 = 8 + 8;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = new DESKeySpec();
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v285.m256i_u64[2]) = *(v285.m256i_u64[1]);
            v285.m256i_i64[1] = v285.m256i_i64[3];
            v285.m256i_i64[2] = v285.m256i_i64[3];
            v285.m256i_i64[3] = v285.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v285.m256i_i64[0] = v285.m256i_i64[0].generateSecret(v285.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v124 = new IvParameterSpec();
            v285.m256i_i64[1] = v124;
            if (v124 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v124;
            v285.m256i_i32[6] = 8;
            v285.m256i_i64[3] = new byte[8];
            if (v285.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v283.init(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v283 = 39;
            v129 = new long[39];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v283 = 0;
            if (((int)(NativeSupport.raw(42655, v310))) != 0) {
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
                v132 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v310 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v310);
                v131 = sub_46EF4360ED20(env, 42655, v134);
            }
            v283 = sub_46EF4360F510(env, v131);
            v284 = 0;
            v285.m256i_i32[0] = 8;
            // label LABEL_178:
            v291 = v283;
            v290 = 8;
            if (v131 == 0) {
                // goto LABEL_317;
            }
            v283 = v131.substring(v284);
            if (((int)(NativeSupport.raw(42656, v309))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v145 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v309 = v145.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v147 = NewGlobalRef(v309);
                v144 = sub_46EF4360ED20(env, 42656, v147);
            }
            if (v283 != 0) {
                v283 = v283.getBytes(v144);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v284 = 0;
                v285.m256i_i64[0] = v283;
                v285.m256i_i32[2] = 0;
                if (v283 != 0) {
                    if ((v285.m256i_i32[2] < v283.length) && (v285.m256i_i32[2] >= 0)) {
                        v151 = GetPrimitiveArrayCritical(v283, 0);
                        v285.m256i_i32[0] = *(v151 + v285.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v283, v151, 2);
                        v285.m256i_i64[0] = ((long)v285.m256i_u32[0]) << 56;
                        v285.m256i_i64[1] = v283;
                        v285.m256i_i32[4] = 1;
                        if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                            v153 = GetPrimitiveArrayCritical(v283, 0);
                            v285.m256i_i32[2] = *(v153 + v285.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v283, v153, 2);
                            v285.m256i_i64[2] = 2;
                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 48;
                            v285.m256i_i64[1] = v283;
                            if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                v155 = GetPrimitiveArrayCritical(v283, 0);
                                v285.m256i_i32[2] = *(v155 + v285.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v283, v155, 2);
                                v285.m256i_i64[2] = 3;
                                v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 40;
                                v285.m256i_i64[1] = v283;
                                if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                    v157 = GetPrimitiveArrayCritical(v283, 0);
                                    v285.m256i_i32[2] = *(v157 + v285.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v283, v157, 2);
                                    v285.m256i_i64[2] = 4;
                                    v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 32;
                                    v285.m256i_i64[1] = v283;
                                    if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                        v159 = GetPrimitiveArrayCritical(v283, 0);
                                        v285.m256i_i32[2] = *(v159 + v285.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v283, v159, 2);
                                        v285.m256i_i64[2] = 5;
                                        v285.m256i_i64[0] = (int)(v285.m256i_i32[2] << 24);
                                        v285.m256i_i64[1] = v283;
                                        if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                            v161 = GetPrimitiveArrayCritical(v283, 0);
                                            v285.m256i_i32[2] = *(v161 + v285.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v283, v161, 2);
                                            v285.m256i_i64[2] = 6;
                                            v285.m256i_i64[0] = v285.m256i_u8[8] << 16;
                                            v285.m256i_i64[1] = v283;
                                            if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                                v163 = GetPrimitiveArrayCritical(v283, 0);
                                                v285.m256i_i32[2] = *(v163 + v285.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v283, v163, 2);
                                                v285.m256i_i64[2] = 7;
                                                v285.m256i_i64[0] = (int)(v285.m256i_i16[4] << 8);
                                                v285.m256i_i64[1] = v283;
                                                if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                                    v165 = GetPrimitiveArrayCritical(v283, 0);
                                                    v285.m256i_i32[2] = *(v165 + v285.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v283, v165, 2);
                                                    v285.m256i_i64[0] = v285.m256i_u8[8];
                                                    v285.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                    v285.m256i_i64[0] = v285.m256i_i64[2];
                                                    v285.m256i_i32[2] = 8;
                                                    v167 = new byte[8];
                                                    v285.m256i_i64[1] = v167;
                                                    if (v167 != 0) {
                                                        v168 = 0 + 1;
                                                        while (1) {
                                                            v304 = v290;
                                                            v291 = v291;
                                                            v285.m256i_i64[2] = v167;
                                                            v285.m256i_i32[6] = 0;
                                                            v286 = (int)(SHIBYTE(v285.m256i_i64[1]));
                                                            v182 = jni_558(env);
                                                            if (v285.m256i_i32[6] >= v182) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v167, v285.m256i_u32[6], 1, v286, String.class);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 1;
                                                            v286 = (int)(SBYTE6(v285.m256i_i64[1]));
                                                            v184 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 2;
                                                            v286 = (int)(SBYTE5(v285.m256i_i64[1]));
                                                            v186 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 3;
                                                            v188 = (int)(v285.m256i_i64[1] >>> 32);
                                                            v188 = SBYTE4(v285.m256i_i64[1]);
                                                            v189 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v189) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v188);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 4;
                                                            v191 = v285.m256i_i64[1] >> 24;
                                                            v191 = SBYTE3(v285.m256i_i64[1]);
                                                            v192 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v192) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v191);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 5;
                                                            v194 = v285.m256i_i64[1] >> 16;
                                                            v194 = SBYTE2(v285.m256i_i64[1]);
                                                            v195 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v194);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 6;
                                                            v197 = v285.m256i_i64[1] >> 8;
                                                            v197 = SBYTE1(v285.m256i_i64[1]);
                                                            v198 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v197);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 7;
                                                            v286 = (int)(((int)(v285.m256i_i64[1] >>> 32)) >>> 32);
                                                            v286 = (byte)v285.m256i_i64[1];
                                                            v200 = v285.m256i_i64[1].length;
                                                            if ((v285.m256i_i32[6] >= v200) || (v285.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[1] = v283;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285.m256i_i64[1] = v285.m256i_i64[1].doFinal(v285.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v285.m256i_i32[4] = 0;
                                                            if (v285.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v204 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[4] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[2] = *(v205 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v205, 2);
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u32[2]) << 56;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 1;
                                                            v206 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v207 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v207, 2);
                                                            v285.m256i_i64[3] = 2;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 48;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v208 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v209 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v209, 2);
                                                            v285.m256i_i64[3] = 3;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 40;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v210 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v211 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v211, 2);
                                                            v285.m256i_i64[3] = 4;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 32;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v212 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v213 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v213, 2);
                                                            v285.m256i_i64[3] = 5;
                                                            v285.m256i_i64[1] = (int)(v285.m256i_i32[4] << 24);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v214 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v215 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v215, 2);
                                                            v285.m256i_i64[3] = 6;
                                                            v285.m256i_i64[1] = v285.m256i_u8[16] << 16;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v216 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v217 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v217, 2);
                                                            v285.m256i_i64[3] = 7;
                                                            v285.m256i_i64[1] = (int)(v285.m256i_i16[8] << 8);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v218 = v285.m256i_i64[1].length;
                                                            if ((v285.m256i_i32[6] >= v218) || (v285.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v219 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v219, 2);
                                                            v285.m256i_i64[3] = 255;
                                                            v285.m256i_i64[1] = v285.m256i_u8[16];
                                                            *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                            v285.m256i_i64[0] = v285.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v224 = 0 + 1;
                                                            }
                                                            if (v285.m256i_i32[2] != 0) {
                                                                if (v129 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v284) >= v129.length) || (((int)v284) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v129, (int)v284, 1, v285.m256i_i64[0], Cipher.class);
                                                                v283 = v304;
                                                                v284 = v291;
                                                                if (((int)v304) < ((int)v291)) {
                                                                    if (v224 == 255) {
                                                                    } else {
                                                                        v264 = v224 + 1;
                                                                    }
                                                                    v284 = v304;
                                                                    v267 = v304 + 8;
                                                                    v285.m256i_i32[0] = v304 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(42657, v308))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v236 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v308 = v236.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v238 = NewGlobalRef(v308);
                                                                    v231 = sub_46EF4360ED20(env, 42657, v238);
                                                                }
                                                                v283 = sub_46EF4360F510(env, v231);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v283 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v231) >= v283.length) || (((int)v231) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v129, (int)v231, 1, v285.m256i_i64[0], String.class);
                                                                v283 = v304;
                                                                v284 = v291;
                                                                if (((int)v304) >= ((int)v291)) {
                                                                    hT.d = v129;
                                                                    v276 = new ConcurrentHashMap();
                                                                    if (v276 != 0) {
                                                                        if (v276 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hT.f = v276;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v224 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v224;
                                                            }
                                                            // label LABEL_269:
                                                            v290 = 0;
                                                            v291 = v291;
                                                            v284 = v304;
                                                            v177 = v304 + 8;
                                                            v285.m256i_i32[0] = v177;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v131 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v283 = v131.substring(v284);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(42709, v307))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v241 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v307 = v241.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v243 = NewGlobalRef(v307);
                                                                v240 = sub_46EF4360ED20(env, 42709, v243);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v283 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v283 = v283.getBytes(v240);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v284 = v168;
                                                            v285.m256i_i64[0] = v283;
                                                            v285.m256i_i32[2] = 0;
                                                            if (v283 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v285.m256i_i32[2] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v246 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[0] = *(v246 + v285.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v283, v246, 2);
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u32[0]) << 56;
                                                            v285.m256i_i64[1] = v283;
                                                            v285.m256i_i32[4] = 1;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v248 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v248, 2);
                                                            v285.m256i_i64[2] = 2;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 48;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v250 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v250, 2);
                                                            v285.m256i_i64[2] = 3;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 40;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v252 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v252, 2);
                                                            v285.m256i_i64[2] = 4;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 32;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v254 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v254, 2);
                                                            v285.m256i_i64[2] = 5;
                                                            v285.m256i_i64[0] = (int)(v285.m256i_i32[2] << 24);
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v256 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v256, 2);
                                                            v285.m256i_i64[2] = 6;
                                                            v285.m256i_i64[0] = v285.m256i_u8[8] << 16;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v258 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v258, 2);
                                                            v285.m256i_i64[2] = 7;
                                                            v285.m256i_i64[0] = (int)(v285.m256i_i16[4] << 8);
                                                            v285.m256i_i64[1] = v283;
                                                            if ((v285.m256i_i32[4] >= v283.length) || (v285.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v260 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v260, 2);
                                                            *v285.m256i_i8 = v285.m256i_u8[8] | ((int)v285.m256i_u64[0]);
                                                            *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                            v285.m256i_i64[0] = v285.m256i_i64[2];
                                                            v285.m256i_i32[2] = 8;
                                                            v285.m256i_i64[1] = new byte[8];
                                                            v168 = v168 + 1;
                                                            if (v285.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
