package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/PN
public class PN {

    private long S; // J
    private jB T; // La/jB;
    private ArrayDeque q; // Ljava/util/ArrayDeque;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public PN(long arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ef87d30  ((IIJ)V)
    // lift confidence: low
    public void z(int arg0, int arg1, long arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v38;
            long v39;
            long v43;
            long v49;
            long v50;
            long v56;
            long v57;
            long v58;
            long v62;
            long v66;
            long v73;
            long v75;
            long v78;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v118;
            long v126;
            long v132;
            long v134;
            long v143;
            long v145;
            long v149;
            long v151;
            long v152;
            long v155;
            long v158;
            long v159;
            long v165;
            long v166;
            long v170;
            byte v171;
            long v174;
            long v175;
            long v177;
            long v179;
            long v182;
            long v186;
            long v188;
            long v195;
            long v202;
            long v207;
            long v209;
            long v215;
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
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v259;
            long v262;
            long v264;
            long v271;
            long v276;
            long v285;
            long v287;
            long v293;
            long v297;
            long v299;
            long v305;
            long v310;
            long v317;
            long v318;
            long v319;
            long v320;
            long v325;

        v12 = PN.a ^ 0x460FF6DB5791;
        if (((int)(NativeSupport.raw(68783, v317))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v83 = MethodType.methodType();
            v73.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v73;
            v101[1] = "\u00de";
            v101[2] = v99;
            v317 = InternalUtil.invokeMethodHandle();
            v317 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 68783, v107);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v318 = (int)(v24.booleanValue());
        v319 = arg0;
        v320 = arg1;
        if (((int)(NativeSupport.raw(68784, v317))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return;
            v109.findStatic();
            v126 = new Class[4];
            v132 = GetStaticObjectField(Integer.class);
            v126[0] = v132;
            v134 = env;
            NativeSupport.raw(a1, v126, 1, Integer.TYPE);
            v126[2] = Long.TYPE;
            v126[3] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v109;
            v145[1] = "\u00de";
            v145[2] = v143;
            v317 = InternalUtil.invokeMethodHandle();
            v317 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 68784, v149);
        }
        v27 = new Object[4];
        v32 = Integer.valueOf();
        v27[0] = v32;
        v33 = Integer.valueOf();
        v27[1] = v33;
        v38 = Long.valueOf();
        v27[2] = v38;
        v39 = Long.valueOf();
        v27[3] = v39;
        v43 = InternalUtil.invokeSpread();
        v319 = v43.longValue();
        v319 = v318;
        if (v318 != 0) {
            if (self == 0) {
                v151 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
            }
            if (PN.class == 0) {
                // goto LABEL_130;
            }
            if (self.T == 0) {
                // goto LABEL_130;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (((int)(NativeSupport.raw(68785, v317))) != 0) {
                // goto LABEL_39;
            }
            // label LABEL_130:
            v152 = NativeSupport.exceptionOccurred();
            // goto LABEL_131;
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v179 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            // label LABEL_254:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_131;
            NativeSupport.raw(a1, v179, 2, v182);
            if (methodType == 0) {
                // goto LABEL_130;
            }
            v186 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v188 = env;
            if (self.findStatic == 0) {
                v152 = NativeSupport.raw(a1);
                // label LABEL_131:
                v155 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v152, IllegalArgumentException.class)) == 0) {
                        v171 = v152 instanceof IllegalArgumentException;
                        // label LABEL_209:
                        if (v171 != 0) {
                            // label LABEL_211:
                            if (((int)(NativeSupport.raw(68787, v317))) == 0) {
                                v262 = Object.lookup();
                                return;
                                v264 = new Class[3];
                                v264[0] = MethodHandles.Lookup.class;
                                v264[1] = String.class;
                                v264[2] = MethodType.class;
                                v271 = MethodType.methodType();
                                return;
                                v262.findStatic();
                                return;
                                v276 = new Class[3];
                                v276[0] = Object.class;
                                v276[1] = Long.TYPE;
                                v276[2] = Long.TYPE;
                                v285 = MethodType.methodType();
                                v287 = new Object[3];
                                v287[0] = v262;
                                v287[1] = "\u00de";
                                v287[2] = v285;
                                v317 = InternalUtil.invokeMethodHandle();
                                v317 = InternalUtil.spreadOf();
                                v293 = NewGlobalRef(v317);
                                v317 = sub_46EF4360ED20(a1, 68787, v293);
                            }
                            v248 = new Object[3];
                            v248[0] = v152;
                            v253 = Long.valueOf();
                            v248[1] = v253;
                            v254 = Long.valueOf();
                            v248[2] = v254;
                            v258 = InternalUtil.invokeSpread();
                            if (v258 == 0) {
                                // label LABEL_258:
                                return;
                            }
                            v259 = env;
                            // label LABEL_253:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_252:
                        v259 = env;
                        // goto LABEL_253;
                    }
                    if (((int)(NativeSupport.raw(68786, v317))) != 0) {
                        // label LABEL_134:
                        v158 = env;
                        v159 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v159[0] = v152;
                        v165 = Long.valueOf();
                        v159[1] = v165;
                        v166 = Long.valueOf();
                        v159[2] = v166;
                        v170 = InternalUtil.invokeSpread();
                        if (v170 != 0) {
                            Throw();
                        } else {
                            v297 = env;
                            if (NullPointerException.class == 0) {
                                v175 = NativeSupport.raw(a1);
                                // goto LABEL_207;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_156;
                        // goto LABEL_206;
                    }
                    // label LABEL_156:
                    v175 = NativeSupport.exceptionOccurred();
                    // label LABEL_207:
                    v246 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_252;
                    }
                    v171 = NativeSupport.raw(a1, v175, IllegalArgumentException.class);
                    // goto LABEL_209;
                    v158 = env;
                    if (Class.class == 0) {
                        // goto LABEL_206;
                    }
                    v217 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v158 = env;
                    // label LABEL_206:
                    v175 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                    NativeSupport.raw(a1, v217, 2, v220);
                    if (methodType == 0) {
                        // goto LABEL_156;
                    }
                    v224 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    // goto LABEL_156;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_156;
                    }
                    v226 = env;
                    if (self.findStatic == 0) {
                        v175 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    v310 = NativeSupport.raw(a1, "a");
                    v174.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    v232 = env;
                    v233 = NativeSupport.raw(a1, 3, Class.class, 0, v310, v224, MethodHandles.Lookup.class);
                    v232 = env;
                    NativeSupport.raw(a1, v233, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_205;
                    }
                    v238 = env;
                    if (Long.TYPE == 0) {
                        v244 = NativeSupport.raw(a1);
                        // goto LABEL_275;
                    }
                    v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v233[1] = v240;
                    v233[2] = Long.TYPE;
                    // label LABEL_205:
                    // label LABEL_275:
                    if ((v244 instanceof IllegalArgumentException) == 0) {
                        v259 = env;
                        // goto LABEL_253;
                    }
                    // goto LABEL_211;
                    v232 = env;
                    v299 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                    v299[0] = v174;
                    v299[1] = "\u00de";
                    v299[2] = v243;
                    v317 = InternalUtil.invokeMethodHandle();
                    v317 = InternalUtil.spreadOf();
                    v305 = NewGlobalRef(v317);
                    v317 = sub_46EF4360ED20(a1, 68786, v305);
                    // goto LABEL_134;
                    // goto LABEL_205;
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_275;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_252;
            }
            NativeSupport.raw(a1, "a");
            v177.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (Boolean.class == 0) {
                // goto LABEL_130;
            }
            v151 = env;
            v325 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v195 = NativeSupport.raw(a1, 4, Class.class, 0);
            v49 = env;
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            NativeSupport.raw(a1, v195, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            v151 = env;
            v202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v195[1] = v202;
            v195[2] = Long.TYPE;
            v195[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_130;
            }
            v207 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v49 = env;
            v209 = NativeSupport.raw(a1, 3, Object.class, 0, v195, v186);
            v209[0] = v177;
            v209[1] = "\u00fd";
            v209[2] = v207;
            v317 = InternalUtil.invokeMethodHandle();
            v317 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(a1, 68785, v215);
            // label LABEL_39:
            v49 = env;
            v50 = NativeSupport.raw(a1, 4, Object.class, 0);
            v50[0] = v244;
            v56 = Long.valueOf();
            v50[1] = v56;
            v57 = Long.valueOf();
            v50[2] = v57;
            v58 = Long.valueOf();
            v50[3] = v58;
            v62 = InternalUtil.invokeSpread();
            v318 = (int)(v62.booleanValue());
            if (((int)v318) == 0) {
                return;
            }
            // goto LABEL_55;
            // goto LABEL_130;
            // goto LABEL_254;
            // goto LABEL_130;
            // goto LABEL_254;
            // label LABEL_186:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        // label LABEL_55:
        v66 = new Nj();
        if (v66 != 0) {
            if (v66 != 0) {
                super.<init>(v319);
                if (self.q != 0) {
                    v318 = self.q.add(v66);
                    return;
                }
            }
            // goto LABEL_258;
        }
    }

    // native EA: 0x46ef3ef8b450  ((JILjava/util/function/LongConsumer;)V)
    // lift confidence: low
    public void l(long arg0, int arg1, LongConsumer arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            int v27;
            long v30;
            long v34;
            long v39;
            long v41;
            long v42;
            long v49;
            long v51;
            long v58;
            long v61;
            long v62;
            long v67;
            long v69;
            long v75;
            long v77;
            long v83;
            long v84;
            long v88;
            int v90;
            boolean v91;
            long v99;
            long v101;
            long v108;
            long v118;
            long v124;
            long v126;
            long v132;
            long v134;
            long v139;
            long v140;
            long v144;
            long v147;
            long v149;
            long v155;
            long v162;
            long v173;
            long v175;
            long v179;
            long v181;
            long v186;
            long v188;
            long v189;
            long v193;
            long v196;
            long v198;
            long v204;
            long v213;
            long v219;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            int v240;
            long v244;
            long v246;
            long v249;
            long v254;
            long v261;
            long v267;
            long v270;
            long v272;
            long v278;
            long v279;
            long v280;
            long v282;
            long v283;
            long v284;
            long v286;
            byte v288;
            long v293;
            long v294;
            byte v297;
            long v301;
            long v302;
            long v308;
            long v309;
            long v313;
            long v315;
            long v316;
            long v321;
            long v326;
            long v327;
            long v331;
            long v333;
            long v335;
            long v342;
            long v347;
            long v356;
            long v358;
            long v364;
            long v372;
            long v373;
            long v376;
            long v383;
            long v385;
            long v391;
            long v392;
            long v397;
            long v399;
            long v402;
            long v403;
            long v404;
            long v406;
            long v409;
            long v410;
            long v416;
            long v417;
            long v421;
            long v423;
            long v424;
            long v426;
            long v433;
            long v435;
            long v441;
            long v442;
            long v447;
            long v449;
            long v452;
            long v453;
            long v456;
            long v458;
            long v465;
            long v470;
            long v479;
            long v481;
            long v488;
            long v490;
            long v496;
            long v500;
            long v506;
            long v511;
            long v513;
            long v522;
            long v523;
            long v524;
            long v525;
            long v529;
            long v531;
            long v533;
            long v536;
            long v542;

        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = PN.a ^ 0x5E5E04DBD25;
        if (((int)(NativeSupport.raw(68789, v522))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v244 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v246 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v249 = env;
            NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v246[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v246[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v254 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v244.findStatic();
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
            v261 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v267 = GetStaticObjectField(Long.class);
            v261[0] = v267;
            v261[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v272 = new Object[3];
            v272[0] = v244;
            v272[1] = "\u00de";
            v272[2] = v270;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v522 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v522 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v278 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 68789, v278);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v523 = (int)(v24.booleanValue());
        v529 = v523;
        v523 = 0;
        v524 = arg1;
        if (arg1 > 0) {
            v542 = (int)(-arg1);
            while (1) {
                if (self == 0) {
                    v30 = env;
                    if (NullPointerException.class == 0) {
                        v279 = NativeSupport.raw(a1);
                        // label LABEL_263:
                        v282 = env;
                        if ((NativeSupport.raw(a1, v279, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_281;
                        }
                        // goto LABEL_468;
                        // goto LABEL_467;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                }
                // label LABEL_262:
                v279 = NativeSupport.exceptionOccurred();
                // goto LABEL_263;
                v524 = v529;
                if (((int)v529) == 0) {
                    if (ArrayDeque.class == 0) {
                        // goto LABEL_275;
                    }
                    if (self.isEmpty == 0) {
                        // goto LABEL_275;
                    }
                    if (self == 0) {
                        v293 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_275:
                            v294 = NativeSupport.exceptionOccurred();
                        } else {
                            v294 = NativeSupport.raw(a1);
                        }
                        v286 = env;
                        if ((NativeSupport.raw(a1, v294, IllegalArgumentException.class)) == 0) {
                            v297 = v294 instanceof IllegalArgumentException;
                            // goto LABEL_301;
                        }
                        // label LABEL_281:
                        if (((int)(NativeSupport.raw(68790, v522))) != 0) {
                            // label LABEL_282:
                            v301 = env;
                            v302 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v302[0] = v294;
                            v308 = Long.valueOf();
                            v302[1] = v308;
                            v309 = Long.valueOf();
                            v302[2] = v309;
                            v313 = InternalUtil.invokeSpread();
                            if (v313 != 0) {
                                Throw();
                                // goto LABEL_393;
                            }
                            v406 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_393;
                            v404 = NativeSupport.raw(a1);
                            // label LABEL_394:
                            v282 = env;
                            if ((NativeSupport.raw(a1, v404, IllegalArgumentException.class)) != 0) {
                                // goto LABEL_396;
                            }
                            // label LABEL_468:
                            Throw(v404);
                            break;
                            // label LABEL_467:
                            NativeSupport.raw(a1);
                            // goto LABEL_468;
                            // label LABEL_393:
                            v404 = NativeSupport.exceptionOccurred();
                            // goto LABEL_394;
                            // label LABEL_383:
                            v404 = NativeSupport.raw(a1);
                            // goto LABEL_394;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_393;
                        }
                        if (lookup == 0) {
                            // goto LABEL_393;
                        }
                        v315 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_393;
                        v301 = env;
                        if (Class.class == 0) {
                            // goto LABEL_383;
                        }
                        v376 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v301 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_383;
                        }
                        NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
                        v301 = env;
                        if (String.class == 0) {
                            // goto LABEL_383;
                        }
                        NativeSupport.raw(a1, v376, 1, String.class);
                        v301 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_383;
                        }
                        NativeSupport.raw(a1, v376, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_298;
                        }
                        v383 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_298;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_298;
                        }
                        v385 = env;
                        if (self.findStatic != 0) {
                            v511 = NativeSupport.raw(a1, "a");
                            v315.findStatic();
                            v391 = env;
                            if (Class.class == 0) {
                                // goto LABEL_484;
                            }
                            v392 = NativeSupport.raw(a1, 3, Class.class, 0, v511, v383, MethodHandles.Lookup.class, v522);
                            v391 = env;
                            if (Object.class == 0) {
                                // goto LABEL_484;
                            }
                            NativeSupport.raw(a1, v392, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_382;
                            }
                            v397 = env;
                            if (Long.TYPE == 0) {
                                v403 = NativeSupport.raw(a1);
                                // goto LABEL_485;
                            }
                            v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v392[1] = v399;
                            v392[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_382;
                            }
                            v402 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_382;
                            }
                            v391 = env;
                            if (Object.class != 0) {
                                v490 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                                v490[0] = v315;
                                v490[1] = "\u00de";
                                v490[2] = v402;
                                v522 = InternalUtil.invokeMethodHandle();
                                v522 = InternalUtil.spreadOf();
                                v496 = NewGlobalRef(v522);
                                v522 = sub_46EF4360ED20(a1, 68790, v496);
                                // goto LABEL_282;
                                // label LABEL_382:
                                v403 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_484:
                                v403 = NativeSupport.raw(a1);
                            }
                            // label LABEL_485:
                            if ((v403 instanceof IllegalArgumentException) == 0) {
                                // goto LABEL_497;
                            }
                            // label LABEL_397:
                            if (((int)(NativeSupport.raw(68792, v522))) != 0) {
                                // label LABEL_398:
                                v409 = env;
                                v410 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v410[0] = v403;
                                v416 = Long.valueOf();
                                v410[1] = v416;
                                v417 = Long.valueOf();
                                v410[2] = v417;
                                v421 = InternalUtil.invokeSpread();
                                if (v421 != 0) {
                                    Throw();
                                    // goto LABEL_414;
                                }
                                v488 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_414;
                                v424 = NativeSupport.raw(a1);
                                // label LABEL_435:
                                v282 = env;
                                if (IllegalArgumentException.class == 0) {
                                    // goto LABEL_467;
                                }
                                if ((NativeSupport.raw(a1, v424, IllegalArgumentException.class)) == 0) {
                                    // goto LABEL_468;
                                }
                                // label LABEL_437:
                                // label LABEL_438:
                                if (((int)(NativeSupport.raw(68795, v522))) != 0) {
                                    // goto LABEL_312;
                                }
                                v456 = Object.lookup();
                                v458 = new Class[3];
                                v458[0] = MethodHandles.Lookup.class;
                                v458[1] = String.class;
                                v458[2] = MethodType.class;
                                v465 = MethodType.methodType();
                                v456.findStatic();
                                v470 = new Class[3];
                                v470[0] = Object.class;
                                v470[1] = Long.TYPE;
                                v470[2] = Long.TYPE;
                                v479 = MethodType.methodType();
                                v481 = new Object[3];
                                v481[0] = v456;
                                v481[1] = "\u00de";
                                v481[2] = v479;
                                v522 = InternalUtil.invokeMethodHandle();
                                v522 = InternalUtil.spreadOf();
                                v364 = NewGlobalRef(v522);
                                // label LABEL_351:
                                v522 = sub_46EF4360ED20(a1, 68795, v364);
                                // label LABEL_312:
                                v321 = new Object[3];
                                v321[0] = v424;
                                v326 = Long.valueOf();
                                v321[1] = v326;
                                v327 = Long.valueOf();
                                v321[2] = v327;
                                v331 = InternalUtil.invokeSpread();
                                if (v331 != 0) {
                                    Throw();
                                    break;
                                }
                                // label LABEL_389:
                                // label LABEL_354:
                                break;
                                // label LABEL_414:
                                v424 = NativeSupport.exceptionOccurred();
                                // goto LABEL_435;
                                // label LABEL_434:
                                v424 = NativeSupport.raw(a1);
                                // goto LABEL_435;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_414;
                            }
                            if (lookup == 0) {
                                // goto LABEL_414;
                            }
                            v423 = Object.lookup();
                            // goto LABEL_414;
                            v409 = env;
                            if (Class.class == 0) {
                                // goto LABEL_434;
                            }
                            v426 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v409 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_434;
                            }
                            NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
                            v409 = env;
                            if (String.class == 0) {
                                // goto LABEL_434;
                            }
                            NativeSupport.raw(a1, v426, 1, String.class);
                            v409 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_434;
                            }
                            NativeSupport.raw(a1, v426, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_414;
                            }
                            v433 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_414;
                            }
                            // goto LABEL_414;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_414;
                            }
                            v435 = env;
                            if (self.findStatic == 0) {
                                v424 = NativeSupport.raw(a1);
                                // goto LABEL_435;
                            }
                            v513 = NativeSupport.raw(a1, "a");
                            v423.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_414;
                            }
                            v441 = env;
                            v442 = NativeSupport.raw(a1, 3, Class.class, 0, v513, v433, MethodHandles.Lookup.class);
                            v441 = env;
                            NativeSupport.raw(a1, v442, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_433;
                            }
                            v447 = env;
                            if (Long.TYPE == 0) {
                                v453 = NativeSupport.raw(a1);
                                // goto LABEL_495;
                            }
                            v449 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v442[1] = v449;
                            v442[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_433;
                            }
                            v452 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_433;
                            }
                            v441 = env;
                            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v442);
                            v500[0] = v423;
                            v500[1] = "\u00de";
                            v500[2] = v452;
                            v522 = InternalUtil.invokeMethodHandle();
                            v522 = InternalUtil.spreadOf();
                            v506 = NewGlobalRef(v522);
                            v522 = sub_46EF4360ED20(a1, 68792, v506);
                            // goto LABEL_398;
                            // label LABEL_433:
                            v453 = NativeSupport.exceptionOccurred();
                            // label LABEL_495:
                            if ((v453 instanceof IllegalArgumentException) != 0) {
                                // goto LABEL_438;
                            }
                            // label LABEL_497:
                            Throw(v453);
                            break;
                            v453 = NativeSupport.raw(a1);
                            // goto LABEL_495;
                            v280 = NativeSupport.exceptionOccurred();
                            // label LABEL_304:
                            // goto LABEL_468;
                            // label LABEL_298:
                            v316 = NativeSupport.exceptionOccurred();
                        } else {
                            v316 = NativeSupport.raw(a1);
                        }
                        v282 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_467;
                        }
                        v297 = NativeSupport.raw(a1, v316, IllegalArgumentException.class);
                        // label LABEL_301:
                        if (v297 == 0) {
                            // goto LABEL_468;
                        }
                        // label LABEL_396:
                        // goto LABEL_397;
                        // label LABEL_303:
                        NativeSupport.raw(a1);
                        // goto LABEL_304;
                    }
                    v523 = (int)(v316.isEmpty());
                    if (NativeSupport.hasException()) {
                        v280 = NativeSupport.exceptionOccurred();
                        v286 = env;
                        if ((NativeSupport.raw(a1, v280, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_281;
                        }
                        if ((v280 instanceof IllegalArgumentException) == 0) {
                            // goto LABEL_468;
                        }
                        // goto LABEL_396;
                        // goto LABEL_303;
                    }
                    if (((int)v523) != 0) {
                        break;
                    }
                    if (self == 0) {
                        v34 = env;
                        if (NullPointerException.class == 0) {
                            v284 = NativeSupport.raw(a1);
                            // goto LABEL_268;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_267;
                        }
                    }
                    // label LABEL_267:
                    v284 = NativeSupport.exceptionOccurred();
                    // label LABEL_268:
                    v286 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_303;
                    }
                    if ((NativeSupport.raw(a1, v284, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_396;
                    }
                    v288 = v284 instanceof IllegalArgumentException;
                    // label LABEL_362:
                    if (v288 == 0) {
                        // goto LABEL_468;
                    }
                    // goto LABEL_437;
                    v524 = 0;
                    if (ArrayDeque.class == 0) {
                        // goto LABEL_359;
                    }
                    if (self.peek == 0) {
                        // goto LABEL_359;
                    }
                    if (self == 0) {
                        v372 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_359:
                            v373 = NativeSupport.exceptionOccurred();
                        } else {
                            v373 = NativeSupport.raw(a1);
                        }
                        v282 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_467;
                        }
                        v288 = NativeSupport.raw(a1, v373, IllegalArgumentException.class);
                        // goto LABEL_362;
                    }
                    v523 = self.peek();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_359;
                    }
                }
                if (Nj.class == 0) {
                    // goto LABEL_308;
                }
                if ((v523 instanceof Nj) == 0) {
                    // label LABEL_306:
                    v58 = env;
                    if (ClassCastException.class != 0) {
                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                        // label LABEL_308:
                        v283 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_352:
                        v283 = NativeSupport.raw(a1);
                    }
                    // goto LABEL_309;
                }
                if (((int)(NativeSupport.raw(68799, v522))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_308;
                    }
                    if (lookup == 0) {
                        // goto LABEL_308;
                    }
                    v39 = Object.lookup();
                    // goto LABEL_308;
                    v41 = env;
                    if (Class.class == 0) {
                        // goto LABEL_266;
                    }
                    v42 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v41 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_266;
                    }
                    NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
                    v41 = env;
                    if (String.class == 0) {
                        // goto LABEL_266;
                    }
                    NativeSupport.raw(a1, v42, 1, String.class);
                    v41 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_266;
                    }
                    NativeSupport.raw(a1, v42, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_308;
                    }
                    v49 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    // goto LABEL_308;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_308;
                    }
                    v51 = env;
                    if (self.findStatic == 0) {
                        v283 = NativeSupport.raw(a1);
                        // goto LABEL_309;
                    }
                    NativeSupport.raw(a1, "a");
                    v531 = v39.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_308;
                    }
                    v58 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_352;
                    }
                    NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v41 = env;
                    // label LABEL_266:
                    v283 = NativeSupport.raw(a1);
                    // label LABEL_309:
                    v282 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_467;
                    }
                    if ((NativeSupport.raw(a1, v283, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_468;
                    }
                    if (((int)(NativeSupport.raw(68804, v522))) != 0) {
                        // goto LABEL_312;
                    }
                    v333 = Object.lookup();
                    v335 = new Class[3];
                    v335[0] = MethodHandles.Lookup.class;
                    v335[1] = String.class;
                    v335[2] = MethodType.class;
                    v342 = MethodType.methodType();
                    v333.findStatic();
                    v347 = new Class[3];
                    v347[0] = Object.class;
                    v347[1] = Long.TYPE;
                    v347[2] = Long.TYPE;
                    v356 = MethodType.methodType();
                    v358 = new Object[3];
                    v358[0] = v333;
                    v358[1] = "\u00de";
                    v358[2] = v356;
                    v522 = InternalUtil.invokeMethodHandle();
                    v522 = InternalUtil.spreadOf();
                    v364 = NewGlobalRef(v522);
                    // goto LABEL_351;
                    break;
                    NativeSupport.raw(a1, v61, 0, v62);
                    v61[1] = Long.TYPE;
                    v61[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_308;
                    }
                    v67 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    v41 = env;
                    if (Object.class == 0) {
                        // goto LABEL_266;
                    }
                    v69 = NativeSupport.raw(a1, 3, Object.class, 0, v61, v49);
                    v69[0] = v39;
                    v69[1] = "\u00fd";
                    v69[2] = v67;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_308;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_308;
                    }
                    v522 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_308;
                    }
                    v522 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    v75 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 68799, v75);
                }
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v77 = NativeSupport.raw(a1, 3, Object.class, 0);
                v77[0] = v283;
                if (Long.class == 0) {
                    // goto LABEL_308;
                }
                if (Long.class == 0) {
                    // goto LABEL_308;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_308;
                }
                v83 = Long.valueOf();
                v77[1] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                v84 = Long.valueOf();
                v77[2] = v84;
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_308;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_308;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_308;
                }
                v88 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (Long.class == 0) {
                    // goto LABEL_308;
                }
                if (self.longValue == 0) {
                    // goto LABEL_308;
                }
                v523 = v88.longValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                v90 = -(v523 < arg0);
                v91 = v523 <= arg0;
                if (v523 > arg0) {
                }
                v523 = 1;
                if (!v91) {
                    break;
                }
                if (self == 0) {
                    v58 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_352;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                }
                if (PN.class == 0) {
                    // goto LABEL_308;
                }
                if (self.q == 0) {
                    // goto LABEL_308;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (ArrayDeque.class == 0) {
                    // goto LABEL_308;
                }
                if (self.poll == 0) {
                    // goto LABEL_308;
                }
                if (self.q == 0) {
                    // goto LABEL_306;
                }
                v523 = self.q.poll();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (Nj.class == 0) {
                    break;
                }
                if ((v523 instanceof Nj) == 0) {
                    // goto LABEL_354;
                }
                v523 = v529;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                }
                if (PN.class == 0) {
                    break;
                }
                if (self.T == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(68808, v522))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v99 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v101 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v101[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v101[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v101[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v108 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    if (self.findStatic == 0) {
                        break;
                    }
                    v533 = v99.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v118 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v118[0] = Object.class;
                    v118[1] = Long.TYPE;
                    v118[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v124 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v126 = new Object[3];
                    v126[0] = v99;
                    v126[1] = "\u00fd";
                    v126[2] = v124;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v522 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v522 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v132 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 68808, v132);
                }
                if (Object.class == 0) {
                    break;
                }
                v134 = new Object[3];
                v134[0] = v523;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v139 = Long.valueOf();
                v134[1] = v139;
                if (NativeSupport.hasException()) {
                    break;
                }
                v140 = Long.valueOf();
                v134[2] = v140;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v144 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.class == 0) {
                    break;
                }
                if (self.longValue == 0) {
                    break;
                }
                v525 = v144.longValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(68813, v522))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v147 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v149 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v149[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v149[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v149[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v155 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    if (self.findStatic == 0) {
                        break;
                    }
                    v536 = v147.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Boolean.class == 0) {
                        break;
                    }
                    if (Boolean.TYPE == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v162 = new Class[4];
                    if (Object.class == 0) {
                        break;
                    }
                    v162[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v162[1] = Long.TYPE;
                    v162[2] = Long.TYPE;
                    v162[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v173 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v175 = new Object[3];
                    v175[0] = v147;
                    v175[1] = "\u00fd";
                    v175[2] = v173;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v522 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v522 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v179 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 68813, v179);
                }
                if (Object.class == 0) {
                    break;
                }
                v181 = new Object[4];
                v181[0] = self.T;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v186 = Long.valueOf();
                v181[1] = v186;
                if (NativeSupport.hasException()) {
                    break;
                }
                v188 = Long.valueOf();
                v181[2] = v188;
                if (NativeSupport.hasException()) {
                    break;
                }
                v189 = Long.valueOf();
                v181[3] = v189;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v193 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Boolean.class == 0) {
                    break;
                }
                if (self.booleanValue == 0) {
                    break;
                }
                v524 = (int)(v193.booleanValue());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(68816, v522))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v196 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v198 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v198[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v198[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v198[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v204 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    if (self.findStatic == 0) {
                        break;
                    }
                    v536 = v196.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v213 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v213[0] = Object.class;
                    v213[1] = Long.TYPE;
                    v213[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v219 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v221 = new Object[3];
                    v221[0] = v196;
                    v221[1] = "\u00fd";
                    v221[2] = v219;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v522 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v522 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v225 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 68816, v225);
                }
                if (Object.class == 0) {
                    break;
                }
                v227 = new Object[3];
                v227[0] = v523;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v232 = Long.valueOf();
                v227[1] = v232;
                if (NativeSupport.hasException()) {
                    break;
                }
                v233 = Long.valueOf();
                v227[2] = v233;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v237 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.class == 0) {
                    break;
                }
                if (self.longValue == 0) {
                    break;
                }
                v525 = v237.longValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (LongConsumer.class == 0) {
                    break;
                }
                if (self.accept == 0) {
                    break;
                }
                if (arg2 == 0) {
                    // goto LABEL_389;
                }
                arg2.accept(v525);
                if (0 >= 0xFF) {
                } else {
                    v240 = 0 + 1;
                }
                v523 = 1;
                v524 = arg1;
                v27 = 1 + 1;
                if ((1 + ((int)v542)) != 0) {
                    continue;
                }
                break;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ef91340  (()V)
    // lift confidence: medium
    public void a() {
            long v11;
            long v16;
            long v17;
            long v26;
            long v28;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v68;

        if (((int)(NativeSupport.raw(68788, v68))) == 0) {
            v26 = Object.lookup();
            return;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v34 = MethodType.methodType();
            return;
            v26.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v26;
            v56[1] = "\u00fd";
            v56[2] = v54;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 68788, v62);
        }
        v11 = new Object[3];
        v11[0] = self.T;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
        if (self.q != 0) {
            self.q.clear();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ef91f40  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ef91f50  ((JJ)I)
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
        if (PN.class == 0) {
            // goto LABEL_138;
        }
        if (PN.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PN.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= PN.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (PN.c[0] != 0) {
            // goto LABEL_7;
        }
        if (PN.class == 0) {
            // goto LABEL_138;
        }
        if (PN.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PN.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= PN.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((PN.b[0] != 0) && ((PN.b[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = PN.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (PN.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = PN.b[0].toCharArray();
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
                        if (PN.class == 0) {
                            break;
                        }
                        if (PN.c == 0) {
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
                        if (PN.c == 0) {
                            // goto LABEL_135;
                        }
                        PN.c[(int)v6] = v50;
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

    // native EA: 0x46ef3ef92f70  (()V)
    // lift confidence: low
    private static void b() {
            long v43;
            long v45;
            long v47;
            long v49;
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
            long v79;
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
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            Object[] v161 = new Object[3];
            Object[] v163 = new Object[3];
            Object[] v165 = new Object[4];
            Object[] v167 = new Object[4];
            Object[] v169 = new Object[6];
            Object[] v171 = new Object[6];
            Object[] v173 = new Object[8];
            Object[] v176 = new Object[8];
            Object[] v179 = new Object[4];
            Object[] v180 = new Object[8];
            Object[] v182 = new Object[6];
            Object[] v183 = new Object[6];
            Object[] v184 = new Object[6];
            Object[] v185 = new Object[11];
            Object[] v187 = new Object[13];

        if (((int)(NativeSupport.raw(68796, v134))) != 0) {
            if (PN.b == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x72007F00000039);
            v134 = v47.intern();
            v49 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 68796, v49);
            if (PN.b == 0) {
                // goto LABEL_73;
            }
        }
        PN.b[0] = v134;
        if (((int)(NativeSupport.raw(68798, v133))) != 0) {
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
            v51 = NativeSupport.newString(stack);
            v133 = v51.intern();
            v53 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 68798, v53);
        }
        PN.b[1] = v133;
        if (((int)(NativeSupport.raw(68800, v132))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x3B006B000F0035);
            v132 = v54.intern();
            v56 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 68800, v56);
        }
        PN.b[2] = v132;
        PN.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(68802, v131))) != 0) {
            if (PN.c == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v131 = v57.intern();
            v59 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 68802, v59);
            if (PN.c == 0) {
                // goto LABEL_73;
            }
        }
        PN.c[3] = v131;
        if (((int)(NativeSupport.raw(68803, v130))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0xC0062007F0007);
            v130 = v60.intern();
            v62 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 68803, v62);
        }
        PN.b[4] = v130;
        PN.b[5] = Long.TYPE;
        if (((int)(NativeSupport.raw(68805, v129))) != 0) {
            if (PN.c == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v129 = v63.intern();
            v65 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 68805, v65);
            if (PN.c == 0) {
                // goto LABEL_73;
            }
        }
        PN.c[5] = v129;
        if (((int)(NativeSupport.raw(68807, v128))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x79005A0070004A);
            v128 = v66.intern();
            v68 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 68807, v68);
        }
        PN.b[6] = v128;
        if (((int)(NativeSupport.raw(68809, v127))) != 0) {
        } else {
            __rdtsc();
            v69 = NativeSupport.newString(&7536704);
            v127 = v69.intern();
            v71 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 68809, v71);
        }
        PN.b[7] = v127;
        PN.b[8] = Integer.TYPE;
        if (((int)(NativeSupport.raw(68810, v126))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v72 = NativeSupport.newString(stack);
            v126 = v72.intern();
            v74 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 68810, v74);
            if (PN.c == 0) {
                // goto LABEL_73;
            }
            // goto LABEL_52;
        }
        if (PN.c != 0) {
            // label LABEL_52:
            PN.c[8] = v126;
            PN.b[9] = Void.TYPE;
            if (((int)(NativeSupport.raw(68812, v125))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v43 = NativeSupport.newString(stack);
                v125 = v43.intern();
                v45 = NewGlobalRef(v125);
                v125 = sub_46EF4360ED20(env, 68812, v45);
            }
            if (PN.c != 0) {
                PN.c[9] = v125;
                if (((int)(NativeSupport.raw(68814, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v124 = v75.intern();
                    v77 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 68814, v77);
                }
                PN.b[10] = v124;
                if (((int)(NativeSupport.raw(68817, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v123 = v79.intern();
                    v81 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 68817, v81);
                }
                PN.b[11] = v123;
                if (((int)(NativeSupport.raw(68819, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v122 = v83.intern();
                    v85 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 68819, v85);
                }
                PN.b[12] = v122;
                if (((int)(NativeSupport.raw(68820, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v121 = v87.intern();
                    v89 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 68820, v89);
                }
                PN.b[13] = v121;
                if (((int)(NativeSupport.raw(68822, v120))) != 0) {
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
                    v91 = NativeSupport.newString(stack);
                    v120 = v91.intern();
                    v93 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 68822, v93);
                }
                PN.b[14] = v120;
                if (((int)(NativeSupport.raw(68824, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v119 = v95.intern();
                    v97 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 68824, v97);
                }
                PN.b[15] = v119;
                if (((int)(NativeSupport.raw(68825, v118))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v118 = v99.intern();
                    v101 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 68825, v101);
                }
                PN.b[16] = v118;
                if (((int)(NativeSupport.raw(68827, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v103 = NativeSupport.newString(stack);
                    v117 = v103.intern();
                    v105 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 68827, v105);
                }
                PN.b[17] = v117;
                if (((int)(NativeSupport.raw(68931, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v107 = NativeSupport.newString(stack);
                    v116 = v107.intern();
                    v109 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 68931, v109);
                }
                PN.b[18] = v116;
                if (((int)(NativeSupport.raw(68933, v115))) != 0) {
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
                    v111 = NativeSupport.newString(stack);
                    v115 = v111.intern();
                    v113 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 68933, v113);
                }
                PN.b[19] = v115;
                return;
            }
        }
        // label LABEL_73:
    }

    // native EA: 0x46ef3ef954e0  ((JJ)Ljava/lang/Class;)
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

        v53 = PN.a(arg0);
        v54 = v53;
        if (PN.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= PN.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((PN.b[0] == 0) || (v15 = PN.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((PN.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (PN.class == 0) {
            // goto LABEL_41;
        }
        if (PN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (PN.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, PN.class, PN.c);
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
        if (PN.class == 0) {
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
        if (PN.class == 0) {
            // goto LABEL_41;
        }
        if (PN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, PN.class, PN.b);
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

    // native EA: 0x46ef3ef95cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ef96140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.a == 0) {
            // goto LABEL_4;
        }
        v30 = PN.a(arg0);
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
                if (PN.class == 0) {
                    // goto LABEL_4;
                }
                if (PN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = PN.b(v30);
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

    // native EA: 0x46ef3ef96520  ((JJ)Ljava/lang/reflect/Field;)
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

        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.a == 0) {
            // goto LABEL_4;
        }
        v150 = PN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (PN.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= PN.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (PN.b[0] != 0) {
            v16 = PN.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (PN.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (PN.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < PN.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (PN.c[0] != 0) {
                        v150 = PN.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (PN.c[0] != 0) {
                            v150 = PN.c[0].substring(v151);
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
                            if (PN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = PN.b(v150);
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
                            if (PN.c[0] != 0) {
                                v150 = PN.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (PN.c[0] != 0) {
                                    v150 = PN.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (PN.c[0] != 0) {
                                        v150 = PN.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = PN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (PN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = PN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (PN.b == 0) {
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
                                                if (PN.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                PN.b[(int)v151] = v124;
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
                                                        if (PN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (PN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = PN.b(v150);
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
                                            if (PN.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PN.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(68830, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 68830, v94);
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
                                                if (((int)(NativeSupport.raw(68832, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 68832, v148);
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
                                            if (PN.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PN.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = PN.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (PN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (PN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = PN.b(&0x2ABFE8E38C526);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = PN.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (PN.class == 0) {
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
        v108 = PN.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (PN.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = PN.b[0].getKey();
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

    // native EA: 0x46ef3ef98530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ef98cb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.a == 0) {
            // goto LABEL_4;
        }
        v37 = PN.a(arg0);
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
                if (PN.class == 0) {
                    // goto LABEL_4;
                }
                if (PN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = PN.b(v37);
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

    // native EA: 0x46ef3ef99110  ((JJ)Ljava/lang/reflect/Method;)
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

        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.a == 0) {
            // goto LABEL_4;
        }
        v315 = PN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (PN.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= PN.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((PN.b[0] == 0) || (v16 = PN.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = PN.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (PN.b[0] != 0) {
                v315 = PN.b[0].getKey();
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
        if (PN.class == 0) {
            // goto LABEL_4;
        }
        if (PN.b == 0) {
            // goto LABEL_4;
        }
        v315 = PN.b(v315);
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
                if (PN.class == 0) {
                    // goto LABEL_4;
                }
                if (PN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = PN.b(v315);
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
        if (PN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (PN.a == 0) {
                // goto LABEL_4;
            }
            v315 = PN.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(68842, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 68842, v105);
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
                v315 = PN.b(&0x2ABFE8E38C526);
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
                            if (PN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = PN.b(v315);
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
                        if (PN.b == 0) {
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
                        if (PN.b == 0) {
                            // goto LABEL_289;
                        }
                        PN.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(68844, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 68844, v172);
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
                        if (((int)(NativeSupport.raw(68846, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 68846, v197);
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
                        if (PN.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PN.b[0].getName();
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
                        if (PN.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PN.b[0].getName();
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
                                if (((int)(NativeSupport.raw(68849, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 68849, v223);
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
                        if (PN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (PN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = PN.b(&0x2ABFE8E38C526);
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
            if (PN.class == 0) {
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

    // native EA: 0x46ef3ef9c630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 101)) > 8) || (, !(_bittest(&265, (int)(v139 - 101))))) {
            if (((int)v139) != 231) {
                if (PN.class == 0) {
                    // goto LABEL_19;
                }
                if (PN.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (PN.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, PN.class, PN.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (PN.b == 0) {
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
                v139 = NativeSupport.raw(a1, PN.class, PN.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (PN.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, PN.class, PN.a, arg4);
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
                                    if (v139 == 222) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 253) {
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
        if (PN.class == 0) {
            // goto LABEL_19;
        }
        if (PN.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, PN.class, PN.c, arg4);
        v20 = env;
        if (PN.b == 0) {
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
        v139 = NativeSupport.raw(a1, PN.class, PN.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (PN.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, PN.class, PN.a, arg4);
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
                            case 231:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 104:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 101:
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
        if (((int)(NativeSupport.raw(68856, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 68856, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(68857, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 68857, v111);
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
        if (((int)(NativeSupport.raw(68859, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 68859, v114);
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

    // native EA: 0x46ef3ef9e470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = PN.a(arg0);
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

    // native EA: 0x46ef3ef9eaf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PN.class == 0) {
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
        if (PN.class == 0) {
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
        if (((int)(NativeSupport.raw(68863, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 68863, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(68864, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 68864, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(68865, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 68865, v79);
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
            super.<init>(v86, PN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ef9fca0  (()V)
    // lift confidence: high
    private static void _5df416934f879311663e3f4f7a1c83d4() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            PN.a = odd.xg(v5.lookupClass());
            PN.b = new Object[(int)20];
            PN.c = new String[(int)20];
            PN.b();
        }
    }

}
