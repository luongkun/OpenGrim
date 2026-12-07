package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Bo
public class Bo {

    private Map F; // Ljava/util/Map;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Bo() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36301400  ((La/Jb;)V)
    // lift confidence: low
    public void S(Jb arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v58;
            long v59;
            long v63;
            long v68;
            long v71;
            long v73;
            long v80;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v121;
            long v129;
            long v131;
            long v135;
            long v136;
            long v138;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            long v159;
            byte v161;
            long v163;
            long v164;
            long v165;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            byte v185;
            long v187;
            long v188;
            long v195;
            long v197;
            long v201;
            long v206;
            long v207;
            long v211;
            long v213;
            long v219;
            long v221;
            long v224;
            long v228;
            long v230;
            long v235;
            long v236;
            long v241;
            long v243;
            long v246;
            long v247;
            long v249;
            long v251;
            long v256;
            long v257;
            long v261;
            long v264;
            long v266;
            long v273;
            long v278;
            long v287;
            long v289;
            long v295;
            long v297;
            long v304;
            long v306;
            long v312;
            long v313;
            long v318;
            long v320;
            long v323;
            long v324;
            long v327;
            long v332;
            long v333;
            long v337;
            long v338;
            long v341;
            long v343;
            long v350;
            long v355;
            long v364;
            long v366;
            long v372;
            long v374;
            long v376;
            long v379;
            long v383;
            long v391;
            long v395;
            long v397;
            long v403;
            long v405;
            long v407;
            long v409;
            long v415;
            long v419;
            long v425;
            long v429;
            long v431;
            long v433;
            long v440;
            long v442;
            long v445;
            long v448;
            long v450;
            long v451;
            long v454;

        v9 = Bo.a ^ 0x48EFC07D038E;
        if (((int)(NativeSupport.raw(95481, v450))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v454 = v71.findStatic();
            return;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "\u00f9";
            v96[2] = v94;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 95481, v102);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95482, v450))) == 0) {
            v104 = Object.lookup();
            return;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return;
            v104.findStatic();
            return;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v104;
            v131[1] = "\u00c2";
            v131[2] = v129;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 95482, v135);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            return;
        }
        if ((v33 == 0) || ((v33 instanceof SI) == 0)) {
            return;
        }
        if (((int)(NativeSupport.raw(95486, v450))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            if (lookup == 0) {
                // goto LABEL_139;
            }
            v155 = Object.lookup();
            // goto LABEL_139;
            v187 = env;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v188 = NativeSupport.raw(a1, 3, Class.class, 0);
            v187 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
            v187 = env;
            if (String.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v188, 1, String.class);
            v187 = env;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v188, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_139;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v197 = env;
            if (self.findStatic == 0) {
                // goto LABEL_362;
            }
            v440 = NativeSupport.raw(a1, "a");
            v155.findStatic();
            // goto LABEL_139;
            v187 = env;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v201 = NativeSupport.raw(a1, 3, Class.class, 0, v440, v195, MethodHandles.Lookup.class);
            v187 = env;
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, v201, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_139;
            }
            v206 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_373;
            }
            v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v201[1] = v207;
            v201[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_139;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            v187 = env;
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v213 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
            v213[0] = v155;
            v213[1] = "\u00c2";
            v213[2] = v211;
            if (InternalUtil.class == 0) {
                // goto LABEL_139;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_139;
            }
            v450 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_139;
            }
            v450 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            v219 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 95486, v219);
        }
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_154;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v39[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_151;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_151;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (((int)(NativeSupport.raw(95488, v450))) != 0) {
            // label LABEL_42:
            v38 = env;
            v52 = NativeSupport.raw(a1, 2, Object.class, 0, v39);
            v58 = Long.valueOf();
            v52[0] = v58;
            v59 = Long.valueOf();
            v52[1] = v59;
            v63 = InternalUtil.invokeSpread();
            if (v50 != v63) {
                return;
            }
            // goto LABEL_55;
            v407 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            // label LABEL_55:
            v68 = env;
            if (Boolean.valueOf == 0) {
                v429 = NativeSupport.raw(a1);
                // label LABEL_405:
                v433 = env;
                v161 = NativeSupport.raw(a1, v429, Pl.class);
                // label LABEL_143:
                if (v161 == 0) {
                    // goto LABEL_153;
                }
                // goto LABEL_290;
                NativeSupport.raw(a1);
                // label LABEL_153:
                Throw(v429);
                return;
            }
            if (self.F != 0) {
                v451 = self.F.put(v33);
                return;
            } else {
                v431 = env;
                if (NullPointerException.class == 0) {
                    v429 = NativeSupport.raw(a1);
                    // goto LABEL_405;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_404:
            v429 = NativeSupport.exceptionOccurred();
            // goto LABEL_405;
            // goto LABEL_176;
            // goto LABEL_400;
            // goto LABEL_139;
            // goto LABEL_151;
            // label LABEL_139:
            v156 = NativeSupport.exceptionOccurred();
            // label LABEL_140:
            v159 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
                v161 = v156 instanceof Pl;
                // goto LABEL_143;
            }
            // goto LABEL_157;
            // label LABEL_151:
            v165 = NativeSupport.exceptionOccurred();
            // goto LABEL_155;
            // label LABEL_154:
            v165 = NativeSupport.raw(a1);
            // label LABEL_155:
            v138 = env;
            if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                v185 = v165 instanceof Pl;
                // goto LABEL_289;
            }
            // label LABEL_157:
            if (((int)(NativeSupport.raw(95490, v450))) != 0) {
                // goto LABEL_158;
            }
            if (Object.class == 0) {
                // goto LABEL_176;
            }
            if (lookup == 0) {
                // goto LABEL_176;
            }
            v183 = Object.lookup();
            // goto LABEL_176;
            v169 = env;
            if (Class.class == 0) {
                // goto LABEL_286;
            }
            v297 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
            v169 = env;
            if (String.class == 0) {
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, v297, 1, String.class);
            v169 = env;
            if (MethodType.class == 0) {
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, v297, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_176;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            // goto LABEL_176;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            v306 = env;
            if (self.findStatic == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_287;
            }
            v445 = NativeSupport.raw(a1, "a");
            v183.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            v312 = env;
            v313 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v304, MethodHandles.Lookup.class);
            v312 = env;
            NativeSupport.raw(a1, v313, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_285:
                v324 = NativeSupport.exceptionOccurred();
                // goto LABEL_394;
            }
            v318 = env;
            if (Long.TYPE == 0) {
                v324 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v313[1] = v320;
            v313[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v323 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            v312 = env;
            v419 = NativeSupport.raw(a1, 3, Object.class, 0, v313);
            v419[0] = v183;
            v419[1] = "\u00f9";
            v419[2] = v323;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v425 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 95490, v425);
            // label LABEL_158:
            v169 = env;
            v170 = NativeSupport.raw(a1, 3, Object.class, 0);
            v170[0] = v165;
            v176 = Long.valueOf();
            v170[1] = v176;
            v177 = Long.valueOf();
            v170[2] = v177;
            v181 = InternalUtil.invokeSpread();
            if (v181 != 0) {
                Throw();
            } else {
                v407 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_400:
                    v184 = NativeSupport.raw(a1);
                    // label LABEL_287:
                    v249 = env;
                    v185 = NativeSupport.raw(a1, v184, Pl.class);
                    // label LABEL_289:
                    if (v185 != 0) {
                        // label LABEL_290:
                        // label LABEL_291:
                        if (((int)(NativeSupport.raw(95491, v450))) == 0) {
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
                            v366[1] = "\u00f9";
                            v366[2] = v364;
                            v450 = InternalUtil.invokeMethodHandle();
                            v450 = InternalUtil.spreadOf();
                            v372 = NewGlobalRef(v450);
                            v450 = sub_46EF4360ED20(a1, 95491, v372);
                        }
                        v327 = new Object[3];
                        v327[0] = v184;
                        v332 = Long.valueOf();
                        v327[1] = v332;
                        v333 = Long.valueOf();
                        v327[2] = v333;
                        v337 = InternalUtil.invokeSpread();
                        if (v337 != 0) {
                            // label LABEL_302:
                            v338 = env;
                            // label LABEL_305:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_238:
                        return;
                    }
                    // label LABEL_304:
                    v338 = env;
                    // goto LABEL_305;
                    // label LABEL_303:
                    NativeSupport.raw(a1);
                    // goto LABEL_304;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_176:
            v184 = NativeSupport.exceptionOccurred();
            // goto LABEL_287;
            // label LABEL_286:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_287;
            // goto LABEL_285;
            v324 = NativeSupport.raw(a1);
            // label LABEL_394:
            if ((v324 instanceof Pl) != 0) {
                // goto LABEL_291;
            }
            // label LABEL_396:
            v338 = env;
            // goto LABEL_305;
            // goto LABEL_369;
            // label LABEL_171:
            NativeSupport.raw(a1);
            // label LABEL_172:
            // goto LABEL_304;
        }
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        if (lookup == 0) {
            // goto LABEL_139;
        }
        v374 = Object.lookup();
        // goto LABEL_139;
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_361;
        }
        v376 = NativeSupport.raw(a1, 3, Class.class, 0);
        v187 = env;
        // label LABEL_361:
        v156 = NativeSupport.raw(a1);
        // goto LABEL_140;
        NativeSupport.raw(a1, v376, 2, v379);
        if (methodType == 0) {
            // goto LABEL_139;
        }
        v383 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        // goto LABEL_139;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        v197 = env;
        v448 = NativeSupport.raw(a1, "a");
        v374.findStatic();
        // goto LABEL_139;
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_361;
        }
        v454 = NativeSupport.raw(a1, 2, Class.class, 0, v448, v383, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        v206 = env;
        v391 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v454[0] = v391;
        v454[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_139;
        }
        v395 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v187 = env;
        v397 = NativeSupport.raw(a1, 3, Object.class, 0, v454);
        v397[0] = v374;
        v397[1] = "\u00e1";
        v397[2] = v395;
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_139;
        }
        v450 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_139;
        }
        v450 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v403 = NewGlobalRef(v450);
        v450 = sub_46EF4360ED20(a1, 95488, v403);
        // goto LABEL_42;
        // goto LABEL_361;
        // label LABEL_373:
        v156 = NativeSupport.raw(a1);
        // goto LABEL_140;
        // label LABEL_362:
        v156 = NativeSupport.raw(a1);
        // goto LABEL_140;
        v136 = NativeSupport.exceptionOccurred();
        v138 = env;
        if (Pl.class == 0) {
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            if ((v136 instanceof Pl) == 0) {
                // goto LABEL_304;
            }
            // label LABEL_225:
            // goto LABEL_226;
        }
        if (((int)(NativeSupport.raw(95483, v450))) != 0) {
            // label LABEL_123:
            v141 = env;
            v142 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
            v142[0] = v136;
            v148 = Long.valueOf();
            v142[1] = v148;
            v149 = Long.valueOf();
            v142[2] = v149;
            v153 = InternalUtil.invokeSpread();
            if (v153 != 0) {
                Throw();
            } else {
                v405 = env;
                if (NullPointerException.class == 0) {
                    v164 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_150;
            // goto LABEL_222;
        }
        // label LABEL_150:
        v164 = NativeSupport.exceptionOccurred();
        // label LABEL_223:
        v249 = env;
        if (Pl.class == 0) {
            // goto LABEL_303;
        }
        if ((NativeSupport.raw(a1, v164, Pl.class)) == 0) {
            // goto LABEL_304;
        }
        // goto LABEL_225;
        v141 = env;
        if (Class.class == 0) {
            // goto LABEL_222;
        }
        v221 = NativeSupport.raw(a1, 3, Class.class, 0);
        v141 = env;
        // label LABEL_222:
        v164 = NativeSupport.raw(a1);
        // goto LABEL_223;
        NativeSupport.raw(a1, v221, 2, v224);
        if (methodType == 0) {
            // goto LABEL_150;
        }
        v228 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        // goto LABEL_150;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_150;
        }
        v230 = env;
        if (self.findStatic == 0) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_223;
        }
        v442 = NativeSupport.raw(a1, "a");
        v163.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (Pl.class == 0) {
            // label LABEL_369:
            NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v235 = env;
        v236 = NativeSupport.raw(a1, 3, Class.class, 0, v442, v228, MethodHandles.Lookup.class);
        v235 = env;
        NativeSupport.raw(a1, v236, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        v241 = env;
        if (Long.TYPE == 0) {
            v247 = NativeSupport.raw(a1);
            // goto LABEL_384;
        }
        v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v236[1] = v243;
        v236[2] = Long.TYPE;
        // label LABEL_221:
        // label LABEL_384:
        if ((v247 instanceof Pl) == 0) {
            // goto LABEL_396;
        }
        // label LABEL_226:
        if (((int)(NativeSupport.raw(95485, v450))) == 0) {
            v264 = Object.lookup();
            return;
            v266 = new Class[3];
            v266[0] = MethodHandles.Lookup.class;
            v266[1] = String.class;
            v266[2] = MethodType.class;
            v273 = MethodType.methodType();
            return;
            v264.findStatic();
            return;
            v278 = new Class[3];
            v278[0] = Object.class;
            v278[1] = Long.TYPE;
            v278[2] = Long.TYPE;
            v287 = MethodType.methodType();
            v289 = new Object[3];
            v289[0] = v264;
            v289[1] = "\u00f9";
            v289[2] = v287;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v295 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 95485, v295);
        }
        v251 = new Object[3];
        v251[0] = v247;
        v256 = Long.valueOf();
        v251[1] = v256;
        v257 = Long.valueOf();
        v251[2] = v257;
        v261 = InternalUtil.invokeSpread();
        if (v261 != 0) {
            // goto LABEL_302;
        }
        // goto LABEL_238;
        v235 = env;
        v409 = NativeSupport.raw(a1, 3, Object.class, 0, v236);
        v409[0] = v163;
        v409[1] = "\u00f9";
        v409[2] = v246;
        v450 = InternalUtil.invokeMethodHandle();
        v450 = InternalUtil.spreadOf();
        v415 = NewGlobalRef(v450);
        v450 = sub_46EF4360ED20(a1, 95483, v415);
        // goto LABEL_123;
        // goto LABEL_221;
        v247 = NativeSupport.raw(a1);
        // goto LABEL_384;
    }

    // native EA: 0x46ef363061c0  ((La/Jm;)V)
    // lift confidence: low
    public void n(Jm arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v66;
            byte v68;
            long v70;
            long v72;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v105;
            long v112;
            long v117;
            long v120;
            long v128;
            long v130;
            long v134;
            long v137;
            long v138;
            long v140;
            long v141;
            long v142;
            long v144;
            long v147;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            long v163;
            long v164;
            long v170;
            long v171;
            long v175;
            long v177;
            long v178;
            long v180;
            long v181;
            long v187;
            long v189;
            long v193;
            long v198;
            long v199;
            long v203;
            long v205;
            long v211;
            byte v212;
            long v214;
            long v217;
            long v220;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v271;
            long v273;
            long v279;
            long v280;
            long v285;
            long v287;
            long v290;
            long v291;
            long v294;
            long v299;
            long v300;
            long v304;
            long v307;
            long v309;
            long v316;
            long v321;
            long v330;
            long v332;
            long v338;
            long v340;
            long v343;
            long v347;
            long v349;
            long v354;
            long v355;
            long v360;
            long v362;
            long v365;
            long v366;
            long v367;
            long v369;
            long v371;
            long v374;
            long v378;
            long v384;
            long v390;
            long v393;
            long v395;
            long v401;
            long v403;
            long v405;
            long v407;
            long v410;
            long v415;
            long v416;
            long v420;
            long v421;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v457;
            long v463;
            long v467;
            long v473;
            long v477;
            long v483;
            long v487;
            long v488;
            long v492;
            long v496;
            long v504;
            long v506;
            long v508;
            long v511;
            long v513;
            long v516;
            long v517;
            long v521;

        v9 = Bo.a ^ 0x1515037619B5;
        if (((int)(NativeSupport.raw(95493, v516))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v521 = v70.findStatic();
            return;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v70;
            v95[1] = "\u00f9";
            v95[2] = v93;
            v516 = InternalUtil.invokeMethodHandle();
            v516 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 95493, v101);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95494, v516))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v103.findStatic();
            return;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "\u00c2";
            v130[2] = v128;
            v516 = InternalUtil.invokeMethodHandle();
            v516 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 95494, v134);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // label LABEL_26:
            if (((int)(NativeSupport.raw(95511, v516))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v137 = Object.lookup();
                // goto LABEL_119;
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_345;
                }
                v181 = NativeSupport.raw(a1, 3, Class.class, 0);
                v180 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_345;
                }
                NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
                v180 = env;
                if (String.class == 0) {
                    // goto LABEL_345;
                }
                NativeSupport.raw(a1, v181, 1, String.class);
                v180 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_345;
                }
                NativeSupport.raw(a1, v181, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v187 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v189 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_346;
                }
                v504 = NativeSupport.raw(a1, "a");
                v137.findStatic();
                // goto LABEL_119;
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_345;
                }
                v193 = NativeSupport.raw(a1, 3, Class.class, 0, v504, v187, MethodHandles.Lookup.class);
                v180 = env;
                if (Object.class == 0) {
                    // goto LABEL_345;
                }
                NativeSupport.raw(a1, v193, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v198 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_408;
                }
                v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v193[1] = v199;
                v193[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v180 = env;
                if (Object.class == 0) {
                    // goto LABEL_345;
                }
                v205 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
                v205[0] = v137;
                v205[1] = "\u00c2";
                v205[2] = v203;
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_119;
                }
                v516 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_119;
                }
                v516 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v211 = NewGlobalRef(v516);
                v516 = sub_46EF4360ED20(a1, 95511, v211);
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_140;
            }
            v38 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
            v38[0] = v33;
            if (Long.class == 0) {
                // goto LABEL_123;
            }
            if (Long.class == 0) {
                // goto LABEL_123;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_123;
            }
            v44 = Long.valueOf();
            v38[1] = v44;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v45 = Long.valueOf();
            v38[2] = v45;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_123;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_123;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_123;
            }
            v49 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (((int)(NativeSupport.raw(95513, v516))) != 0) {
                // label LABEL_39:
                v37 = env;
                v51 = NativeSupport.raw(a1, 2, Object.class, 0, v38);
                v57 = Long.valueOf();
                v51[0] = v57;
                v58 = Long.valueOf();
                v51[1] = v58;
                v62 = InternalUtil.invokeSpread();
                if (v49 != v62) {
                    return;
                }
                if (v21 != 0) {
                    return;
                }
                v517 = self.p(v33);
                if (NativeSupport.hasException()) {
                    v64 = NativeSupport.exceptionOccurred();
                    v66 = env;
                    if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
                        v68 = v64 instanceof Pl;
                        // goto LABEL_474;
                    }
                    // label LABEL_215:
                    // goto LABEL_216;
                    NativeSupport.raw(a1);
                    // label LABEL_477:
                    Throw(v64);
                    return;
                }
                if (((int)v64) == 0) {
                    return;
                }
                if (self == 0) {
                    v492 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_471;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_470:
                        v496 = NativeSupport.exceptionOccurred();
                        // goto LABEL_472;
                    }
                }
                if (Bo.class == 0) {
                    // goto LABEL_470;
                }
                if (self.F == 0) {
                    // goto LABEL_470;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_470;
                }
                if (Map.class == 0) {
                    // goto LABEL_470;
                }
                if (self.remove == 0) {
                    // goto LABEL_470;
                }
                if (self.F != 0) {
                    v517 = self.F.remove(v33);
                    return;
                    // goto LABEL_470;
                }
                v492 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_470;
                // label LABEL_471:
                v496 = NativeSupport.raw(a1);
                // label LABEL_472:
                v140 = env;
                v68 = NativeSupport.raw(a1, v496, Pl.class);
                // label LABEL_474:
                if (v68 == 0) {
                    // goto LABEL_477;
                }
                // goto LABEL_256;
                // goto LABEL_476;
                v487 = env;
                if (NullPointerException.class == 0) {
                    v488 = NativeSupport.raw(a1);
                    // label LABEL_448:
                    v144 = env;
                    if ((NativeSupport.raw(a1, v488, Pl.class)) == 0) {
                        if ((v488 instanceof Pl) != 0) {
                            // goto LABEL_256;
                        }
                        // goto LABEL_376;
                    }
                    // goto LABEL_215;
                    // label LABEL_452:
                    NativeSupport.raw(a1);
                    // goto LABEL_453;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v488 = NativeSupport.exceptionOccurred();
                // goto LABEL_448;
                // goto LABEL_119;
                // goto LABEL_123;
                // label LABEL_119:
                v138 = NativeSupport.exceptionOccurred();
                // label LABEL_120:
                v140 = env;
                if (Pl.class == 0) {
                    // label LABEL_476:
                    NativeSupport.raw(a1);
                    // goto LABEL_477;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    // goto LABEL_477;
                }
                // label LABEL_143:
                if (((int)(NativeSupport.raw(95514, v516))) != 0) {
                    // goto LABEL_144;
                }
                // label LABEL_160:
                v178 = NativeSupport.exceptionOccurred();
                // label LABEL_213:
                v161 = env;
                if (Pl.class == 0) {
                    // goto LABEL_375;
                }
                if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                    // goto LABEL_376;
                }
                // goto LABEL_215;
                v163 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v217 = NativeSupport.raw(a1, 3, Class.class, 0);
                v163 = env;
                // label LABEL_212:
                v178 = NativeSupport.raw(a1);
                // goto LABEL_213;
                NativeSupport.raw(a1, v217, 2, v220);
                if (methodType == 0) {
                    // goto LABEL_160;
                }
                v224 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                // goto LABEL_160;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_160;
                }
                v226 = env;
                if (self.findStatic == 0) {
                    v178 = NativeSupport.raw(a1);
                    // goto LABEL_213;
                }
                v506 = NativeSupport.raw(a1, "a");
                v177.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_160;
                }
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Class.class, 0, v506, v224, MethodHandles.Lookup.class);
                v232 = env;
                NativeSupport.raw(a1, v233, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_211;
                }
                v238 = env;
                if (Long.TYPE == 0) {
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_420;
                }
                v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v233[1] = v240;
                v233[2] = Long.TYPE;
                // label LABEL_211:
                // label LABEL_420:
                if ((v244 instanceof Pl) == 0) {
                    // goto LABEL_444;
                }
                // label LABEL_216:
                if (((int)(NativeSupport.raw(95518, v516))) != 0) {
                    // goto LABEL_217;
                }
                if (Object.class == 0) {
                    // goto LABEL_233;
                }
                if (lookup == 0) {
                    // goto LABEL_233;
                }
                v261 = Object.lookup();
                // goto LABEL_233;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_253;
                }
                v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                v247 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
                v247 = env;
                if (String.class == 0) {
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, v264, 1, String.class);
                v247 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, v264, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_233;
                }
                v271 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                // goto LABEL_233;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_233;
                }
                v273 = env;
                if (self.findStatic == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_254;
                }
                v508 = NativeSupport.raw(a1, "a");
                v261.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                v279 = env;
                v280 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v271, MethodHandles.Lookup.class);
                v279 = env;
                NativeSupport.raw(a1, v280, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_252:
                    v291 = NativeSupport.exceptionOccurred();
                    // goto LABEL_432;
                }
                v285 = env;
                if (Long.TYPE == 0) {
                    v291 = NativeSupport.raw(a1);
                    // goto LABEL_432;
                }
                v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v280[1] = v287;
                v280[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_252;
                }
                v290 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                v279 = env;
                v467 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
                v467[0] = v261;
                v467[1] = "\u00f9";
                v467[2] = v290;
                v516 = InternalUtil.invokeMethodHandle();
                v516 = InternalUtil.spreadOf();
                v473 = NewGlobalRef(v516);
                v516 = sub_46EF4360ED20(a1, 95518, v473);
                // label LABEL_217:
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                v248[0] = v244;
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_233;
                }
                v254 = Long.valueOf();
                v248[1] = v254;
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                v255 = Long.valueOf();
                v248[2] = v255;
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_233;
                }
                v259 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (v259 != 0) {
                    Throw();
                    // label LABEL_233:
                    v262 = NativeSupport.exceptionOccurred();
                    // goto LABEL_254;
                }
                v405 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_233;
                v262 = NativeSupport.raw(a1);
                // label LABEL_254:
                v161 = env;
                if ((NativeSupport.raw(a1, v262, Pl.class)) != 0) {
                    // label LABEL_256:
                    // goto LABEL_257;
                }
                // label LABEL_376:
                v421 = env;
                // goto LABEL_377;
                // label LABEL_375:
                NativeSupport.raw(a1);
                // goto LABEL_376;
                // label LABEL_253:
                v262 = NativeSupport.raw(a1);
                // goto LABEL_254;
                // goto LABEL_252;
                v291 = NativeSupport.raw(a1);
                // label LABEL_432:
                if ((v291 instanceof Pl) != 0) {
                    // label LABEL_257:
                    if (((int)(NativeSupport.raw(95519, v516))) == 0) {
                        v307 = Object.lookup();
                        return;
                        v309 = new Class[3];
                        v309[0] = MethodHandles.Lookup.class;
                        v309[1] = String.class;
                        v309[2] = MethodType.class;
                        v316 = MethodType.methodType();
                        return;
                        v307.findStatic();
                        return;
                        v321 = new Class[3];
                        v321[0] = Object.class;
                        v321[1] = Long.TYPE;
                        v321[2] = Long.TYPE;
                        v330 = MethodType.methodType();
                        v332 = new Object[3];
                        v332[0] = v307;
                        v332[1] = "\u00f9";
                        v332[2] = v330;
                        v516 = InternalUtil.invokeMethodHandle();
                        v516 = InternalUtil.spreadOf();
                        v338 = NewGlobalRef(v516);
                        v516 = sub_46EF4360ED20(a1, 95519, v338);
                    }
                    v294 = new Object[3];
                    v294[0] = v291;
                    v299 = Long.valueOf();
                    v294[1] = v299;
                    v300 = Long.valueOf();
                    v294[2] = v300;
                    v304 = InternalUtil.invokeSpread();
                    if (v304 == 0) {
                        // goto LABEL_269;
                    }
                    // label LABEL_374:
                    v421 = env;
                    // label LABEL_377:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_444:
                v421 = env;
                // goto LABEL_377;
                // goto LABEL_351;
                v232 = env;
                v457 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                v457[0] = v177;
                v457[1] = "\u00f9";
                v457[2] = v243;
                v516 = InternalUtil.invokeMethodHandle();
                v516 = InternalUtil.spreadOf();
                v463 = NewGlobalRef(v516);
                v516 = sub_46EF4360ED20(a1, 95514, v463);
                // label LABEL_144:
                v163 = env;
                v164 = NativeSupport.raw(a1, 3, Object.class, 0);
                v164[0] = v304;
                v170 = Long.valueOf();
                v164[1] = v170;
                v171 = Long.valueOf();
                v164[2] = v171;
                v175 = InternalUtil.invokeSpread();
                if (v175 != 0) {
                    Throw();
                } else {
                    v403 = env;
                    if (NullPointerException.class == 0) {
                        v178 = NativeSupport.raw(a1);
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_160;
                // goto LABEL_212;
                // goto LABEL_211;
                v244 = NativeSupport.raw(a1);
                // goto LABEL_420;
                // label LABEL_351:
                NativeSupport.exceptionOccurred();
                // label LABEL_453:
                // goto LABEL_376;
                // label LABEL_123:
                v141 = NativeSupport.exceptionOccurred();
                // label LABEL_141:
                v161 = env;
                if (Pl.class == 0) {
                    // goto LABEL_375;
                }
                if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                    // goto LABEL_376;
                }
                // goto LABEL_143;
                // label LABEL_140:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_141;
            }
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            if (lookup == 0) {
                // goto LABEL_119;
            }
            v369 = Object.lookup();
            // goto LABEL_119;
            v180 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v371 = NativeSupport.raw(a1, 3, Class.class, 0);
            v180 = env;
            // label LABEL_345:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_120;
            NativeSupport.raw(a1, v371, 2, v374);
            if (methodType == 0) {
                // goto LABEL_119;
            }
            v378 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Bo.class == 0) {
                // goto LABEL_119;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v189 = env;
            v513 = NativeSupport.raw(a1, "a");
            v521 = v369.findStatic();
            // goto LABEL_119;
            v180 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v384 = NativeSupport.raw(a1, 2, Class.class, 0, v513, v378, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v198 = env;
            v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v384[0] = v390;
            v384[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v393 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v180 = env;
            v395 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
            v395[0] = v369;
            v395[1] = "\u00e1";
            v395[2] = v393;
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_119;
            }
            v516 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_119;
            }
            v516 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v401 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 95513, v401);
            // goto LABEL_39;
            // goto LABEL_345;
            // label LABEL_408:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_120;
            // label LABEL_346:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        if ((v175 == 0) || ((v175 instanceof SI) == 0)) {
            return;
        }
        // goto LABEL_26;
        v142 = NativeSupport.exceptionOccurred();
        v144 = env;
        if (Pl.class == 0) {
            // goto LABEL_452;
        }
        if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
            v212 = v142 instanceof Pl;
            // label LABEL_361:
            if (v212 == 0) {
                // goto LABEL_376;
            }
            // label LABEL_362:
            // goto LABEL_363;
        }
        if (((int)(NativeSupport.raw(95508, v516))) != 0) {
            // label LABEL_127:
            v147 = env;
            v148 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
            v148[0] = v142;
            v154 = Long.valueOf();
            v148[1] = v154;
            v155 = Long.valueOf();
            v148[2] = v155;
            v159 = InternalUtil.invokeSpread();
            if (v159 != 0) {
                Throw();
            } else {
                v407 = env;
                if (NullPointerException.class == 0) {
                    v367 = NativeSupport.raw(a1);
                    // goto LABEL_359;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_358;
            // goto LABEL_317;
        }
        if (Object.class == 0) {
            // goto LABEL_358;
        }
        if (lookup == 0) {
            // goto LABEL_358;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // goto LABEL_358;
        v147 = env;
        if (Class.class == 0) {
            // goto LABEL_317;
        }
        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
        v147 = env;
        // label LABEL_317:
        v367 = NativeSupport.raw(a1);
        // label LABEL_359:
        v161 = env;
        if (Pl.class == 0) {
            // goto LABEL_375;
        }
        v212 = NativeSupport.raw(a1, v367, Pl.class);
        // goto LABEL_361;
        NativeSupport.raw(a1, v340, 2, v343);
        if (methodType == 0) {
            // goto LABEL_358;
        }
        v347 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // label LABEL_358:
        v367 = NativeSupport.exceptionOccurred();
        // goto LABEL_359;
        v349 = env;
        if (self.findStatic == 0) {
            v367 = NativeSupport.raw(a1);
            // goto LABEL_359;
        }
        v511 = NativeSupport.raw(a1, "a");
        v214.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_190:
            v142 = NativeSupport.exceptionOccurred();
            v161 = env;
            if (Pl.class == 0) {
                // goto LABEL_375;
            }
            if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
                // goto LABEL_376;
            }
            // goto LABEL_362;
        }
        if (Pl.class == 0) {
            // goto LABEL_351;
        }
        v354 = env;
        v355 = NativeSupport.raw(a1, 3, Class.class, 0, v511, v347, v343);
        v354 = env;
        NativeSupport.raw(a1, v355, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        v360 = env;
        if (Long.TYPE == 0) {
            v366 = NativeSupport.raw(a1);
            // goto LABEL_442;
        }
        v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v355[1] = v362;
        v355[2] = Long.TYPE;
        // label LABEL_316:
        // label LABEL_442:
        if ((v366 instanceof Pl) == 0) {
            // goto LABEL_444;
        }
        // label LABEL_363:
        if (((int)(NativeSupport.raw(95510, v516))) == 0) {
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
            v449[1] = "\u00f9";
            v449[2] = v447;
            v516 = InternalUtil.invokeMethodHandle();
            v516 = InternalUtil.spreadOf();
            v455 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 95510, v455);
        }
        v410 = new Object[3];
        v410[0] = v366;
        v415 = Long.valueOf();
        v410[1] = v415;
        v416 = Long.valueOf();
        v410[2] = v416;
        v420 = InternalUtil.invokeSpread();
        if (v420 == 0) {
            // label LABEL_269:
            return;
        }
        // goto LABEL_374;
        v354 = env;
        v477 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
        v477[0] = v214;
        v477[1] = "\u00f9";
        v477[2] = v365;
        v516 = InternalUtil.invokeMethodHandle();
        v516 = InternalUtil.spreadOf();
        v483 = NewGlobalRef(v516);
        v516 = sub_46EF4360ED20(a1, 95508, v483);
        // goto LABEL_127;
        // goto LABEL_316;
        v366 = NativeSupport.raw(a1);
        // goto LABEL_442;
    }

    // native EA: 0x46ef3630ba60  ((La/SI;)Z)
    // lift confidence: high
    public boolean p(SI arg0) {
            long v12;

        if (self.F != 0) {
            v12 = self.F.containsKey(arg0);
        }
            return (v12 = self.F.containsKey(arg0) != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3630bc40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3630bc50  ((JJ)I)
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
        if (Bo.class == 0) {
            // goto LABEL_138;
        }
        if (Bo.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bo.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Bo.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Bo.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Bo.class == 0) {
            // goto LABEL_138;
        }
        if (Bo.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Bo.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Bo.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Bo.b[0] != 0) && ((Bo.b[0] instanceof String) != 0)) {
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
                    v62 = ((-10) + ((v5 >> 35) & 0x7F)) + ((((-10) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Bo.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Bo.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Bo.b[0].toCharArray();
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
                        if (Bo.class == 0) {
                            break;
                        }
                        if (Bo.c == 0) {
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
                        if (Bo.c == 0) {
                            // goto LABEL_135;
                        }
                        Bo.c[(int)v6] = v50;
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

    // native EA: 0x46ef3630cc70  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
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
            long v83;
            long v85;
            long v86;
            long v88;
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
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            Object[] v142 = new Object[3];
            Object[] v144 = new Object[5];
            Object[] v147 = new Object[5];
            Object[] v149 = new Object[8];
            Object[] v152 = new Object[8];
            Object[] v155 = new Object[4];
            Object[] v156 = new Object[6];
            Object[] v157 = new Object[6];
            Object[] v158 = new Object[11];

        if (((int)(NativeSupport.raw(95520, v108))) != 0) {
            if (Bo.b == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x45001200030060);
            v108 = v31.intern();
            v33 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 95520, v33);
            if (Bo.b == 0) {
                // goto LABEL_72;
            }
        }
        Bo.b[0] = v108;
        if (((int)(NativeSupport.raw(95521, v107))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x2C0004000C0079);
            v107 = v35.intern();
            v37 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 95521, v37);
        }
        Bo.b[1] = v107;
        if (((int)(NativeSupport.raw(95522, v106))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x46001E00380049);
            v106 = v38.intern();
            v40 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 95522, v40);
        }
        Bo.b[2] = v106;
        if (((int)(NativeSupport.raw(95523, v105))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x5E00640068002E);
            v105 = v41.intern();
            v43 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 95523, v43);
        }
        Bo.b[3] = v105;
        if (((int)(NativeSupport.raw(95524, v104))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x710025001A006B);
            v104 = v44.intern();
            v46 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 95524, v46);
        }
        Bo.b[4] = v104;
        if (((int)(NativeSupport.raw(95525, v103))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x49005300550030);
            v103 = v47.intern();
            v49 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 95525, v49);
        }
        Bo.b[5] = v103;
        if (((int)(NativeSupport.raw(95526, v102))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(&0x36005000120045);
            v102 = v50.intern();
            v52 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 95526, v52);
        }
        Bo.b[6] = v102;
        if (((int)(NativeSupport.raw(95527, v101))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v53 = NativeSupport.newString(&0x29002100490009);
            v101 = v53.intern();
            v55 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 95527, v55);
        }
        Bo.b[7] = v101;
        if (((int)(NativeSupport.raw(95528, v100))) != 0) {
        } else {
            __rdtsc();
            v56 = NativeSupport.newString(&0x43006A005A003C);
            v100 = v56.intern();
            v58 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 95528, v58);
        }
        Bo.b[8] = v100;
        if (((int)(NativeSupport.raw(95529, v99))) != 0) {
        } else {
            __rdtsc();
            v59 = NativeSupport.newString(&0x1B0075005E005A);
            v99 = v59.intern();
            v61 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 95529, v61);
        }
        Bo.b[9] = v99;
        if (((int)(NativeSupport.raw(95530, v98))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v62 = NativeSupport.newString(stack);
            v98 = v62.intern();
            v64 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 95530, v64);
        }
        Bo.b[10] = v98;
        Bo.b[11] = Void.TYPE;
        if (((int)(NativeSupport.raw(95531, v97))) != 0) {
            if (Bo.c != 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v65 = NativeSupport.newString(stack);
            v97 = v65.intern();
            v67 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 95531, v67);
            if (Bo.c != 0) {
                // label LABEL_47:
                Bo.c[11] = v97;
                if (((int)(NativeSupport.raw(95532, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v96 = v68.intern();
                    v70 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 95532, v70);
                }
                Bo.b[12] = v96;
                if (((int)(NativeSupport.raw(95533, v95))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v95 = v71.intern();
                    v73 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 95533, v73);
                }
                Bo.b[13] = v95;
                if (((int)(NativeSupport.raw(95534, v94))) != 0) {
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
                    v74 = NativeSupport.newString(stack);
                    v94 = v74.intern();
                    v76 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 95534, v76);
                }
                Bo.b[14] = v94;
                if (((int)(NativeSupport.raw(95536, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v93 = v77.intern();
                    v79 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 95536, v79);
                }
                Bo.b[15] = v93;
                if (((int)(NativeSupport.raw(95538, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v92 = v80.intern();
                    v82 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 95538, v82);
                }
                Bo.b[16] = v92;
                if (((int)(NativeSupport.raw(95540, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v91 = v83.intern();
                    v85 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 95540, v85);
                }
                Bo.b[17] = v91;
                if (((int)(NativeSupport.raw(95543, v90))) != 0) {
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
                    v86 = NativeSupport.newString(stack);
                    v90 = v86.intern();
                    v88 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 95543, v88);
                }
                Bo.b[18] = v90;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3630ea10  ((JJ)Ljava/lang/Class;)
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

        v53 = Bo.a(arg0);
        v54 = v53;
        if (Bo.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Bo.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Bo.b[0] == 0) || (v15 = Bo.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Bo.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Bo.class == 0) {
            // goto LABEL_41;
        }
        if (Bo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Bo.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Bo.class, Bo.c);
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
        if (Bo.class == 0) {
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
        if (Bo.class == 0) {
            // goto LABEL_41;
        }
        if (Bo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Bo.class, Bo.b);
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

    // native EA: 0x46ef3630f1f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3630f670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.a == 0) {
            // goto LABEL_4;
        }
        v30 = Bo.a(arg0);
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
                if (Bo.class == 0) {
                    // goto LABEL_4;
                }
                if (Bo.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Bo.b(v30);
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

    // native EA: 0x46ef3630fa50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.a == 0) {
            // goto LABEL_4;
        }
        v150 = Bo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bo.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Bo.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Bo.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.b[0] != 0) {
            v16 = Bo.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Bo.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Bo.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Bo.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Bo.c[0] != 0) {
                        v150 = Bo.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Bo.c[0] != 0) {
                            v150 = Bo.c[0].substring(v151);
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
                            if (Bo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Bo.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Bo.b(v150);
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
                            if (Bo.c[0] != 0) {
                                v150 = Bo.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Bo.c[0] != 0) {
                                    v150 = Bo.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Bo.c[0] != 0) {
                                        v150 = Bo.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Bo.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Bo.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Bo.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Bo.b == 0) {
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
                                                if (Bo.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Bo.b[(int)v151] = v124;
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
                                                        if (Bo.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Bo.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Bo.b(v150);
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
                                            if (Bo.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bo.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95537, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95537, v94);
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
                                                if (((int)(NativeSupport.raw(95542, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95542, v148);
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
                                            if (Bo.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Bo.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Bo.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Bo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Bo.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Bo.b(&0x2B7621D82CA17);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Bo.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Bo.class == 0) {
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
        v108 = Bo.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Bo.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Bo.b[0].getKey();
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

    // native EA: 0x46ef36311a60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef363121e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.a == 0) {
            // goto LABEL_4;
        }
        v37 = Bo.a(arg0);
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
                if (Bo.class == 0) {
                    // goto LABEL_4;
                }
                if (Bo.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Bo.b(v37);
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

    // native EA: 0x46ef36312640  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.a == 0) {
            // goto LABEL_4;
        }
        v315 = Bo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Bo.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Bo.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Bo.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Bo.b[0] == 0) || (v16 = Bo.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Bo.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Bo.b[0] != 0) {
                v315 = Bo.b[0].getKey();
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
        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        if (Bo.b == 0) {
            // goto LABEL_4;
        }
        v315 = Bo.b(v315);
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
                if (Bo.class == 0) {
                    // goto LABEL_4;
                }
                if (Bo.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Bo.b(v315);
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
        if (Bo.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Bo.a == 0) {
                // goto LABEL_4;
            }
            v315 = Bo.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(95550, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 95550, v105);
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
                v315 = Bo.b(&0x2B7621D82CA17);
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
                            if (Bo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Bo.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Bo.b(v315);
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
                        if (Bo.b == 0) {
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
                        if (Bo.b == 0) {
                            // goto LABEL_289;
                        }
                        Bo.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(95552, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 95552, v172);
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
                        if (((int)(NativeSupport.raw(95554, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 95554, v197);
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
                        if (Bo.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Bo.b[0].getName();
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
                        if (Bo.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Bo.b[0].getName();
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
                                if (((int)(NativeSupport.raw(95556, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 95556, v223);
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
                        if (Bo.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Bo.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Bo.b(&0x2B7621D82CA17);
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
            if (Bo.class == 0) {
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

    // native EA: 0x46ef36315b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 198)) > 0x30) || (, !(_bittest64(&0x1000008000001, (int)(v139 + 58))))) {
            if (((int)v139) != 122) {
                if (Bo.class == 0) {
                    // goto LABEL_19;
                }
                if (Bo.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Bo.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Bo.class, Bo.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Bo.b == 0) {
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
                v139 = NativeSupport.raw(a1, Bo.class, Bo.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Bo.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Bo.class, Bo.a, arg4);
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
                                    if (v139 == 249) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 194) {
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
        if (Bo.class == 0) {
            // goto LABEL_19;
        }
        if (Bo.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Bo.class, Bo.c, arg4);
        v20 = env;
        if (Bo.b == 0) {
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
        v139 = NativeSupport.raw(a1, Bo.class, Bo.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Bo.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Bo.class, Bo.a, arg4);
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
                            case 225:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 198:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 122:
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
        if (((int)(NativeSupport.raw(95559, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 95559, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95561, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 95561, v111);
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
        if (((int)(NativeSupport.raw(95562, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 95562, v114);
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

    // native EA: 0x46ef363179b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Bo.a(arg0);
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

    // native EA: 0x46ef36318060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Bo.class == 0) {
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
        if (Bo.class == 0) {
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
        if (((int)(NativeSupport.raw(95567, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95567, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95569, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95569, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95570, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95570, v79);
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
            super.<init>(v86, Bo.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36319210  (()V)
    // lift confidence: high
    private static void _1cd9585c9befa13843f67e2bcf8d8d1f() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Bo.a = odd.Ah(v5.lookupClass());
            Bo.b = new Object[(int)19];
            Bo.c = new String[(int)19];
            Bo.a();
        }
    }

}
