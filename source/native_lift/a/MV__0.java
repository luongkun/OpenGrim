package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/MV
public class MV {

    public static int z; // I
    private static int u; // I
    private static int T; // I
    private Ek V; // La/Ek;
    private long s; // J
    private long m; // J
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public MV(Ek arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ce4ed50  (([Ljava/lang/Object;)J)
    // lift confidence: low
    private long v(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            int v34;
            long v50;
            long v53;
            long v54;
            long v55;
            long v56;
            int v60;
            long v64;
            long v66;
            long v68;
            long v74;
            long v76;
            long v84;
            long v87;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v114;
            long v124;
            long v126;
            long v133;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v162;
            long v165;
            long v167;
            long v172;
            long v173;
            long v177;
            long v178;
            long v183;
            long v184;
            long v187;
            long v190;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v237;
            long v238;
            long v241;
            long v244;
            long v248;
            long v250;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v271;
            long v272;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v291;
            long v295;
            long v297;
            long v303;
            long v304;
            long v309;
            long v311;
            long v314;
            long v315;
            long v318;
            long v324;
            long v325;
            long v329;
            long v331;
            long v333;
            long v340;
            long v347;
            long v348;
            long v353;
            long v355;
            long v358;
            long v359;
            long v362;
            long v363;
            long v369;
            long v371;
            long v374;
            long v380;
            long v384;
            long v390;
            long v394;
            long v400;
            long v406;
            long v408;
            long v410;
            long v414;
            long v415;
            Object[] v416 = new Object[9];
            long v418;

        if (arg0.length <= 0) {
            // goto LABEL_198;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_198;
        }
        if (arg0[0] != 0) {
            v11 = arg0[0].longValue();
            v15 = MV.a ^ v11;
            if (((int)(NativeSupport.raw(74862, v414))) == 0) {
                v124 = Object.lookup();
                return 0L;
                v126 = new Class[3];
                v126[0] = MethodHandles.Lookup.class;
                v126[1] = String.class;
                v126[2] = MethodType.class;
                v133 = MethodType.methodType();
                v124.findStatic();
                v141 = new Class[2];
                v147 = GetStaticObjectField(Long.class);
                v141[0] = v147;
                v141[1] = Long.TYPE;
                v150 = MethodType.methodType();
                v152 = new Object[3];
                v152[0] = v124;
                v152[1] = "\u00e9";
                v152[2] = v150;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v158 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 74862, v158);
            }
            v17 = new Object[2];
            v22 = Long.valueOf();
            v17[0] = v22;
            v23 = Long.valueOf();
            v17[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v415 = v27.intValue();
            v33 = Bm.e();
            if (((int)v415) == 0) {
                // label LABEL_129:
                if (self == 0) {
                }
                self.m = v33;
                // goto LABEL_133;
            }
            if (v15 >= 0) {
                v34 = -(v15 != 0);
            }
            if (v34 >= 0) {
                // label LABEL_31:
                if (self == 0) {
                    v84 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_433;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                }
                if (MV.class == 0) {
                    // goto LABEL_181;
                }
                if (self.V == 0) {
                    // goto LABEL_181;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (Ek.class == 0) {
                    // goto LABEL_181;
                }
                if (self.lw == 0) {
                    // goto LABEL_181;
                }
                if (self.V != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    if (self == 0) {
                        v84 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_433;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_181;
                        }
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    if (self.lm == 0) {
                        // goto LABEL_181;
                    }
                    if (self.V != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_181;
                        }
                        if (self == 0) {
                            v84 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_433;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_181;
                            }
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_181;
                        }
                        if (self.lz == 0) {
                            // goto LABEL_181;
                        }
                        if (self.V != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_181;
                            }
                            if (self == 0) {
                                v84 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_433;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_181;
                            }
                            if (self.lY == 0) {
                                // goto LABEL_181;
                            }
                            if (self.V != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                                if (self == 0) {
                                    v84 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_433;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                                if (self.ls == 0) {
                                    // goto LABEL_181;
                                }
                                if (self.V != 0) {
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    // goto LABEL_181;
                                    if (Double.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (Double.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v50 = env;
                                    if (Double.valueOf == 0) {
                                        // goto LABEL_364;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v53 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+7);
                                    self.V.ls()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v54 = Double.valueOf(self.V.lY());
                                    self.V.lY()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v55 = Double.valueOf(self.V.lz());
                                    self.V.lz()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v56 = Double.valueOf(self.V.lm());
                                    self.V.lm()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v50 = env;
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_364;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v60 = self.V.lm();
                                    v60[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (Double.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (Double.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v50 = env;
                                    if (Double.valueOf == 0) {
                                        // goto LABEL_364;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v64 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+2);
                                    self.V.lw()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (((int)(NativeSupport.raw(74869, v414))) != 0) {
                                        // goto LABEL_110;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_181;
                                    }
                                    v66 = Object.lookup();
                                    // goto LABEL_181;
                                    v50 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    v68 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v50 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
                                    v50 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    NativeSupport.raw(a1, v68, 1, String.class);
                                    v50 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    NativeSupport.raw(a1, v68, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_181;
                                    }
                                    v74 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    // goto LABEL_181;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v76 = env;
                                    NativeSupport.raw(a1, "a");
                                    v418 = v66.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v84 = env;
                                    NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v50 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    v87 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v50 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    NativeSupport.raw(a1, v87, 0, Object.class);
                                    v87[1] = Long.TYPE;
                                    v87[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    v93 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v50 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_364;
                                    }
                                    v95 = NativeSupport.raw(a1, 3, Object.class, 0, v87, v74);
                                    v95[0] = v66;
                                    v95[1] = "\u00e9";
                                    v95[2] = v93;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_181;
                                    }
                                    v414 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_181;
                                    }
                                    v414 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v101 = NewGlobalRef(v414);
                                    v414 = sub_46EF4360ED20(a1, 74869, v101);
                                    // label LABEL_110:
                                    v50 = env;
                                    v103 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v103[0] = self.V.lw();
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_181;
                                    }
                                    v109 = Long.valueOf();
                                    v103[1] = v109;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    v110 = Long.valueOf();
                                    v103[2] = v110;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_181;
                                    }
                                    v114 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (self.longValue == 0) {
                                        // goto LABEL_181;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_181;
                                    }
                                    // label LABEL_126:
                                    self.s = v114.longValue();
                                    // goto LABEL_129;
                                    // goto LABEL_181;
                                    v84 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_126;
                                    // label LABEL_181:
                                    v162 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_182;
                                    // goto LABEL_433;
                                    // label LABEL_364:
                                    v162 = NativeSupport.raw(a1);
                                    // goto LABEL_182;
                                    // label LABEL_433:
                                    v162 = NativeSupport.raw(a1);
                                    // label LABEL_182:
                                    v165 = env;
                                    if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                                        // label LABEL_184:
                                        // goto LABEL_185;
                                    }
                                    // label LABEL_374:
                                    v178 = env;
                                    // goto LABEL_375;
                                    // label LABEL_339:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_374;
                                    // label LABEL_390:
                                    v162 = NativeSupport.raw(a1);
                                    // goto LABEL_182;
                                }
                            }
                        }
                    }
                }
                // label LABEL_362:
                v84 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_181;
                // goto LABEL_433;
            }
            // goto LABEL_168;
            v183 = env;
            if (NullPointerException.class == 0) {
                v184 = NativeSupport.raw(a1);
                // label LABEL_207:
                v187 = env;
                if (Pl.class == 0) {
                    // goto LABEL_372;
                }
                if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                    if ((v184 instanceof Pl) == 0) {
                        // goto LABEL_374;
                    }
                    // label LABEL_283:
                    // goto LABEL_284;
                }
                if (((int)(NativeSupport.raw(74863, v414))) != 0) {
                    // label LABEL_210:
                    v190 = env;
                    v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v191[0] = v184;
                    v197 = Long.valueOf();
                    v191[1] = v197;
                    v198 = Long.valueOf();
                    v191[2] = v198;
                    v202 = InternalUtil.invokeSpread();
                    if (v202 != 0) {
                        Throw();
                    } else {
                        v369 = env;
                        if (NullPointerException.class == 0) {
                            v238 = NativeSupport.raw(a1);
                            // goto LABEL_281;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_256;
                    // goto LABEL_280;
                }
                // label LABEL_256:
                v238 = NativeSupport.exceptionOccurred();
                // label LABEL_281:
                v165 = env;
                if (Pl.class == 0) {
                    // goto LABEL_339;
                }
                if ((NativeSupport.raw(a1, v238, Pl.class)) == 0) {
                    // goto LABEL_374;
                }
                // goto LABEL_283;
                v190 = env;
                if (Class.class == 0) {
                    // goto LABEL_280;
                }
                v241 = NativeSupport.raw(a1, 3, Class.class, 0);
                v190 = env;
                // label LABEL_280:
                v238 = NativeSupport.raw(a1);
                // goto LABEL_281;
                NativeSupport.raw(a1, v241, 2, v244);
                if (methodType == 0) {
                    // goto LABEL_256;
                }
                v248 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                // goto LABEL_256;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_256;
                }
                v250 = env;
                if (self.findStatic == 0) {
                    v238 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                v406 = NativeSupport.raw(a1, "a");
                v237.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                if (Pl.class == 0) {
                    // goto LABEL_387;
                }
                v256 = env;
                v257 = NativeSupport.raw(a1, 3, Class.class, 0, v406, v248, MethodHandles.Lookup.class, v414);
                v256 = env;
                NativeSupport.raw(a1, v257, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_279;
                }
                v262 = env;
                if (Long.TYPE == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_406;
                }
                v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v257[1] = v264;
                v257[2] = Long.TYPE;
                // label LABEL_279:
                // label LABEL_406:
                if ((v268 instanceof Pl) == 0) {
                    // goto LABEL_429;
                }
                // label LABEL_284:
                if (((int)(NativeSupport.raw(74864, v414))) != 0) {
                    // goto LABEL_285;
                }
                // label LABEL_301:
                v286 = NativeSupport.exceptionOccurred();
                // label LABEL_322:
                v165 = env;
                if (Pl.class == 0) {
                    // goto LABEL_339;
                }
                if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                    // goto LABEL_374;
                }
                // goto LABEL_324;
                v271 = env;
                if (Class.class == 0) {
                    // goto LABEL_321;
                }
                v288 = NativeSupport.raw(a1, 3, Class.class, 0);
                v271 = env;
                // label LABEL_321:
                v286 = NativeSupport.raw(a1);
                // goto LABEL_322;
                NativeSupport.raw(a1, v288, 2, v291);
                if (methodType == 0) {
                    // goto LABEL_301;
                }
                v295 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                // goto LABEL_301;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_301;
                }
                v297 = env;
                if (self.findStatic == 0) {
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                }
                v408 = NativeSupport.raw(a1, "a");
                v285.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v303 = env;
                v304 = NativeSupport.raw(a1, 3, Class.class, 0, v408, v295, MethodHandles.Lookup.class);
                v303 = env;
                NativeSupport.raw(a1, v304, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_320;
                }
                v309 = env;
                if (Long.TYPE == 0) {
                    v315 = NativeSupport.raw(a1);
                    // goto LABEL_417;
                }
                v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v304[1] = v311;
                v304[2] = Long.TYPE;
                // label LABEL_320:
                // label LABEL_417:
                if ((v315 instanceof Pl) == 0) {
                    // goto LABEL_429;
                }
                // label LABEL_325:
                if (((int)(NativeSupport.raw(74866, v414))) != 0) {
                    // label LABEL_326:
                    v50 = env;
                    if (Object.class == 0) {
                        // goto LABEL_364;
                    }
                    v318 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v318[0] = v315;
                    if (Long.class == 0) {
                        // goto LABEL_181;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_181;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_181;
                    }
                    v324 = Long.valueOf();
                    v318[1] = v324;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    v325 = Long.valueOf();
                    v318[2] = v325;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_181;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_181;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_181;
                    }
                    v329 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_181;
                    }
                    if (v329 != 0) {
                        Throw();
                        // goto LABEL_181;
                    }
                    // goto LABEL_362;
                }
                if (Object.class == 0) {
                    // goto LABEL_181;
                }
                if (lookup == 0) {
                    // goto LABEL_181;
                }
                v331 = Object.lookup();
                // goto LABEL_181;
                v50 = env;
                if (Class.class == 0) {
                    // goto LABEL_364;
                }
                v333 = NativeSupport.raw(a1, 3, Class.class, 0);
                v50 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
                v50 = env;
                if (String.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v333, 1, String.class);
                v50 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_364;
                }
                NativeSupport.raw(a1, v333, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_181;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                // goto LABEL_181;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_181;
                }
                v76 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_390;
                }
                v410 = NativeSupport.raw(a1, "a");
                v331.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                v347 = env;
                v348 = NativeSupport.raw(a1, 3, Class.class, 0, v410, v340, MethodHandles.Lookup.class);
                v347 = env;
                NativeSupport.raw(a1, v348, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_361:
                    v359 = NativeSupport.exceptionOccurred();
                    // goto LABEL_427;
                }
                v353 = env;
                if (Long.TYPE == 0) {
                    v359 = NativeSupport.raw(a1);
                    // goto LABEL_427;
                }
                v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v348[1] = v355;
                v348[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_361;
                }
                v358 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                v347 = env;
                v394 = NativeSupport.raw(a1, 3, Object.class, 0, v348);
                v394[0] = v331;
                v394[1] = "\u00e9";
                v394[2] = v358;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v400 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 74866, v400);
                // goto LABEL_326;
                // goto LABEL_361;
                v359 = NativeSupport.raw(a1);
                // label LABEL_427:
                if ((v359 instanceof Pl) != 0) {
                    // label LABEL_185:
                    if (((int)(NativeSupport.raw(74870, v414))) == 0) {
                        v204 = Object.lookup();
                        return 0L;
                        v206 = new Class[3];
                        v206[0] = MethodHandles.Lookup.class;
                        v206[1] = String.class;
                        v206[2] = MethodType.class;
                        v213 = MethodType.methodType();
                        return 0L;
                        v204.findStatic();
                        return 0L;
                        v218 = new Class[3];
                        v218[0] = Object.class;
                        v218[1] = Long.TYPE;
                        v218[2] = Long.TYPE;
                        v227 = MethodType.methodType();
                        v229 = new Object[3];
                        v229[0] = v204;
                        v229[1] = "\u00e9";
                        v229[2] = v227;
                        v414 = InternalUtil.invokeMethodHandle();
                        v414 = InternalUtil.spreadOf();
                        v235 = NewGlobalRef(v414);
                        v414 = sub_46EF4360ED20(a1, 74870, v235);
                    }
                    v167 = new Object[3];
                    v167[0] = v359;
                    v172 = Long.valueOf();
                    v167[1] = v172;
                    v173 = Long.valueOf();
                    v167[2] = v173;
                    v177 = InternalUtil.invokeSpread();
                    if (v177 != 0) {
                        v178 = env;
                        // label LABEL_375:
                        NativeSupport.raw(a1);
                        return 0L;
                    }
                    // goto LABEL_197;
                }
                // label LABEL_429:
                v178 = env;
                // goto LABEL_375;
                // goto LABEL_387;
                v303 = env;
                v384 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                v384[0] = v285;
                v384[1] = "\u00e9";
                v384[2] = v314;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v390 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 74864, v390);
                // label LABEL_285:
                v271 = env;
                v272 = NativeSupport.raw(a1, 3, Object.class, 0);
                v272[0] = v177;
                v278 = Long.valueOf();
                v272[1] = v278;
                v279 = Long.valueOf();
                v272[2] = v279;
                v283 = InternalUtil.invokeSpread();
                if (v283 != 0) {
                    Throw();
                } else {
                    v371 = env;
                    if (NullPointerException.class == 0) {
                        v286 = NativeSupport.raw(a1);
                        // goto LABEL_322;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_301;
                // goto LABEL_321;
                // goto LABEL_320;
                v315 = NativeSupport.raw(a1);
                // goto LABEL_417;
                // label LABEL_387:
                NativeSupport.exceptionOccurred();
                // goto LABEL_373;
                v256 = env;
                v374 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
                v374[0] = v237;
                v374[1] = "\u00e9";
                v374[2] = v267;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v380 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 74863, v380);
                // goto LABEL_210;
                // goto LABEL_279;
                v268 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_168:
            if (v283.s == 0) {
                // label LABEL_178:
                // goto LABEL_31;
            }
            if (v415 == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_174;
            v362 = env;
            if (NullPointerException.class == 0) {
                v363 = NativeSupport.raw(a1);
                // label LABEL_368:
                v187 = env;
                if ((NativeSupport.raw(a1, v363, Pl.class)) == 0) {
                    if ((v363 instanceof Pl) != 0) {
                        // goto LABEL_184;
                    }
                    // goto LABEL_374;
                }
                // label LABEL_324:
                // goto LABEL_325;
                // label LABEL_372:
                NativeSupport.raw(a1);
                // label LABEL_373:
                // goto LABEL_374;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_174:
            if (v363.m == v33) {
                // label LABEL_133:
                // label LABEL_134:
                return 0L;
            }
            // goto LABEL_178;
            v363 = NativeSupport.exceptionOccurred();
            // goto LABEL_368;
            v184 = NativeSupport.exceptionOccurred();
            // goto LABEL_207;
        }
        // label LABEL_197:
        // label LABEL_198:
    }

    // native EA: 0x46ef3ce53d30  ((La/Ot;[D)I)
    // lift confidence: low
    public int S(Ot arg0, double[] arg1) {
            long v12;
            int v23;
            int v24;
            int v33;
            int v38;
            long v45;
            long v48;
            long v49;
            long v53;
            long v60;
            long v62;
            long v69;
            long v77;
            long v84;
            long v86;
            long v92;
            long v95;
            long v96;
            Object[] v97 = new Object[10];

        v95.m512i_i64[0] = MV.a;
        v12 = v95.m512i_i64[0] ^ 0x385F2D20ED1E;
        v95.m512i_i64[2] = 0x1CD500000001;
        v95.m512i_i64[0] = self;
        v95.m512i_i64[1] = v12;
        v95.m512i_i64[2] = new Object[v95.m512i_u32[4]];
        if (v95.m512i_i64[2] == 0) {
            return 0;
        }
        *(v95.m512i_u64[2]) = *(v95.m512i_u64[1]);
        v95.m512i_i64[1] = v95.m512i_i64[3];
        *(v95.m512i_u64[3]) = *(v95.m512i_u64[2]);
        v95.m512i_i64[2] = v95.m512i_i64[4];
        v95.m512i_i64[3] = Long.valueOf(v95.m512i_u64[3]);
        v95.m512i_i32[8] = 0;
        v95.m512i_i64[3] = v95.m512i_i64[4];
        v95.m512i_i64[4] = v95.m512i_i64[3];
        v95.m512i_i64[2][0] = /*value unresolved*/ null;
        if (v95.m512i_i64[0] == 0) {
            // goto LABEL_60;
        }
        v95.m512i_i64[0] = v95.m512i_i64[0].v(v95.m512i_u64[1]);
        v95.m512i_i64[1] = arg0;
        if (arg0 == 0) {
        }
        v95.m512i_i32[2] = v95.m512i_i64[1].E;
        v95.m512i_i64[2] = arg0;
        if (arg0 == 0) {
        }
        v95.m512i_i32[4] = v95.m512i_i64[2].h;
        v95.m512i_i64[3] = v95.m512i_i64[0] ^ 0x7C1D497673F1;
        *(v95.m512i_u64[3]) = *(v95.m512i_u64[2]);
        v95.m512i_i64[2] = v95.m512i_i64[4];
        v95.m512i_i64[4] = arg0;
        if (arg0 == 0) {
        }
        v95.m512i_i64[4] = v95.m512i_i64[4].b;
        v95.m512i_i64[5] = arg1;
        v95.m512i_i32[12] = 6;
        v95.m512i_i64[6] = new Object[v95.m512i_u32[12]];
        if (v95.m512i_i64[6] == 0) {
            return 0;
        }
        *(v95.m512i_u64[6]) = *(v95.m512i_u64[5]);
        v23 = *(v95.m512i_u64[6]);
        v95.m512i_i64[5] = v95.m512i_i64[7];
        v95.m512i_i64[6] = v95.m512i_i64[7];
        v96 = 5;
        v95.m512i_i64[7] = v96;
        if (v95.m512i_i64[5] == 0) {
            // goto LABEL_60;
        }
        *((v23) + 1)[0] = /*value unresolved*/ null;
        *(v95.m512i_u64[5]) = *(v95.m512i_u64[4]);
        v24 = *(v95.m512i_u64[5]);
        v95.m512i_i64[4] = v95.m512i_i64[6];
        v95.m512i_i64[5] = v95.m512i_i64[6];
        v95.m512i_i32[14] = 4;
        v95.m512i_i64[6] = v95.m512i_i64[7];
        v95.m512i_i64[7] = v24;
        if (v95.m512i_i64[4] == 0) {
            // goto LABEL_60;
        }
        *((v24) + 1)[0] = /*value unresolved*/ null;
        *(v95.m512i_u64[4]) = *(v95.m512i_u64[3]);
        v95.m512i_i64[3] = v95.m512i_i64[5];
        v95.m512i_i64[4] = v95.m512i_i64[5];
        v95.m512i_i64[5] = v95.m512i_i64[4];
        v95.m512i_i64[5] = Integer.valueOf(v95.m512i_u64[5]);
        v95.m512i_i32[12] = 3;
        v95.m512i_i64[5] = v95.m512i_i64[6];
        v95.m512i_i64[6] = v95.m512i_i64[5];
        if (v95.m512i_i64[4] == 0) {
            // goto LABEL_60;
        }
        v95.m512i_i64[4][0] = /*value unresolved*/ null;
        *(v95.m512i_u64[3]) = *(v95.m512i_u64[2]);
        v95.m512i_i64[2] = v95.m512i_i64[4];
        *(v95.m512i_u64[4]) = *(v95.m512i_u64[3]);
        v95.m512i_i64[3] = v95.m512i_i64[5];
        v95.m512i_i64[4] = Long.valueOf(v95.m512i_u64[4]);
        v95.m512i_i32[10] = 2;
        v33 = *(v95.m512i_u64[3]);
        v95.m512i_i64[4] = v95.m512i_i64[5];
        v95.m512i_i64[5] = *((v33) + 1);
        v33[0] = /*value unresolved*/ null;
        *(v95.m512i_u64[2]) = *(v95.m512i_u64[1]);
        v95.m512i_i64[1] = v95.m512i_i64[3];
        v95.m512i_i64[2] = v95.m512i_i64[3];
        v95.m512i_i64[3] = v95.m512i_i64[2];
        v95.m512i_i64[3] = Integer.valueOf(v95.m512i_u64[3]);
        v95.m512i_i32[8] = 1;
        v38 = *(v95.m512i_u64[3]);
        v95.m512i_i64[3] = v95.m512i_i64[4];
        v95.m512i_i64[4] = v38;
        if (v95.m512i_i64[2] != 0) {
            v95.m512i_i64[2][0] = /*value unresolved*/ null;
            *(v95.m512i_u64[1]) = *v95.m512i_i8;
            v95.m512i_i64[0] = v95.m512i_i64[2];
            *(v95.m512i_u64[2]) = *(v95.m512i_u64[1]);
            v95.m512i_i64[1] = v95.m512i_i64[3];
            v95.m512i_i64[2] = Long.valueOf(v95.m512i_u64[2]);
            v95.m512i_i32[6] = 0;
            v95.m512i_i64[2] = v95.m512i_i64[3];
            v95.m512i_i64[3] = v95.m512i_i64[2];
            v95.m512i_i64[1][0] = /*value unresolved*/ null;
            v95.m512i_i64[1] = 0xC5C99368B26E300D;
            v95.m512i_i64[2] = v95.m512i_i64[0] ^ 0x60C835030334;
            if (((int)(NativeSupport.raw(74865, stack))) == 0) {
                v60 = Object.lookup();
                return 0;
                v62 = new Class[3];
                v62[0] = MethodHandles.Lookup.class;
                v62[1] = String.class;
                v62[2] = MethodType.class;
                v69 = MethodType.methodType();
                return 0;
                v77 = new Class[3];
                v77[0] = Object.class;
                v77[1] = Long.TYPE;
                v77[2] = Long.TYPE;
                v84 = MethodType.methodType();
                v86 = new Object[3];
                v86[0] = v60;
                v86[1] = "\u00e9";
                v86[2] = v84;
                v92 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v45 = new Object[3];
            v45[0] = v95.m512i_i64[0];
            v48 = Long.valueOf();
            v45[1] = v48;
            v49 = Long.valueOf();
            v45[2] = v49;
            v53 = InternalUtil.invokeSpread();
            v95.m512i_i32[0] = v53.intValue();
        } else {
            // label LABEL_60:
        }
    }

    // native EA: 0x46ef3ce55110  (([II[D)Z)
    // lift confidence: low
    public boolean O(int[] arg0, int arg1, double[] arg2) {
            long v13;
            long v18;
            long v26;
            long v38;
            long v40;
            long v43;
            long v44;
            long v48;
            long v52;
            long v54;
            long v61;
            long v69;
            long v76;
            long v78;
            long v84;
            long v88;
            Object[] v89 = new Object[10];

        v13 = MV.a ^ 0x385F2D20ED1E;
        v18 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_45;
        }
        return false;
        v88 = 4;
        if (arg2 == 0) {
            // goto LABEL_45;
        }
        arg2[0] = /*value unresolved*/ null;
        v26 = Long.valueOf(MV.a ^ 0x450612513061);
        // [invalid target] MV.a ^ 0x450612513061[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_45;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v38 = Long.valueOf(self.v(v13));
            self.v(v13)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(74867, stack))) == 0) {
                v52 = Object.lookup();
                return false;
                v54 = new Class[3];
                v54[0] = MethodHandles.Lookup.class;
                v54[1] = String.class;
                v54[2] = MethodType.class;
                v61 = MethodType.methodType();
                return false;
                v52.findStatic();
                v69 = new Class[3];
                v69[0] = Object.class;
                v69[1] = Long.TYPE;
                v69[2] = Long.TYPE;
                v76 = MethodType.methodType();
                v78 = new Object[3];
                v78[0] = v52;
                v78[1] = "\u00e9";
                v78[2] = v76;
                v84 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v40 = new Object[3];
            v40[0] = self.v(v13);
            v43 = Long.valueOf();
            v40[1] = v43;
            v44 = Long.valueOf();
            v40[2] = v44;
            v48 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_45:
        }
    }

    // native EA: 0x46ef3ce56170  ((Z[D)Z)
    // lift confidence: low
    public boolean g(boolean arg0, double[] arg1) {
            long v12;
            long v17;
            long v31;
            long v33;
            long v35;
            long v38;
            long v39;
            long v43;
            long v47;
            long v49;
            long v56;
            long v64;
            long v71;
            long v73;
            long v79;
            long v83;
            Object[] v84 = new Object[10];

        v12 = MV.a ^ 0x385F2D20ED1E;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_41;
        }
        return false;
        v83 = 3;
        if (arg1 == 0) {
            // goto LABEL_41;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v31 = Long.valueOf(MV.a ^ 0x47FD94A4762);
        // [invalid target] MV.a ^ 0x47FD94A4762[0] = /*value unresolved*/ null;
            v33 = Long.valueOf(self.v(v12));
            self.v(v12)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(74868, stack))) == 0) {
                v47 = Object.lookup();
                return false;
                v49 = new Class[3];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v56 = MethodType.methodType();
                return false;
                v47.findStatic();
                v64 = new Class[3];
                v64[0] = Object.class;
                v64[1] = Long.TYPE;
                v64[2] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v47;
                v73[1] = "\u00e9";
                v73[2] = v71;
                v79 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v35 = new Object[3];
            v35[0] = self.v(v12);
            v38 = Long.valueOf();
            v35[1] = v38;
            v39 = Long.valueOf();
            v35[2] = v39;
            v43 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_41:
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ce570e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ce570f0  ((JJ)I)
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
        if (MV.class == 0) {
            // goto LABEL_138;
        }
        if (MV.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (MV.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= MV.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (MV.c[0] != 0) {
            // goto LABEL_7;
        }
        if (MV.class == 0) {
            // goto LABEL_138;
        }
        if (MV.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (MV.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= MV.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((MV.b[0] != 0) && ((MV.b[0] instanceof String) != 0)) {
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
                    v62 = ((-37) + ((v5 >> 35) & 0x7F)) + ((((-37) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = MV.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (MV.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = MV.b[0].toCharArray();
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
                        if (MV.class == 0) {
                            break;
                        }
                        if (MV.c == 0) {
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
                        if (MV.c == 0) {
                            // goto LABEL_135;
                        }
                        MV.c[(int)v6] = v50;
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

    // native EA: 0x46ef3ce57fb0  (()V)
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
            long v92;
            long v94;
            long v96;
            long v98;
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
            long v116;
            long v117;
            Object[] v140 = new Object[4];
            Object[] v143 = new Object[4];
            Object[] v146 = new Object[4];
            Object[] v149 = new Object[4];
            Object[] v152 = new Object[3];
            Object[] v154 = new Object[4];
            Object[] v156 = new Object[4];
            Object[] v158 = new Object[8];
            Object[] v161 = new Object[4];
            Object[] v162 = new Object[8];
            Object[] v164 = new Object[8];
            Object[] v166 = new Object[8];
            Object[] v168 = new Object[8];
            Object[] v170 = new Object[11];

        if (((int)(NativeSupport.raw(74871, v117))) != 0) {
            if (MV.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x5A0031001D0024);
            v117 = v38.intern();
            v40 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 74871, v40);
            if (MV.b == 0) {
                // goto LABEL_65;
            }
        }
        MV.b[0] = v117;
        if (((int)(NativeSupport.raw(74872, v116))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v116 = v42.intern();
            v44 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 74872, v44);
        }
        MV.b[1] = v116;
        MV.b[2] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(74873, v115))) != 0) {
            if (MV.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v115 = v45.intern();
            v47 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 74873, v47);
            if (MV.c == 0) {
                // goto LABEL_65;
            }
        }
        MV.c[2] = v115;
        if (((int)(NativeSupport.raw(74874, v114))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x5A002B003D003A);
            v114 = v48.intern();
            v50 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 74874, v50);
        }
        MV.b[3] = v114;
        if (((int)(NativeSupport.raw(74875, v113))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x470073001E0023);
            v113 = v51.intern();
            v53 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 74875, v53);
        }
        MV.b[4] = v113;
        if (((int)(NativeSupport.raw(74876, v112))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v112 = v54.intern();
            v56 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 74876, v56);
        }
        MV.b[5] = v112;
        MV.b[6] = Long.TYPE;
        if (((int)(NativeSupport.raw(74877, v111))) != 0) {
            if (MV.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v111 = v57.intern();
            v59 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 74877, v59);
            if (MV.c == 0) {
                // goto LABEL_65;
            }
        }
        MV.c[6] = v111;
        if (((int)(NativeSupport.raw(74878, v110))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x27004E00110012);
            v110 = v60.intern();
            v62 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 74878, v62);
        }
        MV.b[7] = v110;
        MV.b[8] = Integer.TYPE;
        if (((int)(NativeSupport.raw(74879, v109))) != 0) {
            if (MV.c != 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v109 = v63.intern();
            v65 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 74879, v65);
            if (MV.c != 0) {
                // label LABEL_52:
                MV.c[8] = v109;
                if (((int)(NativeSupport.raw(74880, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v108 = v66.intern();
                    v68 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 74880, v68);
                }
                MV.b[9] = v108;
                if (((int)(NativeSupport.raw(74881, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v107 = v69.intern();
                    v71 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 74881, v71);
                }
                MV.b[10] = v107;
                if (((int)(NativeSupport.raw(74882, v106))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v106 = v72.intern();
                    v74 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 74882, v74);
                }
                MV.b[11] = v106;
                if (((int)(NativeSupport.raw(74883, v105))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v105 = v76.intern();
                    v78 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 74883, v78);
                }
                MV.b[12] = v105;
                if (((int)(NativeSupport.raw(74884, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v104 = v80.intern();
                    v82 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 74884, v82);
                }
                MV.b[13] = v104;
                if (((int)(NativeSupport.raw(74886, v103))) != 0) {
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
                    v103 = v84.intern();
                    v86 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 74886, v86);
                }
                MV.b[14] = v103;
                if (((int)(NativeSupport.raw(74888, v102))) != 0) {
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
                    v88 = NativeSupport.newString(stack);
                    v102 = v88.intern();
                    v90 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 74888, v90);
                }
                MV.b[15] = v102;
                if (((int)(NativeSupport.raw(74889, v101))) != 0) {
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
                    v92 = NativeSupport.newString(stack);
                    v101 = v92.intern();
                    v94 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 74889, v94);
                }
                MV.b[16] = v101;
                if (((int)(NativeSupport.raw(74890, v100))) != 0) {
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
                    v96 = NativeSupport.newString(stack);
                    v100 = v96.intern();
                    v98 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 74890, v98);
                }
                MV.b[17] = v100;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3ce5a090  ((JJ)Ljava/lang/Class;)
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

        v53 = MV.a(arg0);
        v54 = v53;
        if (MV.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= MV.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((MV.b[0] == 0) || (v15 = MV.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((MV.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (MV.class == 0) {
            // goto LABEL_41;
        }
        if (MV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (MV.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, MV.class, MV.c);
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
        if (MV.class == 0) {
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
        if (MV.class == 0) {
            // goto LABEL_41;
        }
        if (MV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, MV.class, MV.b);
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

    // native EA: 0x46ef3ce5a870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ce5acf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        v30 = MV.a(arg0);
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
                if (MV.class == 0) {
                    // goto LABEL_4;
                }
                if (MV.b == 0) {
                    // goto LABEL_4;
                }
                v30 = MV.b(v30);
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

    // native EA: 0x46ef3ce5b0d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        v150 = MV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MV.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (MV.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= MV.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (MV.b[0] != 0) {
            v16 = MV.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (MV.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (MV.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < MV.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (MV.c[0] != 0) {
                        v150 = MV.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (MV.c[0] != 0) {
                            v150 = MV.c[0].substring(v151);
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
                            if (MV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (MV.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = MV.b(v150);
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
                            if (MV.c[0] != 0) {
                                v150 = MV.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (MV.c[0] != 0) {
                                    v150 = MV.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (MV.c[0] != 0) {
                                        v150 = MV.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = MV.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (MV.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = MV.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (MV.b == 0) {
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
                                                if (MV.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                MV.b[(int)v151] = v124;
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
                                                        if (MV.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MV.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = MV.b(v150);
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
                                            if (MV.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = MV.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74885, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74885, v94);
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
                                                if (((int)(NativeSupport.raw(74887, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74887, v148);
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
                                            if (MV.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = MV.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = MV.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (MV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (MV.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = MV.b(&0x2F7D3588F366C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = MV.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (MV.class == 0) {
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
        v108 = MV.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (MV.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = MV.b[0].getKey();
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

    // native EA: 0x46ef3ce5d0e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ce5d860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        v37 = MV.a(arg0);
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
                if (MV.class == 0) {
                    // goto LABEL_4;
                }
                if (MV.b == 0) {
                    // goto LABEL_4;
                }
                v37 = MV.b(v37);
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

    // native EA: 0x46ef3ce5dcc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        v315 = MV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MV.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (MV.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= MV.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((MV.b[0] == 0) || (v16 = MV.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = MV.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (MV.b[0] != 0) {
                v315 = MV.b[0].getKey();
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
        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.b == 0) {
            // goto LABEL_4;
        }
        v315 = MV.b(v315);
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
                if (MV.class == 0) {
                    // goto LABEL_4;
                }
                if (MV.b == 0) {
                    // goto LABEL_4;
                }
                v315 = MV.b(v315);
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
        if (MV.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (MV.a == 0) {
                // goto LABEL_4;
            }
            v315 = MV.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(74891, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74891, v105);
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
                v315 = MV.b(&0x2F7D3588F366C);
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
                            if (MV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (MV.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = MV.b(v315);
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
                        if (MV.b == 0) {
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
                        if (MV.b == 0) {
                            // goto LABEL_289;
                        }
                        MV.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74892, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74892, v172);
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
                        if (((int)(NativeSupport.raw(74893, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74893, v197);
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
                        if (MV.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = MV.b[0].getName();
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
                        if (MV.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = MV.b[0].getName();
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
                                if (((int)(NativeSupport.raw(74894, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74894, v223);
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
                        if (MV.class == 0) {
                            // goto LABEL_4;
                        }
                        if (MV.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = MV.b(&0x2F7D3588F366C);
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
            if (MV.class == 0) {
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

    // native EA: 0x46ef3ce611e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0x2F) || (, !(_bittest64(&0x800000200001, (int)(v139 + 59))))) {
            if (((int)v139) != 66) {
                if (MV.class == 0) {
                    // goto LABEL_19;
                }
                if (MV.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (MV.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, MV.class, MV.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (MV.b == 0) {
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
                v139 = NativeSupport.raw(a1, MV.class, MV.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (MV.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, MV.class, MV.a, arg4);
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
                                    if (v139 == 233) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 246) {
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
        if (MV.class == 0) {
            // goto LABEL_19;
        }
        if (MV.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, MV.class, MV.c, arg4);
        v20 = env;
        if (MV.b == 0) {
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
        v139 = NativeSupport.raw(a1, MV.class, MV.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (MV.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, MV.class, MV.a, arg4);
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
                            case 244:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 197:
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
        if (((int)(NativeSupport.raw(74895, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 74895, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74896, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 74896, v111);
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
        if (((int)(NativeSupport.raw(74897, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 74897, v114);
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

    // native EA: 0x46ef3ce63000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = MV.a(arg0);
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

    // native EA: 0x46ef3ce63680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (MV.class == 0) {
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
        if (MV.class == 0) {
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
        if (((int)(NativeSupport.raw(74898, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74898, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74899, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74899, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74900, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74900, v79);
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
            super.<init>(v86, MV.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ce64830  (()V)
    // lift confidence: low
    private static void _65bbaf751273354f8d5e728bc82df118() {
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
            long v66;
            int v68;
            long v74;
            long v75;
            long v77;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            int v101;
            int v103;
            long v105;
            int v106;
            long v108;
            int v109;
            long v111;
            int v112;
            long v114;
            int v115;
            int v117;
            int v121;
            long v122;
            int v123;
            long v124;
            int v125;
            long v126;
            int v127;
            long v128;
            int v129;
            long v130;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            int v147;
            int v149;
            long v150;
            long v152;
            long v154;
            long v160;
            long v165;
            long v173;
            long v174;
            long v175;
            long v176;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v173 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v173 == 0) {
            // goto LABEL_182;
        }
        v173 = v173.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wu == 0) {
            // goto LABEL_4;
        }
        v173 = odd.wu(v173);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MV.class == 0) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        MV.a = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v173 = 18;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v173 = new Object[(int)v173];
        if (v173 == 0) {
            // goto LABEL_4;
        }
        if (MV.b == 0) {
            // goto LABEL_4;
        }
        MV.b = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v173 = 18;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v173 = new String[(int)v173];
        if (v173 == 0) {
            // goto LABEL_4;
        }
        if (MV.c == 0) {
            // goto LABEL_4;
        }
        MV.c = v173;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        MV.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MV.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = MV.a ^ 0x763D88557D7F;
        if (((int)(NativeSupport.raw(74901, v195))) != 0) {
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
            v195 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v195);
            v24 = sub_46EF4360ED20(env, 74901, v44);
        }
        v173 = Cipher.getInstance(v24);
        v174 = (int)(((int)(v173 >>> 32)) >>> 32);
        v174 = 2;
        if (((int)(NativeSupport.raw(74902, v194))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v194);
            v29 = sub_46EF4360ED20(env, 74902, v47);
        }
        v175.m256i_i64[0] = v29;
        v175.m256i_i64[0] = SecretKeyFactory.getInstance(v175);
        v175.m256i_i32[2] = 8;
        v33 = new byte[8];
        v175.m256i_i64[1] = v33;
        if (v33 != 0) {
            v175.m256i_i64[2] = v33;
            v175.m256i_i32[6] = 0;
            v35 = HIBYTE(MV.a);
            v176 = (int)(((int)(v35 >>> 32)) >>> 32);
            v176 = (byte)v35;
            if ((v175.m256i_i32[6] >= v33.length) || (v175.m256i_i32[6] < 0)) {
                // label LABEL_185:
                // label LABEL_183:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v175.m256i_u32[6], 1, v176);
            while (1) {
                v175.m256i_i64[2] = v175.m256i_i64[1];
                v175.m256i_i32[6] = 1;
                v176 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v175.m256i_i64[1] == 0) {
                    break;
                }
                v52 = v175.m256i_i64[1].length;
                if ((v175.m256i_i32[6] >= v52) || (v175.m256i_i32[6] < 0)) {
                    // goto LABEL_185;
                }
                NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                if (0 >= 0xFF) {
                    v217 = *v175.m256i_i8;
                    *v175.m256i_i8 = v217;
                } else {
                    v49 = 0 + 1;
                }
                v175.m256i_i32[4] = ++v39;
                v175.m256i_i32[6] = 8;
                if (8 == 64) {
                    v175.m256i_i64[2] = new DESKeySpec();
                    if (v175.m256i_i64[2] != 0) {
                        *(v175.m256i_u64[2]) = *(v175.m256i_u64[1]);
                        v175.m256i_i64[1] = v175.m256i_i64[3];
                        v175.m256i_i64[2] = v175.m256i_i64[3];
                        v175.m256i_i64[3] = v175.m256i_i64[2];
                        if (v175.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v175.m256i_u64[3]);
                        if (v175.m256i_i64[0] == 0) {
                            break;
                        }
                        v175.m256i_i64[0] = v175.m256i_i64[0].generateSecret(v175.m256i_u64[1]);
                        v59 = new IvParameterSpec();
                        v175.m256i_i64[1] = v59;
                        if (v59 != 0) {
                            v175.m256i_i64[2] = v59;
                            v175.m256i_i32[6] = 8;
                            v175.m256i_i64[3] = new byte[8];
                            if (v175.m256i_i64[3] != 0) {
                                if (v175.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v175.m256i_u64[3]);
                                if (v173 == 0) {
                                    break;
                                }
                                v173.init(v174);
                                v173 = 3;
                                v64 = new long[3];
                                if (v64 != 0) {
                                    v173 = 0;
                                    if (((int)(NativeSupport.raw(74903, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v150 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v193 = v150.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v152 = NewGlobalRef(v193);
                                        v66 = sub_46EF4360ED20(env, 74903, v152);
                                    }
                                    v173 = sub_46EF4360F510(env, v66);
                                    v174 = 0;
                                    v175.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_182;
                                        }
                                        v173 = v66.substring(v174);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(74904, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v75 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v75.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v77 = NewGlobalRef(v192);
                                            v74 = sub_46EF4360ED20(env, 74904, v77);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v173 == 0) {
                                            // goto LABEL_182;
                                        }
                                        v173 = v173.getBytes(v74);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v174 = 0;
                                        v175.m256i_i64[0] = v173;
                                        v175.m256i_i32[2] = 0;
                                        if (v173 == 0) {
                                            // goto LABEL_182;
                                        }
                                        if (v175.m256i_i32[2] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[2] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v81 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[0] = *(v81 + v175.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v173, v81, 2);
                                        v175.m256i_i64[0] = ((long)v175.m256i_u32[0]) << 56;
                                        v175.m256i_i64[1] = v173;
                                        v175.m256i_i32[4] = 1;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v83 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v83 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v83, 2);
                                        v175.m256i_i64[2] = 2;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 48;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v85 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v85 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v85, 2);
                                        v175.m256i_i64[2] = 3;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 40;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v87 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v87 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v87, 2);
                                        v175.m256i_i64[2] = 4;
                                        v175.m256i_i64[0] = ((long)v175.m256i_u8[8]) << 32;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v89 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v89 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v89, 2);
                                        v175.m256i_i64[2] = 5;
                                        v175.m256i_i64[0] = (int)(v175.m256i_i32[2] << 24);
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v91 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v91 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v91, 2);
                                        v175.m256i_i64[2] = 6;
                                        v175.m256i_i64[0] = v175.m256i_u8[8] << 16;
                                        v175.m256i_i64[1] = v173;
                                        if (v175.m256i_i32[4] >= v173.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v93 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v93 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v93, 2);
                                        v175.m256i_i64[2] = 7;
                                        v175.m256i_i64[0] = (int)(v175.m256i_i16[4] << 8);
                                        v175.m256i_i64[1] = v173;
                                        if ((v175.m256i_i32[4] >= v173.length) || (v175.m256i_i32[4] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        v95 = GetPrimitiveArrayCritical(v173, 0);
                                        v175.m256i_i32[2] = *(v95 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v173, v95, 2);
                                        v175.m256i_i64[0] = v175.m256i_u8[8];
                                        v175.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v175.m256i_u64[1]) = *v175.m256i_i8;
                                        v175.m256i_i64[0] = v175.m256i_i64[2];
                                        v175.m256i_i32[2] = 8;
                                        v97 = new byte[8];
                                        v175.m256i_i64[1] = v97;
                                        if (v97 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v175.m256i_i64[2] = v97;
                                        v175.m256i_i32[6] = 0;
                                        v176 = (int)(SHIBYTE(v175.m256i_u64[1]));
                                        if (v175.m256i_i32[6] >= v97.length) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v97, v175.m256i_u32[6], 1, v176, String.class);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 1;
                                        v176 = (int)(SBYTE6(v175.m256i_u64[1]));
                                        v101 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v101) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 2;
                                        v176 = (int)(SBYTE5(v175.m256i_u64[1]));
                                        v103 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v103) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 3;
                                        v105 = (int)(v175.m256i_u64[1] >>> 32);
                                        v105 = SBYTE4(v175.m256i_u64[1]);
                                        v106 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v106) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v105);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 4;
                                        v108 = v175.m256i_u64[1] >> 24;
                                        v108 = SBYTE3(v175.m256i_u64[1]);
                                        v109 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v109) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v108);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 5;
                                        v111 = v175.m256i_u64[1] >> 16;
                                        v111 = SBYTE2(v175.m256i_u64[1]);
                                        v112 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v112) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v111);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 6;
                                        v114 = v175.m256i_u64[1] >> 8;
                                        v114 = SBYTE1(v175.m256i_u64[1]);
                                        v115 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v115) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v114);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 7;
                                        v176 = (int)(((int)(v175.m256i_u64[1] >>> 32)) >>> 32);
                                        v176 = (byte)v175.m256i_u64[1];
                                        v117 = v175.m256i_i64[1].length;
                                        if ((v175.m256i_i32[6] >= v117) || (v175.m256i_i32[6] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        NativeSupport.setByteArrayRegion(v175.m256i_i64[1], v175.m256i_u32[6], 1, v176);
                                        v175.m256i_i64[1] = v173;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v175.m256i_i64[1] == 0) {
                                            // goto LABEL_182;
                                        }
                                        v175.m256i_i64[1] = v175.m256i_i64[1].doFinal(v175.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v175.m256i_i32[4] = 0;
                                        if (v175.m256i_i64[1] == 0) {
                                            // goto LABEL_182;
                                        }
                                        v121 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[4] >= v121) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[4] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v122 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[2] = *(v122 + v175.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v122, 2);
                                        v175.m256i_i64[1] = ((long)v175.m256i_u32[2]) << 56;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v175.m256i_i32[6] = 1;
                                        v123 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v123) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v124 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v124 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v124, 2);
                                        v175.m256i_i64[3] = 2;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 48;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v125 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v125) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v126 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v126 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v126, 2);
                                        v175.m256i_i64[3] = 3;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 40;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v127 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v127) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v128 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v128 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v128, 2);
                                        v175.m256i_i64[3] = 4;
                                        v175.m256i_i64[1] = ((long)v175.m256i_u8[16]) << 32;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v129 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v129) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v130 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v130 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v130, 2);
                                        v175.m256i_i64[3] = 5;
                                        v175.m256i_i64[1] = (int)(v175.m256i_i32[4] << 24);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v131 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v131) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v132 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v132 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v132, 2);
                                        v175.m256i_i64[3] = 6;
                                        v175.m256i_i64[1] = v175.m256i_u8[16] << 16;
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v133 = v175.m256i_i64[1].length;
                                        if (v175.m256i_i32[6] >= v133) {
                                            // goto LABEL_185;
                                        }
                                        if (v175.m256i_i32[6] < 0) {
                                            // goto LABEL_185;
                                        }
                                        v134 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v134 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v134, 2);
                                        v175.m256i_i64[3] = 7;
                                        v175.m256i_i64[1] = (int)(v175.m256i_i16[8] << 8);
                                        v175.m256i_i64[2] = v175.m256i_i64[1];
                                        v135 = v175.m256i_i64[1].length;
                                        if ((v175.m256i_i32[6] >= v135) || (v175.m256i_i32[6] < 0)) {
                                            // goto LABEL_185;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v175.m256i_i64[1], 0);
                                        v175.m256i_i32[4] = *(v136 + v175.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v175.m256i_i64[1], v136, 2);
                                        v175.m256i_i64[3] = 255;
                                        v175.m256i_i64[1] = v175.m256i_u8[16];
                                        *(v175.m256i_u64[1]) = *v175.m256i_i8;
                                        v175.m256i_i64[0] = v175.m256i_i64[2];
                                        v137 = v49 + 1;
                                        if ((v49 + 1) < 0x100) {
        }
                                        if (v64 == 0) {
                                            // goto LABEL_182;
                                        }
                                        if ((((int)v174) >= v64.length) || (((int)v174) < 0)) {
                                            // goto LABEL_185;
                                        }
                                        SetLongArrayRegion(v64, (int)v174, 1, v175.m256i_i64[0], Cipher.class);
                                        v173 = 8;
                                        v174 = v173;
                                        if (8 >= v173) {
                                            v175.m256i_i32[0] = 0;
                                            if (v64 == 0) {
                                                // goto LABEL_182;
                                            }
                                            if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                v154 = GetPrimitiveArrayCritical(v64, 0);
                                                v174 = *(v154 + (8 * v175.m256i_i32[0]));
                                                ReleasePrimitiveArrayCritical(v64, v154, 2);
                                                if (MV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (MV.T == 0) {
                                                    // goto LABEL_4;
                                                }
                                                MV.T = (int)v174;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v175.m256i_i32[0] = 2;
                                                if (v64 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                    v160 = GetPrimitiveArrayCritical(v64, 0);
                                                    v174 = *(v160 + (8 * v175.m256i_i32[0]));
                                                    ReleasePrimitiveArrayCritical(v64, v160, 2);
                                                    if (MV.u == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    MV.u = (int)v174;
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v175.m256i_i32[0] = 1;
                                                    if (v64 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    if ((v175.m256i_i32[0] < v64.length) && (v175.m256i_i32[0] >= 0)) {
                                                        v165 = GetPrimitiveArrayCritical(v64, 0);
                                                        v174 = *(v165 + (8 * v175.m256i_i32[0]));
                                                        ReleasePrimitiveArrayCritical(v64, v165, 2);
                                                        MV.z = (int)v174;
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                            // goto LABEL_185;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v147 = 0 + 1;
                                        }
                                        v174 = 8;
                                        v149 = 8 + 8;
                                        v175.m256i_i32[0] = 8 + 8;
                                        v68 = 0 + 1;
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
            // label LABEL_182:
            // goto LABEL_183;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
