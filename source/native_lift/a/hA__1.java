package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hA  (readable: ShieldBlock)
// module: Shield Block
public class hA extends xC {

     bE D; // La/bE;
     boolean l; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public hA() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39a7ef90  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(hA.a ^ 0x48644195AC36);
        // [invalid target] hA.a ^ 0x48644195AC36[0] = /*value unresolved*/ null;
        self.q(hA.a ^ 0x48644195AC36);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef39ac2270  ((La/Yr;)V)
    // lift confidence: low
    public void V(Yr arg0) {
            long v12;

        v12 = Long.valueOf(hA.a ^ 0x48644195AC36);
        // [invalid target] hA.a ^ 0x48644195AC36[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.q(hA.a ^ 0x48644195AC36);
        }
    }

    // native EA: 0x46ef39a7f470  ((La/Y5;)V)
    // lift confidence: low
    public void H(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v22;
            long v27;
            long v30;
            long v32;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v84;
            long v85;
            long v86;
            long v87;
            long v89;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v107;
            long v108;
            byte v111;
            long v113;
            long v119;
            long v121;
            long v127;
            long v129;
            long v135;
            long v139;
            long v141;
            long v147;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            long v168;
            long v171;
            long v175;
            long v177;
            long v183;
            long v184;
            long v189;
            long v191;
            long v194;
            long v195;
            long v197;
            long v199;
            long v204;
            long v205;
            long v209;
            long v210;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v249;
            long v251;
            long v252;
            long v254;
            long v257;
            long v261;
            long v263;
            long v269;
            long v270;
            long v275;
            long v277;
            long v280;
            long v281;
            long v284;
            long v285;
            long v291;
            long v292;
            long v296;
            long v298;
            byte v300;
            long v302;
            long v305;
            long v309;
            long v311;
            long v317;
            long v318;
            long v323;
            long v325;
            long v328;
            long v329;
            long v330;
            long v332;
            long v338;
            long v344;
            long v346;
            long v347;
            long v348;
            long v352;
            long v353;
            long v357;
            long v359;
            long v362;
            long v364;
            long v371;
            long v376;
            long v385;
            long v387;
            long v395;
            long v397;
            long v403;
            long v407;
            long v413;
            long v418;
            long v421;
            long v423;
            long v429;
            Object[] v430 = new Object[4];
            long v431;
            long v435;

        v8 = hA.a ^ 0x1939477DDCAA;
        if (((int)(NativeSupport.raw(47089, v431))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00dc";
            v58[2] = v56;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 47089, v64);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v429 = v20.intValue();
        v22 = ((int)v429) == 0;
        if (!v22) {
            // goto LABEL_18;
        }
        if (((int)(NativeSupport.raw(47090, v431))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        if (lookup == 0) {
            // goto LABEL_97;
        }
        v106 = Object.lookup();
        // goto LABEL_97;
        v66 = env;
        v113 = NativeSupport.raw(a1, 3, Class.class, 0);
        v66 = env;
        NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
        v66 = env;
        NativeSupport.raw(a1, v113, 1, String.class);
        v66 = env;
        NativeSupport.raw(a1, v113, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_97;
        }
        v119 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // goto LABEL_97;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_97;
        }
        v121 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v106.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (Boolean.class == 0) {
                // goto LABEL_97;
            }
            v127 = env;
            v435 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0);
            v66 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v129, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v127 = env;
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[1] = v135;
            v129[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v66 = env;
            v141 = NativeSupport.raw(a1, 3, Object.class, 0, v129, v119);
            v141[0] = v106;
            v141[1] = "\u00e5";
            v141[2] = v139;
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_97;
            }
            v431 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_97;
            }
            v431 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v147 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 47090, v147);
            // label LABEL_56:
            v66 = env;
            v67 = NativeSupport.raw(a1, 3, Object.class, 0);
            v67[0] = self;
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_98;
            }
            v73 = Long.valueOf();
            v67[1] = v73;
            v74 = Long.valueOf();
            v67[2] = v74;
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_98;
            }
            v78 = InternalUtil.invokeSpread();
            v429 = (int)(v78.booleanValue());
            if (((int)v429) == 0) {
                return;
            }
            if (Object.class == 0) {
                // goto LABEL_77;
            }
            // goto LABEL_77;
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            v84 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                v85 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hA.a ^ 0x63ECC4D06DD6[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (hA.class == 0) {
                    // goto LABEL_77;
                }
                if (self.l == 0) {
                    // goto LABEL_77;
                }
                v429 = self.l(hA.a ^ 0x63ECC4D06DD6);
                v22 = ((int)v429) == 0;
                if (v22) {
                    // label LABEL_18:
                    return;
                    v27 = Long.valueOf(hA.a ^ 0x7936A323FAFB);
        // [invalid target] hA.a ^ 0x7936A323FAFB[0] = /*value unresolved*/ null;
                    self.Z(hA.a ^ 0x7936A323FAFB);
                    return;
                    // goto LABEL_215;
                }
                if (Object.class == 0) {
                    // goto LABEL_325;
                }
                // goto LABEL_325;
                v346 = env;
                v347 = NativeSupport.raw(a1, v344, hA.valueOf, stack+2);
        // [invalid target] hA.a ^ 0xBB46D7428AF[0] = /*value unresolved*/ null;
                if (self != 0) {
                    self.B(hA.a ^ 0xBB46D7428AF);
                    return;
                } else {
                    v395 = env;
                    if (NullPointerException.class == 0) {
                        v348 = NativeSupport.raw(a1);
                        // label LABEL_319:
                        v89 = env;
                        if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
                            v300 = v348 instanceof Pl;
                            // label LABEL_273:
                            if (v300 == 0) {
                                // goto LABEL_373;
                            }
                            // goto LABEL_342;
                        }
                        // label LABEL_253:
                        // goto LABEL_254;
                        // goto LABEL_330;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v348 = NativeSupport.exceptionOccurred();
                // goto LABEL_319;
                v353 = NativeSupport.raw(a1);
                v89 = env;
                if ((NativeSupport.raw(a1, v353, Pl.class)) == 0) {
                    if ((v353 instanceof Pl) == 0) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_342;
                }
                // goto LABEL_253;
                // label LABEL_330:
                NativeSupport.raw(a1);
                // goto LABEL_331;
                // goto LABEL_77;
                v352 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_77:
                v86 = NativeSupport.exceptionOccurred();
                // goto LABEL_78;
                v86 = NativeSupport.raw(a1);
            } else {
                v86 = NativeSupport.raw(a1);
            }
            // label LABEL_78:
            v89 = env;
            if (Pl.class == 0) {
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
                if ((v86 instanceof Pl) == 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_253;
            }
            if (((int)(NativeSupport.raw(47096, v431))) != 0) {
                // label LABEL_81:
                v92 = env;
                v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                v93[0] = v86;
                v99 = Long.valueOf();
                v93[1] = v99;
                v100 = Long.valueOf();
                v93[2] = v100;
                v104 = InternalUtil.invokeSpread();
                if (v104 != 0) {
                    Throw();
                } else {
                    v357 = env;
                    if (NullPointerException.class == 0) {
                        v252 = NativeSupport.raw(a1);
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_228;
                // goto LABEL_250;
            }
            // label LABEL_228:
            v252 = NativeSupport.exceptionOccurred();
            // label LABEL_251:
            v197 = env;
            if (Pl.class == 0) {
                // goto LABEL_372;
            }
            if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_253;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            // label LABEL_250:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_251;
            NativeSupport.raw(a1, v254, 2, v257);
            if (methodType == 0) {
                // goto LABEL_228;
            }
            v261 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            // goto LABEL_228;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            v263 = env;
            if (self.findStatic == 0) {
                v252 = NativeSupport.raw(a1);
                // goto LABEL_251;
            }
            v421 = NativeSupport.raw(a1, aBxes);
            v251.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            v269 = env;
            v270 = NativeSupport.raw(a1, 3, Class.class, 0, v421, v261);
            v269 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v275 = env;
            if (Long.TYPE == 0) {
                v281 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v270[1] = v277;
            v270[2] = Long.TYPE;
            // label LABEL_249:
            // label LABEL_394:
            if ((v281 instanceof Pl) == 0) {
                // goto LABEL_406;
            }
            // label LABEL_254:
            if (((int)(NativeSupport.raw(47101, v431))) != 0) {
                // goto LABEL_255;
            }
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            if (lookup == 0) {
                // goto LABEL_339;
            }
            v298 = Object.lookup();
            // goto LABEL_339;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_295;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            // label LABEL_295:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_340;
            NativeSupport.raw(a1, v302, 2, v305);
            if (methodType == 0) {
                // goto LABEL_339;
            }
            v309 = Object.methodType();
            // goto LABEL_339;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            v311 = env;
            if (self.findStatic == 0) {
                v330 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v423 = NativeSupport.raw(a1, aBxes);
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v317 = env;
            v318 = NativeSupport.raw(a1, 3, Class.class, 0, v423, v309);
            v317 = env;
            NativeSupport.raw(a1, v318, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_293:
                v329 = NativeSupport.exceptionOccurred();
                // goto LABEL_404;
            }
            v323 = env;
            if (Long.TYPE == 0) {
                v329 = NativeSupport.raw(a1);
                // goto LABEL_404;
            }
            v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v318[1] = v325;
            v318[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v328 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v317 = env;
            v407 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
            v407[0] = v298;
            v407[1] = "\u00dc";
            v407[2] = v328;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v413 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 47101, v413);
            // label LABEL_255:
            v284 = env;
            v285 = NativeSupport.raw(a1, 3, Object.class, 0);
            v285[0] = v281;
            v291 = Long.valueOf();
            v285[1] = v291;
            v292 = Long.valueOf();
            v285[2] = v292;
            v296 = InternalUtil.invokeSpread();
            if (v296 != 0) {
                Throw();
            } else {
                v359 = env;
                if (NullPointerException.class == 0) {
                    v330 = NativeSupport.raw(a1);
                    // label LABEL_340:
                    v197 = env;
                    if ((NativeSupport.raw(a1, v330, Pl.class)) != 0) {
                        // label LABEL_342:
                        // label LABEL_343:
                        if (((int)(NativeSupport.raw(47103, v431))) != 0) {
                            // label LABEL_175:
                            v199 = new Object[3];
                            v199[0] = v330;
                            v204 = Long.valueOf();
                            v199[1] = v204;
                            v205 = Long.valueOf();
                            v199[2] = v205;
                            v209 = InternalUtil.invokeSpread();
                            if (v209 == 0) {
                                // label LABEL_215:
                                return;
                            }
                            v210 = env;
                            // label LABEL_374:
                            NativeSupport.raw(a1);
                            return;
                        }
                        v362 = Object.lookup();
                        return;
                        v364 = new Class[3];
                        v364[0] = MethodHandles.Lookup.class;
                        v364[1] = String.class;
                        v364[2] = MethodType.class;
                        v371 = MethodType.methodType();
                        return;
                        v362.findStatic();
                        return;
                        v376 = new Class[3];
                        v376[0] = Object.class;
                        v376[1] = Long.TYPE;
                        v376[2] = Long.TYPE;
                        v385 = MethodType.methodType();
                        v387 = new Object[3];
                        v387[0] = v362;
                        v387[1] = "\u00dc";
                        v387[2] = v385;
                        v431 = InternalUtil.invokeMethodHandle();
                        v431 = InternalUtil.spreadOf();
                        v244 = NewGlobalRef(v431);
                        // label LABEL_214:
                        v431 = sub_46EF4360ED20(a1, 47103, v244);
                        // goto LABEL_175;
                    }
                    // label LABEL_373:
                    v210 = env;
                    // goto LABEL_374;
                    // label LABEL_372:
                    NativeSupport.raw(a1);
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_339:
            v330 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
            // goto LABEL_295;
            // goto LABEL_293;
            v329 = NativeSupport.raw(a1);
            // label LABEL_404:
            if ((v329 instanceof Pl) != 0) {
                // goto LABEL_343;
            }
            // label LABEL_406:
            v210 = env;
            // goto LABEL_374;
            // goto LABEL_294;
            v87 = NativeSupport.exceptionOccurred();
            v197 = env;
            v300 = NativeSupport.raw(a1, v87, Pl.class);
            // goto LABEL_273;
            // goto LABEL_372;
            v269 = env;
            v397 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
            v397[0] = v251;
            v397[1] = "\u00dc";
            v397[2] = v280;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v403 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 47096, v403);
            // goto LABEL_81;
            // goto LABEL_249;
            v281 = NativeSupport.raw(a1);
            // goto LABEL_394;
            // label LABEL_294:
            NativeSupport.exceptionOccurred();
            // label LABEL_331:
            // goto LABEL_373;
            // goto LABEL_97;
            // label LABEL_98:
            v108 = NativeSupport.exceptionOccurred();
            v89 = env;
            if (Pl.class == 0) {
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                v111 = v108 instanceof Pl;
                // label LABEL_172:
                if (v111 == 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_173;
            }
            // label LABEL_130:
            if (((int)(NativeSupport.raw(47091, v431))) != 0) {
                // goto LABEL_131;
            }
            // label LABEL_147:
            v166 = NativeSupport.exceptionOccurred();
            // label LABEL_170:
            v197 = env;
            if (Pl.class == 0) {
                // goto LABEL_372;
            }
            v111 = NativeSupport.raw(a1, v166, Pl.class);
            // goto LABEL_172;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_169;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            // label LABEL_169:
            v166 = NativeSupport.raw(a1);
            // goto LABEL_170;
            NativeSupport.raw(a1, v168, 2, v171);
            if (methodType == 0) {
                // goto LABEL_147;
            }
            v175 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            // goto LABEL_147;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_147;
            }
            v177 = env;
            if (self.findStatic == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_170;
            }
            v418 = NativeSupport.raw(a1, aBxes);
            v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (Pl.class == 0) {
                // goto LABEL_294;
            }
            v183 = env;
            v184 = NativeSupport.raw(a1, 3, Class.class, 0, v418, v175);
            v183 = env;
            NativeSupport.raw(a1, v184, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            v189 = env;
            if (Long.TYPE == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v184[1] = v191;
            v184[2] = Long.TYPE;
            // label LABEL_168:
            // label LABEL_304:
            if ((v195 instanceof Pl) == 0) {
                // goto LABEL_406;
            }
            // label LABEL_174:
            if (((int)(NativeSupport.raw(47093, v431))) != 0) {
                // goto LABEL_175;
            }
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v222 = MethodType.methodType();
            return;
            v213.findStatic();
            return;
            v227 = new Class[3];
            v227[0] = Object.class;
            v227[1] = Long.TYPE;
            v227[2] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v213;
            v238[1] = "\u00dc";
            v238[2] = v236;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v431);
            // goto LABEL_214;
            v183 = env;
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
            v332[0] = v165;
            v332[1] = "\u00dc";
            v332[2] = v194;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 47091, v338);
            // label LABEL_131:
            v151 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0);
            v152[0] = v195;
            v158 = Long.valueOf();
            v152[1] = v158;
            v159 = Long.valueOf();
            v152[2] = v159;
            v163 = InternalUtil.invokeSpread();
            if (v163 != 0) {
                Throw();
            } else {
                v249 = env;
                if (NullPointerException.class == 0) {
                    v166 = NativeSupport.raw(a1);
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_147;
            // goto LABEL_169;
            // goto LABEL_168;
            v195 = NativeSupport.raw(a1);
            // goto LABEL_304;
            // label LABEL_97:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
            // goto LABEL_127;
            // goto LABEL_127;
            v107 = NativeSupport.raw(a1);
        } else {
            v107 = NativeSupport.raw(a1);
        }
        // label LABEL_128:
        v89 = env;
        if (Pl.class == 0) {
            // goto LABEL_330;
        }
        if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
            if ((v107 instanceof Pl) == 0) {
                // goto LABEL_373;
            }
            // label LABEL_173:
            // goto LABEL_174;
        }
        // goto LABEL_130;
        // label LABEL_127:
        v107 = NativeSupport.raw(a1);
        // goto LABEL_128;
    }

    // native EA: 0x46ef39a83f90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v7;
            long v14;
            long v17;
            long v22;
            long v23;
            long v27;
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
            long v66;
            long v69;
            long v71;
            long v72;
            long v78;
            long v80;
            long v84;
            long v88;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v118;
            long v124;
            long v132;
            long v133;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v157;
            long v158;
            long v162;
            long v172;
            long v174;
            long v175;
            long v182;
            long v184;
            long v190;
            long v193;
            long v198;
            long v200;
            long v202;
            long v203;
            long v208;
            long v210;
            long v214;
            long v218;
            long v222;
            long v227;
            long v229;
            long v236;
            long v241;
            long v246;
            long v249;
            long v251;
            long v257;
            long v259;
            long v265;
            long v266;
            long v270;
            long v275;
            long v277;
            long v284;
            long v289;
            long v294;
            long v297;
            long v299;
            long v305;
            long v307;
            long v313;
            long v314;
            long v318;
            long v324;
            long v326;
            long v333;
            long v341;
            long v349;
            long v351;
            long v357;
            long v358;
            long v360;
            long v361;
            long v363;
            long v365;
            long v367;
            long v372;
            long v373;
            long v377;
            long v383;
            long v385;
            long v392;
            long v397;
            long v406;
            long v408;
            long v414;
            long v418;
            long v420;
            long v427;
            long v432;
            long v438;
            long v441;
            long v443;
            long v449;
            long v451;
            long v453;
            long v460;
            long v466;
            long v472;
            long v475;
            long v477;
            long v481;
            long v483;
            long v485;
            long v491;
            long v497;
            long v507;
            long v509;
            long v513;
            long v514;
            long v515;
            long v519;
            long v521;
            long v522;
            long v525;
            long v529;
            long v536;
            long v537;
            long v542;
            long v544;
            long v547;
            long v549;
            long v555;
            long v559;
            long v561;
            long v568;
            long v573;
            long v582;
            long v584;
            long v592;
            long v594;
            long v600;
            long v601;
            long v605;
            long v606;
            long v608;
            long v613;
            long v615;
            long v616;
            long v621;
            long v628;
            long v629;
            long v630;
            long v631;
            long v634;
            long v635;
            long v636;

        v631 = 0;
        if (arg0 == 0) {
            // goto LABEL_306;
        }
        if (arg0.length <= 0) {
            // goto LABEL_306;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_306:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_356:
            // goto LABEL_357;
        }
        v630 = arg0[0].longValue();
        v14 = hA.a ^ v630;
        if (((int)(NativeSupport.raw(47092, v628))) == 0) {
            v324 = Object.lookup();
            return;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v333 = MethodType.methodType();
            v324.findStatic();
            v341 = new Class[2];
            v341[0] = Long.TYPE;
            v341[1] = Long.TYPE;
            v349 = MethodType.methodType();
            v351 = new Object[3];
            v351[0] = v324;
            v351[1] = "\u00dc";
            v351[2] = v349;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 47092, v357);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v629 = v27.intValue();
        if (self == 0) {
            v360 = env;
            if (NullPointerException.class == 0) {
                v358 = NativeSupport.raw(a1);
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_338;
            }
        }
        v358 = NativeSupport.exceptionOccurred();
        // label LABEL_342:
        v365 = env;
        if (Pl.class == 0) {
            // goto LABEL_574;
        }
        if ((NativeSupport.raw(a1, v358, Pl.class)) == 0) {
            // goto LABEL_390;
        }
        // label LABEL_344:
        if (((int)(NativeSupport.raw(47094, v628))) != 0) {
            // label LABEL_345:
            v367 = new Object[3];
            v367[0] = v358;
            v372 = Long.valueOf();
            v367[1] = v372;
            v373 = Long.valueOf();
            v367[2] = v373;
            v377 = InternalUtil.invokeSpread();
            if (v377 != 0) {
                Throw();
                return;
            }
            // goto LABEL_356;
            return;
        }
        v383 = Object.lookup();
        return;
        v385 = new Class[3];
        v385[0] = MethodHandles.Lookup.class;
        v385[1] = String.class;
        v385[2] = MethodType.class;
        v392 = MethodType.methodType();
        return;
        v383.findStatic();
        return;
        v397 = new Class[3];
        v397[0] = Object.class;
        v397[1] = Long.TYPE;
        v397[2] = Long.TYPE;
        v406 = MethodType.methodType();
        v408 = new Object[3];
        v408[0] = v383;
        v408[1] = "\u00dc";
        v408[2] = v406;
        v628 = InternalUtil.invokeMethodHandle();
        v628 = InternalUtil.spreadOf();
        v414 = NewGlobalRef(v628);
        // label LABEL_388:
        v628 = sub_46EF4360ED20(a1, 47094, v414);
        // goto LABEL_345;
        v629 = NativeSupport.getField(v377, v30);
        if (NativeSupport.hasException()) {
            // label LABEL_338:
            v361 = NativeSupport.exceptionOccurred();
            v363 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_390;
            }
            if ((NativeSupport.raw(a1, v361, Pl.class)) == 0) {
                // goto LABEL_390;
            }
            // goto LABEL_344;
        }
        if (((int)v629) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(47095, v628))) == 0) {
            v418 = Object.lookup();
            return;
            v420 = new Class[3];
            v420[0] = MethodHandles.Lookup.class;
            v420[1] = String.class;
            v420[2] = MethodType.class;
            v427 = MethodType.methodType();
            return;
            v634 = v418.findStatic();
            return;
            v432 = new Class[2];
            v438 = GetStaticObjectField(Long.class);
            v432[0] = v438;
            v432[1] = Long.TYPE;
            v441 = MethodType.methodType();
            v443 = new Object[3];
            v443[0] = v418;
            v443[1] = "\u00dc";
            v443[2] = v441;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v449 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 47095, v449);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47097, v628))) == 0) {
            v451 = Object.lookup();
            return;
            v453 = new Class[3];
            v453[0] = MethodHandles.Lookup.class;
            v453[1] = String.class;
            v453[2] = MethodType.class;
            v460 = MethodType.methodType();
            v634 = v451.findStatic();
            return;
            v466 = new Class[2];
            v472 = GetStaticObjectField(Long.class);
            v466[0] = v472;
            v466[1] = Long.TYPE;
            v475 = MethodType.methodType();
            v477 = new Object[3];
            v477[0] = v451;
            v477[1] = "\u00f8";
            v477[2] = v475;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v481 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 47097, v481);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47098, v628))) == 0) {
            v483 = Object.lookup();
            return;
            v485 = new Class[3];
            v485[0] = MethodHandles.Lookup.class;
            v485[1] = String.class;
            v485[2] = MethodType.class;
            v491 = MethodType.methodType();
            return;
            v636 = v483.findStatic();
            return;
            v497 = new Class[4];
            v497[0] = Object.class;
            v497[1] = Object.class;
            v497[2] = Long.TYPE;
            v497[3] = Long.TYPE;
            v507 = MethodType.methodType();
            v509 = new Object[3];
            v509[0] = v483;
            v509[1] = "\u00e5";
            v509[2] = v507;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v513 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 47098, v513);
        }
        v56 = new Object[4];
        v56[0] = v42;
        v56[1] = v54;
        v61 = Long.valueOf();
        v56[2] = v61;
        v62 = Long.valueOf();
        v56[3] = v62;
        v66 = InternalUtil.invokeSpread();
        if ((v66 instanceof C01) == 0) {
            // label LABEL_357:
            return;
        }
        if ((v14 <= 0) || (v66 != 0)) {
            if (((int)(NativeSupport.raw(47100, v628))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_477;
                }
                if (lookup == 0) {
                    // goto LABEL_477;
                }
                v69 = Object.lookup();
                // goto LABEL_477;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_472;
                }
                v72 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
                v71 = env;
                if (String.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v72, 1, String.class);
                v71 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v72, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_477;
                }
                v78 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                // goto LABEL_477;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_477;
                }
                v80 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_474;
                }
                v613 = NativeSupport.raw(a1, aBxes);
                v636 = v69.findStatic();
                // goto LABEL_477;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_472;
                }
                v84 = NativeSupport.raw(a1, 2, Class.class, 0, v613, v78, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_477;
                }
                v88 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_478;
                }
                v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v84[0] = v90;
                v84[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_477;
                }
                v93 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                v71 = env;
                if (Object.class == 0) {
                    // goto LABEL_472;
                }
                v95 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
                v95[0] = v69;
                v95[1] = "\u00dc";
                v95[2] = v93;
                if (InternalUtil.class == 0) {
                    // goto LABEL_477;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_477;
                }
                v628 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_477;
                }
                v628 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                v101 = NewGlobalRef(v628);
                v628 = sub_46EF4360ED20(a1, 47100, v101);
            }
            v71 = env;
            if (Object.class == 0) {
                // goto LABEL_472;
            }
            v103 = NativeSupport.raw(a1, 2, Object.class, 0, v56);
            if (Long.class == 0) {
                // goto LABEL_477;
            }
            if (Long.class == 0) {
                // goto LABEL_477;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_477;
            }
            v109 = Long.valueOf();
            v103[0] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            v110 = Long.valueOf();
            v103[1] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_477;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_477;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_477;
            }
            v114 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            if (((int)(NativeSupport.raw(47102, v628))) != 0) {
                // label LABEL_132:
                v71 = env;
                v151 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
                v151[0] = v66;
                if (Long.class == 0) {
                    // goto LABEL_477;
                }
                if (Long.class == 0) {
                    // goto LABEL_477;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_477;
                }
                v157 = Long.valueOf();
                v151[1] = v157;
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                v158 = Long.valueOf();
                v151[2] = v158;
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_477;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_477;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_477;
                }
                v162 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                if (Integer.class == 0) {
                    // goto LABEL_477;
                }
                if (self.intValue == 0) {
                    // goto LABEL_477;
                }
                v631 = v162.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                if (CFG.class == 0) {
                    // goto LABEL_477;
                }
                if (CFG.class == 0) {
                    // goto LABEL_477;
                }
                v71 = env;
                v630 = NativeSupport.raw(a1, CFG.class, CFG.Q, self);
                if (NativeSupport.hasException()) {
                    // goto LABEL_477;
                }
                v631 = 1;
                if (NR.class == 0) {
                    // goto LABEL_477;
                }
                if (self.w == 0) {
                    // goto LABEL_477;
                }
                if (v630 != 0) {
                    v630 = v630.w(v631);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_477;
                    }
                    if (self.M == 0) {
                        // goto LABEL_477;
                    }
                    if (v630 != 0) {
                        v630 = v630.M();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_477;
                        }
                        if (self.d == 0) {
                            // goto LABEL_477;
                        }
                        if (v630 != 0) {
                            v630 = v630.d();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_477;
                            }
                            if (jE.class == 0) {
                                // goto LABEL_477;
                            }
                            if (self.W == 0) {
                                // goto LABEL_477;
                            }
                            if (v114 != 0) {
                                v629 = v114.W(v630);
                                if ((v629 == 0) || (((int)v629) == 0)) {
                                    return;
                                }
                                v630 = 10883;
                                v631 = v14 ^ 0x5C28F9BACF74FE8C;
                                if (((int)(NativeSupport.raw(47107, v628))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_514;
                                    }
                                    v172 = Object.lookup();
                                    // goto LABEL_514;
                                    v174 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v175 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v174 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
                                    v174 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v175, 1, String.class);
                                    v174 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v175, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_514;
                                    }
                                    v182 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    // goto LABEL_514;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v184 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_510;
                                    }
                                    NativeSupport.raw(a1, "a");
                                    v172.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v190 = env;
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_547;
                                    }
                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                    v174 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v193 = NativeSupport.raw(a1, 2, Class.class, 0);
                                    v193[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v190 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_547;
                                    }
                                    v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v193[1] = v198;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v200 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v174 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v202 = NativeSupport.raw(a1, 3, Object.class, 0, v193, v182);
                                    v202[0] = v172;
                                    v203 = &aBxes[1];
                                    v202[1] = v203;
                                    v202[2] = v200;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_514;
                                    }
                                    v628 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_514;
                                    }
                                    v628 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v208 = NewGlobalRef(v628);
                                    v628 = sub_46EF4360ED20(a1, 47107, v208);
                                }
                                v174 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_471;
                                }
                                v210 = NativeSupport.raw(a1, 2, Object.class, 0);
                                if (Integer.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_514;
                                }
                                v214 = Integer.valueOf();
                                v210[0] = v214;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_514;
                                }
                                v218 = Long.valueOf();
                                v210[1] = v218;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_514;
                                }
                                v222 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_514;
                                }
                                v630 = v222.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (self == 0) {
                                    v190 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_547;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                }
                                if (hA.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (self.l == 0) {
                                    // goto LABEL_514;
                                }
                                self.l = (int)v630;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (((int)(NativeSupport.raw(47110, v628))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_514;
                                    }
                                    v227 = Object.lookup();
                                    // goto LABEL_514;
                                    v174 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v229 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v174 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
                                    v174 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v229, 1, String.class);
                                    v174 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    NativeSupport.raw(a1, v229, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_514;
                                    }
                                    v236 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    // goto LABEL_514;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v184 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_510;
                                    }
                                    v615 = NativeSupport.raw(a1, aBxes);
                                    v634 = v227.findStatic();
                                    // goto LABEL_514;
                                    v174 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v241 = NativeSupport.raw(a1, 2, Class.class, 0, v615, v236, MethodHandles.Lookup.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v190 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_547;
                                    }
                                    v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v241[0] = v246;
                                    v241[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    v249 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v174 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_471;
                                    }
                                    v251 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
                                    v251[0] = v227;
                                    v251[1] = "\u00dc";
                                    v251[2] = v249;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_514;
                                    }
                                    v628 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_514;
                                    }
                                    v628 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v257 = NewGlobalRef(v628);
                                    v628 = sub_46EF4360ED20(a1, 47110, v257);
                                }
                                v174 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_471;
                                }
                                v259 = NativeSupport.raw(a1, 2, Object.class, 0);
                                if (Long.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_514;
                                }
                                v265 = Long.valueOf();
                                v259[0] = v265;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                v266 = Long.valueOf();
                                v259[1] = v266;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_514;
                                }
                                v270 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (Lf.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (Lf.class == 0) {
                                    // goto LABEL_514;
                                }
                                v190 = env;
                                if (Lf.A == 0) {
                                    // goto LABEL_547;
                                }
                                v631 = NativeSupport.raw(a1, Lf.class, Lf.A);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (((int)(NativeSupport.raw(47112, v628))) != 0) {
                                    // label LABEL_287:
                                    v174 = env;
                                    v307 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_514;
                                    }
                                    v313 = Long.valueOf();
                                    v307[0] = v313;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    v314 = Long.valueOf();
                                    v307[1] = v314;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_514;
                                    }
                                    v318 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_514;
                                    }
                                    if (t6.class == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (self.C == 0) {
                                        // goto LABEL_514;
                                    }
                                    if (v270 != 0) {
                                        v629 = v270.C(self);
                                        return;
                                        // goto LABEL_514;
                                    }
                                    v190 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_514;
                                    // label LABEL_547:
                                    v514 = NativeSupport.raw(a1);
                                    // label LABEL_515:
                                    v365 = env;
                                    if ((NativeSupport.raw(a1, v514, Pl.class)) != 0) {
                                        // label LABEL_518:
                                        if (((int)(NativeSupport.raw(47116, v628))) != 0) {
                                            // goto LABEL_345;
                                        }
                                        v559 = Object.lookup();
                                        return;
                                        v561 = new Class[3];
                                        v561[0] = MethodHandles.Lookup.class;
                                        v561[1] = String.class;
                                        v561[2] = MethodType.class;
                                        v568 = MethodType.methodType();
                                        return;
                                        v559.findStatic();
                                        return;
                                        v573 = new Class[3];
                                        v573[0] = Object.class;
                                        v573[1] = Long.TYPE;
                                        v573[2] = Long.TYPE;
                                        v582 = MethodType.methodType();
                                        v584 = new Object[3];
                                        v584[0] = v559;
                                        v584[1] = "\u00dc";
                                        v584[2] = v582;
                                        v628 = InternalUtil.invokeMethodHandle();
                                        v628 = InternalUtil.spreadOf();
                                        v414 = NewGlobalRef(v628);
                                        // goto LABEL_388;
                                    }
                                    // goto LABEL_390;
                                    // goto LABEL_574;
                                    // label LABEL_471:
                                    v514 = NativeSupport.raw(a1);
                                    // goto LABEL_515;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_514;
                                }
                                v275 = Object.lookup();
                                // goto LABEL_514;
                                v174 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_471;
                                }
                                v277 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v174 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_471;
                                }
                                NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
                                v174 = env;
                                if (String.class == 0) {
                                    // goto LABEL_471;
                                }
                                NativeSupport.raw(a1, v277, 1, String.class);
                                v174 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_471;
                                }
                                NativeSupport.raw(a1, v277, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_514;
                                }
                                v284 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                // goto LABEL_514;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_514;
                                }
                                v184 = env;
                                v616 = NativeSupport.raw(a1, aBxes);
                                v635 = v275.findStatic();
                                // goto LABEL_514;
                                v174 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_471;
                                }
                                v289 = NativeSupport.raw(a1, 2, Class.class, 0, v616, v284, MethodHandles.Lookup.class);
                                v190 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_547;
                                }
                                v294 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v289[0] = v294;
                                v289[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_514;
                                }
                                v297 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                v174 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_471;
                                }
                                v299 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
                                v299[0] = v275;
                                v299[1] = "\u00f8";
                                v299[2] = v297;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_514;
                                }
                                v628 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_514;
                                }
                                v628 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_514;
                                }
                                v305 = NewGlobalRef(v628);
                                v628 = sub_46EF4360ED20(a1, 47112, v305);
                                // goto LABEL_287;
                                // label LABEL_514:
                                v514 = NativeSupport.exceptionOccurred();
                                // goto LABEL_515;
                                // label LABEL_510:
                                v514 = NativeSupport.raw(a1);
                                // goto LABEL_515;
                                // goto LABEL_477;
                            }
                        }
                    }
                }
                v88 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_477;
                // label LABEL_478:
                v515 = NativeSupport.raw(a1);
                // label LABEL_479:
                v365 = env;
                if (Pl.class == 0) {
                    // goto LABEL_574;
                }
                if ((NativeSupport.raw(a1, v515, Pl.class)) == 0) {
                    // goto LABEL_390;
                }
                if (((int)(NativeSupport.raw(47105, v628))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_570;
                    }
                    if (lookup == 0) {
                        // goto LABEL_570;
                    }
                    v519 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    // goto LABEL_570;
                    v521 = env;
                    if (Class.class == 0) {
                        // goto LABEL_566;
                    }
                    v522 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v521 = env;
                    // label LABEL_566:
                    v606 = NativeSupport.raw(a1);
                    // goto LABEL_571;
                    NativeSupport.raw(a1, v522, 2, v525);
                    if (methodType == 0) {
                        // goto LABEL_514;
                    }
                    v529 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    // goto LABEL_514;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_514;
                    }
                    v184 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_510;
                    }
                    v621 = NativeSupport.raw(a1, aBxes);
                    v635 = v519.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_514;
                    }
                    if (Pl.class == 0) {
                        v361 = NativeSupport.exceptionOccurred();
                        // goto LABEL_390;
                    }
                    v536 = env;
                    if (Class.class == 0) {
                        // goto LABEL_511;
                    }
                    v537 = NativeSupport.raw(a1, 3, Class.class, 0, v621, v529, MethodHandles.Lookup.class);
                    v536 = env;
                    if (Object.class == 0) {
                        // goto LABEL_511;
                    }
                    NativeSupport.raw(a1, v537, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_509;
                    }
                    v542 = env;
                    if (Long.TYPE == 0) {
                        v555 = NativeSupport.raw(a1);
                        // goto LABEL_550;
                    }
                    v544 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v537[1] = v544;
                    v537[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_509;
                    }
                    v547 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_509;
                    }
                    v536 = env;
                    if (Object.class == 0) {
                        // label LABEL_511:
                        v555 = NativeSupport.raw(a1);
                        // goto LABEL_550;
                    }
                    v549 = NativeSupport.raw(a1, 3, Object.class, 0, v537);
                    v549[0] = v519;
                    v549[1] = "\u00dc";
                    v549[2] = v547;
                    // label LABEL_509:
                    v555 = NativeSupport.exceptionOccurred();
                    // label LABEL_550:
                    if ((v555 instanceof Pl) == 0) {
                        Throw(v555);
                        return;
                    }
                    // goto LABEL_518;
                    v592 = NewGlobalRef(v628);
                    v628 = sub_46EF4360ED20(a1, 47105, v592);
                }
                v521 = env;
                v594 = NativeSupport.raw(a1, 3, Object.class, 0);
                v594[0] = v555;
                v600 = Long.valueOf();
                v594[1] = v600;
                v601 = Long.valueOf();
                v594[2] = v601;
                v605 = InternalUtil.invokeSpread();
                if (v605 != 0) {
                    Throw();
                } else {
                    v608 = env;
                    if (NullPointerException.class == 0) {
                        v606 = NativeSupport.raw(a1);
                        // label LABEL_571:
                        v365 = env;
                        if ((NativeSupport.raw(a1, v606, Pl.class)) != 0) {
                            // goto LABEL_518;
                        }
                        // label LABEL_390:
                        Throw(v606);
                        return;
                        // label LABEL_574:
                        NativeSupport.raw(a1);
                        // goto LABEL_390;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_570:
                v606 = NativeSupport.exceptionOccurred();
                // goto LABEL_571;
                // goto LABEL_566;
                // goto LABEL_472;
            }
            if (Object.class == 0) {
                // goto LABEL_477;
            }
            if (lookup == 0) {
                // goto LABEL_477;
            }
            v116 = Object.lookup();
            // goto LABEL_477;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_472;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v71 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_472;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v71 = env;
            if (String.class == 0) {
                // goto LABEL_472;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v71 = env;
            if (MethodType.class == 0) {
                // goto LABEL_472;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_477;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            // goto LABEL_477;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_477;
            }
            v80 = env;
            NativeSupport.raw(a1, aBxes);
            v634 = v116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            if (Integer.class == 0) {
                // goto LABEL_477;
            }
            v88 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v71 = env;
            // label LABEL_472:
            v515 = NativeSupport.raw(a1);
            // goto LABEL_479;
            NativeSupport.raw(a1, v132, 0, v133);
            v88 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_478;
            }
            v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[1] = v138;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_477;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            v71 = env;
            if (Object.class == 0) {
                // goto LABEL_472;
            }
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v132, v124);
            v143[0] = v116;
            v143[1] = "\u00e5";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_477;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_477;
            }
            v628 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_477;
            }
            v628 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_477;
            }
            v149 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 47102, v149);
            // goto LABEL_132;
            // label LABEL_477:
            v515 = NativeSupport.exceptionOccurred();
            // goto LABEL_479;
            // label LABEL_474:
            v515 = NativeSupport.raw(a1);
            // goto LABEL_479;
        }
    }

    // native EA: 0x46ef39a8b230  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Z(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v53;
            long v54;
            long v58;
            long v61;
            long v63;
            long v64;
            long v71;
            long v73;
            long v77;
            long v81;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v102;
            long v103;
            long v107;
            long v112;
            long v114;
            long v121;
            long v125;
            long v130;
            long v133;
            long v135;
            long v141;
            long v143;
            long v149;
            long v150;
            long v154;
            long v160;
            long v162;
            long v169;
            long v177;
            long v185;
            long v187;
            long v193;
            long v195;
            long v196;
            long v197;
            long v199;
            long v202;
            long v203;
            long v209;
            long v210;
            long v214;
            long v215;
            long v217;
            long v218;
            long v220;
            byte v221;
            long v223;
            long v224;
            long v226;
            long v228;
            long v229;
            long v235;
            long v236;
            long v240;
            long v242;
            long v243;
            long v245;
            long v247;
            long v248;
            long v255;
            long v257;
            long v261;
            long v266;
            long v267;
            long v271;
            long v273;
            long v279;
            long v281;
            long v284;
            long v288;
            long v290;
            long v296;
            long v297;
            long v302;
            long v304;
            long v307;
            long v308;
            long v311;
            long v316;
            long v317;
            long v321;
            long v323;
            long v325;
            long v332;
            long v337;
            long v346;
            long v348;
            long v354;
            long v356;
            long v359;
            long v363;
            long v365;
            long v371;
            long v372;
            long v377;
            long v379;
            long v382;
            long v383;
            long v386;
            long v387;
            long v393;
            long v394;
            long v398;
            long v400;
            long v401;
            long v403;
            long v405;
            long v406;
            long v409;
            long v413;
            long v415;
            long v421;
            long v422;
            long v427;
            long v429;
            long v432;
            long v433;
            long v436;
            long v438;
            long v440;
            long v443;
            long v444;
            long v450;
            long v451;
            long v455;
            long v457;
            long v458;
            long v460;
            long v467;
            long v469;
            long v475;
            long v476;
            long v481;
            long v483;
            long v486;
            long v487;
            long v490;
            long v495;
            long v496;
            long v500;
            long v502;
            long v504;
            long v511;
            long v516;
            long v525;
            long v527;
            long v533;
            long v535;
            long v537;
            long v540;
            long v544;
            long v552;
            long v559;
            long v562;
            long v564;
            long v570;
            long v572;
            long v574;
            long v580;
            long v584;
            long v590;
            long v593;
            long v599;
            long v602;
            long v608;
            long v610;
            long v612;
            long v614;
            long v615;
            long v617;
            long v622;
            long v624;
            long v628;
            long v632;
            long v634;
            long v637;
            long v639;
            long v645;
            long v651;
            long v653;
            long v659;
            long v660;
            long v664;
            long v665;
            byte v668;
            long v671;
            long v673;
            long v674;
            long v681;
            long v683;
            long v687;
            long v691;
            long v693;
            long v696;
            long v698;
            long v704;
            long v706;
            long v712;
            long v713;
            long v717;
            long v718;
            long v720;
            long v721;
            long v724;
            long v726;
            long v733;
            long v738;
            long v747;
            long v749;
            long v755;
            long v757;
            long v762;
            long v763;
            long v767;
            long v770;
            long v772;
            long v779;
            long v784;
            long v792;
            long v794;
            long v800;
            long v802;
            long v807;
            long v808;
            long v812;
            long v815;
            long v817;
            long v824;
            long v833;
            long v840;
            long v842;
            long v843;
            long v846;
            long v848;
            long v852;
            long v856;
            long v860;
            long v867;
            long v868;
            long v869;
            long v871;
            long v874;
            long v876;
            long v878;
            long v881;
            long v882;
            long v889;
            long v890;
            long v891;
            long v892;
            long v896;

        v892 = 0;
        if (arg0 == 0) {
            // goto LABEL_154;
        }
        if (arg0.length <= 0) {
            // goto LABEL_154;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_154:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_828;
        }
        v891 = arg0[0].longValue();
        v15 = hA.a ^ v891;
        if (((int)(NativeSupport.raw(47104, v889))) == 0) {
            v160 = Object.lookup();
            return;
            v162 = new Class[3];
            v162[0] = MethodHandles.Lookup.class;
            v162[1] = String.class;
            v162[2] = MethodType.class;
            v169 = MethodType.methodType();
            v160.findStatic();
            v177 = new Class[2];
            v177[0] = Long.TYPE;
            v177[1] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v160;
            v187[1] = "\u00dc";
            v187[2] = v185;
            v889 = InternalUtil.invokeMethodHandle();
            v889 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v889);
            v889 = sub_46EF4360ED20(a1, 47104, v193);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v890 = v27.intValue();
        v891 = v890;
        if (v890 == 0) {
            // goto LABEL_31;
        }
        // goto LABEL_26;
        v195 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_185:
            v196 = NativeSupport.exceptionOccurred();
            // goto LABEL_186;
        }
        // label LABEL_26:
        v890 = self.l;
        if (((int)v890) == 0) {
            return;
        }
        // label LABEL_31:
        if (self == 0) {
            v217 = env;
            if (NullPointerException.class == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_205:
                v218 = NativeSupport.exceptionOccurred();
                // label LABEL_206:
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_838;
                }
                if ((NativeSupport.raw(a1, v218, Pl.class)) == 0) {
                    // goto LABEL_839;
                }
                // label LABEL_218:
                if (((int)(NativeSupport.raw(47113, v889))) != 0) {
                    // goto LABEL_219;
                }
                // label LABEL_235:
                v243 = NativeSupport.exceptionOccurred();
                // label LABEL_348:
                v226 = env;
                if (Pl.class == 0) {
                    // goto LABEL_464;
                }
                if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                    // goto LABEL_839;
                }
                // label LABEL_350:
                // goto LABEL_351;
                v228 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v356 = NativeSupport.raw(a1, 3, Class.class, 0);
                v228 = env;
                // label LABEL_347:
                v243 = NativeSupport.raw(a1);
                // goto LABEL_348;
                NativeSupport.raw(a1, v356, 2, v359);
                if (methodType == 0) {
                    // goto LABEL_235;
                }
                v363 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                // goto LABEL_235;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_235;
                }
                v365 = env;
                if (self.findStatic == 0) {
                    v243 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                }
                v874 = NativeSupport.raw(a1, aBxes);
                v242.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                if (Pl.class == 0) {
                    // goto LABEL_494;
                }
                v371 = env;
                v372 = NativeSupport.raw(a1, 3, Class.class, 0, v874, v363, MethodHandles.Lookup.class);
                v371 = env;
                NativeSupport.raw(a1, v372, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_346;
                }
                v377 = env;
                if (Long.TYPE == 0) {
                    v383 = NativeSupport.raw(a1);
                    // goto LABEL_553;
                }
                v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v372[1] = v379;
                v372[2] = Long.TYPE;
                // label LABEL_346:
                // label LABEL_553:
                if ((v383 instanceof Pl) == 0) {
                    // goto LABEL_544;
                }
                // label LABEL_351:
                if (((int)(NativeSupport.raw(47117, v889))) != 0) {
                    // label LABEL_352:
                    v386 = env;
                    if (Object.class == 0) {
                        v403 = NativeSupport.raw(a1);
                        // label LABEL_408:
                        v226 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_464;
                        }
                        if ((NativeSupport.raw(a1, v403, Pl.class)) == 0) {
                            // goto LABEL_839;
                        }
                        // goto LABEL_411;
                    }
                    v387 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v387[0] = v403;
                    if (Long.class == 0) {
                        // goto LABEL_407;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_407;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_407;
                    }
                    v393 = Long.valueOf();
                    v387[1] = v393;
                    v394 = Long.valueOf();
                    v387[2] = v394;
                    v398 = InternalUtil.invokeSpread();
                    if (v398 != 0) {
                        Throw();
                    } else {
                        v440 = env;
                        if (NullPointerException.class == 0) {
                            v403 = NativeSupport.raw(a1);
                            // goto LABEL_408;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_407;
                    // goto LABEL_368;
                    // label LABEL_407:
                    v403 = NativeSupport.exceptionOccurred();
                    // goto LABEL_408;
                    // label LABEL_368:
                    v401 = NativeSupport.exceptionOccurred();
                    // label LABEL_369:
                    v226 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_464;
                    }
                    if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                        // goto LABEL_839;
                    }
                    // goto LABEL_371;
                }
                if (Object.class == 0) {
                    // goto LABEL_368;
                }
                if (lookup == 0) {
                    // goto LABEL_368;
                }
                v400 = Object.lookup();
                // goto LABEL_368;
                v405 = env;
                if (Class.class == 0) {
                    // goto LABEL_393;
                }
                v406 = NativeSupport.raw(a1, 3, Class.class, 0);
                v405 = env;
                // label LABEL_393:
                v401 = NativeSupport.raw(a1);
                // goto LABEL_369;
                NativeSupport.raw(a1, v406, 2, v409);
                if (methodType == 0) {
                    // goto LABEL_368;
                }
                v413 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                // goto LABEL_368;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_368;
                }
                v415 = env;
                if (self.findStatic == 0) {
                    v401 = NativeSupport.raw(a1);
                    // goto LABEL_369;
                }
                v876 = NativeSupport.raw(a1, aBxes);
                v400.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_368;
                }
                if (Pl.class == 0) {
                    // goto LABEL_494;
                }
                v421 = env;
                v422 = NativeSupport.raw(a1, 3, Class.class, 0, v876, v413, MethodHandles.Lookup.class);
                v421 = env;
                NativeSupport.raw(a1, v422, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_392;
                }
                v427 = env;
                if (Long.TYPE == 0) {
                    v433 = NativeSupport.raw(a1);
                    // goto LABEL_565;
                }
                v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v422[1] = v429;
                v422[2] = Long.TYPE;
                // label LABEL_392:
                // label LABEL_565:
                if ((v433 instanceof Pl) == 0) {
                    // goto LABEL_544;
                }
                // label LABEL_411:
                if (((int)(NativeSupport.raw(47121, v889))) != 0) {
                    // goto LABEL_412;
                }
                if (Object.class == 0) {
                    // goto LABEL_428;
                }
                if (lookup == 0) {
                    // goto LABEL_428;
                }
                v457 = Object.lookup();
                // goto LABEL_428;
                v443 = env;
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v460 = NativeSupport.raw(a1, 3, Class.class, 0);
                v443 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
                v443 = env;
                if (String.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v460, 1, String.class);
                v443 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v460, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_428;
                }
                v467 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                // goto LABEL_428;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_428;
                }
                v469 = env;
                if (self.findStatic == 0) {
                    v458 = NativeSupport.raw(a1);
                    // goto LABEL_449;
                }
                v878 = NativeSupport.raw(a1, aBxes);
                v457.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                v475 = env;
                v476 = NativeSupport.raw(a1, 3, Class.class, 0, v878, v467, MethodHandles.Lookup.class);
                v475 = env;
                NativeSupport.raw(a1, v476, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_447:
                    v487 = NativeSupport.exceptionOccurred();
                    // goto LABEL_576;
                }
                v481 = env;
                if (Long.TYPE == 0) {
                    v487 = NativeSupport.raw(a1);
                    // goto LABEL_576;
                }
                v483 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v476[1] = v483;
                v476[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_447;
                }
                v486 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                v475 = env;
                v602 = NativeSupport.raw(a1, 3, Object.class, 0, v476);
                v602[0] = v457;
                v602[1] = "\u00dc";
                v602[2] = v486;
                v889 = InternalUtil.invokeMethodHandle();
                v889 = InternalUtil.spreadOf();
                v608 = NewGlobalRef(v889);
                v889 = sub_46EF4360ED20(a1, 47121, v608);
                // label LABEL_412:
                v443 = env;
                v444 = NativeSupport.raw(a1, 3, Object.class, 0);
                v444[0] = v433;
                if (Long.class == 0) {
                    // goto LABEL_428;
                }
                if (Long.class == 0) {
                    // goto LABEL_428;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_428;
                }
                v450 = Long.valueOf();
                v444[1] = v450;
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                v451 = Long.valueOf();
                v444[2] = v451;
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_428;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_428;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_428;
                }
                v455 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (v455 != 0) {
                    Throw();
                    // label LABEL_428:
                    v458 = NativeSupport.exceptionOccurred();
                    // goto LABEL_449;
                }
                v572 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_428;
                v458 = NativeSupport.raw(a1);
                // label LABEL_449:
                v226 = env;
                if ((NativeSupport.raw(a1, v458, Pl.class)) != 0) {
                    // label LABEL_451:
                    // label LABEL_452:
                    if (((int)(NativeSupport.raw(47124, v889))) == 0) {
                        v502 = Object.lookup();
                        return;
                        v504 = new Class[3];
                        v504[0] = MethodHandles.Lookup.class;
                        v504[1] = String.class;
                        v504[2] = MethodType.class;
                        v511 = MethodType.methodType();
                        return;
                        v502.findStatic();
                        return;
                        v516 = new Class[3];
                        v516[0] = Object.class;
                        v516[1] = Long.TYPE;
                        v516[2] = Long.TYPE;
                        v525 = MethodType.methodType();
                        v527 = new Object[3];
                        v527[0] = v502;
                        v527[1] = "\u00dc";
                        v527[2] = v525;
                        v889 = InternalUtil.invokeMethodHandle();
                        v889 = InternalUtil.spreadOf();
                        v533 = NewGlobalRef(v889);
                        v889 = sub_46EF4360ED20(a1, 47124, v533);
                    }
                    v490 = new Object[3];
                    v490[0] = v458;
                    v495 = Long.valueOf();
                    v490[1] = v495;
                    v496 = Long.valueOf();
                    v490[2] = v496;
                    v500 = InternalUtil.invokeSpread();
                    if (v500 != 0) {
                        // label LABEL_463:
                        Throw();
                        return;
                    }
                    // goto LABEL_828;
                    return;
                }
                // label LABEL_839:
                Throw(v458);
                return;
                // label LABEL_464:
                NativeSupport.raw(a1);
                // goto LABEL_839;
                // label LABEL_448:
                v458 = NativeSupport.raw(a1);
                // goto LABEL_449;
                // goto LABEL_447;
                v487 = NativeSupport.raw(a1);
                // label LABEL_576:
                if ((v487 instanceof Pl) != 0) {
                    // goto LABEL_452;
                }
                // label LABEL_544:
                Throw(v487);
                return;
                // label LABEL_494:
                v197 = NativeSupport.exceptionOccurred();
                // goto LABEL_839;
                v421 = env;
                v593 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
                v593[0] = v400;
                v593[1] = "\u00dc";
                v593[2] = v432;
                v889 = InternalUtil.invokeMethodHandle();
                v889 = InternalUtil.spreadOf();
                v599 = NewGlobalRef(v889);
                v889 = sub_46EF4360ED20(a1, 47117, v599);
                // goto LABEL_352;
                // goto LABEL_392;
                v433 = NativeSupport.raw(a1);
                // goto LABEL_565;
                v371 = env;
                v584 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
                v584[0] = v242;
                v584[1] = "\u00dc";
                v584[2] = v382;
                v889 = InternalUtil.invokeMethodHandle();
                v889 = InternalUtil.spreadOf();
                v590 = NewGlobalRef(v889);
                v889 = sub_46EF4360ED20(a1, 47113, v590);
                // label LABEL_219:
                v228 = env;
                v229 = NativeSupport.raw(a1, 3, Object.class, 0);
                v229[0] = v487;
                v235 = Long.valueOf();
                v229[1] = v235;
                v236 = Long.valueOf();
                v229[2] = v236;
                v240 = InternalUtil.invokeSpread();
                if (v240 != 0) {
                    Throw();
                } else {
                    v438 = env;
                    if (NullPointerException.class == 0) {
                        v243 = NativeSupport.raw(a1);
                        // goto LABEL_348;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_235;
                // goto LABEL_347;
                // goto LABEL_346;
                v383 = NativeSupport.raw(a1);
                // goto LABEL_553;
            }
        }
        // label LABEL_202:
        v215 = NativeSupport.exceptionOccurred();
        // label LABEL_216:
        v226 = env;
        if (Pl.class == 0) {
            // goto LABEL_464;
        }
        if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
            // goto LABEL_839;
        }
        // goto LABEL_218;
        v890 = NativeSupport.getField(v240, v31);
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (((int)(NativeSupport.raw(47109, v889))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_205;
            }
            if (lookup == 0) {
                // goto LABEL_205;
            }
            v245 = Object.lookup();
            // goto LABEL_205;
            v247 = env;
            if (Class.class == 0) {
                // goto LABEL_525;
            }
            v248 = NativeSupport.raw(a1, 3, Class.class, 0);
            v247 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, v248, 0, MethodHandles.Lookup.class);
            v247 = env;
            if (String.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, v248, 1, String.class);
            v247 = env;
            if (MethodType.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, v248, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_205;
            }
            v255 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            // goto LABEL_205;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_205;
            }
            v257 = env;
            if (self.findStatic == 0) {
                // goto LABEL_526;
            }
            v869 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            // goto LABEL_205;
            v247 = env;
            if (Class.class == 0) {
                // goto LABEL_525;
            }
            v261 = NativeSupport.raw(a1, 3, Class.class, 0, v869, v255, MethodHandles.Lookup.class, v889);
            v247 = env;
            if (Object.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, v261, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_205;
            }
            v266 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_556;
            }
            v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v261[1] = v267;
            v261[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_205;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v247 = env;
            if (Object.class == 0) {
                // goto LABEL_525;
            }
            v273 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
            v273[0] = v245;
            v273[1] = "\u00e5";
            v273[2] = v271;
            if (InternalUtil.class == 0) {
                // goto LABEL_205;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_205;
            }
            v889 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_205;
            }
            v889 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v279 = NewGlobalRef(v889);
            v889 = sub_46EF4360ED20(a1, 47109, v279);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_373;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = v890;
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_202;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_202;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_202;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_202;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (((int)(NativeSupport.raw(47111, v889))) != 0) {
            // label LABEL_48:
            v33 = env;
            v47 = NativeSupport.raw(a1, 3, Object.class, 0, v34);
            v47[0] = v45;
            v53 = Long.valueOf();
            v47[1] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v54 = Long.valueOf();
            v47[2] = v54;
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v58 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            v890 = (int)(v58.booleanValue());
            if ((v15 < 0x95B19827C8591148) || (v890 == 0)) {
                // label LABEL_647:
                if (((int)v890) == 0) {
                    // goto LABEL_740;
                }
                if (((int)(NativeSupport.raw(47125, v889))) != 0) {
                    // goto LABEL_676;
                }
                if (Object.class == 0) {
                    // goto LABEL_687;
                }
                if (lookup == 0) {
                    // goto LABEL_687;
                }
                v671 = Object.lookup();
                // goto LABEL_687;
                v673 = env;
                v674 = NativeSupport.raw(a1, 3, Class.class, 0);
                v673 = env;
                NativeSupport.raw(a1, v674, 0, MethodHandles.Lookup.class);
                v673 = env;
                NativeSupport.raw(a1, v674, 1, String.class);
                v673 = env;
                NativeSupport.raw(a1, v674, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_687;
                }
                v681 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_687;
                }
                // goto LABEL_687;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_687;
                }
                v683 = env;
                if (self.findStatic != 0) {
                    v882 = NativeSupport.raw(a1, aBxes);
                    v896 = v671.findStatic();
                    // goto LABEL_687;
                    v673 = env;
                    if (Class.class == 0) {
                        // goto LABEL_688;
                    }
                    v687 = NativeSupport.raw(a1, 2, Class.class, 0, v882, v681, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // label LABEL_687:
                        v718 = NativeSupport.exceptionOccurred();
                        // goto LABEL_694;
                    }
                    v691 = env;
                    v693 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v687[0] = v693;
                    v687[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_687;
                    }
                    v696 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    v673 = env;
                    v698 = NativeSupport.raw(a1, 3, Object.class, 0, v687);
                    v698[0] = v671;
                    v698[1] = "\u00dc";
                    v698[2] = v696;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_687;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_687;
                    }
                    v889 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_687;
                    }
                    v889 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    v704 = NewGlobalRef(v889);
                    v889 = sub_46EF4360ED20(a1, 47125, v704);
                    // label LABEL_676:
                    v673 = env;
                    v706 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_687;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_687;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_687;
                    }
                    v712 = Long.valueOf();
                    v706[0] = v712;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    v713 = Long.valueOf();
                    v706[1] = v713;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_687;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_687;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_687;
                    }
                    v717 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_687;
                    }
                    if (v717 == 0) {
                        // label LABEL_831:
                        // goto LABEL_395;
                    }
                    v890 = v717.f(self);
                    // label LABEL_740:
                    if (((int)(NativeSupport.raw(47128, v889))) == 0) {
                        v770 = Object.lookup();
                        return;
                        v772 = new Class[3];
                        v772[0] = MethodHandles.Lookup.class;
                        v772[1] = String.class;
                        v772[2] = MethodType.class;
                        v779 = MethodType.methodType();
                        return;
                        v896 = v770.findStatic();
                        return;
                        v784 = new Class[2];
                        v784[0] = Long.TYPE;
                        v784[1] = Long.TYPE;
                        v792 = MethodType.methodType();
                        v794 = new Object[3];
                        v794[0] = v770;
                        v794[1] = "\u00dc";
                        v794[2] = v792;
                        v889 = InternalUtil.invokeMethodHandle();
                        v889 = InternalUtil.spreadOf();
                        v800 = NewGlobalRef(v889);
                        v889 = sub_46EF4360ED20(a1, 47128, v800);
                    }
                    v802 = new Object[2];
                    v807 = Long.valueOf();
                    v802[0] = v807;
                    v808 = Long.valueOf();
                    v802[1] = v808;
                    v812 = InternalUtil.invokeSpread();
                    if (v812 != 0) {
                        v812.j(self);
                        v891 = 26563;
                        v892 = v15 ^ 0x272E7796930AE188;
                        if (((int)(NativeSupport.raw(47130, v889))) == 0) {
                            v815 = Object.lookup();
                            return;
                            v817 = new Class[3];
                            v817[0] = MethodHandles.Lookup.class;
                            v817[1] = String.class;
                            v817[2] = MethodType.class;
                            v824 = MethodType.methodType();
                            return;
                            v815.findStatic();
                            v833 = new Class[2];
                            v833[0] = Integer.TYPE;
                            v833[1] = Long.TYPE;
                            v840 = MethodType.methodType();
                            v842 = new Object[3];
                            v842[0] = v815;
                            v843 = &aBxes[1];
                            v842[1] = v843;
                            v842[2] = v840;
                            v889 = InternalUtil.invokeMethodHandle();
                            v889 = InternalUtil.spreadOf();
                            v846 = NewGlobalRef(v889);
                            v889 = sub_46EF4360ED20(a1, 47130, v846);
                        }
                        v848 = new Object[2];
                        v852 = Integer.valueOf();
                        v848[0] = v852;
                        v856 = Long.valueOf();
                        v848[1] = v856;
                        v860 = InternalUtil.invokeSpread();
                        v891 = v860.intValue();
                        self.l = (int)v891;
                        return;
                    }
                    // label LABEL_828:
                    return;
                    // goto LABEL_688;
                    // goto LABEL_688;
                    v718 = NativeSupport.raw(a1);
                } else {
                    v718 = NativeSupport.raw(a1);
                }
                // label LABEL_694:
                v220 = env;
                if ((NativeSupport.raw(a1, v718, Pl.class)) == 0) {
                    // goto LABEL_839;
                }
                if (((int)(NativeSupport.raw(47127, v889))) == 0) {
                    v724 = Object.lookup();
                    return;
                    v726 = new Class[3];
                    v726[0] = MethodHandles.Lookup.class;
                    v726[1] = String.class;
                    v726[2] = MethodType.class;
                    v733 = MethodType.methodType();
                    return;
                    v724.findStatic();
                    return;
                    v738 = new Class[3];
                    v738[0] = Object.class;
                    v738[1] = Long.TYPE;
                    v738[2] = Long.TYPE;
                    v747 = MethodType.methodType();
                    v749 = new Object[3];
                    v749[0] = v724;
                    v749[1] = "\u00dc";
                    v749[2] = v747;
                    v889 = InternalUtil.invokeMethodHandle();
                    v889 = InternalUtil.spreadOf();
                    v755 = NewGlobalRef(v889);
                    v889 = sub_46EF4360ED20(a1, 47127, v755);
                }
                v757 = new Object[3];
                v757[0] = v718;
                v762 = Long.valueOf();
                v757[1] = v762;
                v763 = Long.valueOf();
                v757[2] = v763;
                v767 = InternalUtil.invokeSpread();
                if (v767 != 0) {
                    // goto LABEL_463;
                }
                // goto LABEL_831;
                // label LABEL_838:
                NativeSupport.raw(a1);
                // goto LABEL_839;
                // label LABEL_688:
                v718 = NativeSupport.raw(a1);
                // goto LABEL_694;
            }
            if (((int)v767) != 0) {
                if (((int)(NativeSupport.raw(47114, v889))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_616;
                    }
                    if (lookup == 0) {
                        // goto LABEL_616;
                    }
                    v61 = Object.lookup();
                    // goto LABEL_616;
                    v63 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v64 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v63 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
                    v63 = env;
                    if (String.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v64, 1, String.class);
                    v63 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v64, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_616;
                    }
                    v71 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    // goto LABEL_616;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_616;
                    }
                    v73 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_613;
                    }
                    v867 = NativeSupport.raw(a1, aBxes);
                    v896 = v61.findStatic();
                    // goto LABEL_616;
                    v63 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v77 = NativeSupport.raw(a1, 2, Class.class, 0, v867, v71, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_616;
                    }
                    v81 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_621;
                    }
                    v83 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v77[0] = v83;
                    v77[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_616;
                    }
                    v86 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    v63 = env;
                    if (Object.class == 0) {
                        // goto LABEL_579;
                    }
                    v88 = NativeSupport.raw(a1, 3, Object.class, 0, v77);
                    v88[0] = v61;
                    v88[1] = "\u00dc";
                    v88[2] = v86;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_616;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_616;
                    }
                    v889 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_616;
                    }
                    v889 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    v94 = NewGlobalRef(v889);
                    v889 = sub_46EF4360ED20(a1, 47114, v94);
                }
                v63 = env;
                if (Object.class == 0) {
                    // goto LABEL_579;
                }
                v96 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_616;
                }
                if (Long.class == 0) {
                    // goto LABEL_616;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_616;
                }
                v102 = Long.valueOf();
                v96[0] = v102;
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v103 = Long.valueOf();
                v96[1] = v103;
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_616;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_616;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_616;
                }
                v107 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                if (Lf.class == 0) {
                    // goto LABEL_616;
                }
                if (Lf.class == 0) {
                    // goto LABEL_616;
                }
                v81 = env;
                if (Lf.A == 0) {
                    // goto LABEL_621;
                }
                v892 = NativeSupport.raw(a1, Lf.class, Lf.A);
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                if (((int)(NativeSupport.raw(47115, v889))) != 0) {
                    // label LABEL_135:
                    v63 = env;
                    v143 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_616;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_616;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_616;
                    }
                    v149 = Long.valueOf();
                    v143[0] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    v150 = Long.valueOf();
                    v143[1] = v150;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_616;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_616;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_616;
                    }
                    v154 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_616;
                    }
                    if (t6.class == 0) {
                        // goto LABEL_616;
                    }
                    if (self.C == 0) {
                        // goto LABEL_616;
                    }
                    if (v107 != 0) {
                        v890 = v107.C(self);
                        return;
                        // goto LABEL_616;
                    }
                    v81 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_616;
                    // label LABEL_621:
                    v610 = NativeSupport.raw(a1);
                    // label LABEL_617:
                    v199 = env;
                    if ((NativeSupport.raw(a1, v610, Pl.class)) == 0) {
                        if ((v610 instanceof Pl) == 0) {
                            // goto LABEL_839;
                        }
                        // goto LABEL_371;
                    }
                    // goto LABEL_350;
                    // goto LABEL_640;
                    // label LABEL_579:
                    v610 = NativeSupport.raw(a1);
                    // goto LABEL_617;
                }
                if (Object.class == 0) {
                    // goto LABEL_616;
                }
                if (lookup == 0) {
                    // goto LABEL_616;
                }
                v112 = Object.lookup();
                // goto LABEL_616;
                v63 = env;
                if (Class.class == 0) {
                    // goto LABEL_579;
                }
                v114 = NativeSupport.raw(a1, 3, Class.class, 0);
                v63 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                v63 = env;
                if (String.class == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, v114, 1, String.class);
                v63 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, v114, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_616;
                }
                v121 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                // goto LABEL_616;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_616;
                }
                v73 = env;
                v868 = NativeSupport.raw(a1, aBxes);
                v112.findStatic();
                // goto LABEL_616;
                v63 = env;
                if (Class.class == 0) {
                    // goto LABEL_579;
                }
                v125 = NativeSupport.raw(a1, 2, Class.class, 0, v868, v121, MethodHandles.Lookup.class);
                v81 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_621;
                }
                v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v125[0] = v130;
                v125[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_616;
                }
                v133 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v63 = env;
                if (Object.class == 0) {
                    // goto LABEL_579;
                }
                v135 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
                v135[0] = v112;
                v135[1] = "\u00f8";
                v135[2] = v133;
                if (InternalUtil.class == 0) {
                    // goto LABEL_616;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_616;
                }
                v889 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_616;
                }
                v889 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_616;
                }
                v141 = NewGlobalRef(v889);
                v889 = sub_46EF4360ED20(a1, 47115, v141);
                // goto LABEL_135;
                // label LABEL_616:
                v610 = NativeSupport.exceptionOccurred();
                // goto LABEL_617;
                // label LABEL_613:
                v610 = NativeSupport.raw(a1);
                // goto LABEL_617;
            }
            if (((int)(NativeSupport.raw(47118, v889))) != 0) {
                // label LABEL_625:
                v614 = env;
                v653 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_636;
                }
                if (Long.class == 0) {
                    // goto LABEL_636;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_636;
                }
                v659 = Long.valueOf();
                v653[0] = v659;
                if (NativeSupport.hasException()) {
                    // goto LABEL_636;
                }
                v660 = Long.valueOf();
                v653[1] = v660;
                if (NativeSupport.hasException()) {
                    // goto LABEL_636;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_636;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_636;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_636;
                }
                v664 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_636;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_636;
                }
                v892 = v890;
                if (v664 != 0) {
                    v890 = v664.Q(self);
                    // goto LABEL_647;
                } else {
                    v720 = env;
                    if (NullPointerException.class == 0) {
                        v721 = NativeSupport.raw(a1);
                        // label LABEL_834:
                        v220 = env;
                        v668 = NativeSupport.raw(a1, v721, Pl.class);
                        // goto LABEL_836;
                        // goto LABEL_838;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v721 = NativeSupport.exceptionOccurred();
                // goto LABEL_834;
                // label LABEL_642:
                v665 = NativeSupport.raw(a1);
                // label LABEL_637:
                v199 = env;
                if ((NativeSupport.raw(a1, v665, Pl.class)) != 0) {
                    // label LABEL_371:
                    // goto LABEL_411;
                }
                v668 = v665 instanceof Pl;
                // label LABEL_836:
                if (v668 == 0) {
                    // goto LABEL_839;
                }
                // goto LABEL_451;
                // label LABEL_640:
                NativeSupport.raw(a1);
                // goto LABEL_641;
            }
            if (Object.class == 0) {
                // goto LABEL_636;
            }
            if (lookup == 0) {
                // goto LABEL_636;
            }
            v612 = Object.lookup();
            // label LABEL_636:
            v665 = NativeSupport.exceptionOccurred();
            // goto LABEL_637;
            v614 = env;
            if (Class.class == 0) {
                // goto LABEL_642;
            }
            v615 = NativeSupport.raw(a1, 3, Class.class, 0);
            v617 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_608;
            }
            NativeSupport.raw(a1, v615, 0, MethodHandles.Lookup.class);
            v617 = env;
            if (String.class == 0) {
                // goto LABEL_608;
            }
            NativeSupport.raw(a1, v615, 1, String.class);
            v617 = env;
            if (MethodType.class == 0) {
                // goto LABEL_608;
            }
            NativeSupport.raw(a1, v615, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_607;
            }
            v622 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_607;
            }
            // goto LABEL_607;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_607;
            }
            v624 = env;
            if (self.findStatic == 0) {
                v645 = NativeSupport.raw(a1);
                // goto LABEL_609;
            }
            v881 = NativeSupport.raw(a1, aBxes);
            v896 = v612.findStatic();
            // goto LABEL_607;
            v617 = env;
            if (Class.class == 0) {
                // label LABEL_608:
                v645 = NativeSupport.raw(a1);
                // goto LABEL_609;
            }
            v628 = NativeSupport.raw(a1, 2, Class.class, 0, v881, v622, MethodHandles.Lookup.class);
            v632 = env;
            v634 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v628[0] = v634;
            v628[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_607;
            }
            v637 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_607;
            }
            v617 = env;
            v639 = NativeSupport.raw(a1, 3, Object.class, 0, v628);
            v639[0] = v612;
            v639[1] = "\u00dc";
            v639[2] = v637;
            if (InternalUtil.class == 0) {
                // goto LABEL_607;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_607;
            }
            v889 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_607;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_607;
            }
            v889 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_607;
            }
            v651 = NewGlobalRef(v889);
            v889 = sub_46EF4360ED20(a1, 47118, v651);
            // goto LABEL_625;
            // goto LABEL_608;
            v645 = NativeSupport.raw(a1);
            // label LABEL_609:
            v199 = env;
            if ((NativeSupport.raw(a1, v645, Pl.class)) == 0) {
                if ((v645 instanceof Pl) != 0) {
                    // goto LABEL_451;
                }
                // goto LABEL_839;
            }
            // goto LABEL_371;
            // goto LABEL_640;
            // label LABEL_607:
            v645 = NativeSupport.exceptionOccurred();
            // goto LABEL_609;
            // goto LABEL_205;
            // goto LABEL_202;
            // label LABEL_373:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        if (Object.class == 0) {
            // goto LABEL_205;
        }
        if (lookup == 0) {
            // goto LABEL_205;
        }
        v535 = Object.lookup();
        // goto LABEL_205;
        v247 = env;
        if (Class.class == 0) {
            // goto LABEL_525;
        }
        v537 = NativeSupport.raw(a1, 3, Class.class, 0);
        v247 = env;
        // label LABEL_525:
        v218 = NativeSupport.raw(a1);
        // goto LABEL_206;
        NativeSupport.raw(a1, v537, 2, v540);
        if (methodType == 0) {
            // goto LABEL_205;
        }
        v544 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        // goto LABEL_205;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_205;
        }
        v257 = env;
        NativeSupport.raw(a1, aBxes);
        v535.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (Boolean.class == 0) {
            // goto LABEL_205;
        }
        v266 = env;
        v896 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v247 = env;
        if (Class.class == 0) {
            // goto LABEL_525;
        }
        v552 = NativeSupport.raw(a1, 3, Class.class, 0);
        v247 = env;
        if (Object.class == 0) {
            // goto LABEL_525;
        }
        NativeSupport.raw(a1, v552, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_205;
        }
        v266 = env;
        v559 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v552[1] = v559;
        v552[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_205;
        }
        v562 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v247 = env;
        v564 = NativeSupport.raw(a1, 3, Object.class, 0, v552, v544);
        v564[0] = v535;
        v564[1] = "\u00dc";
        v564[2] = v562;
        if (InternalUtil.class == 0) {
            // goto LABEL_205;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_205;
        }
        v889 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_205;
        }
        v889 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_205;
        }
        v570 = NewGlobalRef(v889);
        v889 = sub_46EF4360ED20(a1, 47111, v570);
        // goto LABEL_48;
        // goto LABEL_525;
        // label LABEL_556:
        v218 = NativeSupport.raw(a1);
        // goto LABEL_206;
        // label LABEL_526:
        v218 = NativeSupport.raw(a1);
        // goto LABEL_206;
        // goto LABEL_185;
        v196 = NativeSupport.raw(a1);
        // label LABEL_186:
        v199 = env;
        if (Pl.class == 0) {
            // goto LABEL_640;
        }
        if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
            v221 = v196 instanceof Pl;
            // label LABEL_286:
            if (v221 == 0) {
                // goto LABEL_839;
            }
            // goto LABEL_288;
        }
        if (((int)(NativeSupport.raw(47106, v889))) != 0) {
            // label LABEL_189:
            v202 = env;
            v203 = NativeSupport.raw(a1, 3, Object.class, 0);
            v203[0] = v196;
            v209 = Long.valueOf();
            v203[1] = v209;
            v210 = Long.valueOf();
            v203[2] = v210;
            v214 = InternalUtil.invokeSpread();
            if (v214 != 0) {
                Throw();
            } else {
                v436 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    // goto LABEL_284;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_213;
            // goto LABEL_283;
        }
        // label LABEL_213:
        v224 = NativeSupport.exceptionOccurred();
        // label LABEL_284:
        v220 = env;
        if (Pl.class == 0) {
            // goto LABEL_838;
        }
        v221 = NativeSupport.raw(a1, v224, Pl.class);
        // goto LABEL_286;
        v202 = env;
        if (Class.class == 0) {
            // goto LABEL_283;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0);
        v202 = env;
        // label LABEL_283:
        v224 = NativeSupport.raw(a1);
        // goto LABEL_284;
        NativeSupport.raw(a1, v281, 2, v284);
        if (methodType == 0) {
            // goto LABEL_213;
        }
        v288 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        // goto LABEL_213;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_213;
        }
        v290 = env;
        if (self.findStatic == 0) {
            v224 = NativeSupport.raw(a1);
            // goto LABEL_284;
        }
        v871 = NativeSupport.raw(a1, aBxes);
        v223.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (Pl.class == 0) {
            v197 = NativeSupport.exceptionOccurred();
            // label LABEL_641:
            // goto LABEL_839;
        }
        v296 = env;
        if (Class.class == 0) {
            // goto LABEL_541;
        }
        v297 = NativeSupport.raw(a1, 3, Class.class, 0, v871, v288, MethodHandles.Lookup.class, v889);
        v296 = env;
        if (Object.class == 0) {
            // goto LABEL_541;
        }
        NativeSupport.raw(a1, v297, 0, Object.class);
        v302 = env;
        if (Long.TYPE == 0) {
            v308 = NativeSupport.raw(a1);
            // goto LABEL_542;
        }
        v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v297[1] = v304;
        v297[2] = Long.TYPE;
        v307 = Object.methodType();
        v296 = env;
        v574 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
        v574[0] = v223;
        v574[1] = "\u00dc";
        v574[2] = v307;
        v889 = InternalUtil.invokeMethodHandle();
        v889 = InternalUtil.spreadOf();
        v580 = NewGlobalRef(v889);
        v889 = sub_46EF4360ED20(a1, 47106, v580);
        // goto LABEL_189;
        // goto LABEL_282;
        // label LABEL_541:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_542;
        // label LABEL_282:
        v308 = NativeSupport.exceptionOccurred();
        // label LABEL_542:
        if ((v308 instanceof Pl) == 0) {
            // goto LABEL_544;
        }
        // label LABEL_288:
        if (((int)(NativeSupport.raw(47108, v889))) == 0) {
            v323 = Object.lookup();
            return;
            v325 = new Class[3];
            v325[0] = MethodHandles.Lookup.class;
            v325[1] = String.class;
            v325[2] = MethodType.class;
            v332 = MethodType.methodType();
            return;
            v323.findStatic();
            return;
            v337 = new Class[3];
            v337[0] = Object.class;
            v337[1] = Long.TYPE;
            v337[2] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v323;
            v348[1] = "\u00dc";
            v348[2] = v346;
            v889 = InternalUtil.invokeMethodHandle();
            v889 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v889);
            v889 = sub_46EF4360ED20(a1, 47108, v354);
        }
        v311 = new Object[3];
        v311[0] = v308;
        v316 = Long.valueOf();
        v311[1] = v316;
        v317 = Long.valueOf();
        v311[2] = v317;
        v321 = InternalUtil.invokeSpread();
        if (v321 != 0) {
            // goto LABEL_463;
        }
        // label LABEL_395:
    }

    // native EA: 0x46ef39a95060  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean l(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return true;
    }

    // native EA: 0x46ef39aa6b20  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean d(Object[] arg0) {
            byte v7;
            long v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v91;
            long v93;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v109;
            long v113;
            long v115;
            long v122;
            long v127;
            long v136;
            long v138;
            long v144;
            long v146;
            long v147;
            long v154;
            long v156;
            long v162;
            long v164;
            long v170;
            long v174;
            long v176;
            long v182;
            long v183;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v201;
            long v202;
            long v209;
            long v211;
            long v215;
            long v219;
            long v221;
            long v224;
            long v226;
            long v232;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v249;
            long v256;
            long v261;
            long v267;
            long v270;
            long v272;
            long v278;
            long v280;
            long v286;
            long v287;
            long v291;
            long v293;
            long v295;
            long v302;
            long v307;
            long v316;
            long v318;
            long v324;
            long v326;
            long v331;
            long v332;
            long v336;
            long v341;
            long v342;
            long v347;
            long v349;
            long v350;
            long v354;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v408;
            long v413;
            long v419;
            long v422;
            long v424;
            long v430;
            long v431;
            long v433;
            long v435;
            long v437;
            long v441;
            long v443;
            long v444;
            long v447;
            long v451;
            long v453;
            long v459;
            long v460;
            long v465;
            long v467;
            long v470;
            long v472;
            long v478;
            long v482;
            long v483;
            long v485;
            long v487;
            long v489;
            long v493;
            long v495;
            long v498;
            long v500;
            long v506;
            long v507;
            long v511;
            long v519;
            long v523;
            long v524;
            long v530;
            long v531;
            long v535;
            long v537;
            long v540;
            long v548;
            long v549;
            long v561;
            long v563;
            long v564;
            long v570;
            long v572;
            long v574;
            byte v576;
            long v579;
            long v584;
            long v591;
            long v596;
            long v597;
            long v599;
            long v601;
            long v603;
            long v607;
            long v616;
            long v623;
            long v624;
            long v626;
            long v630;
            long v632;
            long v635;
            long v644;
            long v645;
            long v657;
            long v659;
            long v660;
            long v666;
            long v672;
            long v677;
            long v684;
            long v689;
            long v690;
            long v692;
            long v694;
            long v696;
            long v700;
            long v709;
            long v716;
            long v717;
            long v721;
            long v723;
            long v726;
            long v734;
            long v735;
            long v747;
            long v749;
            long v750;
            long v756;
            long v762;
            long v767;
            long v774;
            long v779;
            long v780;
            long v782;
            long v784;
            long v786;
            long v790;
            long v799;
            long v808;
            long v810;
            long v811;
            long v813;
            long v818;
            long v820;
            long v823;
            long v833;
            long v834;
            long v846;
            long v848;
            long v849;
            long v855;
            long v860;
            long v862;
            long v863;
            long v866;
            long v870;
            long v872;
            long v878;
            long v879;
            long v884;
            long v886;
            long v889;
            long v891;
            long v897;
            long v900;
            long v902;
            long v906;
            long v908;
            long v909;
            long v912;
            long v916;
            long v918;
            long v924;
            long v925;
            long v930;
            long v932;
            long v935;
            long v937;
            long v943;
            long v944;
            long v946;
            long v952;
            long v953;
            long v957;
            long v961;
            long v963;
            long v966;
            long v968;
            long v974;
            long v975;
            long v979;
            long v981;
            long v988;
            long v993;
            long v995;
            long v996;
            long v999;
            long v1003;
            long v1005;
            long v1011;
            long v1012;
            long v1017;
            long v1019;
            long v1022;
            long v1024;
            long v1030;
            long v1032;
            long v1035;
            long v1037;
            long v1038;
            long v1044;
            long v1045;
            long v1049;
            long v1054;
            int v1055;
            long v1068;
            long v1069;
            long v1073;
            long v1074;
            long v1076;
            long v1077;
            long v1079;
            long v1085;
            long v1087;
            long v1088;
            long v1091;
            long v1095;
            long v1097;
            long v1103;
            long v1104;
            long v1109;
            long v1111;
            long v1114;
            long v1116;
            long v1122;
            long v1124;
            long v1128;
            long v1130;
            long v1131;
            long v1134;
            long v1138;
            long v1140;
            long v1146;
            long v1147;
            long v1152;
            long v1154;
            long v1157;
            long v1159;
            long v1165;
            long v1166;
            long v1168;
            long v1174;
            long v1175;
            long v1179;
            long v1180;
            long v1184;
            long v1186;
            long v1193;
            long v1198;
            long v1207;
            long v1209;
            long v1215;
            long v1217;
            long v1222;
            long v1223;
            long v1227;
            long v1228;
            long v1230;
            long v1236;
            long v1237;
            long v1241;
            long v1243;
            long v1245;
            long v1252;
            long v1254;
            long v1259;
            long v1260;
            long v1262;
            long v1264;
            long v1266;
            long v1268;
            long v1270;
            long v1272;
            long v1274;
            long v1276;
            long v1283;
            long v1284;
            Object[] v1285 = new Object[6];
            long v1287;

        if (arg0 == 0) {
            // goto LABEL_100;
        }
        if (arg0.length <= 0) {
            // label LABEL_46:
            // goto LABEL_101;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_48:
            // goto LABEL_101;
        }
        if (arg0[0] == 0) {
            // goto LABEL_100;
        }
        v11 = arg0[0].longValue();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_46;
        }
        if ((arg0[1] instanceof Pg) == 0) {
            // goto LABEL_48;
        }
        v18 = hA.a ^ v11;
        if (((int)(NativeSupport.raw(47136, v1283))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00dc";
            v81[2] = v79;
            v1283 = InternalUtil.invokeMethodHandle();
            v1283 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47136, v87);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v1284 = v30.intValue();
        if (((int)(NativeSupport.raw(47137, v1283))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v89 = Object.lookup();
            // goto LABEL_80;
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v146 = env;
            NativeSupport.raw(a1, v147, 1, String.class);
            v146 = env;
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_80;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, aBxes);
            v89.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Boolean.class == 0) {
                // goto LABEL_80;
            }
            v162 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_161;
            }
            v1287 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v162 = env;
            if (Long.TYPE == 0) {
                // label LABEL_161:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_81;
            }
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v170;
            v164[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v146 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v164, v154);
            v176[0] = v89;
            v176[1] = "\u00e5";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_80;
            }
            v1283 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_80;
            }
            v1283 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v182 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47137, v182);
            // goto LABEL_30;
            // label LABEL_158:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        // label LABEL_30:
        v34 = env;
        if (Object.class == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0);
        v35[0] = arg0[1];
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v46 = InternalUtil.invokeSpread();
        v1284 = (int)(v46.booleanValue());
        if ((v1284 == 0) || (((int)v1284) != 0)) {
            return false;
        }
        if (self == 0) {
            v349 = env;
            if (NullPointerException.class == 0) {
                v347 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_315:
                v350 = NativeSupport.exceptionOccurred();
                // goto LABEL_316;
            }
        }
        // label LABEL_312:
        v347 = NativeSupport.exceptionOccurred();
        // label LABEL_322:
        v96 = env;
        if (Pl.class == 0) {
            // goto LABEL_1460;
        }
        if ((NativeSupport.raw(a1, v347, Pl.class)) == 0) {
            // goto LABEL_1461;
        }
        // goto LABEL_324;
        v1284 = NativeSupport.getField(self, v183);
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(47141, v1283))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            if (lookup == 0) {
                // goto LABEL_315;
            }
            v399 = Object.lookup();
            // goto LABEL_315;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_392;
            }
            v401 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
            v201 = env;
            if (String.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v401, 1, String.class);
            v201 = env;
            if (MethodType.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v401, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_315;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            // goto LABEL_315;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            v211 = env;
            if (self.findStatic == 0) {
                // label LABEL_393:
                v350 = NativeSupport.raw(a1);
                // goto LABEL_316;
            }
            v1259 = NativeSupport.raw(a1, aBxes);
            v1287 = v399.findStatic();
            // goto LABEL_315;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_392;
            }
            v413 = NativeSupport.raw(a1, 3, Class.class, 0, v1259, v408, MethodHandles.Lookup.class, v1283);
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, v413, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            v219 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_394;
            }
            v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v413[1] = v419;
            v413[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            v422 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_392;
            }
            v424 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
            v424[0] = v399;
            v424[1] = "\u00e5";
            v424[2] = v422;
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_315;
            }
            v1283 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_315;
            }
            v1283 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
            v430 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47141, v430);
        }
        v185 = env;
        if (Object.class == 0) {
            // goto LABEL_391;
        }
        v186 = NativeSupport.raw(a1, 3, Object.class, 0);
        v186[0] = v1284;
        if (Long.class == 0) {
            // goto LABEL_312;
        }
        if (Long.class == 0) {
            // goto LABEL_312;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_312;
        }
        v192 = Long.valueOf();
        v186[1] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v193 = Long.valueOf();
        v186[2] = v193;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_312;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_312;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_312;
        }
        v197 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(47143, v1283))) != 0) {
            // goto LABEL_206;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v199 = Object.lookup();
        // goto LABEL_315;
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v201 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v201 = env;
        if (String.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v202, 1, String.class);
        v201 = env;
        if (MethodType.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_315;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v211 = env;
        if (self.findStatic == 0) {
            // goto LABEL_393;
        }
        v1252 = NativeSupport.raw(a1, aBxes);
        v1287 = v199.findStatic();
        // goto LABEL_315;
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v215 = NativeSupport.raw(a1, 2, Class.class, 0, v1252, v209, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v219 = env;
        v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v215[0] = v221;
        v215[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_315;
        }
        v224 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_392;
        }
        v226 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
        v226[0] = v199;
        v226[1] = "\u00f8";
        v226[2] = v224;
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_315;
        }
        v1283 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_315;
        }
        v1283 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v232 = NewGlobalRef(v1283);
        v1283 = sub_46EF4360ED20(a1, 47143, v232);
        // label LABEL_206:
        v185 = env;
        if (Object.class == 0) {
            // goto LABEL_391;
        }
        v234 = NativeSupport.raw(a1, 2, Object.class, 0, v186);
        if (Long.class == 0) {
            // goto LABEL_312;
        }
        if (Long.class == 0) {
            // goto LABEL_312;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_312;
        }
        v240 = Long.valueOf();
        v234[0] = v240;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v241 = Long.valueOf();
        v234[1] = v241;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_312;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_312;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_312;
        }
        v245 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(47145, v1283))) != 0) {
            // goto LABEL_246;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v247 = Object.lookup();
        // goto LABEL_315;
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v249 = NativeSupport.raw(a1, 3, Class.class, 0);
        v201 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
        v201 = env;
        if (String.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v249, 1, String.class);
        v201 = env;
        if (MethodType.class == 0) {
            // goto LABEL_392;
        }
        NativeSupport.raw(a1, v249, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_315;
        }
        v256 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v211 = env;
        v1254 = NativeSupport.raw(a1, aBxes);
        v1287 = v247.findStatic();
        // goto LABEL_315;
        v201 = env;
        v261 = NativeSupport.raw(a1, 3, Class.class, 0, v1254, v256, MethodHandles.Lookup.class);
        v201 = env;
        NativeSupport.raw(a1, v261, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v219 = env;
        v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v261[1] = v267;
        v261[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_315;
        }
        v270 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v201 = env;
        v272 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
        v272[0] = v247;
        v272[1] = "\u00dc";
        v272[2] = v270;
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_315;
        }
        v1283 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_315;
        }
        v1283 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v278 = NewGlobalRef(v1283);
        v1283 = sub_46EF4360ED20(a1, 47145, v278);
        // label LABEL_246:
        v185 = env;
        v280 = NativeSupport.raw(a1, 3, Object.class, 0, v234);
        v280[0] = v245;
        v286 = Long.valueOf();
        v280[1] = v286;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v287 = Long.valueOf();
        v280[2] = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v291 = InternalUtil.invokeSpread();
        if (v197 != v291) {
            return false;
        }
        if (((int)(NativeSupport.raw(47150, v1283))) == 0) {
            v293 = Object.lookup();
            return false;
            v295 = new Class[3];
            v295[0] = MethodHandles.Lookup.class;
            v295[1] = String.class;
            v295[2] = MethodType.class;
            v302 = MethodType.methodType();
            return false;
            v1287 = v293.findStatic();
            return false;
            v307 = new Class[3];
            v307[0] = Object.class;
            v307[1] = Long.TYPE;
            v307[2] = Long.TYPE;
            v316 = MethodType.methodType();
            v318 = new Object[3];
            v318[0] = v293;
            v318[1] = "\u00e5";
            v318[2] = v316;
            v1283 = InternalUtil.invokeMethodHandle();
            v1283 = InternalUtil.spreadOf();
            v324 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47150, v324);
        }
        v326 = new Object[3];
        v326[0] = arg0[1];
        v331 = Long.valueOf();
        v326[1] = v331;
        v332 = Long.valueOf();
        v326[2] = v332;
        v336 = InternalUtil.invokeSpread();
        v341 = env;
        if (Long.valueOf == 0) {
            v431 = NativeSupport.raw(a1);
            // label LABEL_408:
            v96 = env;
            if (Pl.class == 0) {
                // goto LABEL_1460;
            }
            if ((NativeSupport.raw(a1, v431, Pl.class)) == 0) {
                // goto LABEL_1461;
            }
            // label LABEL_410:
            if (((int)(NativeSupport.raw(47153, v1283))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_502;
                }
                if (lookup == 0) {
                    // goto LABEL_502;
                }
                v441 = Object.lookup();
                // goto LABEL_502;
                v443 = env;
                if (Class.class == 0) {
                    // goto LABEL_474;
                }
                v444 = NativeSupport.raw(a1, 3, Class.class, 0);
                v443 = env;
                // label LABEL_474:
                v495 = NativeSupport.raw(a1);
                // goto LABEL_503;
                NativeSupport.raw(a1, v444, 2, v447);
                if (methodType == 0) {
                    // goto LABEL_502;
                }
                v451 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_502;
                }
                // goto LABEL_502;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_502;
                }
                v453 = env;
                if (self.findStatic == 0) {
                    v495 = NativeSupport.raw(a1);
                    // label LABEL_503:
                    v96 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1460;
                    }
                    if ((NativeSupport.raw(a1, v495, Pl.class)) == 0) {
                        // goto LABEL_1461;
                    }
                    // label LABEL_505:
                    // goto LABEL_1186;
                }
                v1260 = NativeSupport.raw(a1, aBxes);
                v441.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_502:
                    v495 = NativeSupport.exceptionOccurred();
                    // goto LABEL_503;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1368;
                }
                v459 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v460 = NativeSupport.raw(a1, 3, Class.class, 0, v1260, v451, MethodHandles.Lookup.class);
                v459 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v460, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_438;
                }
                v465 = env;
                if (Long.TYPE == 0) {
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_458;
                }
                v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v460[1] = v467;
                v460[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_438;
                }
                v470 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_438;
                }
                v459 = env;
                if (Object.class == 0) {
                    // label LABEL_439:
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_458;
                }
                v472 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                v472[0] = v441;
                v472[1] = "\u00dc";
                v472[2] = v470;
                // label LABEL_438:
                v478 = NativeSupport.exceptionOccurred();
                // label LABEL_458:
                if ((v478 instanceof Pl) == 0) {
                    // goto LABEL_1429;
                }
                // label LABEL_1186:
                if (((int)(NativeSupport.raw(47330, v1283))) != 0) {
                    // goto LABEL_1228;
                }
                v993 = Object.lookup();
                v995 = env;
                if (Class.class == 0) {
                    // goto LABEL_1222;
                }
                v996 = NativeSupport.raw(a1, 3, Class.class, 0);
                v995 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1222;
                }
                NativeSupport.raw(a1, v996, 0, MethodHandles.Lookup.class);
                v995 = env;
                NativeSupport.raw(a1, v996, 2, v999);
                if (methodType == 0) {
                    // goto LABEL_1278;
                }
                v1003 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1278;
                }
                // goto LABEL_1278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1278;
                }
                v1005 = env;
                v1272 = NativeSupport.raw(a1, aBxes);
                v993.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_1368;
                }
                v1011 = env;
                v1012 = NativeSupport.raw(a1, 3, Class.class, 0, v1272, v1003, MethodHandles.Lookup.class);
                v1011 = env;
                NativeSupport.raw(a1, v1012, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1214;
                }
                v1017 = env;
                if (Long.TYPE == 0) {
                    v1030 = NativeSupport.raw(a1);
                    // goto LABEL_1225;
                }
                v1019 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1012[1] = v1019;
                v1012[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1214;
                }
                v1022 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1214;
                }
                v1011 = env;
                v1024 = NativeSupport.raw(a1, 3, Object.class, 0, v1012);
                v1024[0] = v993;
                v1024[1] = "\u00dc";
                v1024[2] = v1022;
                // label LABEL_1214:
                v1030 = NativeSupport.exceptionOccurred();
                // label LABEL_1225:
                if ((v1030 instanceof Pl) == 0) {
                    // goto LABEL_1429;
                }
                // label LABEL_1039:
                if (((int)(NativeSupport.raw(47333, v1283))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1156;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1156;
                    }
                    v860 = Object.lookup();
                    // goto LABEL_1156;
                    v862 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1127;
                    }
                    v863 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v862 = env;
                    // label LABEL_1127:
                    v902 = NativeSupport.raw(a1);
                    // goto LABEL_1177;
                    NativeSupport.raw(a1, v863, 2, v866);
                    if (methodType == 0) {
                        // goto LABEL_1156;
                    }
                    v870 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1156;
                    }
                    // goto LABEL_1156;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1156;
                    }
                    v872 = env;
                    if (self.findStatic == 0) {
                        v902 = NativeSupport.raw(a1);
                        // label LABEL_1177:
                        v96 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1460;
                        }
                        if ((NativeSupport.raw(a1, v902, Pl.class)) == 0) {
                            // goto LABEL_1461;
                        }
                        // goto LABEL_1295;
                    }
                    v1268 = NativeSupport.raw(a1, aBxes);
                    v860.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_1156:
                        v902 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1177;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_1368;
                    }
                    v878 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1068;
                    }
                    v879 = NativeSupport.raw(a1, 3, Class.class, 0, v1268, v870, MethodHandles.Lookup.class);
                    v878 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1068;
                    }
                    NativeSupport.raw(a1, v879, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_1067;
                    }
                    v884 = env;
                    if (Long.TYPE == 0) {
                        v897 = NativeSupport.raw(a1);
                        // goto LABEL_1082;
                    }
                    v886 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v879[1] = v886;
                    v879[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1067;
                    }
                    v889 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1067;
                    }
                    v878 = env;
                    if (Object.class == 0) {
                        // label LABEL_1068:
                        v897 = NativeSupport.raw(a1);
                        // goto LABEL_1082;
                    }
                    v891 = NativeSupport.raw(a1, 3, Object.class, 0, v879);
                    v891[0] = v860;
                    v891[1] = "\u00dc";
                    v891[2] = v889;
                    // label LABEL_1067:
                    v897 = NativeSupport.exceptionOccurred();
                    // label LABEL_1082:
                    if ((v897 instanceof Pl) == 0) {
                        // goto LABEL_1429;
                    }
                    // label LABEL_1084:
                    if (((int)(NativeSupport.raw(47336, v1283))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_1175;
                        }
                        if (lookup == 0) {
                            // goto LABEL_1175;
                        }
                        v906 = Object.lookup();
                        // goto LABEL_1175;
                        v908 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1172;
                        }
                        v909 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v908 = env;
                        // label LABEL_1172:
                        v963 = NativeSupport.raw(a1);
                        // goto LABEL_1219;
                        NativeSupport.raw(a1, v909, 2, v912);
                        if (methodType == 0) {
                            // goto LABEL_1175;
                        }
                        v916 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1175;
                        }
                        // goto LABEL_1175;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_1175;
                        }
                        v918 = env;
                        if (self.findStatic == 0) {
                            v963 = NativeSupport.raw(a1);
                            // label LABEL_1219:
                            v96 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1460;
                            }
                            if ((NativeSupport.raw(a1, v963, Pl.class)) == 0) {
                                // goto LABEL_1461;
                            }
                            // goto LABEL_1300;
                        }
                        v1270 = NativeSupport.raw(a1, aBxes);
                        v906.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_1175:
                            v963 = NativeSupport.exceptionOccurred();
                            // goto LABEL_1219;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_1368;
                        }
                        v924 = env;
                        if (Class.class == 0) {
                            // goto LABEL_1137;
                        }
                        v925 = NativeSupport.raw(a1, 3, Class.class, 0, v1270, v916, MethodHandles.Lookup.class);
                        v924 = env;
                        if (Object.class == 0) {
                            // goto LABEL_1137;
                        }
                        NativeSupport.raw(a1, v925, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_1112;
                        }
                        v930 = env;
                        if (Long.TYPE == 0) {
                            v943 = NativeSupport.raw(a1);
                            // goto LABEL_1138;
                        }
                        v932 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v925[1] = v932;
                        v925[2] = Long.TYPE;
                        // label LABEL_1112:
                        // label LABEL_1138:
                        if ((v943 instanceof Pl) == 0) {
                            // goto LABEL_1429;
                        }
                        // goto LABEL_1301;
                        v924 = env;
                        if (Object.class == 0) {
                            // label LABEL_1137:
                            v943 = NativeSupport.raw(a1);
                            // goto LABEL_1138;
                        }
                        v937 = NativeSupport.raw(a1, 3, Object.class, 0, v925);
                        v937[0] = v906;
                        v937[1] = "\u00dc";
                        v937[2] = v935;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_1112;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_1112;
                        }
                        v1283 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1112;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_1112;
                        }
                        v1283 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_1112;
                        }
                        v966 = NewGlobalRef(v1283);
                        v1283 = sub_46EF4360ED20(a1, 47336, v966);
                    }
                    v908 = env;
                    v968 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v968[0] = v943;
                    v974 = Long.valueOf();
                    v968[1] = v974;
                    v975 = Long.valueOf();
                    v968[2] = v975;
                    v979 = InternalUtil.invokeSpread();
                    if (v979 != 0) {
                        Throw();
                    } else {
                        v988 = env;
                        if (NullPointerException.class == 0) {
                            v963 = NativeSupport.raw(a1);
                            // goto LABEL_1219;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_1175;
                    // goto LABEL_1172;
                    v944 = NewGlobalRef(v1283);
                    v1283 = sub_46EF4360ED20(a1, 47333, v944);
                }
                v862 = env;
                v946 = NativeSupport.raw(a1, 3, Object.class, 0);
                v946[0] = v979;
                v952 = Long.valueOf();
                v946[1] = v952;
                v953 = Long.valueOf();
                v946[2] = v953;
                v957 = InternalUtil.invokeSpread();
                if (v957 != 0) {
                    Throw();
                } else {
                    v981 = env;
                    if (NullPointerException.class == 0) {
                        v902 = NativeSupport.raw(a1);
                        // goto LABEL_1177;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1156;
                // goto LABEL_1127;
                v1035 = NewGlobalRef(v1283);
                v1283 = sub_46EF4360ED20(a1, 47330, v1035);
                // label LABEL_1228:
                v1037 = env;
                if (Object.class == 0) {
                    v524 = NativeSupport.raw(a1);
                    v96 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1460;
                    }
                    if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                        // goto LABEL_1461;
                    }
                    // goto LABEL_1291;
                }
                v1038 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1038[0] = v957;
                v1044 = Long.valueOf();
                v1038[1] = v1044;
                v1045 = Long.valueOf();
                v1038[2] = v1045;
                v1049 = InternalUtil.invokeSpread();
                if (v1049 != 0) {
                    Throw();
                } else {
                    v1073 = env;
                    if (NullPointerException.class == 0) {
                        v1032 = NativeSupport.raw(a1);
                        // goto LABEL_1288;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1278;
                v1030 = NativeSupport.raw(a1);
                // goto LABEL_1225;
                // goto LABEL_1278;
                v1032 = NativeSupport.raw(a1);
                // label LABEL_1288:
                v96 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1460;
                }
                v576 = NativeSupport.raw(a1, v1032, Pl.class);
                // goto LABEL_1290;
                // label LABEL_1278:
                v1032 = NativeSupport.exceptionOccurred();
                // goto LABEL_1288;
                v498 = NewGlobalRef(v1283);
                v1283 = sub_46EF4360ED20(a1, 47153, v498);
            }
            v443 = env;
            v500 = NativeSupport.raw(a1, 3, Object.class, 0);
            v500[0] = v1049;
            v506 = Long.valueOf();
            v500[1] = v506;
            v507 = Long.valueOf();
            v500[2] = v507;
            v511 = InternalUtil.invokeSpread();
            if (v511 != 0) {
                Throw();
            } else {
                v523 = env;
                if (NullPointerException.class == 0) {
                    v495 = NativeSupport.raw(a1);
                    // goto LABEL_503;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_502;
            // goto LABEL_474;
        }
        if ((NativeSupport.hasException()) || (, v342 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3), , , v18 ^ 0x6646E3B41F88[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_309:
            v93 = env;
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_320;
            }
            // goto LABEL_410;
            // goto LABEL_319;
        }
        if (0x2F14962908F49BC3 == 0) {
            // goto LABEL_396;
        }
        0x2F14962908F49BC3[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (v511 != 0) {
            v1284 = v511.U(0x2F14962908F49BC3);
            if (NativeSupport.hasException()) {
                // goto LABEL_309;
            }
            if (((int)v1284) != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(47156, v1283))) != 0) {
                // goto LABEL_565;
            }
            if (Object.class != 0) {
                v435 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                        // goto LABEL_1037;
                    }
                    // label LABEL_1185:
                    // goto LABEL_1186;
                    // goto LABEL_1298;
                }
                v91 = NativeSupport.exceptionOccurred();
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1298;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    // goto LABEL_1185;
                }
                // goto LABEL_1037;
                v482 = env;
                if (Class.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v483 = NativeSupport.raw(a1, 3, Class.class, 0);
                v485 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                NativeSupport.raw(a1, v483, 0, MethodHandles.Lookup.class);
                v487 = env;
                if (String.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                NativeSupport.raw(a1, v483, 1, String.class);
                v489 = env;
                if (MethodType.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                NativeSupport.raw(a1, v483, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v493 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v91 = NativeSupport.exceptionOccurred();
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1298;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    // goto LABEL_1185;
                }
                // goto LABEL_1037;
                if (MethodHandles.Lookup.class == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v519 = env;
                if (self.findStatic == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v1262 = NativeSupport.raw(a1, aBxes);
                v435.findStatic();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v91 = NativeSupport.exceptionOccurred();
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1298;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    // goto LABEL_1185;
                }
                // goto LABEL_1037;
                v530 = env;
                if (Class.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v531 = NativeSupport.raw(a1, 2, Class.class, 0, v1262, v493, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v535 = env;
                if (Long.TYPE == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v537 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v531[0] = v537;
                v531[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v540 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v548 = env;
                if (Object.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v549 = NativeSupport.raw(a1, 3, Object.class, 0, v531);
                v549[0] = v435;
                v549[1] = "\u00dc";
                v549[2] = v540;
                if (InternalUtil.class == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v1283 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                if (InternalUtil.spreadOf == 0) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v1283 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v91 = NativeSupport.exceptionOccurred();
                    v437 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1298;
                    }
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_1185;
                    }
                    // goto LABEL_1037;
                }
                v561 = NewGlobalRef(v1283);
                v1283 = sub_46EF4360ED20(a1, 47156, v561);
                // label LABEL_565:
                v563 = env;
                if (Object.class != 0) {
                    v564 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.valueOf != 0) {
                        v570 = Long.valueOf();
                        v564[0] = v570;
                        if (NativeSupport.hasException()) {
                            v91 = NativeSupport.exceptionOccurred();
                            v437 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1298;
                            }
                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                // goto LABEL_1185;
                            }
                            // goto LABEL_1037;
                        }
                        v579 = Long.valueOf();
                        v564[1] = v579;
                        if (NativeSupport.hasException()) {
                            v91 = NativeSupport.exceptionOccurred();
                            v437 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1298;
                            }
                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                // goto LABEL_1185;
                            }
                            // goto LABEL_1037;
                        }
                        if (InternalUtil.class != 0) {
                            if (InternalUtil.class != 0) {
                                if (InternalUtil.invokeSpread != 0) {
                                    v584 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        v91 = NativeSupport.exceptionOccurred();
                                        v437 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1298;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                        // goto LABEL_1037;
                                    }
                                    if (NativeSupport.hasException()) {
                                        v91 = NativeSupport.exceptionOccurred();
                                        v437 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1298;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                        // goto LABEL_1037;
                                    }
                                    if (((int)(NativeSupport.raw(47158, v1283))) == 0) {
                                        if (Object.class == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        if (lookup == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v591 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v91 = NativeSupport.exceptionOccurred();
                                        v437 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1298;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                        // goto LABEL_1037;
                                        v596 = env;
                                        if (Class.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v597 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v599 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        NativeSupport.raw(a1, v597, 0, MethodHandles.Lookup.class);
                                        v601 = env;
                                        if (String.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        NativeSupport.raw(a1, v597, 1, String.class);
                                        v603 = env;
                                        if (MethodType.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        NativeSupport.raw(a1, v597, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v607 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v91 = NativeSupport.exceptionOccurred();
                                        v437 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1298;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                        // goto LABEL_1037;
                                        if (MethodHandles.Lookup.class == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v616 = env;
                                        if (self.findStatic == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v1264 = NativeSupport.raw(a1, aBxes);
                                        v591.findStatic();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v91 = NativeSupport.exceptionOccurred();
                                        v437 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1298;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                        // goto LABEL_1037;
                                        v623 = env;
                                        if (Class.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v624 = NativeSupport.raw(a1, 3, Class.class, 0, v1264, v607, MethodHandles.Lookup.class);
                                        v626 = env;
                                        if (Object.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        NativeSupport.raw(a1, v624, 0, Object.class);
                                        if (Long.class == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v630 = env;
                                        if (Long.TYPE == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v632 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v624[1] = v632;
                                        v624[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v635 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v644 = env;
                                        if (Object.class == 0) {
                                            v91 = NativeSupport.raw(a1);
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v645 = NativeSupport.raw(a1, 3, Object.class, 0, v624);
                                        v645[0] = v591;
                                        v645[1] = "\u00e5";
                                        v645[2] = v635;
                                        if (InternalUtil.class == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v1283 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v1283 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v437 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1298;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                            // goto LABEL_1037;
                                        }
                                        v657 = NewGlobalRef(v1283);
                                        v1283 = sub_46EF4360ED20(a1, 47158, v657);
                                    }
                                    v659 = env;
                                    if (Object.class != 0) {
                                        v660 = NativeSupport.raw(a1, 3, Object.class, 0, v564);
                                        v660[0] = v584;
                                        if (Long.class != 0) {
                                            if (Long.class != 0) {
                                                if (Long.valueOf != 0) {
                                                    v666 = Long.valueOf();
                                                    v660[1] = v666;
                                                    if (NativeSupport.hasException()) {
                                                        v91 = NativeSupport.exceptionOccurred();
                                                        v437 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_1298;
                                                        }
                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                            // goto LABEL_1185;
                                                        }
                                                        // goto LABEL_1037;
                                                    }
                                                    v672 = Long.valueOf();
                                                    v660[2] = v672;
                                                    if (NativeSupport.hasException()) {
                                                        v91 = NativeSupport.exceptionOccurred();
                                                        v437 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_1298;
                                                        }
                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                            // goto LABEL_1185;
                                                        }
                                                        // goto LABEL_1037;
                                                    }
                                                    if (InternalUtil.class != 0) {
                                                        if (InternalUtil.class != 0) {
                                                            if (InternalUtil.invokeSpread != 0) {
                                                                v677 = InternalUtil.invokeSpread();
                                                                if (NativeSupport.hasException()) {
                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                    v437 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1298;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                    // goto LABEL_1037;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                    v437 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1298;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                    // goto LABEL_1037;
                                                                }
                                                                if (((int)(NativeSupport.raw(47324, v1283))) == 0) {
                                                                    if (Object.class == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v684 = Object.lookup();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                    v437 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1298;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                    // goto LABEL_1037;
                                                                    v689 = env;
                                                                    if (Class.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v690 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                    v692 = env;
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    NativeSupport.raw(a1, v690, 0, MethodHandles.Lookup.class);
                                                                    v694 = env;
                                                                    if (String.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    NativeSupport.raw(a1, v690, 1, String.class);
                                                                    v696 = env;
                                                                    if (MethodType.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    NativeSupport.raw(a1, v690, 2, MethodType.class);
                                                                    if (MethodType.methodType == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v700 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                    v437 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1298;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                    // goto LABEL_1037;
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v709 = env;
                                                                    if (self.findStatic == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v1266 = NativeSupport.raw(a1, aBxes);
                                                                    v684.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                    v437 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1298;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                    // goto LABEL_1037;
                                                                    v716 = env;
                                                                    if (Class.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v717 = NativeSupport.raw(a1, 2, Class.class, 0, v1266, v700, MethodHandles.Lookup.class);
                                                                    if (Long.class == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v721 = env;
                                                                    if (Long.TYPE == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v723 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                    v717[0] = v723;
                                                                    v717[1] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v726 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v734 = env;
                                                                    if (Object.class == 0) {
                                                                        v91 = NativeSupport.raw(a1);
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v735 = NativeSupport.raw(a1, 3, Object.class, 0, v717);
                                                                    v735[0] = v684;
                                                                    v735[1] = "\u00f8";
                                                                    v735[2] = v726;
                                                                    if (InternalUtil.class == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v1283 = InternalUtil.invokeMethodHandle();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    if (InternalUtil.spreadOf == 0) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v1283 = InternalUtil.spreadOf();
                                                                    if (NativeSupport.hasException()) {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v437 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1298;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                        // goto LABEL_1037;
                                                                    }
                                                                    v747 = NewGlobalRef(v1283);
                                                                    v1283 = sub_46EF4360ED20(a1, 47324, v747);
                                                                }
                                                                v749 = env;
                                                                if (Object.class != 0) {
                                                                    v750 = NativeSupport.raw(a1, 2, Object.class, 0, v660);
                                                                    if (Long.class != 0) {
                                                                        if (Long.class != 0) {
                                                                            if (Long.valueOf != 0) {
                                                                                v756 = Long.valueOf();
                                                                                v750[0] = v756;
                                                                                if (NativeSupport.hasException()) {
                                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                                    v437 = env;
                                                                                    if (Pl.class == 0) {
                                                                                        // goto LABEL_1298;
                                                                                    }
                                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                        // goto LABEL_1185;
                                                                                    }
                                                                                    // goto LABEL_1037;
                                                                                }
                                                                                v762 = Long.valueOf();
                                                                                v750[1] = v762;
                                                                                if (NativeSupport.hasException()) {
                                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                                    v437 = env;
                                                                                    if (Pl.class == 0) {
                                                                                        // goto LABEL_1298;
                                                                                    }
                                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                        // goto LABEL_1185;
                                                                                    }
                                                                                    // goto LABEL_1037;
                                                                                }
                                                                                if (InternalUtil.class != 0) {
                                                                                    if (InternalUtil.class != 0) {
                                                                                        v767 = InternalUtil.invokeSpread();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(47327, v1283))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v774 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                            v779 = env;
                                                                                            if (Class.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v780 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                            v782 = env;
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, v780, 0, MethodHandles.Lookup.class);
                                                                                            v784 = env;
                                                                                            if (String.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, v780, 1, String.class);
                                                                                            v786 = env;
                                                                                            if (MethodType.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, v780, 2, MethodType.class);
                                                                                            if (MethodType.methodType == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v790 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v799 = env;
                                                                                            if (self.findStatic == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, aBxes);
                                                                                            v774.findStatic();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            if (Boolean.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v808 = env;
                                                                                            if (Boolean.TYPE == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                                                            v810 = env;
                                                                                            if (Class.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v811 = NativeSupport.raw(a1, 5, Class.class, 0);
                                                                                            v813 = env;
                                                                                            if (Object.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            NativeSupport.raw(a1, v811, 0, Object.class);
                                                                                            v811[1] = Object.class;
                                                                                            v811[2] = Object.class;
                                                                                            if (Long.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v818 = env;
                                                                                            if (Long.TYPE == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v820 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                            v811[3] = v820;
                                                                                            v811[4] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v823 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v833 = env;
                                                                                            if (Object.class == 0) {
                                                                                                v91 = NativeSupport.raw(a1);
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v834 = NativeSupport.raw(a1, 3, Object.class, 0, v811, v790);
                                                                                            v834[0] = v774;
                                                                                            v834[1] = "\u00e5";
                                                                                            v834[2] = v823;
                                                                                            if (InternalUtil.class == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v1283 = InternalUtil.invokeMethodHandle();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v1283 = InternalUtil.spreadOf();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                                v437 = env;
                                                                                                if (Pl.class == 0) {
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                    // goto LABEL_1185;
                                                                                                }
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            v846 = NewGlobalRef(v1283);
                                                                                            v1283 = sub_46EF4360ED20(a1, 47327, v846);
                                                                                        }
                                                                                        v848 = env;
                                                                                        v849 = NativeSupport.raw(a1, 5, Object.class, 0, v750);
                                                                                        v849[0] = v677;
                                                                                        v849[1] = v336;
                                                                                        v849[2] = v767;
                                                                                        if (Long.class == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            // goto LABEL_1185;
                                                                                            // goto LABEL_1298;
                                                                                        }
                                                                                        if (Long.class == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (Long.valueOf == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        v855 = Long.valueOf();
                                                                                        v849[3] = v855;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        v900 = Long.valueOf();
                                                                                        v849[4] = v900;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (InternalUtil.class == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (InternalUtil.class == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (InternalUtil.invokeSpread == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        v961 = InternalUtil.invokeSpread();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (Boolean.class == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (self.booleanValue == 0) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                                                                                                // goto LABEL_1037;
                                                                                            }
                                                                                            // goto LABEL_1185;
                                                                                            // label LABEL_1298:
                                                                                            NativeSupport.raw(a1);
                                                                                            // goto LABEL_320;
                                                                                        }
                                                                                        v1284 = (int)(v961.booleanValue());
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                                            v437 = env;
                                                                                            if (Pl.class == 0) {
                                                                                                // goto LABEL_1298;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                                // goto LABEL_1185;
                                                                                            }
                                                                                            // goto LABEL_1037;
                                                                                        }
                                                                                        if (((int)v1284) != 0) {
                                                                                            return false;
                                                                                        }
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_1282;
                                                                                        }
                                                                                        // goto LABEL_1282;
                                                                                        if (Long.class == 0) {
                                                                                            // goto LABEL_1282;
                                                                                        }
                                                                                        if (Long.class == 0) {
                                                                                            // goto LABEL_1282;
                                                                                        }
                                                                                        v1054 = env;
                                                                                        if (Long.valueOf == 0) {
                                                                                            v1074 = NativeSupport.raw(a1);
                                                                                            // goto LABEL_1293;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_1282;
                                                                                        }
                                                                                        v1055 = v18 ^ 0x4C2AD4061B5B;
                                                                                        v1055[0] = /*value unresolved*/ null;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_1282;
                                                                                        }
                                                                                        if (v336 != 0) {
                                                                                            v336[0] = /*value unresolved*/ null;
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_1282;
                                                                                            }
                                                                                            if (arg0[1] != 0) {
                                                                                                arg0[1][0] = /*value unresolved*/ null;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1282;
                                                                                                }
                                                                                                if (hA.class == 0) {
                                                                                                    // goto LABEL_1282;
                                                                                                }
                                                                                                if (self.r == 0) {
                                                                                                    // goto LABEL_1282;
                                                                                                }
                                                                                                v1284 = self.r(arg0[1]);
                                                                                                if (((int)v1284) != 0) {
                                                                                                    return false;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_1286;
                                                                                                }
                                                                                                // goto LABEL_1286;
                                                                                                if (v336 != 0) {
                                                                                                    *((v336) + 1)[0] = /*value unresolved*/ null;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_1286;
                                                                                                    }
                                                                                                    if (arg0[1] != 0) {
                                                                                                        arg0[1][0] = /*value unresolved*/ null;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        v1068 = env;
                                                                                                        if (Long.valueOf == 0) {
                                                                                                            v1077 = NativeSupport.raw(a1);
                                                                                                            // goto LABEL_1297;
                                                                                                        }
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        v1069 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v18 ^ 0x433ABB45E4A3[0] = /*value unresolved*/ null;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        if (hA.class == 0) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        if (self.D == 0) {
                                                                                                            // goto LABEL_1286;
                                                                                                        }
                                                                                                        v1284 = self.D(v18 ^ 0x433ABB45E4A3);
                                                                                                        return false;
                                                                                                        // goto LABEL_1286;
                                                                                                    }
                                                                                                }
                                                                                                v1079 = env;
                                                                                                if (NullPointerException.class == 0) {
                                                                                                    v1077 = NativeSupport.raw(a1);
                                                                                                    // label LABEL_1297:
                                                                                                    v437 = env;
                                                                                                    if ((NativeSupport.raw(a1, v1077, Pl.class)) == 0) {
                                                                                                        if ((v1077 instanceof Pl) == 0) {
                                                                                                            // goto LABEL_320;
                                                                                                        }
                                                                                                        // goto LABEL_1459;
                                                                                                    }
                                                                                                    // label LABEL_1455:
                                                                                                    // goto LABEL_1338;
                                                                                                    // goto LABEL_1298;
                                                                                                }
                                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                // label LABEL_1286:
                                                                                                v1077 = NativeSupport.exceptionOccurred();
                                                                                                // goto LABEL_1297;
                                                                                                // goto LABEL_1282;
                                                                                            }
                                                                                        }
                                                                                        v1076 = env;
                                                                                        if (NullPointerException.class == 0) {
                                                                                            v1074 = NativeSupport.raw(a1);
                                                                                            // label LABEL_1293:
                                                                                            v437 = env;
                                                                                            if ((NativeSupport.raw(a1, v1074, Pl.class)) != 0) {
                                                                                                // label LABEL_1295:
                                                                                                // goto LABEL_1084;
                                                                                            }
                                                                                            if ((v1074 instanceof Pl) != 0) {
                                                                                                // label LABEL_1300:
                                                                                                // label LABEL_1301:
                                                                                                if (((int)(NativeSupport.raw(47338, v1283))) != 0) {
                                                                                                    // goto LABEL_1371;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_1448;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_1448;
                                                                                                }
                                                                                                v1085 = Object.lookup();
                                                                                                // goto LABEL_1448;
                                                                                                v1087 = env;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_1445;
                                                                                                }
                                                                                                v1088 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                                v1087 = env;
                                                                                                // label LABEL_1445:
                                                                                                v1124 = NativeSupport.raw(a1);
                                                                                                // goto LABEL_1453;
                                                                                                NativeSupport.raw(a1, v1088, 2, v1091);
                                                                                                if (methodType == 0) {
                                                                                                    // goto LABEL_1448;
                                                                                                }
                                                                                                v1095 = Object.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1448;
                                                                                                }
                                                                                                // goto LABEL_1448;
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_1448;
                                                                                                }
                                                                                                v1097 = env;
                                                                                                if (self.findStatic == 0) {
                                                                                                    v1124 = NativeSupport.raw(a1);
                                                                                                    // label LABEL_1453:
                                                                                                    v96 = env;
                                                                                                    if (Pl.class == 0) {
                                                                                                        // goto LABEL_1460;
                                                                                                    }
                                                                                                    if ((NativeSupport.raw(a1, v1124, Pl.class)) == 0) {
                                                                                                        // goto LABEL_1461;
                                                                                                    }
                                                                                                    // goto LABEL_1455;
                                                                                                }
                                                                                                v1274 = NativeSupport.raw(a1, aBxes);
                                                                                                v1085.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // label LABEL_1448:
                                                                                                    v1124 = NativeSupport.exceptionOccurred();
                                                                                                    // goto LABEL_1453;
                                                                                                }
                                                                                                v1103 = env;
                                                                                                v1104 = NativeSupport.raw(a1, 3, Class.class, 0, v1274, v1095, MethodHandles.Lookup.class);
                                                                                                v1103 = env;
                                                                                                NativeSupport.raw(a1, v1104, 0, Object.class);
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_1329;
                                                                                                }
                                                                                                v1109 = env;
                                                                                                if (Long.TYPE == 0) {
                                                                                                    v1122 = NativeSupport.raw(a1);
                                                                                                    // goto LABEL_1336;
                                                                                                }
                                                                                                v1111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                                v1104[1] = v1111;
                                                                                                v1104[2] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_1329;
                                                                                                }
                                                                                                v1114 = Object.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1329;
                                                                                                }
                                                                                                v1103 = env;
                                                                                                v1116 = NativeSupport.raw(a1, 3, Object.class, 0, v1104);
                                                                                                v1116[0] = v1085;
                                                                                                v1116[1] = "\u00dc";
                                                                                                v1116[2] = v1114;
                                                                                                // label LABEL_1329:
                                                                                                v1122 = NativeSupport.exceptionOccurred();
                                                                                                // label LABEL_1336:
                                                                                                if ((v1122 instanceof Pl) == 0) {
                                                                                                    // goto LABEL_1429;
                                                                                                }
                                                                                                // label LABEL_1338:
                                                                                                if (((int)(NativeSupport.raw(47342, v1283))) != 0) {
                                                                                                    // goto LABEL_1431;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                v1128 = Object.lookup();
                                                                                                // goto LABEL_1451;
                                                                                                v1130 = env;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_1444;
                                                                                                }
                                                                                                v1131 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                                v1130 = env;
                                                                                                // label LABEL_1444:
                                                                                                v1180 = NativeSupport.raw(a1);
                                                                                                // goto LABEL_1457;
                                                                                                NativeSupport.raw(a1, v1131, 2, v1134);
                                                                                                if (methodType == 0) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                v1138 = Object.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                // goto LABEL_1451;
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                v1140 = env;
                                                                                                if (self.findStatic == 0) {
                                                                                                    v1180 = NativeSupport.raw(a1);
                                                                                                    // goto LABEL_1457;
                                                                                                }
                                                                                                v1276 = NativeSupport.raw(a1, aBxes);
                                                                                                v1128.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1451;
                                                                                                }
                                                                                                v1146 = env;
                                                                                                v1147 = NativeSupport.raw(a1, 3, Class.class, 0, v1276, v1138, MethodHandles.Lookup.class);
                                                                                                v1146 = env;
                                                                                                NativeSupport.raw(a1, v1147, 0, Object.class);
                                                                                                if (Long.class == 0) {
                                                                                                    // label LABEL_1366:
                                                                                                    v1165 = NativeSupport.exceptionOccurred();
                                                                                                    // goto LABEL_1386;
                                                                                                }
                                                                                                v1152 = env;
                                                                                                if (Long.TYPE == 0) {
                                                                                                    v1165 = NativeSupport.raw(a1);
                                                                                                    // label LABEL_1386:
                                                                                                    if ((v1165 instanceof Pl) != 0) {
                                                                                                        // goto LABEL_1388;
                                                                                                    }
                                                                                                    // label LABEL_1429:
                                                                                                    v109 = env;
                                                                                                    // goto LABEL_1462;
                                                                                                }
                                                                                                v1154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                                v1147[1] = v1154;
                                                                                                v1147[2] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                v1157 = Object.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                v1146 = env;
                                                                                                v1159 = NativeSupport.raw(a1, 3, Object.class, 0, v1147);
                                                                                                v1159[0] = v1128;
                                                                                                v1159[1] = "\u00dc";
                                                                                                v1159[2] = v1157;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                v1283 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                v1283 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_1366;
                                                                                                }
                                                                                                v1228 = NewGlobalRef(v1283);
                                                                                                v1283 = sub_46EF4360ED20(a1, 47342, v1228);
                                                                                                // label LABEL_1431:
                                                                                                v1130 = env;
                                                                                                v1230 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                                                v1230[0] = v1165;
                                                                                                v1236 = Long.valueOf();
                                                                                                v1230[1] = v1236;
                                                                                                v1237 = Long.valueOf();
                                                                                                v1230[2] = v1237;
                                                                                                v1241 = InternalUtil.invokeSpread();
                                                                                                if (v1241 != 0) {
                                                                                                    Throw();
                                                                                                } else {
                                                                                                    v1245 = env;
                                                                                                    if (NullPointerException.class == 0) {
                                                                                                        v1180 = NativeSupport.raw(a1);
                                                                                                        // label LABEL_1457:
                                                                                                        v96 = env;
                                                                                                        if ((NativeSupport.raw(a1, v1180, Pl.class)) != 0) {
                                                                                                            // label LABEL_1459:
                                                                                                            // label LABEL_1388:
                                                                                                            if (((int)(NativeSupport.raw(47343, v1283))) == 0) {
                                                                                                                v1184 = Object.lookup();
                                                                                                                return false;
                                                                                                                v1186 = new Class[3];
                                                                                                                v1186[0] = MethodHandles.Lookup.class;
                                                                                                                v1186[1] = String.class;
                                                                                                                v1186[2] = MethodType.class;
                                                                                                                v1193 = MethodType.methodType();
                                                                                                                return false;
                                                                                                                v1184.findStatic();
                                                                                                                return false;
                                                                                                                v1198 = new Class[3];
                                                                                                                v1198[0] = Object.class;
                                                                                                                v1198[1] = Long.TYPE;
                                                                                                                v1198[2] = Long.TYPE;
                                                                                                                v1207 = MethodType.methodType();
                                                                                                                v1209 = new Object[3];
                                                                                                                v1209[0] = v1184;
                                                                                                                v1209[1] = "\u00dc";
                                                                                                                v1209[2] = v1207;
                                                                                                                v1283 = InternalUtil.invokeMethodHandle();
                                                                                                                v1283 = InternalUtil.spreadOf();
                                                                                                                v1215 = NewGlobalRef(v1283);
                                                                                                                v1283 = sub_46EF4360ED20(a1, 47343, v1215);
                                                                                                            }
                                                                                                            v1217 = new Object[3];
                                                                                                            v1217[0] = v1180;
                                                                                                            v1222 = Long.valueOf();
                                                                                                            v1217[1] = v1222;
                                                                                                            v1223 = Long.valueOf();
                                                                                                            v1217[2] = v1223;
                                                                                                            v1227 = InternalUtil.invokeSpread();
                                                                                                            if (v1227 == 0) {
                                                                                                                // label LABEL_102:
                                                                                                                return false;
                                                                                                            }
                                                                                                            // goto LABEL_99;
                                                                                                        }
                                                                                                        // label LABEL_1461:
                                                                                                        v109 = env;
                                                                                                        // goto LABEL_1462;
                                                                                                        // label LABEL_1460:
                                                                                                        NativeSupport.raw(a1);
                                                                                                        // goto LABEL_1461;
                                                                                                    }
                                                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                }
                                                                                                // label LABEL_1451:
                                                                                                v1180 = NativeSupport.exceptionOccurred();
                                                                                                // goto LABEL_1457;
                                                                                                // goto LABEL_1444;
                                                                                                v1165 = NativeSupport.raw(a1);
                                                                                                // goto LABEL_1386;
                                                                                                // goto LABEL_1368;
                                                                                                v1166 = NewGlobalRef(v1283);
                                                                                                v1283 = sub_46EF4360ED20(a1, 47338, v1166);
                                                                                                // label LABEL_1371:
                                                                                                v1087 = env;
                                                                                                v1168 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                                                v1168[0] = v1227;
                                                                                                v1174 = Long.valueOf();
                                                                                                v1168[1] = v1174;
                                                                                                v1175 = Long.valueOf();
                                                                                                v1168[2] = v1175;
                                                                                                v1179 = InternalUtil.invokeSpread();
                                                                                                if (v1179 != 0) {
                                                                                                    Throw();
                                                                                                } else {
                                                                                                    v1243 = env;
                                                                                                    if (NullPointerException.class == 0) {
                                                                                                        v1124 = NativeSupport.raw(a1);
                                                                                                        // goto LABEL_1453;
                                                                                                    }
                                                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                }
                                                                                                // goto LABEL_1448;
                                                                                                // goto LABEL_1445;
                                                                                                v1122 = NativeSupport.raw(a1);
                                                                                                // goto LABEL_1336;
                                                                                                // label LABEL_1368:
                                                                                                NativeSupport.exceptionOccurred();
                                                                                                // goto LABEL_1369;
                                                                                            }
                                                                                            // label LABEL_320:
                                                                                            Throw(v1180);
                                                                                            return false;
                                                                                            // goto LABEL_1298;
                                                                                        }
                                                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                        // label LABEL_1282:
                                                                                        v1074 = NativeSupport.exceptionOccurred();
                                                                                        // goto LABEL_1293;
                                                                                        v91 = NativeSupport.raw(a1);
                                                                                        v574 = env;
                                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                            // goto LABEL_1185;
                                                                                        }
                                                                                        // goto LABEL_1033;
                                                                                        // label LABEL_1079:
                                                                                        NativeSupport.raw(a1);
                                                                                        // label LABEL_1369:
                                                                                        // goto LABEL_1461;
                                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                                        v574 = env;
                                                                                        if (Pl.class == 0) {
                                                                                            // goto LABEL_1079;
                                                                                        }
                                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                            // goto LABEL_1185;
                                                                                        }
                                                                                    } else {
                                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                                        v574 = env;
                                                                                        if (Pl.class == 0) {
                                                                                            // goto LABEL_1079;
                                                                                        }
                                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                            // goto LABEL_1185;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v91 = NativeSupport.exceptionOccurred();
                                                                                    v574 = env;
                                                                                    if (Pl.class == 0) {
                                                                                        // goto LABEL_1079;
                                                                                    }
                                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                        // goto LABEL_1185;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v91 = NativeSupport.exceptionOccurred();
                                                                                v574 = env;
                                                                                if (Pl.class == 0) {
                                                                                    // goto LABEL_1079;
                                                                                }
                                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                    // goto LABEL_1185;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v91 = NativeSupport.exceptionOccurred();
                                                                            v574 = env;
                                                                            if (Pl.class == 0) {
                                                                                // goto LABEL_1079;
                                                                            }
                                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                                // goto LABEL_1185;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v91 = NativeSupport.exceptionOccurred();
                                                                        v574 = env;
                                                                        if (Pl.class == 0) {
                                                                            // goto LABEL_1079;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                            // goto LABEL_1185;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v91 = NativeSupport.raw(a1);
                                                                    v574 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_1079;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                        // goto LABEL_1185;
                                                                    }
                                                                }
                                                            } else {
                                                                v91 = NativeSupport.exceptionOccurred();
                                                                v574 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_1079;
                                                                }
                                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                    // goto LABEL_1185;
                                                                }
                                                            }
                                                        } else {
                                                            v91 = NativeSupport.exceptionOccurred();
                                                            v574 = env;
                                                            if (Pl.class == 0) {
                                                                // goto LABEL_1079;
                                                            }
                                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                                // goto LABEL_1185;
                                                            }
                                                        }
                                                    } else {
                                                        v91 = NativeSupport.exceptionOccurred();
                                                        v574 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_1079;
                                                        }
                                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                            // goto LABEL_1185;
                                                        }
                                                    }
                                                } else {
                                                    v91 = NativeSupport.exceptionOccurred();
                                                    v574 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_1079;
                                                    }
                                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                        // goto LABEL_1185;
                                                    }
                                                }
                                            } else {
                                                v91 = NativeSupport.exceptionOccurred();
                                                v574 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_1079;
                                                }
                                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                    // goto LABEL_1185;
                                                }
                                            }
                                        } else {
                                            v91 = NativeSupport.exceptionOccurred();
                                            v574 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_1079;
                                            }
                                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                                // goto LABEL_1185;
                                            }
                                        }
                                    } else {
                                        v91 = NativeSupport.raw(a1);
                                        v574 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_1079;
                                        }
                                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                            // goto LABEL_1185;
                                        }
                                    }
                                } else {
                                    v91 = NativeSupport.exceptionOccurred();
                                    v574 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1079;
                                    }
                                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                        // goto LABEL_1185;
                                    }
                                }
                            } else {
                                v91 = NativeSupport.exceptionOccurred();
                                v574 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1079;
                                }
                                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                    // goto LABEL_1185;
                                }
                            }
                        } else {
                            v91 = NativeSupport.exceptionOccurred();
                            v574 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1079;
                            }
                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                // goto LABEL_1185;
                            }
                        }
                    } else {
                        v91 = NativeSupport.exceptionOccurred();
                        v574 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1079;
                        }
                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                            // goto LABEL_1185;
                        }
                    }
                    // label LABEL_1033:
                    if ((v91 instanceof Pl) == 0) {
                        // goto LABEL_1461;
                    }
                    // goto LABEL_1038;
                    v572 = NativeSupport.exceptionOccurred();
                } else {
                    v572 = NativeSupport.raw(a1);
                }
                v574 = env;
                if ((NativeSupport.raw(a1, v572, Pl.class)) == 0) {
                    v576 = v572 instanceof Pl;
                    // label LABEL_1290:
                    if (v576 == 0) {
                        // goto LABEL_1461;
                    }
                    // label LABEL_1291:
                    // goto LABEL_1039;
                }
                // goto LABEL_505;
                // goto LABEL_1079;
                v91 = NativeSupport.exceptionOccurred();
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1298;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    // goto LABEL_1185;
                }
            } else {
                v91 = NativeSupport.exceptionOccurred();
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1298;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    // goto LABEL_1185;
                }
            }
            // label LABEL_1037:
            if ((v91 instanceof Pl) == 0) {
                // goto LABEL_320;
            }
            // label LABEL_1038:
            // goto LABEL_1039;
        }
        // label LABEL_396:
        v433 = env;
        if (NullPointerException.class == 0) {
            v431 = NativeSupport.raw(a1);
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v431 = NativeSupport.exceptionOccurred();
        // goto LABEL_408;
        // goto LABEL_315;
        // goto LABEL_312;
        // label LABEL_391:
        v347 = NativeSupport.raw(a1);
        // goto LABEL_322;
        // goto LABEL_392;
        // goto LABEL_394;
        // label LABEL_392:
        v350 = NativeSupport.raw(a1);
        // goto LABEL_316;
        // goto LABEL_393;
        // label LABEL_394:
        v350 = NativeSupport.raw(a1);
        // label LABEL_316:
        v93 = env;
        if ((NativeSupport.raw(a1, v350, Pl.class)) == 0) {
            // goto LABEL_320;
        }
        // label LABEL_324:
        if (((int)(NativeSupport.raw(47148, v1283))) == 0) {
            v366 = Object.lookup();
            return false;
            v368 = new Class[3];
            v368[0] = MethodHandles.Lookup.class;
            v368[1] = String.class;
            v368[2] = MethodType.class;
            v375 = MethodType.methodType();
            return false;
            v366.findStatic();
            return false;
            v380 = new Class[3];
            v380[0] = Object.class;
            v380[1] = Long.TYPE;
            v380[2] = Long.TYPE;
            v389 = MethodType.methodType();
            v391 = new Object[3];
            v391[0] = v366;
            v391[1] = "\u00dc";
            v391[2] = v389;
            v1283 = InternalUtil.invokeMethodHandle();
            v1283 = InternalUtil.spreadOf();
            v397 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47148, v397);
        }
        v354 = new Object[3];
        v354[0] = v350;
        v359 = Long.valueOf();
        v354[1] = v359;
        v360 = Long.valueOf();
        v354[2] = v360;
        v364 = InternalUtil.invokeSpread();
        // label LABEL_98:
        if (v364 != 0) {
            // label LABEL_99:
            v109 = env;
            // label LABEL_1462:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_100;
        // label LABEL_319:
        NativeSupport.raw(a1);
        // goto LABEL_320;
        // goto LABEL_80;
        // goto LABEL_84;
        // label LABEL_80:
        v90 = NativeSupport.exceptionOccurred();
        // label LABEL_81:
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_319;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // goto LABEL_320;
        }
        // goto LABEL_88;
        // label LABEL_84:
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_86:
        v96 = env;
        if (Pl.class == 0) {
            // goto LABEL_1460;
        }
        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
            // goto LABEL_1461;
        }
        // label LABEL_88:
        if (((int)(NativeSupport.raw(47139, v1283))) == 0) {
            v113 = Object.lookup();
            return false;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return false;
            v113.findStatic();
            return false;
            v127 = new Class[3];
            v127[0] = Object.class;
            v127[1] = Long.TYPE;
            v127[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v113;
            v138[1] = "\u00dc";
            v138[2] = v136;
            v1283 = InternalUtil.invokeMethodHandle();
            v1283 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v1283);
            v1283 = sub_46EF4360ED20(a1, 47139, v144);
        }
        v98 = new Object[3];
        v98[0] = v94;
        v103 = Long.valueOf();
        v98[1] = v103;
        v104 = Long.valueOf();
        v98[2] = v104;
        v108 = InternalUtil.invokeSpread();
        // goto LABEL_98;
    }

    // native EA: 0x46ef39ab64c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean U(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v29;
            long v33;
            int v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v53;
            long v55;
            long v57;
            long v60;
            long v66;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v115;
            long v117;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            byte v138;
            long v140;
            long v142;
            long v145;
            long v148;
            long v154;
            long v160;
            long v163;
            long v165;
            long v171;
            long v172;
            long v174;
            long v177;
            long v178;
            long v184;
            long v185;
            long v189;
            long v191;
            long v192;
            long v193;
            long v198;
            long v200;
            long v207;
            long v209;
            long v214;
            long v215;
            long v220;
            long v222;
            long v226;
            long v227;
            long v229;
            long v231;
            long v237;
            long v238;
            long v242;
            long v243;
            long v248;
            long v250;
            long v257;
            long v262;
            long v265;
            long v273;
            long v275;
            long v281;
            long v285;
            long v287;
            long v293;
            long v296;
            long v297;
            long v303;
            long v304;
            long v308;
            long v310;
            long v311;
            long v313;
            long v315;
            long v322;
            long v326;
            long v329;
            long v333;
            long v336;
            long v339;
            long v341;
            long v347;
            long v350;
            long v351;
            long v356;
            long v357;
            long v361;
            byte v363;
            long v364;
            long v366;
            long v368;
            long v369;
            long v375;
            long v376;
            long v380;
            long v382;
            long v383;
            long v385;
            long v388;
            long v389;
            long v395;
            long v396;
            long v400;
            long v402;
            long v403;
            long v405;
            byte v407;
            long v410;
            long v411;
            long v414;
            long v418;
            long v420;
            long v425;
            long v426;
            long v431;
            long v433;
            long v437;
            long v438;
            long v440;
            long v443;
            long v447;
            long v449;
            long v454;
            long v455;
            long v460;
            long v462;
            long v466;
            long v467;
            long v469;
            long v471;
            long v472;
            long v478;
            long v482;
            long v485;
            long v487;
            long v489;
            long v490;
            long v492;
            long v495;
            long v496;
            long v502;
            long v503;
            long v507;
            long v509;
            long v510;
            long v512;
            long v514;
            long v517;
            long v521;
            long v523;
            long v528;
            long v529;
            long v534;
            long v536;
            long v540;
            long v541;
            long v544;
            long v545;
            long v551;
            long v552;
            long v556;
            long v558;
            long v559;
            long v561;
            long v563;
            long v566;
            long v570;
            long v572;
            long v577;
            long v578;
            long v583;
            long v585;
            long v589;
            long v590;
            long v593;
            long v594;
            long v600;
            long v601;
            long v605;
            long v607;
            long v608;
            long v610;
            long v612;
            long v615;
            long v619;
            long v621;
            long v626;
            long v627;
            long v632;
            long v634;
            long v638;
            long v639;
            long v642;
            long v644;
            long v651;
            long v656;
            long v659;
            long v667;
            long v669;
            long v676;
            long v678;
            long v680;
            long v686;
            long v689;
            long v691;
            long v697;
            long v699;
            long v704;
            long v710;
            long v713;
            long v719;
            long v724;
            long v726;
            long v729;
            long v734;
            long v738;
            long v740;
            long v746;
            long v748;
            long v754;
            long v757;
            long v758;
            long v764;
            long v765;
            long v770;
            long v771;
            long v773;
            long v775;
            long v776;
            long v782;
            long v784;
            long v788;
            long v792;
            long v794;
            long v797;
            long v799;
            long v805;
            long v807;
            long v809;
            long v815;
            long v824;
            long v831;
            long v834;
            long v836;
            long v842;
            long v845;
            long v851;
            long v852;
            long v856;
            byte v858;
            long v860;
            long v862;
            long v864;
            long v868;
            long v869;
            long v875;
            long v877;
            long v881;
            long v885;
            long v887;
            long v890;
            long v892;
            long v898;
            long v900;
            long v901;
            long v907;
            long v908;
            long v913;
            long v914;
            long v916;
            long v918;
            long v924;
            long v933;
            long v940;
            long v943;
            long v945;
            long v953;
            long v956;
            long v962;
            long v963;
            byte v969;
            long v970;
            long v974;
            long v976;
            long v982;
            long v987;
            long v996;
            long v998;
            long v1004;
            long v1006;
            long v1012;
            long v1013;
            long v1018;
            long v1020;
            long v1021;
            long v1028;
            long v1030;
            long v1035;
            long v1037;
            long v1043;
            long v1046;
            long v1048;
            long v1054;
            long v1057;
            long v1063;
            long v1064;
            long v1068;
            long v1070;
            long v1073;
            long v1075;
            long v1082;
            long v1086;
            long v1095;
            long v1097;
            long v1103;
            long v1105;
            long v1110;
            long v1111;
            long v1117;
            long v1119;
            long v1120;
            long v1125;
            long v1126;
            long v1128;
            long v1130;
            long v1132;
            long v1134;
            long v1140;
            long v1143;
            long v1156;
            long v1157;
            long v1158;
            long v1159;

        if (arg0 == 0) {
            // goto LABEL_196;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_197;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_41;
        }
        if (arg0[1] == 0) {
            // label LABEL_196:
            // label LABEL_197:
            // goto LABEL_198;
        }
        v13 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Pg;
        if (v16 == 0) {
            // label LABEL_41:
            // goto LABEL_197;
        }
        if (((int)(NativeSupport.raw(47171, v1156))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00dc";
            v83[2] = v81;
            v1156 = InternalUtil.invokeMethodHandle();
            v1156 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v1156);
            v1156 = sub_46EF4360ED20(a1, 47171, v89);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = v13 ^ hA.a;
        v29 = Long.valueOf();
        v22[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.intValue();
        if (v35 == 0) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(47172, v1156))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_72;
            }
            if (lookup == 0) {
                // goto LABEL_72;
            }
            v91 = Object.lookup();
            // goto LABEL_72;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v93, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v93, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_72;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            // goto LABEL_72;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_72;
            }
            v101 = env;
            if (self.findStatic == 0) {
                // goto LABEL_232;
            }
            v1117 = NativeSupport.raw(a1, aBxes);
            v91.findStatic();
            // goto LABEL_72;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v105 = NativeSupport.raw(a1, 3, Class.class, 0, v1117, v99);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, v105, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_72;
            }
            v110 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_111;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[1] = v111;
            v105[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_72;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
            v117[0] = v91;
            v117[1] = "\u00e5";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_72;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_72;
            }
            v1156 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_72;
            }
            v1156 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v123 = NewGlobalRef(v1156);
            v1156 = sub_46EF4360ED20(a1, 47172, v123);
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0);
        v38[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_72;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_72;
        }
        v49 = InternalUtil.invokeSpread();
        v51 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_40:
            v53 = NativeSupport.raw(a1);
            // goto LABEL_140;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(47173, v1156))) != 0) {
            // goto LABEL_100;
        }
        if (Object.class == 0) {
            // goto LABEL_72;
        }
        if (lookup == 0) {
            // goto LABEL_72;
        }
        v140 = Object.lookup();
        // goto LABEL_72;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v142 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        // label LABEL_139:
        v53 = NativeSupport.raw(a1);
        // goto LABEL_140;
        NativeSupport.raw(a1, MethodType.methodType, 2, v145);
        if (methodType == 0) {
            // goto LABEL_72;
        }
        v148 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (hA.class == 0) {
            // goto LABEL_72;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_72;
        }
        v101 = env;
        v1119 = NativeSupport.raw(a1, aBxes);
        v1158 = v140.findStatic();
        // goto LABEL_72;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v154 = NativeSupport.raw(a1, 2, Class.class, 0, v1119, v148);
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        v110 = env;
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[0] = v160;
        v154[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_72;
        }
        v163 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v37 = env;
        v165 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
        v165[0] = v140;
        v165[1] = "\u00f8";
        v165[2] = v163;
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_72;
        }
        v1156 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_72;
        }
        v1156 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v171 = NewGlobalRef(v1156);
        v1156 = sub_46EF4360ED20(a1, 47173, v171);
        // label LABEL_100:
        v37 = env;
        v125 = NativeSupport.raw(a1, 2, Object.class, 0, v38);
        v131 = Long.valueOf();
        v125[0] = v131;
        v132 = Long.valueOf();
        v125[1] = v132;
        v136 = InternalUtil.invokeSpread();
        v51 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        v138 = NativeSupport.raw(a1);
        v110 = env;
        if (v138 != 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v49, v136)) == 0) {
            return false;
        }
        // label LABEL_249:
        if (((int)(NativeSupport.raw(47181, v1156))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_264;
            }
            if (lookup == 0) {
                // goto LABEL_264;
            }
            v313 = Object.lookup();
            // goto LABEL_264;
            v296 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v296 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
            v296 = env;
            if (String.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v315, 1, String.class);
            v296 = env;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v315, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_264;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            if (hA.class == 0) {
                // goto LABEL_264;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_264;
            }
            v326 = env;
            if (self.findStatic == 0) {
                v311 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            v1125 = NativeSupport.raw(a1, aBxes);
            v1157 = v313.findStatic();
            // goto LABEL_264;
            v296 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v329 = NativeSupport.raw(a1, 2, Class.class, 0, v1125, v322);
            if (Long.class == 0) {
                // goto LABEL_264;
            }
            v333 = env;
            if (Long.TYPE == 0) {
                v311 = NativeSupport.raw(a1);
                // goto LABEL_290;
            }
            v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v329[0] = v336;
            v329[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_264;
            }
            v339 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            v296 = env;
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            v341 = NativeSupport.raw(a1, 3, Object.class, 0, v329);
            v341[0] = v313;
            v341[1] = "\u00f8";
            v341[2] = v339;
            if (InternalUtil.class == 0) {
                // goto LABEL_264;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_264;
            }
            v1156 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_264;
            }
            v1156 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            v347 = NewGlobalRef(v1156);
            v1156 = sub_46EF4360ED20(a1, 47181, v347);
        }
        v296 = env;
        v297 = NativeSupport.raw(a1, 2, Object.class, 0, v125);
        if (Long.class == 0) {
            // goto LABEL_311;
        }
        if (Long.class == 0) {
            // goto LABEL_311;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_311;
        }
        v303 = Long.valueOf();
        v297[0] = v303;
        v304 = Long.valueOf();
        v297[1] = v304;
        if (InternalUtil.class == 0) {
            // goto LABEL_311;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_311;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_311;
        }
        v308 = InternalUtil.invokeSpread();
        v310 = env;
        if (NativeSupport.hasException()) {
            v311 = NativeSupport.raw(a1);
            // label LABEL_290:
            v229 = env;
            if (Pl.class == 0) {
                // goto LABEL_576;
            }
            if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
                // goto LABEL_577;
            }
            // goto LABEL_314;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (((int)(NativeSupport.raw(47182, v1156))) != 0) {
                // label LABEL_295:
                v350 = env;
                if (Object.class == 0) {
                    v364 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                }
                v351 = NativeSupport.raw(a1, 4, Object.class, 0, v297);
                v351[0] = arg0[0];
                v351[1] = v308;
                v356 = Long.valueOf();
                v351[2] = v356;
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                v357 = Long.valueOf();
                v351[3] = v357;
                if (NativeSupport.hasException()) {
                    // goto LABEL_412;
                }
                v361 = InternalUtil.invokeSpread();
                v363 = v361.booleanValue();
                if ((v35 == 0) || (v363 != 0)) {
                    return false;
                }
                if (((int)(NativeSupport.raw(47186, v1156))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_762;
                    }
                    if (lookup == 0) {
                        // goto LABEL_762;
                    }
                    v773 = Object.lookup();
                    // goto LABEL_762;
                    v775 = env;
                    if (Class.class == 0) {
                        // goto LABEL_774;
                    }
                    v776 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v775 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_774;
                    }
                    NativeSupport.raw(a1, v776, 0, MethodHandles.Lookup.class);
                    v775 = env;
                    if (String.class == 0) {
                        // goto LABEL_774;
                    }
                    NativeSupport.raw(a1, v776, 1, String.class);
                    v775 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_774;
                    }
                    NativeSupport.raw(a1, v776, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_762;
                    }
                    v782 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    // goto LABEL_762;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_762;
                    }
                    v784 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_772;
                    }
                    v1140 = NativeSupport.raw(a1, aBxes);
                    v1157 = v773.findStatic();
                    // goto LABEL_762;
                    v775 = env;
                    if (Class.class == 0) {
                        // goto LABEL_774;
                    }
                    v788 = NativeSupport.raw(a1, 2, Class.class, 0, v1140, v782);
                    if (Long.class == 0) {
                        // goto LABEL_762;
                    }
                    v792 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_773;
                    }
                    v794 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v788[0] = v794;
                    v788[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_762;
                    }
                    v797 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    v775 = env;
                    if (Object.class == 0) {
                        // goto LABEL_774;
                    }
                    v799 = NativeSupport.raw(a1, 3, Object.class, 0, v788);
                    v799[0] = v773;
                    v799[1] = "\u00f8";
                    v799[2] = v797;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_762;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_762;
                    }
                    v1156 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_762;
                    }
                    v1156 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    v805 = NewGlobalRef(v1156);
                    v1156 = sub_46EF4360ED20(a1, 47186, v805);
                }
                v757 = env;
                if (Object.class == 0) {
                    // goto LABEL_767;
                }
                v758 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_768;
                }
                if (Long.class == 0) {
                    // goto LABEL_768;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_768;
                }
                v764 = Long.valueOf();
                v758[0] = v764;
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                v765 = Long.valueOf();
                v758[1] = v765;
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_768;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_768;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_768;
                }
                v1157 = InternalUtil.invokeSpread();
                v770 = env;
                if (NativeSupport.hasException()) {
                    v771 = NativeSupport.raw(a1);
                    // goto LABEL_763;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_762;
                }
                if (((int)(NativeSupport.raw(47188, v1156))) != 0) {
                    // label LABEL_749:
                    v757 = env;
                    v845 = NativeSupport.raw(a1, 4, Object.class, 0, v758);
                    v845[0] = arg0[0];
                    v845[1] = v1157;
                    v851 = Long.valueOf();
                    v845[2] = v851;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    v852 = Long.valueOf();
                    v845[3] = v852;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    v856 = InternalUtil.invokeSpread();
                    v858 = v856.booleanValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_762;
                    }
                    if (v858 != 0) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(47196, v1156))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_845;
                        }
                        if (lookup == 0) {
                            // goto LABEL_845;
                        }
                        v1157 = Object.lookup();
                        // goto LABEL_845;
                        v868 = env;
                        if (Class.class == 0) {
                            // goto LABEL_848;
                        }
                        v869 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v868 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_848;
                        }
                        NativeSupport.raw(a1, v869, 0, MethodHandles.Lookup.class);
                        v868 = env;
                        if (String.class == 0) {
                            // goto LABEL_848;
                        }
                        NativeSupport.raw(a1, v869, 1, String.class);
                        v868 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_848;
                        }
                        NativeSupport.raw(a1, v869, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_845;
                        }
                        v875 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_845;
                        }
                        // goto LABEL_845;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_845;
                        }
                        v877 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_846;
                        }
                        v1143 = NativeSupport.raw(a1, aBxes);
                        v1157 = v1157.findStatic();
                        // goto LABEL_845;
                        v868 = env;
                        if (Class.class == 0) {
                            // goto LABEL_848;
                        }
                        v881 = NativeSupport.raw(a1, 2, Class.class, 0, v1143, v875);
                        if (Long.class == 0) {
                            // goto LABEL_845;
                        }
                        v885 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_847;
                        }
                        v887 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v881[0] = v887;
                        v881[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_845;
                        }
                        v890 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_845;
                        }
                        v868 = env;
                        if (Object.class == 0) {
                            // label LABEL_848:
                            v914 = NativeSupport.raw(a1);
                            // label LABEL_849:
                            v860 = env;
                            if ((NativeSupport.raw(a1, v914, Pl.class)) != 0) {
                                // goto LABEL_509;
                            }
                            if ((v914 instanceof Pl) != 0) {
                                // goto LABEL_547;
                            }
                            // goto LABEL_422;
                            // goto LABEL_853;
                        }
                        v892 = NativeSupport.raw(a1, 3, Object.class, 0, v881);
                        v892[0] = v1157;
                        v892[1] = "\u00f8";
                        v892[2] = v890;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_845;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_845;
                        }
                        v1156 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_845;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_845;
                        }
                        v1156 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_845;
                        }
                        v898 = NewGlobalRef(v1156);
                        v1156 = sub_46EF4360ED20(a1, 47196, v898);
                    }
                    v900 = env;
                    if (Object.class == 0) {
                        // goto LABEL_869;
                    }
                    v901 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_868;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_868;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_868;
                    }
                    v907 = Long.valueOf();
                    v901[0] = v907;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    v908 = Long.valueOf();
                    v901[1] = v908;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_868;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_868;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_868;
                    }
                    v1157 = InternalUtil.invokeSpread();
                    v913 = env;
                    if (NativeSupport.hasException()) {
                        v914 = NativeSupport.raw(a1);
                        // goto LABEL_849;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_845;
                    }
                    if (((int)(NativeSupport.raw(47198, v1156))) != 0) {
                        // label LABEL_855:
                        v900 = env;
                        v956 = NativeSupport.raw(a1, 4, Object.class, 0, v901);
                        v956[0] = arg0[0];
                        v956[1] = v1157;
                        if (Long.class == 0) {
                            // goto LABEL_868;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_868;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_868;
                        }
                        v962 = Long.valueOf();
                        v956[2] = v962;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_868;
                        }
                        v963 = Long.valueOf();
                        v956[3] = v963;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_868;
                        }
                        // label LABEL_868:
                        v970 = NativeSupport.exceptionOccurred();
                        // goto LABEL_870;
                        if (v969 != 0) {
                            return false;
                        }
                        if (((int)(NativeSupport.raw(47202, v1156))) == 0) {
                            v974 = Object.lookup();
                            return false;
                            v976 = new Class[3];
                            v976[0] = MethodHandles.Lookup.class;
                            v976[1] = String.class;
                            v976[2] = MethodType.class;
                            v982 = MethodType.methodType();
                            return false;
                            v1157 = v974.findStatic();
                            return false;
                            v987 = new Class[3];
                            v987[0] = Object.class;
                            v987[1] = Long.TYPE;
                            v987[2] = Long.TYPE;
                            v996 = MethodType.methodType();
                            v998 = new Object[3];
                            v998[0] = v974;
                            v998[1] = "\u00e5";
                            v998[2] = v996;
                            v1156 = InternalUtil.invokeMethodHandle();
                            v1156 = InternalUtil.spreadOf();
                            v1004 = NewGlobalRef(v1156);
                            v1156 = sub_46EF4360ED20(a1, 47202, v1004);
                        }
                        v1006 = new Object[3];
                        v1006[0] = arg0[0];
                        v1012 = Long.valueOf();
                        v1006[1] = v1012;
                        v1013 = Long.valueOf();
                        v1006[2] = v1013;
                        v1157 = InternalUtil.invokeSpread();
                        return false;
                        if (((int)(NativeSupport.raw(47204, v1156))) != 0) {
                            // label LABEL_946:
                            v1020 = env;
                            v1057 = NativeSupport.raw(a1, 3, Object.class, 0, v1006);
                            v1057[0] = v1157;
                            v1063 = Long.valueOf();
                            v1057[1] = v1063;
                            v1064 = Long.valueOf();
                            v1057[2] = v1064;
                            v1068 = InternalUtil.invokeSpread();
                            v1068.booleanValue();
                            return false;
                            // goto LABEL_959;
                            // label LABEL_962:
                            v1070 = NativeSupport.raw(a1);
                            // goto LABEL_963;
                        }
                        v1018 = Object.lookup();
                        v1020 = env;
                        if (Class.class == 0) {
                            // goto LABEL_962;
                        }
                        v1021 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v1020 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_962;
                        }
                        NativeSupport.raw(a1, v1021, 0, MethodHandles.Lookup.class);
                        v1020 = env;
                        if (String.class == 0) {
                            // goto LABEL_962;
                        }
                        NativeSupport.raw(a1, v1021, 1, String.class);
                        v1020 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_962;
                        }
                        NativeSupport.raw(a1, v1021, 2, MethodType.class);
                        v1028 = MethodType.methodType();
                        v1030 = env;
                        if (self.findStatic == 0) {
                            v1070 = NativeSupport.raw(a1);
                            // goto LABEL_963;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v1158 = v1018.findStatic();
                        v1035 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_961;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v1020 = env;
                        if (Class.class == 0) {
                            // goto LABEL_962;
                        }
                        v1037 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v1020 = env;
                        if (Object.class == 0) {
                            // goto LABEL_962;
                        }
                        NativeSupport.raw(a1, v1037, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_959;
                        }
                        v1035 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_961:
                            v1070 = NativeSupport.raw(a1);
                            // goto LABEL_963;
                        }
                        v1043 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v1037[1] = v1043;
                        v1037[2] = Long.TYPE;
                        v1046 = MethodType.methodType();
                        v1020 = env;
                        if (Object.class == 0) {
                            // goto LABEL_962;
                        }
                        v1048 = NativeSupport.raw(a1, 3, Object.class, 0, v1037, v1028);
                        v1048[0] = v1018;
                        v1048[1] = "\u00e5";
                        v1048[2] = v1046;
                        v1156 = InternalUtil.invokeMethodHandle();
                        v1156 = InternalUtil.spreadOf();
                        v1054 = NewGlobalRef(v1156);
                        v1156 = sub_46EF4360ED20(a1, 47204, v1054);
                        // goto LABEL_946;
                        // label LABEL_959:
                        v1070 = NativeSupport.exceptionOccurred();
                        // label LABEL_963:
                        v366 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1006;
                        }
                        if ((NativeSupport.raw(a1, v1070, Pl.class)) == 0) {
                            // goto LABEL_1007;
                        }
                        if (((int)(NativeSupport.raw(47206, v1156))) == 0) {
                            v1073 = Object.lookup();
                            return false;
                            v1075 = new Class[3];
                            v1075[0] = MethodHandles.Lookup.class;
                            v1075[1] = String.class;
                            v1075[2] = MethodType.class;
                            v1082 = MethodType.methodType();
                            return false;
                            v1158 = v1073.findStatic();
                            return false;
                            v1086 = new Class[3];
                            v1086[0] = Object.class;
                            v1086[1] = Long.TYPE;
                            v1086[2] = Long.TYPE;
                            v1095 = MethodType.methodType();
                            v1097 = new Object[3];
                            v1097[0] = v1073;
                            v1097[1] = "\u00dc";
                            v1097[2] = v1095;
                            v1156 = InternalUtil.invokeMethodHandle();
                            v1156 = InternalUtil.spreadOf();
                            v1103 = NewGlobalRef(v1156);
                            v1156 = sub_46EF4360ED20(a1, 47206, v1103);
                        }
                        v1105 = new Object[3];
                        v1105[0] = v1070;
                        v1110 = Long.valueOf();
                        v1105[1] = v1110;
                        v1111 = Long.valueOf();
                        v1105[2] = v1111;
                        v490 = InternalUtil.invokeSpread();
                        if (v490 == 0) {
                            // label LABEL_198:
                            return false;
                        }
                        // goto LABEL_427;
                        // label LABEL_869:
                        v970 = NativeSupport.raw(a1);
                        // label LABEL_870:
                        v864 = env;
                        if ((NativeSupport.raw(a1, v970, Pl.class)) != 0) {
                            // goto LABEL_509;
                        }
                        if ((v970 instanceof Pl) != 0) {
                            // goto LABEL_547;
                        }
                        // goto LABEL_1007;
                        // goto LABEL_874;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_845;
                    }
                    if (lookup == 0) {
                        // goto LABEL_845;
                    }
                    v916 = Object.lookup();
                    // goto LABEL_845;
                    v868 = env;
                    if (Class.class == 0) {
                        // goto LABEL_848;
                    }
                    v918 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v868 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_848;
                    }
                    NativeSupport.raw(a1, v918, 0, MethodHandles.Lookup.class);
                    v868 = env;
                    if (String.class == 0) {
                        // goto LABEL_848;
                    }
                    NativeSupport.raw(a1, v918, 1, String.class);
                    v868 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_848;
                    }
                    NativeSupport.raw(a1, v918, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_845;
                    }
                    v924 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    // goto LABEL_845;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_845;
                    }
                    v877 = env;
                    NativeSupport.raw(a1, aBxes);
                    v1158 = v916.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_845;
                    }
                    v885 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_847;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v868 = env;
                    v933 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v868 = env;
                    NativeSupport.raw(a1, v933, 0, Object.class);
                    v933[1] = Object.class;
                    v885 = env;
                    v940 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v933[2] = v940;
                    v933[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_845;
                    }
                    v943 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    v868 = env;
                    v945 = NativeSupport.raw(a1, 3, Object.class, 0, v933, v924);
                    v945[0] = v916;
                    v945[1] = "\u00e5";
                    v945[2] = v943;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_845;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_845;
                    }
                    v1156 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_845;
                    }
                    v1156 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_845;
                    }
                    v953 = NewGlobalRef(v1156);
                    v1156 = sub_46EF4360ED20(a1, 47198, v953);
                    // goto LABEL_855;
                    // goto LABEL_848;
                    // label LABEL_847:
                    v914 = NativeSupport.raw(a1);
                    // goto LABEL_849;
                    // label LABEL_845:
                    v914 = NativeSupport.exceptionOccurred();
                    // goto LABEL_849;
                    // goto LABEL_848;
                    // label LABEL_846:
                    v914 = NativeSupport.raw(a1);
                    // goto LABEL_849;
                    // goto LABEL_768;
                    // label LABEL_762:
                    v771 = NativeSupport.exceptionOccurred();
                    // goto LABEL_763;
                    // label LABEL_768:
                    v862 = NativeSupport.exceptionOccurred();
                    // label LABEL_769:
                    v864 = env;
                    if ((NativeSupport.raw(a1, v862, Pl.class)) == 0) {
                        v699 = env;
                        // goto LABEL_624;
                    }
                    // goto LABEL_332;
                    // label LABEL_874:
                    NativeSupport.raw(a1);
                    // goto LABEL_1007;
                    // label LABEL_767:
                    v862 = NativeSupport.raw(a1);
                    // goto LABEL_769;
                }
                if (Object.class == 0) {
                    // goto LABEL_762;
                }
                if (lookup == 0) {
                    // goto LABEL_762;
                }
                v807 = Object.lookup();
                // goto LABEL_762;
                v775 = env;
                if (Class.class == 0) {
                    // goto LABEL_774;
                }
                v809 = NativeSupport.raw(a1, 3, Class.class, 0);
                v775 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_774;
                }
                NativeSupport.raw(a1, v809, 0, MethodHandles.Lookup.class);
                v775 = env;
                if (String.class == 0) {
                    // goto LABEL_774;
                }
                NativeSupport.raw(a1, v809, 1, String.class);
                v775 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_774;
                }
                NativeSupport.raw(a1, v809, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_762;
                }
                v815 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                // goto LABEL_762;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_762;
                }
                v784 = env;
                NativeSupport.raw(a1, aBxes);
                v1158 = v807.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_762;
                }
                v792 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_773;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v775 = env;
                v824 = NativeSupport.raw(a1, 4, Class.class, 0);
                v775 = env;
                NativeSupport.raw(a1, v824, 0, Object.class);
                v824[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_762;
                }
                v792 = env;
                v831 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v824[2] = v831;
                v824[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_762;
                }
                v834 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                v775 = env;
                v836 = NativeSupport.raw(a1, 3, Object.class, 0, v824, v815);
                v836[0] = v807;
                v836[1] = "\u00e5";
                v836[2] = v834;
                if (InternalUtil.class == 0) {
                    // goto LABEL_762;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_762;
                }
                v1156 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_762;
                }
                v1156 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_762;
                }
                v842 = NewGlobalRef(v1156);
                v1156 = sub_46EF4360ED20(a1, 47188, v842);
                // goto LABEL_749;
                // goto LABEL_774;
                // label LABEL_773:
                v771 = NativeSupport.raw(a1);
                // goto LABEL_763;
                // label LABEL_774:
                v771 = NativeSupport.raw(a1);
                // label LABEL_763:
                v860 = env;
                if ((NativeSupport.raw(a1, v771, Pl.class)) != 0) {
                    // goto LABEL_332;
                }
                if ((v771 instanceof Pl) != 0) {
                    // goto LABEL_433;
                }
                // goto LABEL_422;
                // label LABEL_853:
                NativeSupport.raw(a1);
                // goto LABEL_422;
                // label LABEL_772:
                v771 = NativeSupport.raw(a1);
                // goto LABEL_763;
                // goto LABEL_412;
                // goto LABEL_311;
                // label LABEL_412:
                v485 = NativeSupport.exceptionOccurred();
                // goto LABEL_413;
                // label LABEL_311:
                v364 = NativeSupport.exceptionOccurred();
                // label LABEL_312:
                v366 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1006;
                }
                if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
                    // goto LABEL_1007;
                }
                // goto LABEL_314;
            }
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v469 = Object.lookup();
            // goto LABEL_412;
            v471 = env;
            if (Class.class == 0) {
                // goto LABEL_666;
            }
            v472 = NativeSupport.raw(a1, 3, Class.class, 0);
            v471 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_666;
            }
            NativeSupport.raw(a1, v472, 0, MethodHandles.Lookup.class);
            v471 = env;
            if (String.class == 0) {
                // goto LABEL_666;
            }
            NativeSupport.raw(a1, v472, 1, String.class);
            v471 = env;
            if (MethodType.class == 0) {
                // goto LABEL_666;
            }
            NativeSupport.raw(a1, v472, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v478 = MethodType.methodType();
            if (hA.class == 0) {
                // goto LABEL_412;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v482 = env;
            if (self.findStatic == 0) {
                v485 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, aBxes);
            v1158 = v469.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (Boolean.class == 0) {
                // goto LABEL_412;
            }
            v724 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_678;
            }
            v1159 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v471 = env;
            v726 = NativeSupport.raw(a1, 4, Class.class, 0);
            v471 = env;
            NativeSupport.raw(a1, v726, 0, Object.class);
            v729 = env;
            NativeSupport.raw(a1, v726, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v724 = env;
            v734 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v726[2] = v734;
            v726[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v738 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v471 = env;
            v740 = NativeSupport.raw(a1, 3, Object.class, 0, v726, v478);
            v740[0] = v469;
            v740[1] = "\u00e5";
            v740[2] = v738;
            if (InternalUtil.class == 0) {
                // goto LABEL_412;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v1156 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v1156 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v746 = NewGlobalRef(v1156);
            v1156 = sub_46EF4360ED20(a1, 47182, v746);
            // goto LABEL_295;
            // goto LABEL_666;
            // label LABEL_678:
            v485 = NativeSupport.raw(a1);
            // label LABEL_413:
            v487 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v485, Pl.class)) != 0) {
                    // label LABEL_314:
                    if (((int)(NativeSupport.raw(47184, v1156))) != 0) {
                        // label LABEL_315:
                        v368 = env;
                        v369 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v369[0] = v485;
                        v375 = Long.valueOf();
                        v369[1] = v375;
                        v376 = Long.valueOf();
                        v369[2] = v376;
                        v380 = InternalUtil.invokeSpread();
                        v382 = env;
                        if (NativeSupport.hasException()) {
                            v383 = NativeSupport.raw(a1);
                            // label LABEL_330:
                            v366 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1006;
                            }
                            if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                                // goto LABEL_1007;
                            }
                            // goto LABEL_332;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v380 != 0) {
                                Throw(v380);
                            } else {
                                v489 = env;
                                if (NullPointerException.class == 0) {
                                    v383 = NativeSupport.raw(a1);
                                    // goto LABEL_330;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_329:
                        v383 = NativeSupport.exceptionOccurred();
                        // goto LABEL_330;
                        v172 = NativeSupport.raw(a1);
                        v229 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_576;
                        }
                        if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
                            // goto LABEL_577;
                        }
                        // label LABEL_332:
                        if (((int)(NativeSupport.raw(47190, v1156))) != 0) {
                            // goto LABEL_333;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_430;
                        }
                        if (lookup == 0) {
                            // goto LABEL_430;
                        }
                        v405 = Object.lookup();
                        // goto LABEL_430;
                        v388 = env;
                        if (Class.class == 0) {
                            // goto LABEL_393;
                        }
                        v440 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v388 = env;
                        // label LABEL_393:
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_431;
                        NativeSupport.raw(a1, v440, 2, v443);
                        if (methodType == 0) {
                            // goto LABEL_430;
                        }
                        v447 = Object.methodType();
                        // goto LABEL_430;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_430;
                        }
                        v449 = env;
                        if (self.findStatic == 0) {
                            v403 = NativeSupport.raw(a1);
                            // goto LABEL_431;
                        }
                        v1128 = NativeSupport.raw(a1, aBxes);
                        v405.findStatic();
                        if (Pl.class == 0) {
                            // goto LABEL_582;
                        }
                        v454 = env;
                        v455 = NativeSupport.raw(a1, 3, Class.class, 0, v1128, v447);
                        v454 = env;
                        NativeSupport.raw(a1, v455, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_392;
                        }
                        v460 = env;
                        if (Long.TYPE == 0) {
                            v467 = NativeSupport.raw(a1);
                            // goto LABEL_623;
                        }
                        v462 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v455[1] = v462;
                        v455[2] = Long.TYPE;
                        // label LABEL_392:
                        // label LABEL_623:
                        v699 = env;
                        // label LABEL_624:
                        v407 = NativeSupport.raw(a1, v467, Pl.class);
                        // label LABEL_349:
                        if (v407 != 0) {
                            // goto LABEL_433;
                        }
                        // label LABEL_1007:
                        v243 = env;
                        // goto LABEL_578;
                        v454 = env;
                        v691 = NativeSupport.raw(a1, 3, Object.class, 0, v455);
                        v691[0] = v405;
                        v691[1] = "\u00dc";
                        v691[2] = v466;
                        v1156 = InternalUtil.invokeMethodHandle();
                        v1156 = InternalUtil.spreadOf();
                        v697 = NewGlobalRef(v1156);
                        v1156 = sub_46EF4360ED20(a1, 47190, v697);
                        // label LABEL_333:
                        v388 = env;
                        v389 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v389[0] = v467;
                        v395 = Long.valueOf();
                        v389[1] = v395;
                        v396 = Long.valueOf();
                        v389[2] = v396;
                        v400 = InternalUtil.invokeSpread();
                        v402 = env;
                        if (NativeSupport.hasException()) {
                            v403 = NativeSupport.raw(a1);
                            // label LABEL_431:
                            v229 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_576;
                            }
                            if ((NativeSupport.raw(a1, v403, Pl.class)) == 0) {
                                // goto LABEL_577;
                            }
                            // label LABEL_433:
                            if (((int)(NativeSupport.raw(47192, v1156))) != 0) {
                                // goto LABEL_434;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_448;
                            }
                            if (lookup == 0) {
                                // goto LABEL_448;
                            }
                            v512 = Object.lookup();
                            // goto LABEL_448;
                            v495 = env;
                            if (Class.class == 0) {
                                // goto LABEL_468;
                            }
                            v514 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v495 = env;
                            // label LABEL_468:
                            v510 = NativeSupport.raw(a1);
                            // goto LABEL_469;
                            NativeSupport.raw(a1, v514, 2, v517);
                            if (methodType == 0) {
                                // goto LABEL_448;
                            }
                            v521 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_448;
                            }
                            // goto LABEL_448;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_448;
                            }
                            v523 = env;
                            if (self.findStatic == 0) {
                                v510 = NativeSupport.raw(a1);
                                // goto LABEL_469;
                            }
                            v1130 = NativeSupport.raw(a1, aBxes);
                            v512.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_448;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_582;
                            }
                            v528 = env;
                            v529 = NativeSupport.raw(a1, 3, Class.class, 0, v1130, v521);
                            v528 = env;
                            NativeSupport.raw(a1, v529, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_467:
                                v541 = NativeSupport.exceptionOccurred();
                                // goto LABEL_635;
                            }
                            v534 = env;
                            if (Long.TYPE == 0) {
                                v541 = NativeSupport.raw(a1);
                                // goto LABEL_635;
                            }
                            v536 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v529[1] = v536;
                            v529[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_467;
                            }
                            v540 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_467;
                            }
                            v528 = env;
                            v704 = NativeSupport.raw(a1, 3, Object.class, 0, v529);
                            v704[0] = v512;
                            v704[1] = "\u00dc";
                            v704[2] = v540;
                            v1156 = InternalUtil.invokeMethodHandle();
                            v1156 = InternalUtil.spreadOf();
                            v710 = NewGlobalRef(v1156);
                            v1156 = sub_46EF4360ED20(a1, 47192, v710);
                            // label LABEL_434:
                            v495 = env;
                            v496 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v496[0] = v403;
                            v502 = Long.valueOf();
                            v496[1] = v502;
                            v503 = Long.valueOf();
                            v496[2] = v503;
                            v507 = InternalUtil.invokeSpread();
                            v509 = env;
                            if (NativeSupport.hasException()) {
                                v510 = NativeSupport.raw(a1);
                                // label LABEL_469:
                                v229 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_576;
                                }
                                if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                                    // goto LABEL_577;
                                }
                                // label LABEL_471:
                                if (((int)(NativeSupport.raw(47194, v1156))) != 0) {
                                    // goto LABEL_472;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_486;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_486;
                                }
                                v561 = Object.lookup();
                                // goto LABEL_486;
                                v544 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_506;
                                }
                                v563 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v544 = env;
                                // label LABEL_506:
                                v559 = NativeSupport.raw(a1);
                                // goto LABEL_507;
                                NativeSupport.raw(a1, v563, 2, v566);
                                if (methodType == 0) {
                                    // goto LABEL_486;
                                }
                                v570 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_486;
                                }
                                // goto LABEL_486;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_486;
                                }
                                v572 = env;
                                if (self.findStatic == 0) {
                                    v559 = NativeSupport.raw(a1);
                                    // goto LABEL_507;
                                }
                                v1132 = NativeSupport.raw(a1, aBxes);
                                v561.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_486;
                                }
                                if (Pl.class == 0) {
                                    // goto LABEL_582;
                                }
                                v577 = env;
                                v578 = NativeSupport.raw(a1, 3, Class.class, 0, v1132, v570);
                                v577 = env;
                                NativeSupport.raw(a1, v578, 0, Object.class);
                                if (Long.class == 0) {
                                    // label LABEL_505:
                                    v590 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_648;
                                }
                                v583 = env;
                                if (Long.TYPE == 0) {
                                    v590 = NativeSupport.raw(a1);
                                    // goto LABEL_648;
                                }
                                v585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v578[1] = v585;
                                v578[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_505;
                                }
                                v589 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_505;
                                }
                                v577 = env;
                                v713 = NativeSupport.raw(a1, 3, Object.class, 0, v578);
                                v713[0] = v561;
                                v713[1] = "\u00dc";
                                v713[2] = v589;
                                v1156 = InternalUtil.invokeMethodHandle();
                                v1156 = InternalUtil.spreadOf();
                                v719 = NewGlobalRef(v1156);
                                v1156 = sub_46EF4360ED20(a1, 47194, v719);
                                // label LABEL_472:
                                v544 = env;
                                v545 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v545[0] = v510;
                                v551 = Long.valueOf();
                                v545[1] = v551;
                                v552 = Long.valueOf();
                                v545[2] = v552;
                                v556 = InternalUtil.invokeSpread();
                                v558 = env;
                                if (NativeSupport.hasException()) {
                                    v559 = NativeSupport.raw(a1);
                                    // label LABEL_507:
                                    v229 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_576;
                                    }
                                    if ((NativeSupport.raw(a1, v559, Pl.class)) == 0) {
                                        // goto LABEL_577;
                                    }
                                    // label LABEL_509:
                                    if (((int)(NativeSupport.raw(47199, v1156))) != 0) {
                                        // goto LABEL_510;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_524;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_524;
                                    }
                                    v610 = Object.lookup();
                                    // goto LABEL_524;
                                    v593 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_544;
                                    }
                                    v612 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v593 = env;
                                    // label LABEL_544:
                                    v608 = NativeSupport.raw(a1);
                                    // goto LABEL_545;
                                    NativeSupport.raw(a1, v612, 2, v615);
                                    if (methodType == 0) {
                                        // goto LABEL_524;
                                    }
                                    v619 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_524;
                                    }
                                    // goto LABEL_524;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_524;
                                    }
                                    v621 = env;
                                    if (self.findStatic == 0) {
                                        v608 = NativeSupport.raw(a1);
                                        // goto LABEL_545;
                                    }
                                    v1134 = NativeSupport.raw(a1, aBxes);
                                    v610.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_524;
                                    }
                                    if (Pl.class == 0) {
                                        // goto LABEL_582;
                                    }
                                    v626 = env;
                                    v627 = NativeSupport.raw(a1, 3, Class.class, 0, v1134, v619);
                                    v626 = env;
                                    NativeSupport.raw(a1, v627, 0, Object.class);
                                    if (Long.class == 0) {
                                        // label LABEL_543:
                                        v639 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_675;
                                    }
                                    v632 = env;
                                    if (Long.TYPE == 0) {
                                        v639 = NativeSupport.raw(a1);
                                        // goto LABEL_675;
                                    }
                                    v634 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v627[1] = v634;
                                    v627[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_543;
                                    }
                                    v638 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_543;
                                    }
                                    v626 = env;
                                    v748 = NativeSupport.raw(a1, 3, Object.class, 0, v627);
                                    v748[0] = v610;
                                    v748[1] = "\u00dc";
                                    v748[2] = v638;
                                    v1156 = InternalUtil.invokeMethodHandle();
                                    v1156 = InternalUtil.spreadOf();
                                    v754 = NewGlobalRef(v1156);
                                    v1156 = sub_46EF4360ED20(a1, 47199, v754);
                                    // label LABEL_510:
                                    v593 = env;
                                    v594 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v594[0] = v559;
                                    v600 = Long.valueOf();
                                    v594[1] = v600;
                                    v601 = Long.valueOf();
                                    v594[2] = v601;
                                    v605 = InternalUtil.invokeSpread();
                                    v607 = env;
                                    if (NativeSupport.hasException()) {
                                        v608 = NativeSupport.raw(a1);
                                        // label LABEL_545:
                                        v229 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_576;
                                        }
                                        if ((NativeSupport.raw(a1, v608, Pl.class)) == 0) {
                                            // goto LABEL_577;
                                        }
                                        // label LABEL_547:
                                        if (((int)(NativeSupport.raw(47201, v1156))) != 0) {
                                            // goto LABEL_185;
                                        }
                                        v642 = Object.lookup();
                                        return false;
                                        v644 = new Class[3];
                                        v644[0] = MethodHandles.Lookup.class;
                                        v644[1] = String.class;
                                        v644[2] = MethodType.class;
                                        v651 = MethodType.methodType();
                                        return false;
                                        v642.findStatic();
                                        return false;
                                        v656 = new Class[3];
                                        v659 = env;
                                        NativeSupport.raw(a1, v656, 0, Object.class);
                                        v656[1] = Long.TYPE;
                                        v656[2] = Long.TYPE;
                                        v667 = MethodType.methodType();
                                        v669 = new Object[3];
                                        v669[0] = v642;
                                        v669[1] = "\u00dc";
                                        v669[2] = v667;
                                        v1156 = InternalUtil.invokeMethodHandle();
                                        v1156 = InternalUtil.spreadOf();
                                        v281 = NewGlobalRef(v1156);
                                        // goto LABEL_228;
                                    }
                                    if ((NativeSupport.raw(a1)) == 0) {
                                        if (v605 != 0) {
                                            Throw(v605);
                                        } else {
                                            v689 = env;
                                            if (NullPointerException.class == 0) {
                                                v608 = NativeSupport.raw(a1);
                                                // goto LABEL_545;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        }
                                    }
                                    // label LABEL_524:
                                    v608 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_545;
                                    // goto LABEL_544;
                                    // goto LABEL_543;
                                    v639 = NativeSupport.raw(a1);
                                    // label LABEL_675:
                                    if ((v639 instanceof v656) == 0) {
                                        // goto LABEL_577;
                                    }
                                    // goto LABEL_547;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v556 != 0) {
                                        Throw(v556);
                                    } else {
                                        v678 = env;
                                        if (NullPointerException.class == 0) {
                                            v559 = NativeSupport.raw(a1);
                                            // goto LABEL_507;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                }
                                // label LABEL_486:
                                v559 = NativeSupport.exceptionOccurred();
                                // goto LABEL_507;
                                // goto LABEL_506;
                                // goto LABEL_505;
                                v590 = NativeSupport.raw(a1);
                                // label LABEL_648:
                                if ((v590 instanceof v656) == 0) {
                                    // goto LABEL_577;
                                }
                                // goto LABEL_509;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v507 != 0) {
                                    Throw(v507);
                                } else {
                                    v676 = env;
                                    if (NullPointerException.class == 0) {
                                        v510 = NativeSupport.raw(a1);
                                        // goto LABEL_469;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_448:
                            v510 = NativeSupport.exceptionOccurred();
                            // goto LABEL_469;
                            // goto LABEL_468;
                            // goto LABEL_467;
                            v541 = NativeSupport.raw(a1);
                            // label LABEL_635:
                            if ((v541 instanceof v656) == 0) {
                                // goto LABEL_577;
                            }
                            // goto LABEL_471;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v400 != 0) {
                                Throw(v400);
                            } else {
                                v492 = env;
                                if (NullPointerException.class == 0) {
                                    v403 = NativeSupport.raw(a1);
                                    // goto LABEL_431;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_430:
                        v403 = NativeSupport.exceptionOccurred();
                        // goto LABEL_431;
                        // goto LABEL_393;
                        // goto LABEL_392;
                        v467 = NativeSupport.raw(a1);
                        // goto LABEL_623;
                        v172 = NativeSupport.exceptionOccurred();
                        v366 = env;
                        v407 = NativeSupport.raw(a1, v172, Pl.class);
                        // goto LABEL_349;
                        // label LABEL_1006:
                        NativeSupport.raw(a1);
                        // goto LABEL_1007;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_329;
                    }
                    if (lookup == 0) {
                        // goto LABEL_329;
                    }
                    v385 = Object.lookup();
                    // goto LABEL_329;
                    v410 = env;
                    if (Class.class == 0) {
                        // goto LABEL_373;
                    }
                    v411 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v410 = env;
                    // label LABEL_373:
                    v383 = NativeSupport.raw(a1);
                    // goto LABEL_330;
                    NativeSupport.raw(a1, v411, 2, v414);
                    if (methodType == 0) {
                        // goto LABEL_329;
                    }
                    v418 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    // goto LABEL_329;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_329;
                    }
                    v420 = env;
                    if (self.findStatic == 0) {
                        v383 = NativeSupport.raw(a1);
                        // goto LABEL_330;
                    }
                    v1126 = NativeSupport.raw(a1, aBxes);
                    v385.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    v425 = env;
                    v426 = NativeSupport.raw(a1, 3, Class.class, 0, v1126, v418);
                    v425 = env;
                    NativeSupport.raw(a1, v426, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_372:
                        v438 = NativeSupport.exceptionOccurred();
                        // goto LABEL_609;
                    }
                    v431 = env;
                    if (Long.TYPE == 0) {
                        v438 = NativeSupport.raw(a1);
                        // goto LABEL_609;
                    }
                    v433 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v426[1] = v433;
                    v426[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_372;
                    }
                    v437 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_372;
                    }
                    v425 = env;
                    v680 = NativeSupport.raw(a1, 3, Object.class, 0, v426);
                    v680[0] = v385;
                    v680[1] = "\u00dc";
                    v680[2] = v437;
                    v1156 = InternalUtil.invokeMethodHandle();
                    v1156 = InternalUtil.spreadOf();
                    v686 = NewGlobalRef(v1156);
                    v1156 = sub_46EF4360ED20(a1, 47184, v686);
                    // goto LABEL_315;
                    // goto LABEL_372;
                    v438 = NativeSupport.raw(a1);
                    // label LABEL_609:
                    if ((v438 instanceof Pl) == 0) {
                        // goto LABEL_1007;
                    }
                    // goto LABEL_332;
                    v490 = NativeSupport.exceptionOccurred();
                    // label LABEL_427:
                    v243 = env;
                    // goto LABEL_578;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_422:
            Throw(v438);
            return false;
            // label LABEL_666:
            v485 = NativeSupport.raw(a1);
            // goto LABEL_413;
        }
        // label LABEL_264:
        v311 = NativeSupport.exceptionOccurred();
        // goto LABEL_290;
        // label LABEL_289:
        v311 = NativeSupport.raw(a1);
        // goto LABEL_290;
        // label LABEL_72:
        v53 = NativeSupport.exceptionOccurred();
        // goto LABEL_140;
        // goto LABEL_139;
        // goto LABEL_139;
        // label LABEL_111:
        v53 = NativeSupport.raw(a1);
        // goto LABEL_140;
        // label LABEL_232:
        v53 = NativeSupport.raw(a1);
        // label LABEL_140:
        v174 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_577;
        }
        if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
            v193 = env;
            // goto LABEL_156;
        }
        if (((int)(NativeSupport.raw(47176, v1156))) != 0) {
            // goto LABEL_143;
        }
        if (Object.class == 0) {
            // goto LABEL_161;
        }
        if (lookup == 0) {
            // goto LABEL_161;
        }
        v198 = Object.lookup();
        // goto LABEL_161;
        v177 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v200 = NativeSupport.raw(a1, 3, Class.class, 0);
        v177 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
        v177 = env;
        if (String.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v200, 1, String.class);
        v177 = env;
        if (MethodType.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v200, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_161;
        }
        v207 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        // goto LABEL_161;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_161;
        }
        v209 = env;
        if (self.findStatic == 0) {
            v192 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v1120 = NativeSupport.raw(a1, aBxes);
        v198.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_161:
            v192 = NativeSupport.exceptionOccurred();
            // goto LABEL_182;
        }
        if (Pl.class == 0) {
            // label LABEL_582:
            v242 = NativeSupport.exceptionOccurred();
            // goto LABEL_195;
        }
        v214 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v215 = NativeSupport.raw(a1, 3, Class.class, 0, v1120, v207);
        v214 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v215, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        v220 = env;
        if (Long.TYPE == 0) {
            v227 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v215[1] = v222;
        v215[2] = Long.TYPE;
        // label LABEL_180:
        // label LABEL_247:
        v193 = env;
        // label LABEL_156:
        if ((NativeSupport.raw(a1, v227, Pl.class)) != 0) {
            // goto LABEL_184;
        }
        // label LABEL_577:
        v243 = env;
        // goto LABEL_578;
        v214 = env;
        if (Object.class == 0) {
            // label LABEL_246:
            v227 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v287 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
        v287[0] = v198;
        v287[1] = "\u00dc";
        v287[2] = v226;
        if (InternalUtil.class == 0) {
            // goto LABEL_180;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_180;
        }
        v1156 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_180;
        }
        v1156 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_180;
        }
        v293 = NewGlobalRef(v1156);
        v1156 = sub_46EF4360ED20(a1, 47176, v293);
        // label LABEL_143:
        v177 = env;
        if (Object.class == 0) {
            // label LABEL_181:
            v192 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v178 = NativeSupport.raw(a1, 3, Object.class, 0);
        v178[0] = v227;
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_161;
        }
        v184 = Long.valueOf();
        v178[1] = v184;
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        v185 = Long.valueOf();
        v178[2] = v185;
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_161;
        }
        v189 = InternalUtil.invokeSpread();
        v191 = env;
        if (NativeSupport.hasException()) {
            v192 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_161;
        }
        if (v189 != 0) {
            Throw(v189);
            // goto LABEL_161;
        }
        v285 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_161;
        v192 = NativeSupport.raw(a1);
        // label LABEL_182:
        v229 = env;
        if (Pl.class == 0) {
            // label LABEL_576:
            NativeSupport.raw(a1);
            // goto LABEL_577;
        }
        if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
            // goto LABEL_577;
        }
        // label LABEL_184:
        if (((int)(NativeSupport.raw(47179, v1156))) == 0) {
            v248 = Object.lookup();
            return false;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v257 = MethodType.methodType();
            return false;
            v248.findStatic();
            return false;
            v262 = new Class[3];
            v265 = env;
            NativeSupport.raw(a1, v262, 0, Object.class);
            v262[1] = Long.TYPE;
            v262[2] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v248;
            v275[1] = "\u00dc";
            v275[2] = v273;
            v1156 = InternalUtil.invokeMethodHandle();
            v1156 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v1156);
            // label LABEL_228:
            v1156 = sub_46EF4360ED20(a1, 47179, v281);
        }
        // label LABEL_185:
        v231 = new Object[3];
        v231[0] = v192;
        v237 = Long.valueOf();
        v231[1] = v237;
        v238 = Long.valueOf();
        v231[2] = v238;
        v242 = InternalUtil.invokeSpread();
        if (v242 != 0) {
            // label LABEL_195:
            v243 = env;
            // label LABEL_578:
            NativeSupport.raw(a1, v242);
            return false;
        }
        // goto LABEL_196;
    }

    // native EA: 0x46ef39ac2530  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean r(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            int v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v55;
            long v56;
            long v57;
            long v61;
            long v64;
            byte v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v97;
            long v102;
            long v104;
            long v107;
            long v109;
            long v115;
            long v118;
            long v124;
            long v125;
            long v130;
            long v134;
            long v137;
            long v142;
            long v149;
            long v155;
            long v158;
            long v160;
            long v166;
            long v169;
            long v172;
            long v177;
            long v180;
            long v186;
            long v189;
            long v191;
            long v195;
            long v215;
            long v218;
            long v231;
            long v268;
            long v269;
            long v275;
            long v276;
            long v281;
            long v284;
            long v286;
            long v287;
            long v293;
            long v295;
            long v299;
            long v304;
            long v306;
            long v309;
            long v311;
            long v317;
            long v320;
            long v326;
            long v327;
            long v333;
            long v335;
            long v341;
            long v345;
            long v351;
            long v354;
            long v356;
            long v362;
            long v365;
            long v371;
            long v372;
            long v379;
            long v385;
            long v390;
            long v395;
            long v398;
            long v400;
            long v406;
            long v408;
            long v414;
            long v415;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v428;
            long v431;
            long v437;
            long v438;
            long v443;
            long v445;
            long v451;
            long v456;
            long v465;
            long v467;
            long v473;
            long v475;
            long v481;
            long v485;
            long v490;
            long v493;
            long v495;
            long v501;
            long v504;
            long v510;
            long v516;
            long v521;
            long v524;
            long v526;
            long v532;
            long v535;
            long v536;
            long v542;
            long v544;
            long v548;
            long v552;
            long v554;
            long v557;
            long v559;
            long v565;
            long v567;
            long v573;
            long v574;
            long v579;
            long v580;
            byte v581;
            long v583;
            long v585;
            long v591;
            long v598;
            long v605;
            long v608;
            long v610;
            long v616;
            long v620;
            long v626;
            long v627;
            long v631;
            byte v633;
            long v635;
            long v638;
            long v639;
            long v645;
            long v646;
            long v650;
            long v652;
            long v653;
            long v654;
            long v658;
            long v660;
            long v666;
            long v668;
            long v673;
            long v674;
            long v679;
            long v681;
            long v684;
            long v686;
            long v692;
            long v695;
            long v697;
            long v699;
            long v700;
            long v707;
            long v709;
            long v714;
            long v719;
            long v722;
            long v724;
            long v730;
            long v732;
            long v738;
            long v739;
            long v744;
            long v745;
            long v747;
            long v749;
            long v751;
            long v757;
            long v762;
            long v770;
            long v772;
            long v778;
            long v780;
            long v785;
            long v786;
            long v790;
            long v792;
            long v798;
            long v804;
            long v813;
            long v815;
            long v819;
            long v822;
            long v827;
            long v828;
            long v833;
            long v835;
            long v841;
            long v846;
            long v854;
            long v856;
            long v862;
            long v864;
            long v869;
            long v870;
            long v874;
            long v876;
            long v882;
            long v890;
            long v900;
            long v902;
            long v906;
            long v910;
            long v916;
            long v917;
            long v921;
            long v928;
            long v930;
            long v933;
            long v937;
            long v942;
            long v949;
            long v952;
            long v954;
            long v961;
            long v963;
            long v966;
            long v972;
            long v973;
            long v978;
            long v979;
            long v983;
            long v984;
            long v990;
            long v991;
            long v995;
            long v997;
            long v998;
            long v1000;
            long v1002;
            long v1005;
            long v1008;
            long v1010;
            long v1013;
            long v1016;
            byte v1020;
            long v1023;
            long v1024;
            long v1029;
            long v1031;
            long v1034;
            long v1036;
            long v1042;
            long v1044;
            long v1094;
            long v1098;
            long v1108;
            long v1111;
            long v1114;
            long v1117;
            long v1119;
            long v1120;
            long v1123;
            long v1125;
            long v1135;
            long v1137;
            long v1145;
            long v1146;
            long v1147;
            long v1148;
            long v1149;
            long v1150;

        if (arg0 == 0) {
            // label LABEL_107:
            // goto LABEL_108;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_108;
        }
        if ((arg0[1] instanceof CNH) == 0) {
            // label LABEL_112:
            // label LABEL_108:
            // goto LABEL_109;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_112;
        }
        if (arg0[2] == 0) {
            // goto LABEL_107;
        }
        v15 = arg0[2].longValue();
        if (((int)(NativeSupport.raw(47174, v1145))) == 0) {
            v1148 = Object.lookup();
            return false;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            v1148.findStatic();
            v149 = new Class[2];
            v155 = GetStaticObjectField(Long.class);
            v149[0] = v155;
            v149[1] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v1148;
            v160[1] = "\u00dc";
            v160[2] = v158;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47174, v166);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = v15 ^ hA.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v32.intValue();
        if (((int)(NativeSupport.raw(47175, v1145))) == 0) {
            v1148 = Object.lookup();
            return false;
            v169 = new Class[3];
            v172 = env;
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v177 = MethodType.methodType();
            return false;
            v1147 = v1148.findStatic();
            v180 = new Class[2];
            v186 = GetStaticObjectField(Long.class);
            v180[0] = v186;
            v180[1] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v1148;
            v191[1] = "\u00f8";
            v191[2] = v189;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47175, v195);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47177, v1145))) == 0) {
            v1148 = Object.lookup();
            v1147 = new Class[3];
            v1147[0] = MethodHandles.Lookup.class;
            v1147[1] = String.class;
            v1147[2] = MethodType.class;
            v1146 = MethodType.methodType();
            v1146 = v1148.findStatic();
            v1150 = new Class[3];
            v1150[0] = Object.class;
            v1150[1] = Long.TYPE;
            v1150[2] = Long.TYPE;
            v1147 = MethodType.methodType();
            v1147 = new Object[3];
            v1147[0] = v1148;
            v1147[1] = "\u00e5";
            v1147[2] = v1147;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47177, v215);
        }
        v49 = new Object[3];
        v49[0] = v46;
        v55 = Long.valueOf();
        v56 = env;
        NativeSupport.raw(a1, v49, 1, v55);
        v57 = Long.valueOf();
        v49[2] = v57;
        v61 = InternalUtil.invokeSpread();
        if (v61 == 0) {
            return false;
        }
        v64 = env;
        v65 = NativeSupport.raw(a1, v61, lz.class);
        if (v34 == 0) {
            return false;
        }
        if (v65 == 0) {
            return false;
        }
        if ((v61 instanceof lz) == 0) {
            // goto LABEL_236;
        }
        if (v27 <= 0x73A9CD9FABA1FAD6) {
            if (((int)(NativeSupport.raw(47180, v1145))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                if (lookup == 0) {
                    // goto LABEL_376;
                }
                v425 = Object.lookup();
                // goto LABEL_376;
                v286 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v504 = NativeSupport.raw(a1, 3, Class.class, 0);
                v286 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v504, 0, MethodHandles.Lookup.class);
                v286 = env;
                if (String.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v504, 1, String.class);
                v286 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v504, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_376;
                }
                v510 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (hA.class == 0) {
                    // goto LABEL_376;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v295 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_480;
                }
                v1119 = NativeSupport.raw(a1, aBxes);
                v1146 = v425.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (mx.class == 0) {
                    // goto LABEL_376;
                }
                v286 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v516 = NativeSupport.raw(a1, 2, Class.class, 0, v1119, v510, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                v304 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_522;
                }
                v521 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v516[0] = v521;
                v516[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_376;
                }
                v524 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v286 = env;
                if (Object.class == 0) {
                    // goto LABEL_477;
                }
                v526 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
                v526[0] = v425;
                v526[1] = "\u00f8";
                v526[2] = v524;
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_376;
                }
                v1145 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_376;
                }
                v1145 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v532 = NewGlobalRef(v1145);
                v1145 = sub_46EF4360ED20(a1, 47180, v532);
            }
            v268 = env;
            if (Object.class != 0) {
                v269 = NativeSupport.raw(a1, 2, Object.class, 0, v49);
                if (Long.valueOf == 0) {
                    // goto LABEL_376;
                }
                v275 = Long.valueOf();
                v269[0] = v275;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v276 = Long.valueOf();
                v269[1] = v276;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_376;
                }
                v1147 = InternalUtil.invokeSpread();
                v281 = env;
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_376;
                }
                if (((int)(NativeSupport.raw(47183, v1145))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    if (lookup == 0) {
                        // goto LABEL_376;
                    }
                    v284 = Object.lookup();
                    // goto LABEL_376;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v287 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v286 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
                    v286 = env;
                    if (String.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v287, 1, String.class);
                    v286 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v287, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_376;
                    }
                    v293 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    v295 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_480;
                    }
                    v1108 = NativeSupport.raw(a1, aBxes);
                    v1146 = v284.findStatic();
                    // goto LABEL_376;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v299 = NativeSupport.raw(a1, 3, Class.class, 0, v1108, v293, MethodHandles.Lookup.class);
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v299, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_376;
                    }
                    v304 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_522;
                    }
                    v306 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v299[1] = v306;
                    v299[2] = Long.TYPE;
                    // label LABEL_376:
                    // goto LABEL_377;
                    v286 = env;
                    if (Object.class == 0) {
                        // label LABEL_477:
                        v421 = NativeSupport.raw(a1);
                        // goto LABEL_377;
                    }
                    v311 = NativeSupport.raw(a1, 3, Object.class, 0, v299);
                    v311[0] = v284;
                    v311[1] = "\u00e5";
                    v311[2] = v309;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_376;
                    }
                    v1145 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_376;
                    }
                    v1145 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    v317 = NewGlobalRef(v1145);
                    v1145 = sub_46EF4360ED20(a1, 47183, v317);
                }
                v286 = env;
                if (Object.class == 0) {
                    // goto LABEL_477;
                }
                v320 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                v320[0] = v1147;
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_376;
                }
                v326 = Long.valueOf();
                v320[1] = v326;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v327 = Long.valueOf();
                v320[2] = v327;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_376;
                }
                v1146 = InternalUtil.invokeSpread();
                v281 = env;
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_376;
                }
                if (((int)(NativeSupport.raw(47185, v1145))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    if (lookup == 0) {
                        // goto LABEL_376;
                    }
                    v333 = Object.lookup();
                    // goto LABEL_376;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v335 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v286 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
                    v286 = env;
                    if (String.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v335, 1, String.class);
                    v286 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v335, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_376;
                    }
                    v341 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    // goto LABEL_376;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    v295 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_480;
                    }
                    v1111 = NativeSupport.raw(a1, aBxes);
                    v1147 = v333.findStatic();
                    // goto LABEL_376;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v345 = NativeSupport.raw(a1, 3, Class.class, 0, v1111, v341, MethodHandles.Lookup.class);
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v345, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_376;
                    }
                    v304 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_522;
                    }
                    v351 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v345[1] = v351;
                    v345[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_376;
                    }
                    v354 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_477;
                    }
                    v356 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                    v356[0] = v333;
                    v356[1] = "\u00e5";
                    v356[2] = v354;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_376;
                    }
                    v1145 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_376;
                    }
                    v1145 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_376;
                    }
                    v362 = NewGlobalRef(v1145);
                    v1145 = sub_46EF4360ED20(a1, 47185, v362);
                }
                v286 = env;
                if (Object.class == 0) {
                    // goto LABEL_477;
                }
                v365 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
                v365[0] = v1146;
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_376;
                }
                v371 = Long.valueOf();
                v365[1] = v371;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v372 = Long.valueOf();
                v365[2] = v372;
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_376;
                }
                v1146 = InternalUtil.invokeSpread();
                v281 = env;
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_376;
                }
                if (((int)(NativeSupport.raw(47187, v1145))) != 0) {
                    // label LABEL_358:
                    v286 = env;
                    v408 = NativeSupport.raw(a1, 2, Object.class, 0, v365);
                    v414 = Long.valueOf();
                    v408[0] = v414;
                    v415 = Long.valueOf();
                    v408[1] = v415;
                    v419 = InternalUtil.invokeSpread();
                    v281 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_368;
                    }
                    v581 = NativeSupport.raw(a1);
                    v304 = env;
                    if (v581 == 0) {
                        if ((NativeSupport.raw(a1, v1146, v419)) == 0) {
                            return false;
                        }
                        // goto LABEL_55;
                    }
                    // label LABEL_522:
                    v421 = NativeSupport.raw(a1);
                    // goto LABEL_377;
                    // goto LABEL_376;
                    // goto LABEL_477;
                }
                if (Object.class == 0) {
                    // goto LABEL_376;
                }
                if (lookup == 0) {
                    // goto LABEL_376;
                }
                v1147 = Object.lookup();
                // goto LABEL_376;
                v286 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v379 = NativeSupport.raw(a1, 3, Class.class, 0);
                v286 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v379, 0, MethodHandles.Lookup.class);
                v286 = env;
                if (String.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v379, 1, String.class);
                v286 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v379, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_376;
                }
                v385 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v295 = env;
                v1114 = NativeSupport.raw(a1, aBxes);
                v1147 = v1147.findStatic();
                // goto LABEL_376;
                v286 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v390 = NativeSupport.raw(a1, 2, Class.class, 0, v1114, v385, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_376;
                }
                v304 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_522;
                }
                v395 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v390[0] = v395;
                v390[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_376;
                }
                v398 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v286 = env;
                if (Object.class == 0) {
                    // goto LABEL_477;
                }
                v400 = NativeSupport.raw(a1, 3, Object.class, 0, v390);
                v400[0] = v1147;
                v400[1] = "\u00f8";
                v400[2] = v398;
                if (InternalUtil.class == 0) {
                    // goto LABEL_376;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_376;
                }
                v1145 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_376;
                }
                v1145 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v406 = NewGlobalRef(v1145);
                v1145 = sub_46EF4360ED20(a1, 47187, v406);
                // goto LABEL_358;
                // label LABEL_480:
                v421 = NativeSupport.raw(a1);
                // goto LABEL_377;
                // label LABEL_368:
                v421 = NativeSupport.raw(a1);
                // label LABEL_377:
                v427 = env;
                if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                    // goto LABEL_381;
                }
                // goto LABEL_386;
                v428 = NativeSupport.exceptionOccurred();
            } else {
                v428 = NativeSupport.raw(a1);
            }
            v218 = env;
            if (Pl.class == 0) {
                // goto LABEL_982;
            }
            if ((NativeSupport.raw(a1, v428, Pl.class)) == 0) {
                // goto LABEL_983;
            }
            // label LABEL_386:
            if (((int)(NativeSupport.raw(47189, v1145))) == 0) {
                v443 = Object.lookup();
                return false;
                v445 = new Class[3];
                v445[0] = MethodHandles.Lookup.class;
                v445[1] = String.class;
                v445[2] = MethodType.class;
                v451 = MethodType.methodType();
                return false;
                v1148 = v443.findStatic();
                return false;
                v456 = new Class[3];
                v456[0] = Object.class;
                v456[1] = Long.TYPE;
                v456[2] = Long.TYPE;
                v465 = MethodType.methodType();
                v467 = new Object[3];
                v467[0] = v443;
                v467[1] = "\u00dc";
                v467[2] = v465;
                v1145 = InternalUtil.invokeMethodHandle();
                v1145 = InternalUtil.spreadOf();
                v473 = NewGlobalRef(v1145);
                v1145 = sub_46EF4360ED20(a1, 47189, v473);
            }
            v431 = new Object[3];
            v431[0] = v428;
            v437 = Long.valueOf();
            v431[1] = v437;
            v438 = Long.valueOf();
            v431[2] = v438;
            v231 = InternalUtil.invokeSpread();
            // goto LABEL_980;
        }
        // label LABEL_55:
        if (((int)(NativeSupport.raw(47191, v1145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            if (lookup == 0) {
                // goto LABEL_372;
            }
            v423 = Object.lookup();
            // goto LABEL_372;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_449;
            }
            v475 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v475, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v475, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v475, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_372;
            }
            v481 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            // goto LABEL_372;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_372;
            }
            v94 = env;
            if (self.findStatic == 0) {
                // goto LABEL_478;
            }
            v1117 = NativeSupport.raw(a1, aBxes);
            v1146 = v423.findStatic();
            // goto LABEL_372;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_449;
            }
            v485 = NativeSupport.raw(a1, 2, Class.class, 0, v1117, v481, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_479;
            }
            v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v485[0] = v490;
            v485[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_372;
            }
            v493 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_449;
            }
            v495 = NativeSupport.raw(a1, 3, Object.class, 0, v485);
            v495[0] = v423;
            v495[1] = "\u00dc";
            v495[2] = v493;
            if (InternalUtil.class == 0) {
                // goto LABEL_372;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_372;
            }
            v1145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_372;
            }
            v1145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v501 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47191, v501);
        }
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_449;
        }
        v69 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_372;
        }
        if (Long.class == 0) {
            // goto LABEL_372;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_372;
        }
        v75 = Long.valueOf();
        v69[0] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        v76 = Long.valueOf();
        v69[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_372;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_372;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_372;
        }
        v1146 = InternalUtil.invokeSpread();
        v81 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_106:
            v130 = NativeSupport.raw(a1);
            // label LABEL_450:
            v218 = env;
            if (Pl.class == 0) {
                // goto LABEL_982;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                // goto LABEL_983;
            }
            // goto LABEL_571;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_372:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_450;
        }
        if (((int)(NativeSupport.raw(47193, v1145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            if (lookup == 0) {
                // goto LABEL_372;
            }
            v84 = Object.lookup();
            // goto LABEL_372;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_449;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_372;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            // goto LABEL_372;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_372;
            }
            v94 = env;
            v1098 = NativeSupport.raw(a1, aBxes);
            v1147 = v84.findStatic();
            // goto LABEL_372;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_449;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0, v1098, v92, MethodHandles.Lookup.class);
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, v97, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v102 = env;
            v104 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v97[1] = v104;
            v97[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_372;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v68 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v97);
            v109[0] = v84;
            v109[1] = "\u00e5";
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_372;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_372;
            }
            v1145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_372;
            }
            v1145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v115 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47193, v115);
            // goto LABEL_96;
            // label LABEL_449:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_450;
            // label LABEL_479:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_450;
            // label LABEL_478:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_450;
        }
        // label LABEL_96:
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_449;
        }
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v69);
        v118[0] = v1146;
        if (Long.class == 0) {
            // goto LABEL_372;
        }
        if (Long.class == 0) {
            // goto LABEL_372;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_372;
        }
        v124 = Long.valueOf();
        v118[1] = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        v125 = Long.valueOf();
        v118[2] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_372;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_372;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_372;
        }
        v1146 = InternalUtil.invokeSpread();
        v81 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_372;
        }
        if (((int)(NativeSupport.raw(47195, v1145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_567;
            }
            if (lookup == 0) {
                // goto LABEL_567;
            }
            v1147 = Object.lookup();
            // goto LABEL_567;
            v535 = env;
            if (Class.class == 0) {
                // goto LABEL_568;
            }
            v536 = NativeSupport.raw(a1, 3, Class.class, 0);
            v535 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v536, 0, MethodHandles.Lookup.class);
            v535 = env;
            if (String.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v536, 1, String.class);
            v535 = env;
            if (MethodType.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v536, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_567;
            }
            v542 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            // goto LABEL_567;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_567;
            }
            v544 = env;
            if (self.findStatic == 0) {
                // goto LABEL_617;
            }
            v1120 = NativeSupport.raw(a1, aBxes);
            v1147 = v1147.findStatic();
            // goto LABEL_567;
            v535 = env;
            if (Class.class == 0) {
                // goto LABEL_568;
            }
            v548 = NativeSupport.raw(a1, 2, Class.class, 0, v1120, v542, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_567;
            }
            v552 = env;
            if (Long.TYPE == 0) {
                // label LABEL_615:
                v580 = NativeSupport.raw(a1);
                // goto LABEL_569;
            }
            v554 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v548[0] = v554;
            v548[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_567;
            }
            v557 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            v535 = env;
            if (Object.class == 0) {
                // goto LABEL_568;
            }
            v559 = NativeSupport.raw(a1, 3, Object.class, 0, v548);
            v559[0] = v1147;
            v559[1] = "\u00f8";
            v559[2] = v557;
            if (InternalUtil.class == 0) {
                // goto LABEL_567;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_567;
            }
            v1145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_567;
            }
            v1145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            v565 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47195, v565);
        }
        v535 = env;
        if (Object.class == 0) {
            // label LABEL_568:
            v580 = NativeSupport.raw(a1);
            // goto LABEL_569;
        }
        v567 = NativeSupport.raw(a1, 2, Object.class, 0, v118);
        if (Long.class == 0) {
            // goto LABEL_567;
        }
        if (Long.class == 0) {
            // goto LABEL_567;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_567;
        }
        v573 = Long.valueOf();
        v567[0] = v573;
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        v574 = Long.valueOf();
        v567[1] = v574;
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_567;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_567;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_567;
        }
        v1147 = InternalUtil.invokeSpread();
        v579 = env;
        if (NativeSupport.hasException()) {
            v580 = NativeSupport.raw(a1);
            // goto LABEL_569;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_567;
        }
        if (((int)(NativeSupport.raw(47197, v1145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_567;
            }
            if (lookup == 0) {
                // goto LABEL_567;
            }
            v583 = Object.lookup();
            // goto LABEL_567;
            v535 = env;
            if (Class.class == 0) {
                // goto LABEL_568;
            }
            v585 = NativeSupport.raw(a1, 3, Class.class, 0);
            v535 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v585, 0, MethodHandles.Lookup.class);
            v535 = env;
            if (String.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v585, 1, String.class);
            v535 = env;
            if (MethodType.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v585, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_567;
            }
            v591 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            // goto LABEL_567;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_567;
            }
            v544 = env;
            NativeSupport.raw(a1, aBxes);
            v1149 = v583.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            if (Boolean.class == 0) {
                // goto LABEL_567;
            }
            v552 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v535 = env;
            if (Class.class == 0) {
                // goto LABEL_568;
            }
            v598 = NativeSupport.raw(a1, 5, Class.class, 0);
            v535 = env;
            if (Object.class == 0) {
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, v598, 0, Object.class);
            v598[1] = Object.class;
            v598[2] = Object.class;
            v552 = env;
            v605 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v598[3] = v605;
            v598[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_567;
            }
            v608 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            v535 = env;
            if (Object.class == 0) {
                // goto LABEL_568;
            }
            v610 = NativeSupport.raw(a1, 3, Object.class, 0, v598, v591);
            v610[0] = v583;
            v610[1] = "\u00e5";
            v610[2] = v608;
            if (InternalUtil.class == 0) {
                // goto LABEL_567;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_567;
            }
            v1145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_567;
            }
            v1145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_567;
            }
            v616 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47197, v616);
            // goto LABEL_554;
            // goto LABEL_615;
            // label LABEL_567:
            v580 = NativeSupport.exceptionOccurred();
            // goto LABEL_569;
            // goto LABEL_615;
            // label LABEL_617:
            v580 = NativeSupport.raw(a1);
            // label LABEL_569:
            v635 = env;
            if ((NativeSupport.raw(a1, v580, Pl.class)) == 0) {
                v654 = env;
                // goto LABEL_584;
            }
            // label LABEL_571:
            if (((int)(NativeSupport.raw(47200, v1145))) != 0) {
                // goto LABEL_572;
            }
            if (Object.class == 0) {
                // goto LABEL_860;
            }
            if (lookup == 0) {
                // goto LABEL_860;
            }
            v658 = Object.lookup();
            // goto LABEL_860;
            v638 = env;
            if (Class.class == 0) {
                // goto LABEL_614;
            }
            v660 = NativeSupport.raw(a1, 3, Class.class, 0);
            v638 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_614;
            }
            NativeSupport.raw(a1, v660, 0, MethodHandles.Lookup.class);
            v638 = env;
            if (String.class == 0) {
                // goto LABEL_614;
            }
            NativeSupport.raw(a1, v660, 1, String.class);
            v638 = env;
            if (MethodType.class == 0) {
                // goto LABEL_614;
            }
            NativeSupport.raw(a1, v660, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_860;
            }
            v666 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_860;
            }
            // goto LABEL_860;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_860;
            }
            v668 = env;
            if (self.findStatic == 0) {
                v653 = NativeSupport.raw(a1);
                // goto LABEL_861;
            }
            v1123 = NativeSupport.raw(a1, aBxes);
            v1148 = v658.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_860;
            }
            if (Pl.class == 0) {
                // goto LABEL_985;
            }
            v673 = env;
            v674 = NativeSupport.raw(a1, 3, Class.class, 0, v1123, v666, MethodHandles.Lookup.class);
            v673 = env;
            NativeSupport.raw(a1, v674, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_613;
            }
            v679 = env;
            if (Long.TYPE == 0) {
                v692 = NativeSupport.raw(a1);
                // goto LABEL_668;
            }
            v681 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v674[1] = v681;
            v674[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_613;
            }
            v684 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_613;
            }
            v673 = env;
            v686 = NativeSupport.raw(a1, 3, Object.class, 0, v674);
            v686[0] = v658;
            v686[1] = "\u00dc";
            v686[2] = v684;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v747 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47200, v747);
            // label LABEL_572:
            v638 = env;
            v639 = NativeSupport.raw(a1, 3, Object.class, 0);
            v639[0] = v580;
            v645 = Long.valueOf();
            v639[1] = v645;
            v646 = Long.valueOf();
            v639[2] = v646;
            v650 = InternalUtil.invokeSpread();
            v652 = env;
            if (NativeSupport.hasException()) {
                v653 = NativeSupport.raw(a1);
                // label LABEL_861:
                v218 = env;
                if (Pl.class == 0) {
                    // goto LABEL_982;
                }
                if ((NativeSupport.raw(a1, v653, Pl.class)) == 0) {
                    // goto LABEL_983;
                }
                // goto LABEL_879;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v650 != 0) {
                    Throw(v650);
                } else {
                    v961 = env;
                    if (NullPointerException.class == 0) {
                        v653 = NativeSupport.raw(a1);
                        // goto LABEL_861;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_860:
            v653 = NativeSupport.exceptionOccurred();
            // goto LABEL_861;
            // label LABEL_614:
            v653 = NativeSupport.raw(a1);
            // goto LABEL_861;
            // label LABEL_613:
            v692 = NativeSupport.exceptionOccurred();
            // label LABEL_668:
            v654 = env;
            // label LABEL_584:
            if ((NativeSupport.raw(a1, v692, Pl.class)) == 0) {
                // goto LABEL_983;
            }
            // goto LABEL_879;
            v692 = NativeSupport.raw(a1);
            // goto LABEL_668;
            // label LABEL_915:
            NativeSupport.raw(a1);
            // goto LABEL_983;
        }
        // label LABEL_554:
        v535 = env;
        if (Object.class == 0) {
            // goto LABEL_568;
        }
        v620 = NativeSupport.raw(a1, 5, Object.class, 0, v567);
        v620[0] = MethodType.methodType;
        v620[1] = arg0[1];
        v620[2] = v1147;
        if (Long.class == 0) {
            // goto LABEL_567;
        }
        if (Long.class == 0) {
            // goto LABEL_567;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_567;
        }
        v626 = Long.valueOf();
        v620[3] = v626;
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        v627 = Long.valueOf();
        v620[4] = v627;
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_567;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_567;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_567;
        }
        v631 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        if (Boolean.class == 0) {
            // goto LABEL_567;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_567;
        }
        v633 = v631.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_567;
        }
        if (v633 != 0) {
            if (arg0.length <= 0) {
            } else {
                v695 = env;
                if (Pg.class == 0) {
                    // goto LABEL_856;
                }
                if ((NativeSupport.raw(a1, arg0[0], Pg.class)) != 0) {
                    if (((int)(NativeSupport.raw(47205, v1145))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_855;
                        }
                        if (lookup == 0) {
                            // goto LABEL_855;
                        }
                        v697 = Object.lookup();
                        // goto LABEL_855;
                        v699 = env;
                        if (Class.class == 0) {
                            // goto LABEL_876;
                        }
                        v700 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v699 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_876;
                        }
                        NativeSupport.raw(a1, v700, 0, MethodHandles.Lookup.class);
                        v699 = env;
                        if (String.class == 0) {
                            // goto LABEL_876;
                        }
                        NativeSupport.raw(a1, v700, 1, String.class);
                        v699 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_876;
                        }
                        NativeSupport.raw(a1, v700, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_855;
                        }
                        v707 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_855;
                        }
                        // goto LABEL_855;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_855;
                        }
                        v709 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_857;
                        }
                        v1125 = NativeSupport.raw(a1, aBxes);
                        v1147 = v697.findStatic();
                        // goto LABEL_855;
                        v699 = env;
                        if (Class.class == 0) {
                            // goto LABEL_876;
                        }
                        v714 = NativeSupport.raw(a1, 2, Class.class, 0, v1125, v707, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_855;
                        }
                        v695 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_856;
                        }
                        v719 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v714[0] = v719;
                        v714[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_855;
                        }
                        v722 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_855;
                        }
                        v699 = env;
                        if (Object.class == 0) {
                            // goto LABEL_876;
                        }
                        v724 = NativeSupport.raw(a1, 3, Object.class, 0, v714);
                        v724[0] = v697;
                        v724[1] = "\u00f8";
                        v724[2] = v722;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_855;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_855;
                        }
                        v1145 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_855;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_855;
                        }
                        v1145 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_855;
                        }
                        v730 = NewGlobalRef(v1145);
                        v1145 = sub_46EF4360ED20(a1, 47205, v730);
                    }
                    v699 = env;
                    if (Object.class == 0) {
                        // goto LABEL_876;
                    }
                    v732 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_855;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_855;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_855;
                    }
                    v738 = Long.valueOf();
                    v732[0] = v738;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    v739 = Long.valueOf();
                    v732[1] = v739;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_855;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_855;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_855;
                    }
                    v1147 = InternalUtil.invokeSpread();
                    v744 = env;
                    if (NativeSupport.hasException()) {
                        v745 = NativeSupport.raw(a1);
                        // goto LABEL_877;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_855;
                    }
                    if (((int)(NativeSupport.raw(47207, v1145))) != 0) {
                        // goto LABEL_865;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_855;
                    }
                    if (lookup == 0) {
                        // goto LABEL_855;
                    }
                    v928 = Object.lookup();
                    // goto LABEL_855;
                    v699 = env;
                    if (Class.class == 0) {
                        // goto LABEL_876;
                    }
                    v930 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v699 = env;
                    // label LABEL_876:
                    v745 = NativeSupport.raw(a1);
                    // label LABEL_877:
                    v635 = env;
                    if ((NativeSupport.raw(a1, v745, Pl.class)) == 0) {
                        if ((v745 instanceof Pl) == 0) {
                            // goto LABEL_983;
                        }
                        // goto LABEL_942;
                    }
                    // goto LABEL_879;
                    // goto LABEL_915;
                    NativeSupport.raw(a1, v930, 2, v933);
                    if (methodType == 0) {
                        // goto LABEL_855;
                    }
                    v937 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    // goto LABEL_855;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_855;
                    }
                    v709 = env;
                    v1135 = NativeSupport.raw(a1, aBxes);
                    v1149 = v928.findStatic();
                    // goto LABEL_855;
                    v699 = env;
                    if (Class.class == 0) {
                        // goto LABEL_876;
                    }
                    v942 = NativeSupport.raw(a1, 5, Class.class, 0, v1135, v937, MethodHandles.Lookup.class);
                    v699 = env;
                    if (Object.class == 0) {
                        // goto LABEL_876;
                    }
                    NativeSupport.raw(a1, v942, 0, Object.class);
                    v942[1] = Object.class;
                    v942[2] = Object.class;
                    v695 = env;
                    v949 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v942[3] = v949;
                    v942[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_855;
                    }
                    v952 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    v699 = env;
                    v954 = NativeSupport.raw(a1, 3, Object.class, 0, v942);
                    v954[0] = v928;
                    v954[1] = "\u00dc";
                    v954[2] = v952;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_855;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_855;
                    }
                    v1145 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_855;
                    }
                    v1145 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    v963 = NewGlobalRef(v1145);
                    v1145 = sub_46EF4360ED20(a1, 47207, v963);
                    // label LABEL_865:
                    v699 = env;
                    v966 = NativeSupport.raw(a1, 5, Object.class, 0, v732);
                    v966[0] = arg0[0];
                    v966[1] = v1147;
                    v966[2] = v1148;
                    v972 = Long.valueOf();
                    v966[3] = v972;
                    v973 = Long.valueOf();
                    v966[4] = v973;
                    InternalUtil.invokeSpread();
                    v978 = env;
                    if (NativeSupport.hasException()) {
                        v979 = NativeSupport.raw(a1);
                        // goto LABEL_912;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return false;
                    }
                    v979 = NativeSupport.exceptionOccurred();
                    // label LABEL_912:
                    v635 = env;
                    if ((NativeSupport.raw(a1, v979, Pl.class)) == 0) {
                        v1016 = env;
                        // label LABEL_990:
                        v1020 = NativeSupport.raw(a1, v979, Pl.class);
                        // goto LABEL_991;
                    }
                    // label LABEL_879:
                    if (((int)(NativeSupport.raw(47210, v1145))) != 0) {
                        // goto LABEL_880;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_939;
                    }
                    if (lookup == 0) {
                        // goto LABEL_939;
                    }
                    v1000 = Object.lookup();
                    // goto LABEL_939;
                    v983 = env;
                    if (Class.class == 0) {
                        // goto LABEL_908;
                    }
                    v1002 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v983 = env;
                    // label LABEL_908:
                    v998 = NativeSupport.raw(a1);
                    // goto LABEL_940;
                    NativeSupport.raw(a1, v1002, 2, v1005);
                    v1008 = Object.methodType();
                    v1010 = env;
                    if (self.findStatic == 0) {
                        v1013 = NativeSupport.raw(a1);
                        // goto LABEL_920;
                    }
                    v1137 = NativeSupport.raw(a1, aBxes);
                    v1148 = v1000.findStatic();
                    v1023 = env;
                    v1024 = NativeSupport.raw(a1, 3, Class.class, 0, v1137, v1008, MethodHandles.Lookup.class);
                    v1023 = env;
                    NativeSupport.raw(a1, v1024, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_935;
                    }
                    v1029 = env;
                    if (Long.TYPE == 0) {
                        v1042 = NativeSupport.raw(a1);
                        // goto LABEL_989;
                    }
                    v1031 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1024[1] = v1031;
                    v1024[2] = Long.TYPE;
                    // label LABEL_935:
                    // label LABEL_989:
                    v1016 = env;
                    // goto LABEL_990;
                    v1023 = env;
                    v1036 = NativeSupport.raw(a1, 3, Object.class, 0, v1024);
                    v1036[0] = v1000;
                    v1036[1] = "\u00dc";
                    v1036[2] = v1034;
                    v1145 = InternalUtil.invokeMethodHandle();
                    v1145 = InternalUtil.spreadOf();
                    v1094 = NewGlobalRef(v1145);
                    v1145 = sub_46EF4360ED20(a1, 47210, v1094);
                    // label LABEL_880:
                    v983 = env;
                    v984 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v984[0] = v1042;
                    v990 = Long.valueOf();
                    v984[1] = v990;
                    v991 = Long.valueOf();
                    v984[2] = v991;
                    v995 = InternalUtil.invokeSpread();
                    v997 = env;
                    if (NativeSupport.hasException()) {
                        v998 = NativeSupport.raw(a1);
                        // goto LABEL_940;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v995 != 0) {
                            Throw(v995);
                        } else {
                            v1044 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_939:
                    v998 = NativeSupport.exceptionOccurred();
                    // goto LABEL_940;
                    // goto LABEL_908;
                    // goto LABEL_935;
                    v1042 = NativeSupport.raw(a1);
                    // goto LABEL_989;
                    // label LABEL_985:
                    v231 = NativeSupport.exceptionOccurred();
                    // goto LABEL_986;
                    v1013 = NativeSupport.exceptionOccurred();
                    // label LABEL_920:
                    v218 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_982;
                    }
                    v1020 = NativeSupport.raw(a1, v1013, Pl.class);
                    // label LABEL_991:
                    if (v1020 == 0) {
                        // goto LABEL_983;
                    }
                    // goto LABEL_942;
                    // goto LABEL_915;
                    // goto LABEL_876;
                    // goto LABEL_876;
                    // label LABEL_856:
                    v745 = NativeSupport.raw(a1);
                    // goto LABEL_877;
                    // label LABEL_855:
                    v745 = NativeSupport.exceptionOccurred();
                    // goto LABEL_877;
                    // label LABEL_857:
                    v745 = NativeSupport.raw(a1);
                    // goto LABEL_877;
                }
            }
            v695 = env;
            if (ClassCastException.class == 0) {
                // goto LABEL_856;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_855;
        }
        if (((int)(NativeSupport.raw(47215, v1145))) == 0) {
            v749 = Object.lookup();
            return false;
            v751 = new Class[3];
            v751[0] = MethodHandles.Lookup.class;
            v751[1] = String.class;
            v751[2] = MethodType.class;
            v757 = MethodType.methodType();
            return false;
            v1148 = v749.findStatic();
            return false;
            v762 = new Class[2];
            v762[0] = Long.TYPE;
            v762[1] = Long.TYPE;
            v770 = MethodType.methodType();
            v772 = new Object[3];
            v772[0] = v749;
            v772[1] = "\u00dc";
            v772[2] = v770;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v778 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47215, v778);
        }
        v780 = new Object[2];
        v785 = Long.valueOf();
        v780[0] = v785;
        v786 = Long.valueOf();
        v780[1] = v786;
        v1146 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47217, v1145))) == 0) {
            v790 = Object.lookup();
            return false;
            v792 = new Class[3];
            v792[0] = MethodHandles.Lookup.class;
            v792[1] = String.class;
            v792[2] = MethodType.class;
            v798 = MethodType.methodType();
            return false;
            v1147 = v790.findStatic();
            return false;
            v804 = new Class[3];
            v804[0] = Object.class;
            v804[1] = Long.TYPE;
            v804[2] = Long.TYPE;
            v813 = MethodType.methodType();
            v815 = new Object[3];
            v815[0] = v790;
            v815[1] = "\u00e5";
            v815[2] = v813;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v819 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47217, v819);
        }
        v822 = new Object[3];
        v822[0] = v1146;
        v827 = Long.valueOf();
        v822[1] = v827;
        v828 = Long.valueOf();
        v822[2] = v828;
        v1146 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47218, v1145))) == 0) {
            v833 = Object.lookup();
            return false;
            v835 = new Class[3];
            v835[0] = MethodHandles.Lookup.class;
            v835[1] = String.class;
            v835[2] = MethodType.class;
            v841 = MethodType.methodType();
            return false;
            v1148 = v833.findStatic();
            return false;
            v846 = new Class[2];
            v846[0] = Long.TYPE;
            v846[1] = Long.TYPE;
            v854 = MethodType.methodType();
            v856 = new Object[3];
            v856[0] = v833;
            v856[1] = "\u00f8";
            v856[2] = v854;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v862 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47218, v862);
        }
        v864 = new Object[2];
        v869 = Long.valueOf();
        v864[0] = v869;
        v870 = Long.valueOf();
        v864[1] = v870;
        v1147 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47220, v1145))) == 0) {
            v874 = Object.lookup();
            return false;
            v876 = new Class[3];
            v876[0] = MethodHandles.Lookup.class;
            v876[1] = String.class;
            v876[2] = MethodType.class;
            v882 = MethodType.methodType();
            return false;
            v1149 = v874.findStatic();
            v890 = new Class[5];
            v890[0] = Object.class;
            v890[1] = Object.class;
            v890[2] = Object.class;
            v890[3] = Long.TYPE;
            v890[4] = Long.TYPE;
            v900 = MethodType.methodType();
            v902 = new Object[3];
            v902[0] = v874;
            v902[1] = "\u00e5";
            v902[2] = v900;
            v1145 = InternalUtil.invokeMethodHandle();
            v1145 = InternalUtil.spreadOf();
            v906 = NewGlobalRef(v1145);
            v1145 = sub_46EF4360ED20(a1, 47220, v906);
        }
        v910 = new Object[5];
        v910[0] = v1146;
        v910[1] = arg0[1];
        v910[2] = v1147;
        v916 = Long.valueOf();
        v910[3] = v916;
        v917 = Long.valueOf();
        v910[4] = v917;
        v921 = InternalUtil.invokeSpread();
        v921.booleanValue();
    }

    // native EA: 0x46ef39acecc0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean D(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            int v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v59;
            long v61;
            long v64;
            long v70;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v100;
            long v105;
            long v111;
            long v117;
            long v120;
            long v122;
            long v126;
            long v129;
            long v132;
            long v137;
            long v140;
            long v143;
            long v151;
            long v153;
            long v157;
            byte v159;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v177;
            long v178;
            long v180;
            long v193;
            long v230;
            long v234;
            long v236;
            long v242;
            long v244;
            long v248;
            long v253;
            long v255;
            long v258;
            long v260;
            long v266;
            long v269;
            long v271;
            long v277;
            long v282;
            long v291;
            long v293;
            long v303;
            long v305;
            long v307;
            long v313;
            long v318;
            long v327;
            long v329;
            long v335;
            long v337;
            long v342;
            long v343;
            long v348;
            long v350;
            long v351;
            long v357;
            long v359;
            long v365;
            long v367;
            long v373;
            long v376;
            long v378;
            long v384;
            long v387;
            long v393;
            long v394;
            long v398;
            byte v400;
            long v401;
            long v405;
            long v408;
            long v410;
            long v411;
            long v417;
            long v419;
            long v423;
            long v427;
            long v429;
            long v432;
            long v434;
            long v440;
            long v442;
            long v448;
            long v449;
            long v454;
            long v457;
            long v459;
            long v465;
            long v467;
            long v471;
            long v477;
            long v480;
            long v482;
            long v488;
            long v491;
            long v497;
            long v498;
            byte v503;
            long v509;
            long v510;
            long v517;
            long v519;
            long v525;
            long v526;
            long v531;
            long v533;
            long v536;
            long v538;
            long v544;
            long v545;
            long v549;
            long v551;
            long v558;
            long v563;
            long v568;
            long v571;
            long v573;
            long v579;
            long v581;
            long v587;
            long v588;
            long v593;
            byte v595;
            long v596;
            long v598;
            long v604;
            long v605;
            long v609;
            long v611;
            long v614;
            long v616;
            long v623;
            long v631;
            long v638;
            long v641;
            long v643;
            long v649;
            long v653;
            long v659;
            long v661;
            long v664;
            long v666;
            long v667;
            long v670;
            long v674;
            long v676;
            long v679;
            long v681;
            long v683;
            long v690;
            long v695;
            long v704;
            long v706;
            long v712;
            long v714;
            long v719;
            long v720;
            long v724;
            long v728;
            long v732;
            byte v737;
            long v741;
            long v742;
            long v747;
            long v749;
            long v752;
            long v754;
            long v760;
            long v761;
            long v765;
            long v767;
            long v769;
            long v770;
            long v776;
            long v777;
            long v781;
            long v783;
            long v784;
            long v787;
            long v796;
            long v800;
            long v802;
            long v804;
            long v806;
            long v808;
            long v815;
            long v816;
            long v817;
            long v818;
            long v819;

        if (arg0 == 0) {
            // goto LABEL_625;
        }
        if (arg0.length <= 0) {
            // goto LABEL_626;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_626;
        }
        if (arg0[0] == 0) {
            // label LABEL_625:
            // label LABEL_626:
            // goto LABEL_627;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(47208, v815))) == 0) {
            v59 = Object.lookup();
            return false;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v70 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00dc";
            v87[2] = v85;
            v815 = InternalUtil.invokeMethodHandle();
            v815 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v815);
            v815 = sub_46EF4360ED20(a1, 47208, v93);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ hA.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.intValue();
        if (((int)(NativeSupport.raw(47209, v815))) == 0) {
            v95 = Object.lookup();
            return false;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            v817 = v95.findStatic();
            return false;
            v111 = new Class[2];
            v117 = GetStaticObjectField(Long.class);
            v111[0] = v117;
            v111[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "\u00f8";
            v122[2] = v120;
            v815 = InternalUtil.invokeMethodHandle();
            v815 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v815);
            v815 = sub_46EF4360ED20(a1, 47209, v126);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(47211, v815))) != 0) {
            // label LABEL_35:
            v44 = new Object[3];
            v44[0] = v41;
            v49 = Long.valueOf();
            v44[1] = v49;
            v50 = Long.valueOf();
            v44[2] = v50;
            v54 = InternalUtil.invokeSpread();
            if (v54 == 0) {
                return false;
            }
            v159 = v54 instanceof lh;
            if (v29 == 0) {
                return false;
            }
            if (v159 == 0) {
                return false;
            }
            if ((v54 instanceof lh) == 0) {
                // goto LABEL_343;
            }
            if (((int)(NativeSupport.raw(47213, v815))) != 0) {
                // label LABEL_134:
                v162 = env;
                v163 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
                v163[0] = v54;
                v169 = Long.valueOf();
                v163[1] = v169;
                v170 = Long.valueOf();
                v163[2] = v170;
                v174 = InternalUtil.invokeSpread();
                v176 = env;
                if (NativeSupport.hasException()) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if ((v174 == 0) || ((v174 instanceof zr) == 0)) {
                        return false;
                    }
                    if (arg0.length <= 1) {
                        // goto LABEL_344;
                    }
                    v303 = env;
                    if ((NativeSupport.raw(a1, arg0[1], Pg.class)) != 0) {
                        if (((int)(NativeSupport.raw(47219, v815))) == 0) {
                            v305 = Object.lookup();
                            return false;
                            v307 = new Class[3];
                            v307[0] = MethodHandles.Lookup.class;
                            v307[1] = String.class;
                            v307[2] = MethodType.class;
                            v313 = MethodType.methodType();
                            return false;
                            v817 = v305.findStatic();
                            return false;
                            v318 = new Class[3];
                            v318[0] = Object.class;
                            v318[1] = Long.TYPE;
                            v318[2] = Long.TYPE;
                            v327 = MethodType.methodType();
                            v329 = new Object[3];
                            v329[0] = v305;
                            v329[1] = "\u00e5";
                            v329[2] = v327;
                            v815 = InternalUtil.invokeMethodHandle();
                            v815 = InternalUtil.spreadOf();
                            v335 = NewGlobalRef(v815);
                            v815 = sub_46EF4360ED20(a1, 47219, v335);
                        }
                        v337 = new Object[3];
                        v337[0] = arg0[1];
                        v342 = Long.valueOf();
                        v337[1] = v342;
                        v343 = Long.valueOf();
                        v337[2] = v343;
                        v816 = InternalUtil.invokeSpread();
                        if ((v22 >= 2) && (v816 == 0)) {
                            // goto LABEL_359;
                        }
                        if (((int)(NativeSupport.raw(47222, v815))) != 0) {
                            // goto LABEL_329;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_342;
                        }
                        if (lookup == 0) {
                            // goto LABEL_342;
                        }
                        v348 = Object.lookup();
                        // goto LABEL_342;
                        v350 = env;
                        v351 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v350 = env;
                        NativeSupport.raw(a1, v351, 0, MethodHandles.Lookup.class);
                        v350 = env;
                        NativeSupport.raw(a1, v351, 1, String.class);
                        v350 = env;
                        NativeSupport.raw(a1, v351, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_342;
                        }
                        v357 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        // goto LABEL_342;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_342;
                        }
                        v359 = env;
                        if (self.findStatic == 0) {
                            v401 = NativeSupport.raw(a1);
                            // goto LABEL_349;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v817 = v348.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_342;
                        }
                        v365 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_347;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v350 = env;
                        if (Class.class == 0) {
                            // goto LABEL_348;
                        }
                        v367 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v350 = env;
                        if (Object.class == 0) {
                            // goto LABEL_348;
                        }
                        NativeSupport.raw(a1, v367, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_342:
                            v401 = NativeSupport.exceptionOccurred();
                            // goto LABEL_349;
                        }
                        v365 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_347:
                            v401 = NativeSupport.raw(a1);
                            // goto LABEL_349;
                        }
                        v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v367[1] = v373;
                        v367[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_342;
                        }
                        v376 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        v350 = env;
                        v378 = NativeSupport.raw(a1, 3, Object.class, 0, v367, v357);
                        v378[0] = v348;
                        v378[1] = "\u00e5";
                        v378[2] = v376;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_342;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_342;
                        }
                        v815 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_342;
                        }
                        v815 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        v384 = NewGlobalRef(v815);
                        v815 = sub_46EF4360ED20(a1, 47222, v384);
                        // label LABEL_329:
                        v350 = env;
                        v387 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
                        v387[0] = v816;
                        if (Long.class == 0) {
                            // goto LABEL_342;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_342;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_342;
                        }
                        v393 = Long.valueOf();
                        v387[1] = v393;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        v394 = Long.valueOf();
                        v387[2] = v394;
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
                        v398 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_342;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_342;
                        }
                        v400 = v398.booleanValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_342;
                        }
                        if (v400 != 0) {
                            return false;
                        }
                        // label LABEL_359:
                        if (((int)(NativeSupport.raw(47227, v815))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_562;
                            }
                            if (lookup == 0) {
                                // goto LABEL_562;
                            }
                            v408 = Object.lookup();
                            // goto LABEL_562;
                            v410 = env;
                            if (Class.class == 0) {
                                // goto LABEL_563;
                            }
                            v411 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v410 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
                            v410 = env;
                            if (String.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v411, 1, String.class);
                            v410 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v411, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_562;
                            }
                            v417 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            // goto LABEL_562;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_562;
                            }
                            v419 = env;
                            if (self.findStatic == 0) {
                                v545 = NativeSupport.raw(a1);
                                // goto LABEL_567;
                            }
                            v800 = NativeSupport.raw(a1, aBxes);
                            v816 = v408.findStatic();
                            // goto LABEL_562;
                            v410 = env;
                            if (Class.class == 0) {
                                // goto LABEL_563;
                            }
                            v423 = NativeSupport.raw(a1, 2, Class.class, 0, v800, v417, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_562;
                            }
                            v427 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_564;
                            }
                            v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v423[0] = v429;
                            v423[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_562;
                            }
                            v432 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            v410 = env;
                            if (Object.class == 0) {
                                // goto LABEL_563;
                            }
                            v434 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
                            v434[0] = v408;
                            v434[1] = "\u00dc";
                            v434[2] = v432;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_562;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_562;
                            }
                            v815 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_562;
                            }
                            v815 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            v440 = NewGlobalRef(v815);
                            v815 = sub_46EF4360ED20(a1, 47227, v440);
                        }
                        v410 = env;
                        if (Object.class == 0) {
                            // goto LABEL_563;
                        }
                        v442 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_562;
                        }
                        v448 = Long.valueOf();
                        v442[0] = v448;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v449 = Long.valueOf();
                        v442[1] = v449;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_562;
                        }
                        v816 = InternalUtil.invokeSpread();
                        v454 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_506;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // label LABEL_562:
                            v545 = NativeSupport.exceptionOccurred();
                            // goto LABEL_567;
                        }
                        if (((int)(NativeSupport.raw(47228, v815))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_562;
                            }
                            if (lookup == 0) {
                                // goto LABEL_562;
                            }
                            v457 = Object.lookup();
                            // goto LABEL_562;
                            v410 = env;
                            if (Class.class == 0) {
                                // goto LABEL_563;
                            }
                            v459 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v410 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v459, 0, MethodHandles.Lookup.class);
                            v410 = env;
                            if (String.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v459, 1, String.class);
                            v410 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v459, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_562;
                            }
                            v465 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            // goto LABEL_562;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_562;
                            }
                            v467 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_565;
                            }
                            v802 = NativeSupport.raw(a1, aBxes);
                            v817 = v457.findStatic();
                            // goto LABEL_562;
                            v410 = env;
                            if (Class.class == 0) {
                                // goto LABEL_563;
                            }
                            v471 = NativeSupport.raw(a1, 3, Class.class, 0, v802, v465, MethodHandles.Lookup.class);
                            v410 = env;
                            if (Object.class == 0) {
                                // goto LABEL_563;
                            }
                            NativeSupport.raw(a1, v471, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_562;
                            }
                            v427 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_564;
                            }
                            v477 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v471[1] = v477;
                            v471[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_562;
                            }
                            v480 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            v410 = env;
                            if (Object.class == 0) {
                                // goto LABEL_563;
                            }
                            v482 = NativeSupport.raw(a1, 3, Object.class, 0, v471);
                            v482[0] = v457;
                            v482[1] = "\u00e5";
                            v482[2] = v480;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_562;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_562;
                            }
                            v815 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_562;
                            }
                            v815 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            v488 = NewGlobalRef(v815);
                            v815 = sub_46EF4360ED20(a1, 47228, v488);
                        }
                        v410 = env;
                        if (Object.class == 0) {
                            // goto LABEL_563;
                        }
                        v491 = NativeSupport.raw(a1, 3, Object.class, 0, v442);
                        v491[0] = v816;
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_562;
                        }
                        v497 = Long.valueOf();
                        v491[1] = v497;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v498 = Long.valueOf();
                        v491[2] = v498;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_562;
                        }
                        v816 = InternalUtil.invokeSpread();
                        v454 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_506;
                        }
                        v503 = NativeSupport.raw(a1);
                        v467 = env;
                        if (v503 != 0) {
                            // label LABEL_566:
                            v545 = NativeSupport.raw(a1);
                            // label LABEL_567:
                            v661 = env;
                            if ((NativeSupport.raw(a1, v545, Pl.class)) == 0) {
                                if ((v545 instanceof Pl) == 0) {
                                    // goto LABEL_704;
                                }
                                // goto LABEL_586;
                            }
                            // goto LABEL_569;
                            // goto LABEL_644;
                        }
                        if ((NativeSupport.raw(a1, arg0)) <= 2) {
                            // goto LABEL_524;
                        }
                        v427 = env;
                        if (CNH.class == 0) {
                            // goto LABEL_564;
                        }
                        if ((NativeSupport.raw(a1, arg0[2], CNH.class)) == 0) {
                            // label LABEL_524:
                            v427 = env;
                            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                            // goto LABEL_562;
                            // goto LABEL_564;
                        }
                        if (((int)(NativeSupport.raw(47229, v815))) != 0) {
                            // goto LABEL_496;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_562;
                        }
                        if (lookup == 0) {
                            // goto LABEL_562;
                        }
                        v549 = Object.lookup();
                        // goto LABEL_562;
                        v410 = env;
                        if (Class.class == 0) {
                            // goto LABEL_563;
                        }
                        v551 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v410 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v551, 0, MethodHandles.Lookup.class);
                        v410 = env;
                        if (String.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v551, 1, String.class);
                        v410 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v551, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_562;
                        }
                        v558 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        // goto LABEL_562;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_562;
                        }
                        v467 = env;
                        v806 = NativeSupport.raw(a1, aBxes);
                        v818 = v549.findStatic();
                        // goto LABEL_562;
                        v410 = env;
                        if (Class.class == 0) {
                            // goto LABEL_563;
                        }
                        v563 = NativeSupport.raw(a1, 2, Class.class, 0, v806, v558, MethodHandles.Lookup.class);
                        v427 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_564;
                        }
                        v568 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v563[0] = v568;
                        v563[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_562;
                        }
                        v571 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v410 = env;
                        if (Object.class == 0) {
                            // goto LABEL_563;
                        }
                        v573 = NativeSupport.raw(a1, 3, Object.class, 0, v563);
                        v573[0] = v549;
                        v573[1] = "\u00f8";
                        v573[2] = v571;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_562;
                        }
                        v815 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_562;
                        }
                        v815 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v579 = NewGlobalRef(v815);
                        v815 = sub_46EF4360ED20(a1, 47229, v579);
                        // label LABEL_496:
                        v410 = env;
                        if (Object.class == 0) {
                            // goto LABEL_563;
                        }
                        v581 = NativeSupport.raw(a1, 2, Object.class, 0, v491);
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_562;
                        }
                        v587 = Long.valueOf();
                        v581[0] = v587;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v588 = Long.valueOf();
                        v581[1] = v588;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_562;
                        }
                        v818 = InternalUtil.invokeSpread();
                        v454 = env;
                        if (NativeSupport.hasException()) {
                            // label LABEL_506:
                            v545 = NativeSupport.raw(a1);
                            // goto LABEL_567;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_562;
                        }
                        if (((int)(NativeSupport.raw(47230, v815))) != 0) {
                            // label LABEL_557:
                            v410 = env;
                            v653 = NativeSupport.raw(a1, 5, Object.class, 0, v581);
                            v653[0] = v816;
                            v653[1] = arg0[2];
                            v653[2] = v818;
                            v659 = Long.valueOf();
                            v653[3] = v659;
                            v724 = Long.valueOf();
                            v653[4] = v724;
                            v728 = InternalUtil.invokeSpread();
                            v728.booleanValue();
                            return false;
                            v178 = NativeSupport.exceptionOccurred();
                            v661 = env;
                            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                                v732 = env;
                                // label LABEL_672:
                                v737 = NativeSupport.raw(a1, v178, Pl.class);
                                // label LABEL_673:
                                if (v737 == 0) {
                                    // goto LABEL_704;
                                }
                                // goto LABEL_586;
                            }
                            // goto LABEL_569;
                            // label LABEL_644:
                            NativeSupport.raw(a1);
                            // goto LABEL_704;
                            // goto LABEL_562;
                            // goto LABEL_563;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_562;
                        }
                        if (lookup == 0) {
                            // goto LABEL_562;
                        }
                        v614 = Object.lookup();
                        // goto LABEL_562;
                        v410 = env;
                        if (Class.class == 0) {
                            // goto LABEL_563;
                        }
                        v616 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v410 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v616, 0, MethodHandles.Lookup.class);
                        v410 = env;
                        if (String.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v616, 1, String.class);
                        v410 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_563;
                        }
                        NativeSupport.raw(a1, v616, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_562;
                        }
                        v623 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        // goto LABEL_562;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_562;
                        }
                        v467 = env;
                        NativeSupport.raw(a1, aBxes);
                        v819 = v614.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_562;
                        }
                        v427 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_564;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v410 = env;
                        v631 = NativeSupport.raw(a1, 5, Class.class, 0);
                        v410 = env;
                        NativeSupport.raw(a1, v631, 0, Object.class);
                        v631[1] = Object.class;
                        v631[2] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_562;
                        }
                        v427 = env;
                        v638 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v631[3] = v638;
                        v631[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_562;
                        }
                        v641 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v410 = env;
                        if (Object.class == 0) {
                            // goto LABEL_563;
                        }
                        v643 = NativeSupport.raw(a1, 3, Object.class, 0, v631, v623);
                        v643[0] = v614;
                        v643[1] = "\u00e5";
                        v643[2] = v641;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_562;
                        }
                        v815 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_562;
                        }
                        v815 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_562;
                        }
                        v649 = NewGlobalRef(v815);
                        v815 = sub_46EF4360ED20(a1, 47230, v649);
                        // goto LABEL_557;
                        // label LABEL_564:
                        v545 = NativeSupport.raw(a1);
                        // goto LABEL_567;
                        // label LABEL_563:
                        v545 = NativeSupport.raw(a1);
                        // goto LABEL_567;
                        // goto LABEL_565;
                        // goto LABEL_562;
                        // label LABEL_565:
                        // goto LABEL_566;
                        // label LABEL_348:
                        v401 = NativeSupport.raw(a1);
                        // label LABEL_349:
                        v180 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_703;
                        }
                        if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                            // goto LABEL_704;
                        }
                        if (((int)(NativeSupport.raw(47225, v815))) == 0) {
                            v178 = NativeSupport.exceptionOccurred();
                            v180 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_703;
                            }
                            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                                // goto LABEL_704;
                            }
                            // goto LABEL_569;
                            // goto LABEL_667;
                            v509 = env;
                            if (Class.class == 0) {
                                // goto LABEL_629;
                            }
                            v510 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v509 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_629;
                            }
                            NativeSupport.raw(a1, v510, 0, MethodHandles.Lookup.class);
                            v509 = env;
                            if (String.class == 0) {
                                // goto LABEL_629;
                            }
                            NativeSupport.raw(a1, v510, 1, String.class);
                            v509 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_629;
                            }
                            NativeSupport.raw(a1, v510, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_667;
                            }
                            v517 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_667;
                            }
                            // goto LABEL_667;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_667;
                            }
                            v519 = env;
                            if (self.findStatic == 0) {
                                v593 = NativeSupport.raw(a1);
                                // label LABEL_688:
                                v180 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_703;
                                }
                                v595 = NativeSupport.raw(a1, v593, Pl.class);
                                // goto LABEL_690;
                            }
                            v804 = NativeSupport.raw(a1, aBxes);
                            v817 = v405.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_667:
                                v593 = NativeSupport.exceptionOccurred();
                                // goto LABEL_688;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_663;
                            }
                            v525 = env;
                            if (Class.class == 0) {
                                // goto LABEL_509;
                            }
                            v526 = NativeSupport.raw(a1, 3, Class.class, 0, v804, v517, MethodHandles.Lookup.class);
                            v525 = env;
                            if (Object.class == 0) {
                                // goto LABEL_509;
                            }
                            NativeSupport.raw(a1, v526, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_464;
                            }
                            v531 = env;
                            if (Long.TYPE == 0) {
                                v544 = NativeSupport.raw(a1);
                                // goto LABEL_510;
                            }
                            v533 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v526[1] = v533;
                            v526[2] = Long.TYPE;
                            // label LABEL_464:
                            // label LABEL_510:
                            v595 = v544 instanceof Pl;
                            // label LABEL_690:
                            if (v595 == 0) {
                                // goto LABEL_704;
                            }
                            // label LABEL_569:
                            if (((int)(NativeSupport.raw(47232, v815))) != 0) {
                                // label LABEL_676:
                                v769 = env;
                                if (Object.class == 0) {
                                    v784 = NativeSupport.raw(a1);
                                    // goto LABEL_700;
                                }
                                v770 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v770[0] = v544;
                                v776 = Long.valueOf();
                                v770[1] = v776;
                                v777 = Long.valueOf();
                                v770[2] = v777;
                                v781 = InternalUtil.invokeSpread();
                                v783 = env;
                                if (NativeSupport.hasException()) {
                                    v784 = NativeSupport.raw(a1);
                                    // label LABEL_700:
                                    v180 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_703;
                                    }
                                    if ((NativeSupport.raw(a1, v784, Pl.class)) == 0) {
                                        // goto LABEL_704;
                                    }
                                    // label LABEL_586:
                                    if (((int)(NativeSupport.raw(47234, v815))) == 0) {
                                        v681 = Object.lookup();
                                        return false;
                                        v683 = new Class[3];
                                        v683[0] = MethodHandles.Lookup.class;
                                        v683[1] = String.class;
                                        v683[2] = MethodType.class;
                                        v690 = MethodType.methodType();
                                        return false;
                                        v817 = v681.findStatic();
                                        return false;
                                        v695 = new Class[3];
                                        v695[0] = Object.class;
                                        v695[1] = Long.TYPE;
                                        v695[2] = Long.TYPE;
                                        v704 = MethodType.methodType();
                                        v706 = new Object[3];
                                        v706[0] = v681;
                                        v706[1] = "\u00dc";
                                        v706[2] = v704;
                                        v815 = InternalUtil.invokeMethodHandle();
                                        v815 = InternalUtil.spreadOf();
                                        v712 = NewGlobalRef(v815);
                                        v815 = sub_46EF4360ED20(a1, 47234, v712);
                                    }
                                    v714 = new Object[3];
                                    v714[0] = v784;
                                    v719 = Long.valueOf();
                                    v714[1] = v719;
                                    v720 = Long.valueOf();
                                    v714[2] = v720;
                                    v193 = InternalUtil.invokeSpread();
                                    if (v193 == 0) {
                                        // goto LABEL_625;
                                    }
                                    // label LABEL_664:
                                    v761 = env;
                                    // label LABEL_705:
                                    NativeSupport.raw(a1, v193);
                                    return false;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v781 != 0) {
                                        Throw(v781);
                                    } else {
                                        v787 = env;
                                        if (NullPointerException.class == 0) {
                                            v784 = NativeSupport.raw(a1);
                                            // goto LABEL_700;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                }
                                // label LABEL_698:
                                v784 = NativeSupport.exceptionOccurred();
                                // goto LABEL_700;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_698;
                            }
                            v664 = Object.lookup();
                            v666 = env;
                            if (Class.class == 0) {
                                // goto LABEL_645;
                            }
                            v667 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v666 = env;
                            // label LABEL_645:
                            v679 = NativeSupport.raw(a1);
                            // goto LABEL_647;
                            NativeSupport.raw(a1, v667, 2, v670);
                            v674 = Object.methodType();
                            v676 = env;
                            if (self.findStatic == 0) {
                                v679 = NativeSupport.raw(a1);
                                // goto LABEL_647;
                            }
                            v808 = NativeSupport.raw(a1, aBxes);
                            v817 = v664.findStatic();
                            v741 = env;
                            v742 = NativeSupport.raw(a1, 3, Class.class, 0, v808, v674, MethodHandles.Lookup.class);
                            v741 = env;
                            NativeSupport.raw(a1, v742, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_662;
                            }
                            v747 = env;
                            if (Long.TYPE == 0) {
                                v760 = NativeSupport.raw(a1);
                                // goto LABEL_671;
                            }
                            v749 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v742[1] = v749;
                            v742[2] = Long.TYPE;
                            // label LABEL_662:
                            // label LABEL_671:
                            v732 = env;
                            // goto LABEL_672;
                            v741 = env;
                            v754 = NativeSupport.raw(a1, 3, Object.class, 0, v742);
                            v754[0] = v664;
                            v754[1] = "\u00dc";
                            v754[2] = v752;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_662;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_662;
                            }
                            v815 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_662;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_662;
                            }
                            v815 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_662;
                            }
                            v767 = NewGlobalRef(v815);
                            v815 = sub_46EF4360ED20(a1, 47232, v767);
                            // goto LABEL_676;
                            v760 = NativeSupport.raw(a1);
                            // goto LABEL_671;
                            // label LABEL_663:
                            v193 = NativeSupport.exceptionOccurred();
                            // goto LABEL_664;
                            v679 = NativeSupport.exceptionOccurred();
                            // label LABEL_647:
                            v180 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_703;
                            }
                            v737 = NativeSupport.raw(a1, v679, Pl.class);
                            // goto LABEL_673;
                            v525 = env;
                            if (Object.class == 0) {
                                // label LABEL_509:
                                v544 = NativeSupport.raw(a1);
                                // goto LABEL_510;
                            }
                            v538 = NativeSupport.raw(a1, 3, Object.class, 0, v526);
                            v538[0] = v405;
                            v538[1] = "\u00dc";
                            v538[2] = v536;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_464;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_464;
                            }
                            v815 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_464;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_464;
                            }
                            v815 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_464;
                            }
                            v596 = NewGlobalRef(v815);
                            v815 = sub_46EF4360ED20(a1, 47225, v596);
                        }
                        v509 = env;
                        v598 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v598[0] = v784;
                        v604 = Long.valueOf();
                        v598[1] = v604;
                        v605 = Long.valueOf();
                        v598[2] = v605;
                        v609 = InternalUtil.invokeSpread();
                        v611 = env;
                        if (NativeSupport.hasException()) {
                            v593 = NativeSupport.raw(a1);
                            // goto LABEL_688;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v609 != 0) {
                                Throw(v609);
                            } else {
                                v765 = env;
                                if (NullPointerException.class == 0) {
                                    v593 = NativeSupport.raw(a1);
                                    // goto LABEL_688;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // goto LABEL_667;
                        // label LABEL_629:
                        v593 = NativeSupport.raw(a1);
                        // goto LABEL_688;
                    }
                    // label LABEL_343:
                    // label LABEL_344:
                    // label LABEL_627:
                    return false;
                }
                // goto LABEL_190;
                // goto LABEL_216;
            }
            // label LABEL_190:
            v177 = NativeSupport.exceptionOccurred();
            // goto LABEL_217;
            v162 = env;
            v236 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
            v162 = env;
            NativeSupport.raw(a1, v236, 1, String.class);
            v162 = env;
            NativeSupport.raw(a1, v236, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_190;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v244 = env;
            if (self.findStatic != 0) {
                v796 = NativeSupport.raw(a1, aBxes);
                v817 = v234.findStatic();
                // goto LABEL_190;
                v162 = env;
                if (Class.class == 0) {
                    // goto LABEL_216;
                }
                v248 = NativeSupport.raw(a1, 3, Class.class, 0, v796, v242, MethodHandles.Lookup.class);
                v162 = env;
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                NativeSupport.raw(a1, v248, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                v253 = env;
                v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v248[1] = v255;
                v248[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                v258 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v162 = env;
                v260 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
                v260[0] = v234;
                v260[1] = "\u00e5";
                v260[2] = v258;
                v815 = InternalUtil.invokeMethodHandle();
                v815 = InternalUtil.spreadOf();
                v266 = NewGlobalRef(v815);
                v815 = sub_46EF4360ED20(a1, 47213, v266);
                // goto LABEL_134;
                // goto LABEL_190;
                // goto LABEL_216;
                v177 = NativeSupport.raw(a1);
            } else {
                v177 = NativeSupport.raw(a1);
            }
            // label LABEL_217:
            v180 = env;
            if ((NativeSupport.raw(a1, v177, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(47216, v815))) == 0) {
                    v269 = Object.lookup();
                    return false;
                    v271 = new Class[3];
                    v271[0] = MethodHandles.Lookup.class;
                    v271[1] = String.class;
                    v271[2] = MethodType.class;
                    v277 = MethodType.methodType();
                    return false;
                    v816 = v269.findStatic();
                    return false;
                    v282 = new Class[3];
                    v282[0] = Object.class;
                    v282[1] = Long.TYPE;
                    v282[2] = Long.TYPE;
                    v291 = MethodType.methodType();
                    v293 = new Object[3];
                    v293[0] = v269;
                    v293[1] = "\u00dc";
                    v293[2] = v291;
                    v815 = InternalUtil.invokeMethodHandle();
                    v815 = InternalUtil.spreadOf();
                    v230 = NewGlobalRef(v815);
                    // label LABEL_248:
                    v815 = sub_46EF4360ED20(a1, 47216, v230);
                    // goto LABEL_148;
                }
                // goto LABEL_148;
            }
            // goto LABEL_704;
            // goto LABEL_703;
            // label LABEL_216:
            v177 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        v816 = Object.lookup();
        v129 = new Class[3];
        v132 = env;
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v129[1] = String.class;
        v129[2] = MethodType.class;
        v137 = MethodType.methodType();
        v818 = v816.findStatic();
        v140 = new Class[3];
        v143 = env;
        NativeSupport.raw(a1, v140, 0, Object.class);
        v140[1] = Long.TYPE;
        v140[2] = Long.TYPE;
        v151 = MethodType.methodType();
        v153 = new Object[3];
        v153[0] = v816;
        v153[1] = "\u00e5";
        v153[2] = v151;
        v815 = InternalUtil.invokeMethodHandle();
        v815 = InternalUtil.spreadOf();
        v157 = NewGlobalRef(v815);
        v815 = sub_46EF4360ED20(a1, 47211, v157);
        // goto LABEL_35;
    }

    // native EA: 0x46ef39ad7640  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v47;
            long v51;
            long v55;
            long v63;
            long v65;
            long v72;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v98;
            long v101;
            long v106;
            long v120;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v146;
            long v153;
            long v155;
            long v156;
            long v159;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v173;

        v171 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_63;
        }
        v170 = arg0[0].longValue();
        v15 = hA.a ^ v170;
        if (((int)(NativeSupport.raw(47223, v166))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v167 = v63.findStatic();
            return;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "\u00dc";
            v88[2] = v86;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 47223, v94);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_63;
        }
        v27.j(self);
        if (((int)(NativeSupport.raw(47224, v166))) == 0) {
            v96 = Object.lookup();
            return;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            v168 = v96.findStatic();
            return;
            v173 = new Class[2];
            v173[0] = Long.TYPE;
            v173[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v96;
            v122[1] = "\u00dc";
            v122[2] = v120;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 47224, v126);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (v40 != 0) {
            v169 = v40.C(self);
            v170 = 26563;
            v171 = v15 ^ 0x272E46C471BCB745;
            if (((int)(NativeSupport.raw(47226, v166))) == 0) {
                v128 = Object.lookup();
                return;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return;
                v128.findStatic();
                v146 = new Class[2];
                v146[0] = Integer.TYPE;
                v146[1] = Long.TYPE;
                v153 = MethodType.methodType();
                v155 = new Object[3];
                v155[0] = v128;
                v156 = &aBxes[1];
                v155[1] = v156;
                v155[2] = v153;
                v166 = InternalUtil.invokeMethodHandle();
                v166 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(a1, 47226, v159);
            }
            v43 = new Object[2];
            v47 = Integer.valueOf();
            v43[0] = v47;
            v51 = Long.valueOf();
            v43[1] = v51;
            v55 = InternalUtil.invokeSpread();
            v170 = v55.intValue();
            self.l = (int)v170;
        } else {
            // label LABEL_63:
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39ad9430  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39ad9440  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7CA7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hA.c == 0) {
            // goto LABEL_206;
        }
        v158 = hA.c.get(v9);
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
        if (hA.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hA.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hA.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hA.b, v40, 2);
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
        if (hA.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hA.d.get(v158);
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
            if (((int)(NativeSupport.raw(47231, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 47231, v119);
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
            if (((int)(NativeSupport.raw(47233, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 47233, v125);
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
                        if (((int)(NativeSupport.raw(47235, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x410068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 47235, v155);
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
            if (hA.class == 0) {
                // goto LABEL_185;
            }
            if (hA.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hA.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hA.class, hA.d);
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
        if (hA.c == 0) {
            // goto LABEL_206;
        }
        v158 = hA.c.putIfAbsent(v9);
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

    // native EA: 0x46ef39adb720  ((IJIIJ)I)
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

    // native EA: 0x46ef39adb7f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hA.a(v73);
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

    // native EA: 0x46ef39adc3f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hA.class == 0) {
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
        if (((int)(NativeSupport.raw(47236, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 47236, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(47237, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 47237, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(47238, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 47238, v86);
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

    // native EA: 0x46ef39add660  ((JJ)I)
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
        if (hA.class == 0) {
            // goto LABEL_138;
        }
        if (hA.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hA.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hA.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hA.g[0] != 0) {
            // goto LABEL_7;
        }
        if (hA.class == 0) {
            // goto LABEL_138;
        }
        if (hA.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hA.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hA.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hA.f[0] != 0) && ((hA.f[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hA.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hA.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hA.f[0].toCharArray();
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
                        if (hA.class == 0) {
                            break;
                        }
                        if (hA.g == 0) {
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
                        if (hA.g == 0) {
                            // goto LABEL_135;
                        }
                        hA.g[(int)v6] = v50;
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

    // native EA: 0x46ef39ade520  (()V)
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
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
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
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            Object[] v634 = new Object[2];
            Object[] v636 = new Object[4];
            Object[] v638 = new Object[4];
            Object[] v640 = new Object[5];
            Object[] v643 = new Object[5];
            Object[] v646 = new Object[5];
            Object[] v649 = new Object[5];
            Object[] v652 = new Object[5];
            Object[] v655 = new Object[5];
            Object[] v658 = new Object[5];
            Object[] v661 = new Object[5];
            Object[] v664 = new Object[5];
            Object[] v667 = new Object[5];
            Object[] v670 = new Object[5];
            Object[] v673 = new Object[5];
            Object[] v676 = new Object[5];
            Object[] v679 = new Object[5];
            Object[] v682 = new Object[5];
            Object[] v684 = new Object[6];
            Object[] v686 = new Object[6];
            Object[] v688 = new Object[6];
            Object[] v690 = new Object[8];
            Object[] v693 = new Object[8];
            Object[] v706 = new Object[8];
            Object[] v709 = new Object[8];
            Object[] v712 = new Object[8];
            Object[] v715 = new Object[8];
            Object[] v718 = new Object[8];
            Object[] v731 = new Object[4];
            Object[] v732 = new Object[6];
            Object[] v733 = new Object[6];
            Object[] v734 = new Object[6];
            Object[] v735 = new Object[6];
            Object[] v736 = new Object[6];
            Object[] v737 = new Object[6];
            Object[] v738 = new Object[6];
            Object[] v739 = new Object[6];
            Object[] v740 = new Object[6];
            Object[] v741 = new Object[6];
            Object[] v742 = new Object[6];
            Object[] v743 = new Object[6];
            Object[] v744 = new Object[6];
            Object[] v745 = new Object[6];
            Object[] v746 = new Object[6];
            Object[] v747 = new Object[6];
            Object[] v748 = new Object[6];
            Object[] v749 = new Object[6];
            Object[] v750 = new Object[6];
            Object[] v751 = new Object[6];
            Object[] v752 = new Object[6];
            Object[] v753 = new Object[8];
            Object[] v754 = new Object[11];
            Object[] v756 = new Object[14];

        if (((int)(NativeSupport.raw(47239, v495))) != 0) {
            if (hA.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x60052000A007B);
            v495 = v35.intern();
            v37 = NewGlobalRef(v495);
            v495 = sub_46EF4360ED20(env, 47239, v37);
            if (hA.f != 0) {
                // label LABEL_7:
                hA.f[0] = v495;
                if (((int)(NativeSupport.raw(47240, v494))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x61000900010036);
                    v494 = v39.intern();
                    v41 = NewGlobalRef(v494);
                    v494 = sub_46EF4360ED20(env, 47240, v41);
                }
                hA.f[1] = v494;
                if (((int)(NativeSupport.raw(47241, v493))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x7D006B00680006);
                    v493 = v42.intern();
                    v44 = NewGlobalRef(v493);
                    v493 = sub_46EF4360ED20(env, 47241, v44);
                }
                hA.f[2] = v493;
                if (((int)(NativeSupport.raw(47242, v492))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x350010000D0064);
                    v492 = v45.intern();
                    v47 = NewGlobalRef(v492);
                    v492 = sub_46EF4360ED20(env, 47242, v47);
                }
                hA.f[3] = v492;
                hA.f[4] = Integer.TYPE;
                if (((int)(NativeSupport.raw(47243, v491))) != 0) {
                    if (hA.g != 0) {
                        // label LABEL_26:
                        hA.g[4] = v491;
                        if (((int)(NativeSupport.raw(47244, v490))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x180041001F004D);
                            v490 = v51.intern();
                            v53 = NewGlobalRef(v490);
                            v490 = sub_46EF4360ED20(env, 47244, v53);
                        }
                        hA.f[5] = v490;
                        if (((int)(NativeSupport.raw(47245, v489))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x420036001F0002);
                            v489 = v54.intern();
                            v56 = NewGlobalRef(v489);
                            v489 = sub_46EF4360ED20(env, 47245, v56);
                        }
                        hA.f[6] = v489;
                        if (((int)(NativeSupport.raw(47246, v488))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x300073007B0066);
                            v488 = v57.intern();
                            v59 = NewGlobalRef(v488);
                            v488 = sub_46EF4360ED20(env, 47246, v59);
                        }
                        hA.f[7] = v488;
                        if (((int)(NativeSupport.raw(47247, v487))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0xA006700790007);
                            v487 = v60.intern();
                            v62 = NewGlobalRef(v487);
                            v487 = sub_46EF4360ED20(env, 47247, v62);
                        }
                        hA.f[8] = v487;
                        hA.f[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(47248, v486))) != 0) {
                            if (hA.g != 0) {
                                // goto LABEL_48;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v486 = v63.intern();
                            v65 = NewGlobalRef(v486);
                            v486 = sub_46EF4360ED20(env, 47248, v65);
                            if (hA.g != 0) {
                                // label LABEL_48:
                                hA.g[9] = v486;
                                if (((int)(NativeSupport.raw(47249, v485))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x2D005900490062);
                                    v485 = v66.intern();
                                    v68 = NewGlobalRef(v485);
                                    v485 = sub_46EF4360ED20(env, 47249, v68);
                                }
                                hA.f[10] = v485;
                                if (((int)(NativeSupport.raw(47250, v484))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x6C007700480043);
                                    v484 = v69.intern();
                                    v71 = NewGlobalRef(v484);
                                    v484 = sub_46EF4360ED20(env, 47250, v71);
                                }
                                hA.f[11] = v484;
                                if (((int)(NativeSupport.raw(47251, v483))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x46004300090063);
                                    v483 = v72.intern();
                                    v74 = NewGlobalRef(v483);
                                    v483 = sub_46EF4360ED20(env, 47251, v74);
                                }
                                hA.f[12] = v483;
                                if (((int)(NativeSupport.raw(47252, v482))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x77003300750072);
                                    v482 = v75.intern();
                                    v77 = NewGlobalRef(v482);
                                    v482 = sub_46EF4360ED20(env, 47252, v77);
                                }
                                hA.f[13] = v482;
                                if (((int)(NativeSupport.raw(47253, v481))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x47000100230012);
                                    v481 = v78.intern();
                                    v80 = NewGlobalRef(v481);
                                    v481 = sub_46EF4360ED20(env, 47253, v80);
                                }
                                hA.f[14] = v481;
                                if (((int)(NativeSupport.raw(47254, v480))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x210027005E0068);
                                    v480 = v81.intern();
                                    v83 = NewGlobalRef(v480);
                                    v480 = sub_46EF4360ED20(env, 47254, v83);
                                }
                                hA.f[15] = v480;
                                if (((int)(NativeSupport.raw(47256, v479))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x42004C006F007C);
                                    v479 = v85.intern();
                                    v87 = NewGlobalRef(v479);
                                    v479 = sub_46EF4360ED20(env, 47256, v87);
                                }
                                hA.f[16] = v479;
                                if (((int)(NativeSupport.raw(47257, v478))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x2E005E004E007F);
                                    v478 = v89.intern();
                                    v91 = NewGlobalRef(v478);
                                    v478 = sub_46EF4360ED20(env, 47257, v91);
                                }
                                hA.f[17] = v478;
                                if (((int)(NativeSupport.raw(47258, v477))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x3400060074003E);
                                    v477 = v93.intern();
                                    v95 = NewGlobalRef(v477);
                                    v477 = sub_46EF4360ED20(env, 47258, v95);
                                }
                                hA.f[18] = v477;
                                if (((int)(NativeSupport.raw(47259, v476))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x13003100230009);
                                    v476 = v97.intern();
                                    v99 = NewGlobalRef(v476);
                                    v476 = sub_46EF4360ED20(env, 47259, v99);
                                }
                                hA.f[19] = v476;
                                if (((int)(NativeSupport.raw(47261, v475))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x5E005B003D002C);
                                    v475 = v101.intern();
                                    v103 = NewGlobalRef(v475);
                                    v475 = sub_46EF4360ED20(env, 47261, v103);
                                }
                                hA.f[20] = v475;
                                if (((int)(NativeSupport.raw(47262, v474))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x44000A00260026);
                                    v474 = v105.intern();
                                    v107 = NewGlobalRef(v474);
                                    v474 = sub_46EF4360ED20(env, 47262, v107);
                                }
                                hA.f[21] = v474;
                                if (((int)(NativeSupport.raw(47263, v473))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x24005D007C0070);
                                    v473 = v109.intern();
                                    v111 = NewGlobalRef(v473);
                                    v473 = sub_46EF4360ED20(env, 47263, v111);
                                }
                                hA.f[22] = v473;
                                if (((int)(NativeSupport.raw(47264, v472))) != 0) {
                                } else {
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x3E00620055003C);
                                    v472 = v113.intern();
                                    v115 = NewGlobalRef(v472);
                                    v472 = sub_46EF4360ED20(env, 47264, v115);
                                }
                                hA.f[23] = v472;
                                if (((int)(NativeSupport.raw(47265, v471))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v471 = v117.intern();
                                    v119 = NewGlobalRef(v471);
                                    v471 = sub_46EF4360ED20(env, 47265, v119);
                                }
                                hA.f[24] = v471;
                                if (((int)(NativeSupport.raw(47266, v470))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(&0x780078004C);
                                    v470 = v121.intern();
                                    v123 = NewGlobalRef(v470);
                                    v470 = sub_46EF4360ED20(env, 47266, v123);
                                }
                                hA.f[25] = v470;
                                if (((int)(NativeSupport.raw(47267, v469))) != 0) {
                                } else {
                                    __rdtsc();
                                    v125 = NativeSupport.newString(&0x6A003200530053);
                                    v469 = v125.intern();
                                    v127 = NewGlobalRef(v469);
                                    v469 = sub_46EF4360ED20(env, 47267, v127);
                                }
                                hA.f[26] = v469;
                                if (((int)(NativeSupport.raw(47268, v468))) != 0) {
                                } else {
                                    __rdtsc();
                                    v129 = NativeSupport.newString(&0x7900530042004E);
                                    v468 = v129.intern();
                                    v131 = NewGlobalRef(v468);
                                    v468 = sub_46EF4360ED20(env, 47268, v131);
                                }
                                hA.f[27] = v468;
                                if (((int)(NativeSupport.raw(47269, v467))) != 0) {
                                } else {
                                    __rdtsc();
                                    v133 = NativeSupport.newString(&0x3800020063000E);
                                    v467 = v133.intern();
                                    v135 = NewGlobalRef(v467);
                                    v467 = sub_46EF4360ED20(env, 47269, v135);
                                }
                                hA.f[28] = v467;
                                if (((int)(NativeSupport.raw(47270, v466))) != 0) {
                                } else {
                                    __rdtsc();
                                    v137 = NativeSupport.newString(&0x58006E000D0062);
                                    v466 = v137.intern();
                                    v139 = NewGlobalRef(v466);
                                    v466 = sub_46EF4360ED20(env, 47270, v139);
                                }
                                hA.f[29] = v466;
                                if (((int)(NativeSupport.raw(47271, v465))) != 0) {
                                } else {
                                    __rdtsc();
                                    v141 = NativeSupport.newString(&0x57002C000E0001);
                                    v465 = v141.intern();
                                    v143 = NewGlobalRef(v465);
                                    v465 = sub_46EF4360ED20(env, 47271, v143);
                                }
                                hA.f[30] = v465;
                                if (((int)(NativeSupport.raw(47272, v464))) != 0) {
                                } else {
                                    __rdtsc();
                                    v145 = NativeSupport.newString(&0x260062006F0027);
                                    v464 = v145.intern();
                                    v147 = NewGlobalRef(v464);
                                    v464 = sub_46EF4360ED20(env, 47272, v147);
                                }
                                hA.f[31] = v464;
                                if (((int)(NativeSupport.raw(47273, v463))) != 0) {
                                } else {
                                    __rdtsc();
                                    v149 = NativeSupport.newString(&0x280054003D0049);
                                    v463 = v149.intern();
                                    v151 = NewGlobalRef(v463);
                                    v463 = sub_46EF4360ED20(env, 47273, v151);
                                }
                                hA.f[32] = v463;
                                if (((int)(NativeSupport.raw(47274, v462))) != 0) {
                                } else {
                                    __rdtsc();
                                    v153 = NativeSupport.newString(&0x59006D00020059);
                                    v462 = v153.intern();
                                    v155 = NewGlobalRef(v462);
                                    v462 = sub_46EF4360ED20(env, 47274, v155);
                                }
                                hA.f[33] = v462;
                                if (((int)(NativeSupport.raw(47275, v461))) != 0) {
                                } else {
                                    __rdtsc();
                                    v157 = NativeSupport.newString(&0x51005100660077);
                                    v461 = v157.intern();
                                    v159 = NewGlobalRef(v461);
                                    v461 = sub_46EF4360ED20(env, 47275, v159);
                                }
                                hA.f[34] = v461;
                                if (((int)(NativeSupport.raw(47276, v460))) != 0) {
                                } else {
                                    __rdtsc();
                                    v161 = NativeSupport.newString(&0x45007C0044005C);
                                    v460 = v161.intern();
                                    v163 = NewGlobalRef(v460);
                                    v460 = sub_46EF4360ED20(env, 47276, v163);
                                }
                                hA.f[35] = v460;
                                if (((int)(NativeSupport.raw(47277, v459))) != 0) {
                                } else {
                                    __rdtsc();
                                    v165 = NativeSupport.newString(&2228349);
                                    v459 = v165.intern();
                                    v167 = NewGlobalRef(v459);
                                    v459 = sub_46EF4360ED20(env, 47277, v167);
                                }
                                hA.f[36] = v459;
                                if (((int)(NativeSupport.raw(47278, v458))) != 0) {
                                } else {
                                    __rdtsc();
                                    v169 = NativeSupport.newString(&0x70006600670070);
                                    v458 = v169.intern();
                                    v171 = NewGlobalRef(v458);
                                    v458 = sub_46EF4360ED20(env, 47278, v171);
                                }
                                hA.f[37] = v458;
                                if (((int)(NativeSupport.raw(47279, v457))) != 0) {
                                } else {
                                    __rdtsc();
                                    v173 = NativeSupport.newString(&0x47004B00240069);
                                    v457 = v173.intern();
                                    v175 = NewGlobalRef(v457);
                                    v457 = sub_46EF4360ED20(env, 47279, v175);
                                }
                                hA.f[38] = v457;
                                if (((int)(NativeSupport.raw(47280, v456))) != 0) {
                                } else {
                                    __rdtsc();
                                    v177 = NativeSupport.newString(&0xD003D00670020);
                                    v456 = v177.intern();
                                    v179 = NewGlobalRef(v456);
                                    v456 = sub_46EF4360ED20(env, 47280, v179);
                                }
                                hA.f[39] = v456;
                                if (((int)(NativeSupport.raw(47281, v455))) != 0) {
                                } else {
                                    __rdtsc();
                                    v181 = NativeSupport.newString(&0x53006000700022);
                                    v455 = v181.intern();
                                    v183 = NewGlobalRef(v455);
                                    v455 = sub_46EF4360ED20(env, 47281, v183);
                                }
                                hA.f[40] = v455;
                                if (((int)(NativeSupport.raw(47282, v454))) != 0) {
                                } else {
                                    __rdtsc();
                                    v185 = NativeSupport.newString(&0x23007200360063);
                                    v454 = v185.intern();
                                    v187 = NewGlobalRef(v454);
                                    v454 = sub_46EF4360ED20(env, 47282, v187);
                                }
                                hA.f[41] = v454;
                                if (((int)(NativeSupport.raw(47283, v453))) != 0) {
                                } else {
                                    __rdtsc();
                                    v189 = NativeSupport.newString(&0x77006E007F);
                                    v453 = v189.intern();
                                    v191 = NewGlobalRef(v453);
                                    v453 = sub_46EF4360ED20(env, 47283, v191);
                                }
                                hA.f[42] = v453;
                                if (((int)(NativeSupport.raw(47284, v452))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v193 = NativeSupport.newString(stack);
                                    v452 = v193.intern();
                                    v195 = NewGlobalRef(v452);
                                    v452 = sub_46EF4360ED20(env, 47284, v195);
                                }
                                hA.f[43] = v452;
                                if (((int)(NativeSupport.raw(47285, v451))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v197 = NativeSupport.newString(stack);
                                    v451 = v197.intern();
                                    v199 = NewGlobalRef(v451);
                                    v451 = sub_46EF4360ED20(env, 47285, v199);
                                }
                                hA.f[44] = v451;
                                if (((int)(NativeSupport.raw(47286, v450))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v201 = NativeSupport.newString(stack);
                                    v450 = v201.intern();
                                    v203 = NewGlobalRef(v450);
                                    v450 = sub_46EF4360ED20(env, 47286, v203);
                                }
                                hA.f[45] = v450;
                                if (((int)(NativeSupport.raw(47287, v449))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    v449 = v205.intern();
                                    v207 = NewGlobalRef(v449);
                                    v449 = sub_46EF4360ED20(env, 47287, v207);
                                }
                                hA.f[46] = v449;
                                if (((int)(NativeSupport.raw(47288, v448))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v209 = NativeSupport.newString(stack);
                                    v448 = v209.intern();
                                    v211 = NewGlobalRef(v448);
                                    v448 = sub_46EF4360ED20(env, 47288, v211);
                                }
                                hA.f[47] = v448;
                                if (((int)(NativeSupport.raw(47289, v447))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v213 = NativeSupport.newString(stack);
                                    v447 = v213.intern();
                                    v215 = NewGlobalRef(v447);
                                    v447 = sub_46EF4360ED20(env, 47289, v215);
                                }
                                hA.f[48] = v447;
                                if (((int)(NativeSupport.raw(47290, v446))) != 0) {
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
                                    v217 = NativeSupport.newString(&0x15006A00440070);
                                    v446 = v217.intern();
                                    v219 = NewGlobalRef(v446);
                                    v446 = sub_46EF4360ED20(env, 47290, v219);
                                }
                                hA.f[49] = v446;
                                if (((int)(NativeSupport.raw(47291, v445))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v221 = NativeSupport.newString(stack);
                                    v445 = v221.intern();
                                    v223 = NewGlobalRef(v445);
                                    v445 = sub_46EF4360ED20(env, 47291, v223);
                                }
                                hA.f[50] = v445;
                                if (((int)(NativeSupport.raw(47292, v444))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v225 = NativeSupport.newString(stack);
                                    v444 = v225.intern();
                                    v227 = NewGlobalRef(v444);
                                    v444 = sub_46EF4360ED20(env, 47292, v227);
                                }
                                hA.f[51] = v444;
                                if (((int)(NativeSupport.raw(47293, v443))) != 0) {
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
                                    v229 = NativeSupport.newString(stack);
                                    v443 = v229.intern();
                                    v231 = NewGlobalRef(v443);
                                    v443 = sub_46EF4360ED20(env, 47293, v231);
                                }
                                hA.f[52] = v443;
                                if (((int)(NativeSupport.raw(47294, v442))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v233 = NativeSupport.newString(stack);
                                    v442 = v233.intern();
                                    v235 = NewGlobalRef(v442);
                                    v442 = sub_46EF4360ED20(env, 47294, v235);
                                }
                                hA.f[53] = v442;
                                if (((int)(NativeSupport.raw(47295, v441))) != 0) {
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
                                    v237 = NativeSupport.newString(stack);
                                    v441 = v237.intern();
                                    v239 = NewGlobalRef(v441);
                                    v441 = sub_46EF4360ED20(env, 47295, v239);
                                }
                                hA.f[54] = v441;
                                if (((int)(NativeSupport.raw(47296, v440))) != 0) {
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
                                    v241 = NativeSupport.newString(stack);
                                    v440 = v241.intern();
                                    v243 = NewGlobalRef(v440);
                                    v440 = sub_46EF4360ED20(env, 47296, v243);
                                }
                                hA.f[55] = v440;
                                if (((int)(NativeSupport.raw(47297, v439))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v245 = NativeSupport.newString(stack);
                                    v439 = v245.intern();
                                    v247 = NewGlobalRef(v439);
                                    v439 = sub_46EF4360ED20(env, 47297, v247);
                                }
                                hA.f[56] = v439;
                                if (((int)(NativeSupport.raw(47298, v438))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v249 = NativeSupport.newString(stack);
                                    v438 = v249.intern();
                                    v251 = NewGlobalRef(v438);
                                    v438 = sub_46EF4360ED20(env, 47298, v251);
                                }
                                hA.f[57] = v438;
                                if (((int)(NativeSupport.raw(47299, v437))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v253 = NativeSupport.newString(stack);
                                    v437 = v253.intern();
                                    v255 = NewGlobalRef(v437);
                                    v437 = sub_46EF4360ED20(env, 47299, v255);
                                }
                                hA.f[58] = v437;
                                if (((int)(NativeSupport.raw(47300, v436))) != 0) {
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
                                    v257 = NativeSupport.newString(stack);
                                    v436 = v257.intern();
                                    v259 = NewGlobalRef(v436);
                                    v436 = sub_46EF4360ED20(env, 47300, v259);
                                }
                                hA.f[59] = v436;
                                if (((int)(NativeSupport.raw(47301, v435))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v261 = NativeSupport.newString(stack);
                                    v435 = v261.intern();
                                    v263 = NewGlobalRef(v435);
                                    v435 = sub_46EF4360ED20(env, 47301, v263);
                                }
                                hA.f[60] = v435;
                                if (((int)(NativeSupport.raw(47302, v434))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v265 = NativeSupport.newString(stack);
                                    v434 = v265.intern();
                                    v267 = NewGlobalRef(v434);
                                    v434 = sub_46EF4360ED20(env, 47302, v267);
                                }
                                hA.f[61] = v434;
                                if (((int)(NativeSupport.raw(47303, v433))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v269 = NativeSupport.newString(stack);
                                    v433 = v269.intern();
                                    v271 = NewGlobalRef(v433);
                                    v433 = sub_46EF4360ED20(env, 47303, v271);
                                }
                                hA.f[62] = v433;
                                if (((int)(NativeSupport.raw(47304, v432))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v273 = NativeSupport.newString(stack);
                                    v432 = v273.intern();
                                    v275 = NewGlobalRef(v432);
                                    v432 = sub_46EF4360ED20(env, 47304, v275);
                                }
                                hA.f[63] = v432;
                                if (((int)(NativeSupport.raw(47305, v431))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v277 = NativeSupport.newString(stack);
                                    v431 = v277.intern();
                                    v279 = NewGlobalRef(v431);
                                    v431 = sub_46EF4360ED20(env, 47305, v279);
                                }
                                hA.f[64] = v431;
                                if (((int)(NativeSupport.raw(47306, v430))) != 0) {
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
                                    v281 = NativeSupport.newString(stack);
                                    v430 = v281.intern();
                                    v283 = NewGlobalRef(v430);
                                    v430 = sub_46EF4360ED20(env, 47306, v283);
                                }
                                hA.f[65] = v430;
                                if (((int)(NativeSupport.raw(47307, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v285 = NativeSupport.newString(stack);
                                    v429 = v285.intern();
                                    v287 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 47307, v287);
                                }
                                hA.f[66] = v429;
                                if (((int)(NativeSupport.raw(47308, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v289 = NativeSupport.newString(stack);
                                    v428 = v289.intern();
                                    v291 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 47308, v291);
                                }
                                hA.f[67] = v428;
                                if (((int)(NativeSupport.raw(47309, v427))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v293 = NativeSupport.newString(stack);
                                    v427 = v293.intern();
                                    v295 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 47309, v295);
                                }
                                hA.f[68] = v427;
                                if (((int)(NativeSupport.raw(47310, v426))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v297 = NativeSupport.newString(stack);
                                    v426 = v297.intern();
                                    v299 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 47310, v299);
                                }
                                hA.f[69] = v426;
                                if (((int)(NativeSupport.raw(47311, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v301 = NativeSupport.newString(stack);
                                    v425 = v301.intern();
                                    v303 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 47311, v303);
                                }
                                hA.f[70] = v425;
                                if (((int)(NativeSupport.raw(47312, v424))) != 0) {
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
                                    v305 = NativeSupport.newString(stack);
                                    v424 = v305.intern();
                                    v307 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 47312, v307);
                                }
                                hA.f[71] = v424;
                                if (((int)(NativeSupport.raw(47313, v423))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v309 = NativeSupport.newString(stack);
                                    v423 = v309.intern();
                                    v311 = NewGlobalRef(v423);
                                    v423 = sub_46EF4360ED20(env, 47313, v311);
                                }
                                hA.f[72] = v423;
                                if (((int)(NativeSupport.raw(47314, v422))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v313 = NativeSupport.newString(stack);
                                    v422 = v313.intern();
                                    v315 = NewGlobalRef(v422);
                                    v422 = sub_46EF4360ED20(env, 47314, v315);
                                }
                                hA.f[73] = v422;
                                if (((int)(NativeSupport.raw(47315, v421))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v317 = NativeSupport.newString(stack);
                                    v421 = v317.intern();
                                    v319 = NewGlobalRef(v421);
                                    v421 = sub_46EF4360ED20(env, 47315, v319);
                                }
                                hA.f[74] = v421;
                                if (((int)(NativeSupport.raw(47316, v420))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v321 = NativeSupport.newString(stack);
                                    v420 = v321.intern();
                                    v323 = NewGlobalRef(v420);
                                    v420 = sub_46EF4360ED20(env, 47316, v323);
                                }
                                hA.f[75] = v420;
                                if (((int)(NativeSupport.raw(47317, v419))) != 0) {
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
                                    v325 = NativeSupport.newString(&0x79005C00090020);
                                    v419 = v325.intern();
                                    v327 = NewGlobalRef(v419);
                                    v419 = sub_46EF4360ED20(env, 47317, v327);
                                }
                                hA.f[76] = v419;
                                if (((int)(NativeSupport.raw(47318, v418))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v329 = NativeSupport.newString(stack);
                                    v418 = v329.intern();
                                    v331 = NewGlobalRef(v418);
                                    v418 = sub_46EF4360ED20(env, 47318, v331);
                                }
                                hA.f[77] = v418;
                                if (((int)(NativeSupport.raw(47319, v417))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v333 = NativeSupport.newString(stack);
                                    v417 = v333.intern();
                                    v335 = NewGlobalRef(v417);
                                    v417 = sub_46EF4360ED20(env, 47319, v335);
                                }
                                hA.f[78] = v417;
                                if (((int)(NativeSupport.raw(47320, v416))) != 0) {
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
                                    v337 = NativeSupport.newString(stack);
                                    v416 = v337.intern();
                                    v339 = NewGlobalRef(v416);
                                    v416 = sub_46EF4360ED20(env, 47320, v339);
                                }
                                hA.f[79] = v416;
                                if (((int)(NativeSupport.raw(47321, v415))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v341 = NativeSupport.newString(stack);
                                    v415 = v341.intern();
                                    v343 = NewGlobalRef(v415);
                                    v415 = sub_46EF4360ED20(env, 47321, v343);
                                }
                                hA.f[80] = v415;
                                if (((int)(NativeSupport.raw(47322, v414))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v345 = NativeSupport.newString(stack);
                                    v414 = v345.intern();
                                    v347 = NewGlobalRef(v414);
                                    v414 = sub_46EF4360ED20(env, 47322, v347);
                                }
                                hA.f[81] = v414;
                                if (((int)(NativeSupport.raw(47323, v413))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v349 = NativeSupport.newString(stack);
                                    v413 = v349.intern();
                                    v351 = NewGlobalRef(v413);
                                    v413 = sub_46EF4360ED20(env, 47323, v351);
                                }
                                hA.f[82] = v413;
                                if (((int)(NativeSupport.raw(47325, v412))) != 0) {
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
                                    v353 = NativeSupport.newString(stack);
                                    v412 = v353.intern();
                                    v355 = NewGlobalRef(v412);
                                    v412 = sub_46EF4360ED20(env, 47325, v355);
                                }
                                hA.f[83] = v412;
                                if (((int)(NativeSupport.raw(47326, v411))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v357 = NativeSupport.newString(stack);
                                    v411 = v357.intern();
                                    v359 = NewGlobalRef(v411);
                                    v411 = sub_46EF4360ED20(env, 47326, v359);
                                }
                                hA.f[84] = v411;
                                if (((int)(NativeSupport.raw(47328, v410))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v361 = NativeSupport.newString(stack);
                                    v410 = v361.intern();
                                    v363 = NewGlobalRef(v410);
                                    v410 = sub_46EF4360ED20(env, 47328, v363);
                                }
                                hA.f[85] = v410;
                                if (((int)(NativeSupport.raw(47329, v409))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v365 = NativeSupport.newString(stack);
                                    v409 = v365.intern();
                                    v367 = NewGlobalRef(v409);
                                    v409 = sub_46EF4360ED20(env, 47329, v367);
                                }
                                hA.f[86] = v409;
                                if (((int)(NativeSupport.raw(47331, v408))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v369 = NativeSupport.newString(stack);
                                    v408 = v369.intern();
                                    v371 = NewGlobalRef(v408);
                                    v408 = sub_46EF4360ED20(env, 47331, v371);
                                }
                                hA.f[87] = v408;
                                if (((int)(NativeSupport.raw(47332, v407))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v373 = NativeSupport.newString(stack);
                                    v407 = v373.intern();
                                    v375 = NewGlobalRef(v407);
                                    v407 = sub_46EF4360ED20(env, 47332, v375);
                                }
                                hA.f[88] = v407;
                                if (((int)(NativeSupport.raw(47334, v406))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v377 = NativeSupport.newString(stack);
                                    v406 = v377.intern();
                                    v379 = NewGlobalRef(v406);
                                    v406 = sub_46EF4360ED20(env, 47334, v379);
                                }
                                hA.f[89] = v406;
                                if (((int)(NativeSupport.raw(47335, v405))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v381 = NativeSupport.newString(stack);
                                    v405 = v381.intern();
                                    v383 = NewGlobalRef(v405);
                                    v405 = sub_46EF4360ED20(env, 47335, v383);
                                }
                                hA.f[90] = v405;
                                if (((int)(NativeSupport.raw(47337, v404))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v385 = NativeSupport.newString(stack);
                                    v404 = v385.intern();
                                    v387 = NewGlobalRef(v404);
                                    v404 = sub_46EF4360ED20(env, 47337, v387);
                                }
                                hA.f[91] = v404;
                                if (((int)(NativeSupport.raw(47339, v403))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v389 = NativeSupport.newString(stack);
                                    v403 = v389.intern();
                                    v391 = NewGlobalRef(v403);
                                    v403 = sub_46EF4360ED20(env, 47339, v391);
                                }
                                hA.f[92] = v403;
                                if (((int)(NativeSupport.raw(47340, v402))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v393 = NativeSupport.newString(stack);
                                    v402 = v393.intern();
                                    v395 = NewGlobalRef(v402);
                                    v402 = sub_46EF4360ED20(env, 47340, v395);
                                }
                                hA.f[93] = v402;
                                if (((int)(NativeSupport.raw(47341, v401))) != 0) {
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
                                    v397 = NativeSupport.newString(stack);
                                    v401 = v397.intern();
                                    v399 = NewGlobalRef(v401);
                                    v401 = sub_46EF4360ED20(env, 47341, v399);
                                }
                                hA.f[94] = v401;
                                return;
                            }
                        }
                        // label LABEL_111:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v491 = v48.intern();
                    v50 = NewGlobalRef(v491);
                    v491 = sub_46EF4360ED20(env, 47243, v50);
                    if (hA.g != 0) {
                        // goto LABEL_26;
                    }
                }
                // goto LABEL_111;
            }
        }
        // goto LABEL_111;
    }

    // native EA: 0x46ef39ae78e0  ((JJ)Ljava/lang/Class;)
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

        v53 = hA.a(arg0);
        v54 = v53;
        if (hA.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hA.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hA.f[0] == 0) || (v15 = hA.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hA.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hA.class == 0) {
            // goto LABEL_41;
        }
        if (hA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hA.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hA.class, hA.g);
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
        if (hA.class == 0) {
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
        if (hA.class == 0) {
            // goto LABEL_41;
        }
        if (hA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hA.class, hA.f);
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

    // native EA: 0x46ef39ae80c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39ae8540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        v30 = hA.a(arg0);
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
                if (hA.class == 0) {
                    // goto LABEL_4;
                }
                if (hA.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hA.b(v30);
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

    // native EA: 0x46ef39ae8920  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        v150 = hA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hA.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hA.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hA.f[0] != 0) {
            v16 = hA.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hA.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hA.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hA.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hA.g[0] != 0) {
                        v150 = hA.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hA.g[0] != 0) {
                            v150 = hA.g[0].substring(v151);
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
                            if (hA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hA.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hA.b(v150);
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
                            if (hA.g[0] != 0) {
                                v150 = hA.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hA.g[0] != 0) {
                                    v150 = hA.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hA.g[0] != 0) {
                                        v150 = hA.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hA.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hA.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hA.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hA.f == 0) {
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
                                                if (hA.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hA.f[(int)v151] = v124;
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
                                                        if (hA.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hA.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hA.b(v150);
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
                                            if (hA.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hA.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(47255, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 47255, v94);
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
                                                if (((int)(NativeSupport.raw(47260, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 47260, v148);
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
                                            if (hA.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hA.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hA.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hA.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hA.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hA.b(&0xAD5B6B04AE8F4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hA.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hA.class == 0) {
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
        v108 = hA.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hA.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hA.f[0].getKey();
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

    // native EA: 0x46ef39aea900  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39aeb080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        v37 = hA.a(arg0);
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
                if (hA.class == 0) {
                    // goto LABEL_4;
                }
                if (hA.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hA.b(v37);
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

    // native EA: 0x46ef39aeb4e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        v315 = hA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hA.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hA.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hA.f[0] == 0) || (v16 = hA.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hA.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hA.f[0] != 0) {
                v315 = hA.f[0].getKey();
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
        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.b == 0) {
            // goto LABEL_4;
        }
        v315 = hA.b(v315);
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
                if (hA.class == 0) {
                    // goto LABEL_4;
                }
                if (hA.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hA.b(v315);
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
        if (hA.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hA.a == 0) {
                // goto LABEL_4;
            }
            v315 = hA.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(47346, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 47346, v105);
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
                v315 = hA.b(&0xAD5B6B04AE8F4);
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
                            if (hA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hA.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hA.b(v315);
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
                        if (hA.f == 0) {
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
                        if (hA.f == 0) {
                            // goto LABEL_289;
                        }
                        hA.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(47348, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 47348, v172);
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
                        if (((int)(NativeSupport.raw(47349, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 47349, v197);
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
                        if (hA.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hA.f[0].getName();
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
                        if (hA.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hA.f[0].getName();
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
                                if (((int)(NativeSupport.raw(47350, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 47350, v223);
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
                        if (hA.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hA.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hA.b(&0xAD5B6B04AE8F4);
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
            if (hA.class == 0) {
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

    // native EA: 0x46ef39aeea00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 208)) > 0x28) || (, !(_bittest64(&0x10010000001, (int)(v139 + 48))))) {
            if (((int)v139) != 66) {
                if (hA.class == 0) {
                    // goto LABEL_19;
                }
                if (hA.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hA.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hA.class, hA.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hA.f == 0) {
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
                v139 = NativeSupport.raw(a1, hA.class, hA.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hA.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hA.class, hA.a, arg4);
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
                                    if (v139 == 220) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 229) {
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
        if (hA.class == 0) {
            // goto LABEL_19;
        }
        if (hA.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hA.class, hA.c, arg4);
        v20 = env;
        if (hA.f == 0) {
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
        v139 = NativeSupport.raw(a1, hA.class, hA.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hA.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hA.class, hA.a, arg4);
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
                            case 66:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 236:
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
        if (((int)(NativeSupport.raw(47351, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 47351, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(47352, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 47352, v111);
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
        if (((int)(NativeSupport.raw(47353, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 47353, v114);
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

    // native EA: 0x46ef39af0820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hA.a(arg0);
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

    // native EA: 0x46ef39af0ea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hA.class == 0) {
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
        if (hA.class == 0) {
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
        if (((int)(NativeSupport.raw(47344, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 47344, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(47345, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 47345, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(47347, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 47347, v79);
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
            super.<init>(v86, hA.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39af2050  (()V)
    // lift confidence: low
    private static void _edd4338c089bb1cda82363d5dd918b05() {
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
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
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
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[53];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Uy == 0) {
            // goto LABEL_4;
        }
        v218 = odd.Uy(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        hA.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 95;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hA.f == 0) {
            // goto LABEL_4;
        }
        hA.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 95;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (hA.g == 0) {
            // goto LABEL_4;
        }
        hA.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        hA.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.class == 0) {
            // goto LABEL_4;
        }
        if (hA.d == 0) {
            // goto LABEL_4;
        }
        hA.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hA.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hA.a ^ 0x5D9F6E1C1119;
        if (((int)(NativeSupport.raw(47354, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 47354, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(47355, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 47355, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(hA.a);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 24;
            v71 = new long[24];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(47356, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 47356, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(47357, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 47357, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(47359, v240))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v172 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 47359, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    hA.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hA.c = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(47360, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 47360, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
