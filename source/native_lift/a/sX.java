package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sX
public class sX implements aH {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public sX() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef402efb90  (()V)
    // lift confidence: low
    public void a() {
            long v5;
            long v7;
            long v12;
            long v13;
            long v17;
            long v20;
            long v21;
            long v23;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v89;
            long v94;
            long v95;
            long v99;
            long v101;
            long v103;
            long v110;
            long v115;
            long v124;
            long v126;
            long v132;
            long v136;
            long v137;
            long v144;
            long v148;
            long v151;
            long v155;
            long v158;
            long v161;
            long v163;
            long v169;
            long v171;
            long v176;
            long v177;
            long v181;
            long v183;
            long v185;
            long v192;
            long v197;
            long v203;
            long v206;
            long v208;
            long v214;
            long v216;
            long v217;
            long v219;
            long v223;
            long v224;
            long v228;
            long v231;
            long v233;
            long v240;
            long v246;
            long v252;
            long v255;
            long v257;
            long v263;
            long v265;
            long v266;
            long v268;
            long v271;
            long v273;
            long v280;
            long v285;
            long v294;
            long v296;
            long v303;
            long v304;
            long v311;
            long v315;
            long v318;
            long v322;
            long v325;
            long v328;
            long v330;
            long v336;
            long v339;
            long v344;
            long v345;
            long v349;
            long v351;
            long v352;
            long v358;
            long v359;
            long v363;
            long v365;
            long v367;
            long v374;
            long v379;
            long v387;
            long v389;
            long v395;
            long v397;
            long v402;
            long v403;
            long v407;
            long v410;
            long v412;
            long v419;
            long v424;
            long v432;
            long v434;
            long v440;
            long v442;
            long v443;
            long v446;
            long v448;
            long v455;
            long v460;
            long v469;
            long v471;
            long v479;
            long v480;
            long v487;
            long v491;
            long v494;
            long v498;
            long v500;
            long v503;
            long v505;
            long v511;
            long v516;
            long v521;
            long v526;
            long v528;
            long v529;
            long v530;
            long v532;

        v5 = sX.a ^ 0x30A468BC97BE;
        if (((int)(NativeSupport.raw(20050, v528))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v532 = v48.findStatic();
            return;
            v62 = new Class[2];
            v62[0] = Long.TYPE;
            v62[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v48;
            v72[1] = "\u00c6";
            v72[2] = v70;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 20050, v78);
        }
        v7 = new Object[2];
        v12 = Long.valueOf();
        v7[0] = v12;
        v13 = Long.valueOf();
        v7[1] = v13;
        v17 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(20052, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_75;
            }
            if (lookup == 0) {
                // goto LABEL_75;
            }
            v80 = Object.lookup();
            // goto LABEL_75;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_75;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (sX.class == 0) {
                // goto LABEL_75;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            v148 = env;
            if (self.findStatic == 0) {
                v81 = NativeSupport.raw(a1);
                // goto LABEL_76;
            }
            v516 = NativeSupport.raw(a1, "a");
            v532 = v80.findStatic();
            // goto LABEL_75;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v151 = NativeSupport.raw(a1, 2, Class.class, 0, v516, v144, MethodHandles.Lookup.class, v528);
            if (Long.class == 0) {
                // goto LABEL_75;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                v81 = NativeSupport.raw(a1);
                // goto LABEL_76;
            }
            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[0] = v158;
            v151[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_75;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v136 = env;
            if (Object.class == 0) {
                // label LABEL_148:
                v81 = NativeSupport.raw(a1);
                // goto LABEL_76;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
            v163[0] = v80;
            v163[1] = "\u00c6";
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_75;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_75;
            }
            v528 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_75;
            }
            v528 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v169 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 20052, v169);
        }
        v20 = env;
        if (Object.class == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v21 = NativeSupport.raw(a1, 2, Object.class, 0, v7);
        // label LABEL_79:
        v85 = NativeSupport.exceptionOccurred();
        // label LABEL_81:
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_440;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            // goto LABEL_435;
        }
        // label LABEL_83:
        if (((int)(NativeSupport.raw(20057, v528))) != 0) {
            // goto LABEL_84;
        }
        v101 = Object.lookup();
        return;
        v103 = new Class[3];
        v103[0] = MethodHandles.Lookup.class;
        v103[1] = String.class;
        v103[2] = MethodType.class;
        v110 = MethodType.methodType();
        return;
        v101.findStatic();
        return;
        v115 = new Class[3];
        v115[0] = Object.class;
        v115[1] = Long.TYPE;
        v115[2] = Long.TYPE;
        v124 = MethodType.methodType();
        v126 = new Object[3];
        v126[0] = v101;
        v126[1] = "\u00c6";
        v126[2] = v124;
        v528 = InternalUtil.invokeMethodHandle();
        v528 = InternalUtil.spreadOf();
        v132 = NewGlobalRef(v528);
        // goto LABEL_123;
        v27 = v23.method();
        v21[0] = v27;
        v28 = InternalUtil.class.method();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v17 == 0) {
            if (v32 == 0) {
                // goto LABEL_189;
            }
            if (((int)(NativeSupport.raw(20058, v528))) == 0) {
                v231 = Object.lookup();
                return;
                v233 = new Class[3];
                v233[0] = MethodHandles.Lookup.class;
                v233[1] = String.class;
                v233[2] = MethodType.class;
                v240 = MethodType.methodType();
                v532 = v231.findStatic();
                return;
                v246 = new Class[2];
                v252 = GetStaticObjectField(Long.class);
                v246[0] = v252;
                v246[1] = Long.TYPE;
                v255 = MethodType.methodType();
                v257 = new Object[3];
                v257[0] = v231;
                v257[1] = "\u00c6";
                v257[2] = v255;
                v528 = InternalUtil.invokeMethodHandle();
                v528 = InternalUtil.spreadOf();
                v263 = NewGlobalRef(v528);
                v528 = sub_46EF4360ED20(a1, 20058, v263);
            }
            v171 = new Object[2];
            v176 = Long.valueOf();
            v171[0] = v176;
            v177 = Long.valueOf();
            v171[1] = v177;
            v181 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(20060, v528))) == 0) {
            v183 = Object.lookup();
            return;
            v185 = new Class[3];
            v185[0] = MethodHandles.Lookup.class;
            v185[1] = String.class;
            v185[2] = MethodType.class;
            v192 = MethodType.methodType();
            return;
            v532 = v183.findStatic();
            return;
            v197 = new Class[2];
            v203 = GetStaticObjectField(Long.class);
            v197[0] = v203;
            v197[1] = Long.TYPE;
            v206 = MethodType.methodType();
            v208 = new Object[3];
            v208[0] = v183;
            v208[1] = "\u00c6";
            v208[2] = v206;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 20060, v214);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v44 != 0) {
            v530 = v44.B();
            if (v181 != 0) {
                v181.P(v530);
                // label LABEL_189:
                if (((int)(NativeSupport.raw(20062, v528))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_237;
                    }
                    if (lookup == 0) {
                        // goto LABEL_237;
                    }
                    v265 = Object.lookup();
                    // goto LABEL_237;
                    v303 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v303 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                    v303 = env;
                    if (String.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v304, 1, String.class);
                    v303 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v304, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_237;
                    }
                    v311 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    if (sX.class == 0) {
                        // goto LABEL_237;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_237;
                    }
                    v315 = env;
                    if (self.findStatic == 0) {
                        v266 = NativeSupport.raw(a1);
                        // goto LABEL_238;
                    }
                    v521 = NativeSupport.raw(a1, "a");
                    v532 = v265.findStatic();
                    // goto LABEL_237;
                    v303 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v318 = NativeSupport.raw(a1, 2, Class.class, 0, v521, v311, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_237;
                    }
                    v322 = env;
                    if (Long.TYPE == 0) {
                        v266 = NativeSupport.raw(a1);
                        // goto LABEL_238;
                    }
                    v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v318[0] = v325;
                    v318[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_237;
                    }
                    v328 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    v303 = env;
                    if (Object.class == 0) {
                        // label LABEL_299:
                        v266 = NativeSupport.raw(a1);
                        // goto LABEL_238;
                    }
                    v330 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
                    v330[0] = v265;
                    v330[1] = "\u00c6";
                    v330[2] = v328;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_237;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_237;
                    }
                    v528 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_237;
                    }
                    v528 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_237;
                    }
                    v336 = NewGlobalRef(v528);
                    v528 = sub_46EF4360ED20(a1, 20062, v336);
                }
                v216 = env;
                if (Object.class == 0) {
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_244;
                }
                v217 = NativeSupport.raw(a1, 2, Object.class, 0);
                // label LABEL_242:
                v268 = NativeSupport.exceptionOccurred();
                // label LABEL_244:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_440;
                }
                if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
                    // goto LABEL_435;
                }
                // label LABEL_246:
                if (((int)(NativeSupport.raw(20069, v528))) == 0) {
                    v271 = Object.lookup();
                    return;
                    v273 = new Class[3];
                    v273[0] = MethodHandles.Lookup.class;
                    v273[1] = String.class;
                    v273[2] = MethodType.class;
                    v280 = MethodType.methodType();
                    return;
                    v271.findStatic();
                    return;
                    v285 = new Class[3];
                    v285[0] = Object.class;
                    v285[1] = Long.TYPE;
                    v285[2] = Long.TYPE;
                    v294 = MethodType.methodType();
                    v296 = new Object[3];
                    v296[0] = v271;
                    v296[1] = "\u00c6";
                    v296[2] = v294;
                    v528 = InternalUtil.invokeMethodHandle();
                    v528 = InternalUtil.spreadOf();
                    v132 = NewGlobalRef(v528);
                    // goto LABEL_123;
                }
                // label LABEL_84:
                v89 = new Object[3];
                v89[0] = v268;
                v94 = Long.valueOf();
                v89[1] = v94;
                v95 = Long.valueOf();
                v89[2] = v95;
                v99 = InternalUtil.invokeSpread();
                if (v99 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_370;
                v223 = v219.method();
                v217[0] = v223;
                v224 = InternalUtil.class.method();
                v217[1] = v224;
                v228 = InternalUtil.invokeSpread();
                if (v17 == 0) {
                    if (v228 == 0) {
                        // goto LABEL_315;
                    }
                    if (((int)(NativeSupport.raw(20071, v528))) == 0) {
                        v410 = Object.lookup();
                        return;
                        v412 = new Class[3];
                        v412[0] = MethodHandles.Lookup.class;
                        v412[1] = String.class;
                        v412[2] = MethodType.class;
                        v419 = MethodType.methodType();
                        return;
                        v532 = v410.findStatic();
                        v424 = new Class[2];
                        v424[0] = Long.TYPE;
                        v424[1] = Long.TYPE;
                        v432 = MethodType.methodType();
                        v434 = new Object[3];
                        v434[0] = v410;
                        v434[1] = "\u00c6";
                        v434[2] = v432;
                        v528 = InternalUtil.invokeMethodHandle();
                        v528 = InternalUtil.spreadOf();
                        v440 = NewGlobalRef(v528);
                        v528 = sub_46EF4360ED20(a1, 20071, v440);
                    }
                    v339 = new Object[2];
                    v344 = Long.valueOf();
                    v339[0] = v344;
                    v345 = Long.valueOf();
                    v339[1] = v345;
                    v349 = InternalUtil.invokeSpread();
                }
                if (v349 == 0) {
                    // goto LABEL_370;
                }
                v349.c();
                // label LABEL_315:
                if (((int)(NativeSupport.raw(20074, v528))) != 0) {
                    // label LABEL_316:
                    v351 = env;
                    v352 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v358 = Long.valueOf();
                    v352[0] = v358;
                    v359 = Long.valueOf();
                    v352[1] = v359;
                    v363 = InternalUtil.invokeSpread();
                    if (v17 == 0) {
                        if (v363 == 0) {
                            return;
                        }
                        if (((int)(NativeSupport.raw(20079, v528))) == 0) {
                            v365 = Object.lookup();
                            return;
                            v367 = new Class[3];
                            v367[0] = MethodHandles.Lookup.class;
                            v367[1] = String.class;
                            v367[2] = MethodType.class;
                            v374 = MethodType.methodType();
                            return;
                            v365.findStatic();
                            return;
                            v379 = new Class[2];
                            v379[0] = Long.TYPE;
                            v379[1] = Long.TYPE;
                            v387 = MethodType.methodType();
                            v389 = new Object[3];
                            v389[0] = v365;
                            v389[1] = "\u00c6";
                            v389[2] = v387;
                            v528 = InternalUtil.invokeMethodHandle();
                            v528 = InternalUtil.spreadOf();
                            v395 = NewGlobalRef(v528);
                            v528 = sub_46EF4360ED20(a1, 20079, v395);
                        }
                        v397 = new Object[2];
                        v402 = Long.valueOf();
                        v397[0] = v402;
                        v403 = Long.valueOf();
                        v397[1] = v403;
                        v407 = InternalUtil.invokeSpread();
                    }
                    if (v407 != 0) {
                        v529 = v407.W();
                        return;
                    }
                    // label LABEL_370:
                    // label LABEL_301:
                    return;
                    // goto LABEL_402;
                    v82 = NativeSupport.raw(a1);
                    v87 = env;
                    if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                        // label LABEL_405:
                        if (((int)(NativeSupport.raw(20077, v528))) == 0) {
                            v446 = Object.lookup();
                            return;
                            v448 = new Class[3];
                            v448[0] = MethodHandles.Lookup.class;
                            v448[1] = String.class;
                            v448[2] = MethodType.class;
                            v455 = MethodType.methodType();
                            return;
                            v446.findStatic();
                            return;
                            v460 = new Class[3];
                            v460[0] = Object.class;
                            v460[1] = Long.TYPE;
                            v460[2] = Long.TYPE;
                            v469 = MethodType.methodType();
                            v471 = new Object[3];
                            v471[0] = v446;
                            v471[1] = "\u00c6";
                            v471[2] = v469;
                            v528 = InternalUtil.invokeMethodHandle();
                            v528 = InternalUtil.spreadOf();
                            v132 = NewGlobalRef(v528);
                            // label LABEL_123:
                            v528 = sub_46EF4360ED20(a1, 20077, v132);
                            // goto LABEL_84;
                        }
                        // goto LABEL_84;
                    }
                    // label LABEL_435:
                    Throw(v82);
                    return;
                    // label LABEL_440:
                    NativeSupport.raw(a1);
                    // goto LABEL_435;
                }
                // label LABEL_402:
                v443 = NativeSupport.exceptionOccurred();
                // goto LABEL_403;
                v479 = env;
                if (Class.class == 0) {
                    // goto LABEL_466;
                }
                v480 = NativeSupport.raw(a1, 3, Class.class, 0);
                v479 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v480, 0, MethodHandles.Lookup.class);
                v479 = env;
                if (String.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v480, 1, String.class);
                v479 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_466;
                }
                NativeSupport.raw(a1, v480, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_402;
                }
                v487 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_402;
                }
                if (sX.class == 0) {
                    // goto LABEL_402;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                v491 = env;
                if (self.findStatic != 0) {
                    v526 = NativeSupport.raw(a1, "a");
                    v532 = v442.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_402;
                    }
                    if (Gc.class == 0) {
                        // goto LABEL_402;
                    }
                    v479 = env;
                    if (Class.class == 0) {
                        // label LABEL_466:
                        v443 = NativeSupport.raw(a1);
                        // goto LABEL_403;
                    }
                    v494 = NativeSupport.raw(a1, 2, Class.class, 0, v526, v487, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_402;
                    }
                    v498 = env;
                    v500 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v494[0] = v500;
                    v494[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_402;
                    }
                    v503 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_402;
                    }
                    v479 = env;
                    v505 = NativeSupport.raw(a1, 3, Object.class, 0, v494);
                    v505[0] = v442;
                    v505[1] = "\u00c6";
                    v505[2] = v503;
                    v528 = InternalUtil.invokeMethodHandle();
                    v528 = InternalUtil.spreadOf();
                    v511 = NewGlobalRef(v528);
                    v528 = sub_46EF4360ED20(a1, 20074, v511);
                    // goto LABEL_316;
                    // goto LABEL_402;
                    // goto LABEL_466;
                    v443 = NativeSupport.raw(a1);
                } else {
                    v443 = NativeSupport.raw(a1);
                }
                // label LABEL_403:
                v84 = env;
                if ((NativeSupport.raw(a1, v443, Pl.class)) != 0) {
                    // goto LABEL_405;
                }
                // goto LABEL_435;
                // label LABEL_434:
                NativeSupport.raw(a1);
                // goto LABEL_435;
                // goto LABEL_237;
                // goto LABEL_242;
                // label LABEL_237:
                v266 = NativeSupport.exceptionOccurred();
                // label LABEL_238:
                v84 = env;
                if (Pl.class == 0) {
                    // goto LABEL_434;
                }
                if ((NativeSupport.raw(a1, v266, Pl.class)) == 0) {
                    // goto LABEL_435;
                }
                // goto LABEL_246;
            }
        }
        // goto LABEL_301;
        // goto LABEL_75;
        // goto LABEL_79;
        // label LABEL_75:
        v81 = NativeSupport.exceptionOccurred();
        // label LABEL_76:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_434;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            // goto LABEL_435;
        }
        // goto LABEL_83;
    }

    // native EA: 0x46ef402f5960  ((J)V)
    // lift confidence: medium
    public void u(long arg0) {
            long v6;
            long v11;
            long v13;
            long v14;
            long v19;
            long v21;
            long v28;
            long v36;
            long v42;
            long v46;
            long v48;
            long v54;
            long v58;

        if (((int)(NativeSupport.raw(20055, v58))) == 0) {
            v19 = Object.lookup();
            return;
            v21 = new Class[3];
            v21[0] = MethodHandles.Lookup.class;
            v21[1] = String.class;
            v21[2] = MethodType.class;
            v28 = MethodType.methodType();
            v19.findStatic();
            v36 = new Class[3];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v36[2] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v19;
            v48[1] = "\u00c6";
            v48[2] = v46;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 20055, v54);
        }
        v6 = new Object[3];
        v11 = Long.valueOf();
        v6[0] = v11;
        v13 = Long.valueOf();
        v6[1] = v13;
        v14 = Long.valueOf();
        v6[2] = v14;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef402f62a0  (()V)
    // lift confidence: high
    public void v() {
            long v6;
            long v11;
            long v12;
            long v17;
            long v19;
            long v26;
            long v34;
            long v42;
            long v44;
            long v50;
            Object[] v53 = new Object[10];

        if (((int)(NativeSupport.raw(20059, stack))) == 0) {
            v17 = Object.lookup();
            return;
            v19 = new Class[3];
            v19[0] = MethodHandles.Lookup.class;
            v19[1] = String.class;
            v19[2] = MethodType.class;
            v26 = MethodType.methodType();
            v17.findStatic();
            v34 = new Class[2];
            v34[0] = Long.TYPE;
            v34[1] = Long.TYPE;
            v42 = MethodType.methodType();
            v44 = new Object[3];
            v44[0] = v17;
            v44[1] = "\u00c6";
            v44[2] = v42;
            v50 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef402f6b70  (()V)
    // lift confidence: high
    public void T() {
        oh.H();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef402f6c30  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef402f6c40  ((JJ)I)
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
        if (sX.class == 0) {
            // goto LABEL_138;
        }
        if (sX.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sX.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= sX.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (sX.c[0] != 0) {
            // goto LABEL_7;
        }
        if (sX.class == 0) {
            // goto LABEL_138;
        }
        if (sX.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sX.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= sX.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((sX.b[0] != 0) && ((sX.b[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = sX.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (sX.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = sX.b[0].toCharArray();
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
                        if (sX.class == 0) {
                            break;
                        }
                        if (sX.c == 0) {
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
                        if (sX.c == 0) {
                            // goto LABEL_135;
                        }
                        sX.c[(int)v6] = v50;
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

    // native EA: 0x46ef402f7c60  (()V)
    // lift confidence: low
    private static void b() {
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
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            Object[] v143 = new Object[4];
            Object[] v146 = new Object[3];
            Object[] v148 = new Object[3];
            Object[] v150 = new Object[5];
            Object[] v153 = new Object[5];
            Object[] v156 = new Object[5];
            Object[] v159 = new Object[8];
            Object[] v162 = new Object[8];
            Object[] v165 = new Object[4];
            Object[] v166 = new Object[6];
            Object[] v167 = new Object[11];

        if (((int)(NativeSupport.raw(20061, v115))) != 0) {
            if (sX.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0xA00270010003A);
            v115 = v35.intern();
            v37 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 20061, v37);
            if (sX.b == 0) {
                // goto LABEL_70;
            }
        }
        sX.b[0] = v115;
        if (((int)(NativeSupport.raw(20063, v114))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x1B003200700006);
            v114 = v39.intern();
            v41 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 20063, v41);
        }
        sX.b[1] = v114;
        if (((int)(NativeSupport.raw(20064, v113))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x6006700510047);
            v113 = v42.intern();
            v44 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 20064, v44);
        }
        sX.b[2] = v113;
        if (((int)(NativeSupport.raw(20065, v112))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x500280055007B);
            v112 = v45.intern();
            v47 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 20065, v47);
        }
        sX.b[3] = v112;
        if (((int)(NativeSupport.raw(20066, v111))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x2700150054001E);
            v111 = v48.intern();
            v50 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 20066, v50);
        }
        sX.b[4] = v111;
        if (((int)(NativeSupport.raw(20067, v110))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x4D0024003C0077);
            v110 = v51.intern();
            v53 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 20067, v53);
        }
        sX.b[5] = v110;
        if (((int)(NativeSupport.raw(20068, v109))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v109 = v54.intern();
            v56 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 20068, v56);
        }
        sX.b[6] = v109;
        if (((int)(NativeSupport.raw(20070, v108))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x130067007F003F);
            v108 = v57.intern();
            v59 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 20070, v59);
        }
        sX.b[7] = v108;
        if (((int)(NativeSupport.raw(20072, v107))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x570036001A0066);
            v107 = v60.intern();
            v62 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 20072, v62);
        }
        sX.b[8] = v107;
        sX.b[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(20073, v106))) != 0) {
            if (sX.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v106 = v63.intern();
            v65 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 20073, v65);
            if (sX.c == 0) {
                // goto LABEL_70;
            }
        }
        sX.c[9] = v106;
        sX.b[10] = Long.TYPE;
        if (((int)(NativeSupport.raw(20075, v105))) != 0) {
            if (sX.c != 0) {
                // goto LABEL_51;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v105 = v66.intern();
            v68 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 20075, v68);
            if (sX.c != 0) {
                // label LABEL_51:
                sX.c[10] = v105;
                if (((int)(NativeSupport.raw(20076, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v104 = v69.intern();
                    v71 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 20076, v71);
                }
                sX.b[11] = v104;
                if (((int)(NativeSupport.raw(20078, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v103 = v72.intern();
                    v74 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 20078, v74);
                }
                sX.b[12] = v103;
                if (((int)(NativeSupport.raw(20080, v102))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v102 = v75.intern();
                    v77 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 20080, v77);
                }
                sX.b[13] = v102;
                if (((int)(NativeSupport.raw(20081, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v101 = v78.intern();
                    v80 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 20081, v80);
                }
                sX.b[14] = v101;
                if (((int)(NativeSupport.raw(20082, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v100 = v81.intern();
                    v83 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 20082, v83);
                }
                sX.b[15] = v100;
                if (((int)(NativeSupport.raw(20083, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v99 = v85.intern();
                    v87 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 20083, v87);
                }
                sX.b[16] = v99;
                if (((int)(NativeSupport.raw(20084, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v98 = v89.intern();
                    v91 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 20084, v91);
                }
                sX.b[17] = v98;
                if (((int)(NativeSupport.raw(20086, v97))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v97 = v93.intern();
                    v95 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 20086, v95);
                }
                sX.b[18] = v97;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef402f9bc0  ((JJ)Ljava/lang/Class;)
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

        v53 = sX.a(arg0);
        v54 = v53;
        if (sX.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= sX.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((sX.b[0] == 0) || (v15 = sX.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((sX.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (sX.class == 0) {
            // goto LABEL_41;
        }
        if (sX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (sX.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, sX.class, sX.c);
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
        if (sX.class == 0) {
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
        if (sX.class == 0) {
            // goto LABEL_41;
        }
        if (sX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, sX.class, sX.b);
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

    // native EA: 0x46ef402fa3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef402fa820  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (sX.class == 0) {
            // goto LABEL_4;
        }
        if (sX.a == 0) {
            // goto LABEL_4;
        }
        v30 = sX.a(arg0);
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
                if (sX.class == 0) {
                    // goto LABEL_4;
                }
                if (sX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = sX.b(v30);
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

    // native EA: 0x46ef402fac00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (sX.class == 0) {
            // goto LABEL_4;
        }
        if (sX.a == 0) {
            // goto LABEL_4;
        }
        v150 = sX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (sX.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= sX.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (sX.b[0] != 0) {
            v16 = sX.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (sX.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (sX.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < sX.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (sX.c[0] != 0) {
                        v150 = sX.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (sX.c[0] != 0) {
                            v150 = sX.c[0].substring(v151);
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
                            if (sX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = sX.b(v150);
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
                            if (sX.c[0] != 0) {
                                v150 = sX.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (sX.c[0] != 0) {
                                    v150 = sX.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (sX.c[0] != 0) {
                                        v150 = sX.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = sX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (sX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = sX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (sX.b == 0) {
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
                                                if (sX.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                sX.b[(int)v151] = v124;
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
                                                        if (sX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (sX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = sX.b(v150);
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
                                            if (sX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sX.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(20085, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 20085, v94);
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
                                                if (((int)(NativeSupport.raw(20087, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 20087, v148);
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
                                            if (sX.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sX.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = sX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (sX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (sX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = sX.b(&0x2EAF59375C2A0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = sX.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (sX.class == 0) {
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
        v108 = sX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (sX.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = sX.b[0].getKey();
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

    // native EA: 0x46ef402fcc10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef402fd390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (sX.class == 0) {
            // goto LABEL_4;
        }
        if (sX.a == 0) {
            // goto LABEL_4;
        }
        v37 = sX.a(arg0);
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
                if (sX.class == 0) {
                    // goto LABEL_4;
                }
                if (sX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = sX.b(v37);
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

    // native EA: 0x46ef402fd7f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (sX.class == 0) {
            // goto LABEL_4;
        }
        if (sX.a == 0) {
            // goto LABEL_4;
        }
        v315 = sX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (sX.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= sX.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((sX.b[0] == 0) || (v16 = sX.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = sX.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (sX.b[0] != 0) {
                v315 = sX.b[0].getKey();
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
        if (sX.class == 0) {
            // goto LABEL_4;
        }
        if (sX.b == 0) {
            // goto LABEL_4;
        }
        v315 = sX.b(v315);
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
                if (sX.class == 0) {
                    // goto LABEL_4;
                }
                if (sX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = sX.b(v315);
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
        if (sX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (sX.a == 0) {
                // goto LABEL_4;
            }
            v315 = sX.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(20088, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 20088, v105);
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
                v315 = sX.b(&0x2EAF59375C2A0);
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
                            if (sX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = sX.b(v315);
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
                        if (sX.b == 0) {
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
                        if (sX.b == 0) {
                            // goto LABEL_289;
                        }
                        sX.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(20089, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 20089, v172);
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
                        if (((int)(NativeSupport.raw(20090, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 20090, v197);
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
                        if (sX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sX.b[0].getName();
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
                        if (sX.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sX.b[0].getName();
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
                                if (((int)(NativeSupport.raw(20094, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 20094, v223);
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
                        if (sX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (sX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = sX.b(&0x2EAF59375C2A0);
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
            if (sX.class == 0) {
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

    // native EA: 0x46ef40300d10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 79)) > 0x2B) || (, !(_bittest64(&0x80100000001, (int)(v139 - 79))))) {
            if (((int)v139) != 207) {
                if (sX.class == 0) {
                    // goto LABEL_19;
                }
                if (sX.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (sX.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, sX.class, sX.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (sX.b == 0) {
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
                v139 = NativeSupport.raw(a1, sX.class, sX.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (sX.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, sX.class, sX.a, arg4);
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
                                    if (v139 == 198) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 107) {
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
        if (sX.class == 0) {
            // goto LABEL_19;
        }
        if (sX.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, sX.class, sX.c, arg4);
        v20 = env;
        if (sX.b == 0) {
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
        v139 = NativeSupport.raw(a1, sX.class, sX.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (sX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, sX.class, sX.a, arg4);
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
                            case 207:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 122:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 111:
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
        if (((int)(NativeSupport.raw(20097, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 20097, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(20099, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 20099, v111);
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
        if (((int)(NativeSupport.raw(20100, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 20100, v114);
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

    // native EA: 0x46ef40302b50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = sX.a(arg0);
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

    // native EA: 0x46ef40303200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sX.class == 0) {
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
        if (sX.class == 0) {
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
        if (((int)(NativeSupport.raw(20091, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 20091, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(20092, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 20092, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(20093, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 20093, v79);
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
            super.<init>(v86, sX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef403043b0  (()V)
    // lift confidence: high
    private static void _ef633917cb85c4521360ef31a2368765() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            sX.a = odd.hc(v5.lookupClass());
            sX.b = new Object[(int)19];
            sX.c = new String[(int)19];
            sX.b();
        }
    }

}
