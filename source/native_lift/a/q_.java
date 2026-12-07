package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/q_
public class q_ extends q6 {

    public Mk VD; // La/Mk;
    private static long ab; // J
    private static Object[] gb; // [Ljava/lang/Object;
    private static String[] tb; // [Ljava/lang/String;

    public q_() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fa22b20  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float J(Object[] arg0) {
            byte v10;
            byte v17;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v43;
            long v44;
            long v48;
            byte v51;
            float v54;
            float v63;
            float v66;
            float v67;
            long v69;
            long v71;
            long v78;
            long v84;
            long v92;
            long v94;
            long v100;
            long v102;
            long v107;
            long v108;
            long v112;
            long v114;
            long v116;
            long v123;
            long v129;
            long v142;
            long v144;
            long v148;
            long v150;
            long v154;
            long v159;
            long v160;
            long v164;
            long v169;
            long v171;
            long v177;
            long v185;
            long v193;
            long v194;
            long v200;
            long v201;
            long v206;
            long v207;
            long v211;
            double v213;
            double v215;
            int v217;
            long v222;
            long v224;
            long v231;
            long v236;
            long v242;
            long v245;
            long v247;
            long v253;
            long v255;
            long v257;
            long v260;
            long v265;
            long v279;
            long v281;
            long v285;
            long v286;
            long v288;
            byte v290;
            long v292;
            long v293;
            long v295;
            long v298;
            long v299;
            long v305;
            long v306;
            long v310;
            long v312;
            long v313;
            long v315;
            byte v316;
            long v320;
            long v321;
            long v324;
            long v329;
            long v330;
            long v334;
            long v336;
            long v338;
            long v345;
            long v350;
            long v359;
            long v361;
            long v367;
            long v368;
            long v370;
            long v372;
            long v377;
            long v378;
            long v382;
            long v385;
            long v387;
            long v394;
            long v399;
            long v408;
            long v410;
            long v416;
            long v418;
            long v419;
            long v426;
            long v428;
            long v434;
            long v435;
            long v440;
            long v442;
            long v445;
            long v447;
            long v453;
            long v455;
            long v458;
            long v460;
            long v463;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v474;
            long v475;
            long v476;
            double v477;
            long v478;
            long v479;
            long v481;
            long v482;
            long v485;
            long v486;
            long v488;

        v477 = 1;
        if (arg0 == 0) {
            // goto LABEL_375;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_376;
        }
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_212;
        }
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        if (self.longValue == 0) {
            // goto LABEL_378;
        }
        if (arg0[1] == 0) {
            // goto LABEL_375;
        }
        v476 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v477 = 2;
        if (arg0 == 0) {
            // goto LABEL_375;
        }
        if ((((int)v477) >= arg0.length) || (((int)v477) < 0)) {
            // goto LABEL_3;
        }
        v476 = arg0[v477];
        if (Boolean.class == 0) {
            // goto LABEL_378;
        }
        v17 = v476 instanceof Boolean;
        if (v17 == 0) {
            // goto LABEL_212;
        }
        if (Boolean.class == 0) {
            // goto LABEL_378;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_378;
        }
        if (v476 == 0) {
            // goto LABEL_375;
        }
        v476 = (int)(v476.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (q_.class == 0) {
            // goto LABEL_378;
        }
        if (q_.ab == 0) {
            // goto LABEL_378;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v23 = q_.ab ^ v476;
        if (((int)(NativeSupport.raw(21810, v474))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            if (lookup == 0) {
                // goto LABEL_378;
            }
            v222 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_378;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v224 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            v224[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_378;
            }
            v224[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            v224[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_378;
            }
            v231 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            if (self.findStatic == 0) {
                // goto LABEL_378;
            }
            v465 = &aBxes[2];
            v481 = v222.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_378;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v236 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_378;
            }
            v242 = GetStaticObjectField(Long.class);
            v236[0] = v242;
            v236[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            v245 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v247 = new Object[3];
            v247[0] = v222;
            v247[1] = "j";
            v247[2] = v245;
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_378;
            }
            v474 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_378;
            }
            v474 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v253 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 21810, v253);
        }
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        v25 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_378;
        }
        v30 = Long.valueOf();
        v25[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_378;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_378;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (((int)(NativeSupport.raw(21811, v474))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            if (lookup == 0) {
                // goto LABEL_378;
            }
            v255 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_378;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v257 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            v260 = env;
            NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_378;
            }
            v257[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            v257[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_378;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (q_.class == 0) {
                // goto LABEL_378;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_378;
            }
            if (self.findStatic == 0) {
                // goto LABEL_378;
            }
            v466 = &aBxes[2];
            v482 = v255.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_378;
            if (Class.class == 0) {
                // goto LABEL_378;
            }
            v485 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_378;
            }
            v485[0] = Long.TYPE;
            v485[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_378;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v281 = new Object[3];
            v281[0] = v255;
            v281[1] = "\u00ec";
            v281[2] = v279;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_378;
            }
            v474 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_378;
            }
            v474 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v285 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 21811, v285);
        }
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        v38 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_378;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_378;
        }
        v43 = Long.valueOf();
        v38[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_378;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_378;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (v48 == 0) {
            // label LABEL_267:
            v475 = 1132068864;
            // label LABEL_268:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return 0.0f;
        }
        v476 = 0;
        if ((((int)v476) >= arg0.length) || (((int)v476) < 0)) {
            // goto LABEL_3;
        }
        v475 = arg0[v476];
        if (List.class == 0) {
            // goto LABEL_378;
        }
        v51 = v475 instanceof List;
        if (v51 == 0) {
            // label LABEL_212:
            // label LABEL_213:
            // label LABEL_376:
            // goto LABEL_377;
            // goto LABEL_378;
        }
        if (List.class == 0) {
            // goto LABEL_378;
        }
        if (self.iterator == 0) {
            // goto LABEL_378;
        }
        if (v475 == 0) {
            // label LABEL_375:
            // goto LABEL_376;
        }
        v475 = v475.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_378;
        }
        if (Iterator.class == 0) {
            // goto LABEL_378;
        }
        v54 = 0.0;
        if (v476 != 0) {
            v54 = 34.0;
        }
        while (1) {
            v485 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_378;
            }
            if (v475 == 0) {
                // goto LABEL_375;
            }
            v475 = (int)(v475.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (((int)v475) == 0) {
                // goto LABEL_267;
            }
            if (self.next == 0) {
                // goto LABEL_378;
            }
            if (v475 == 0) {
                // goto LABEL_375;
            }
            v475 = v475.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (CEn.class == 0) {
                // goto LABEL_378;
            }
            if ((v475 instanceof CEn) == 0) {
                // goto LABEL_213;
            }
            v475 = 1117782016;
            if (v35 == 0) {
                // goto LABEL_268;
            }
            v477 = 0;
            if (Object.class == 0) {
                v286 = NativeSupport.exceptionOccurred();
                v288 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_410;
                }
                if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                    v290 = v286 instanceof Pl;
                    // label LABEL_362:
                    if (v290 != 0) {
                        // goto LABEL_363;
                    }
                    // label LABEL_410:
                    Throw(v286);
                    // goto LABEL_378;
                }
                // goto LABEL_279;
            }
            v477 = COERCE_DOUBLE(new Object[(int)v477]);
            if (v477 == 0.0) {
                // goto LABEL_276;
            }
            if (CEn.class == 0) {
                // goto LABEL_276;
            }
            if (self.b == 0) {
                // goto LABEL_276;
            }
            if (v475 == 0) {
                v292 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_276:
                    v293 = NativeSupport.exceptionOccurred();
                } else {
                    v293 = NativeSupport.raw(a1);
                }
                v295 = env;
                if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
                    v316 = v293 instanceof Pl;
                    // goto LABEL_300;
                }
                // goto LABEL_279;
                // label LABEL_306:
                NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v476 = v475.b(v477);
            if (NativeSupport.hasException()) {
                v286 = NativeSupport.exceptionOccurred();
                v295 = env;
                if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                    if ((v286 instanceof Pl) == 0) {
                        // goto LABEL_410;
                    }
                    // goto LABEL_363;
                }
                // label LABEL_279:
                if (((int)(NativeSupport.raw(21812, v474))) != 0) {
                    // label LABEL_280:
                    v298 = env;
                    if (Object.class != 0) {
                        v299 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v299[0] = v286;
                        v305 = Long.valueOf();
                        v299[1] = v305;
                        v306 = Long.valueOf();
                        v299[2] = v306;
                        v310 = InternalUtil.invokeSpread();
                        if (v310 != 0) {
                            Throw();
                        } else {
                            v455 = env;
                            if (NullPointerException.class == 0) {
                                v313 = NativeSupport.raw(a1);
                                // goto LABEL_297;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_296;
                        v368 = NativeSupport.exceptionOccurred();
                    } else {
                        v368 = NativeSupport.raw(a1);
                    }
                    v370 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_410;
                    }
                    v290 = NativeSupport.raw(a1, v368, Pl.class);
                    // goto LABEL_362;
                }
                if (Object.class == 0) {
                    // goto LABEL_296;
                }
                if (lookup == 0) {
                    // goto LABEL_296;
                }
                v312 = Object.lookup();
                // goto LABEL_296;
                v418 = env;
                v419 = NativeSupport.raw(a1, 3, Class.class, 0);
                v418 = env;
                NativeSupport.raw(a1, v419, 0, MethodHandles.Lookup.class);
                v418 = env;
                NativeSupport.raw(a1, v419, 1, String.class);
                v418 = env;
                NativeSupport.raw(a1, v419, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_296;
                }
                v426 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                // goto LABEL_296;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_296;
                }
                v428 = env;
                if (self.findStatic == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v469 = NativeSupport.raw(a1, &aBxes[2]);
                v312.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_296:
                    v313 = NativeSupport.exceptionOccurred();
                    // label LABEL_297:
                    v315 = env;
                    if (Pl.class == 0) {
                        // label LABEL_325:
                        NativeSupport.raw(a1);
                        // goto LABEL_410;
                    }
                    v316 = NativeSupport.raw(a1, v313, Pl.class);
                    // label LABEL_300:
                    if (v316 == 0) {
                        // goto LABEL_410;
                    }
                    // label LABEL_363:
                    // label LABEL_364:
                    if (((int)(NativeSupport.raw(21813, v474))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_378;
                        }
                        if (lookup == 0) {
                            // goto LABEL_378;
                        }
                        v385 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        // goto LABEL_378;
                        if (Class.class == 0) {
                            // goto LABEL_378;
                        }
                        v387 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_378;
                        }
                        v387[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_378;
                        }
                        v387[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_378;
                        }
                        v387[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_378;
                        }
                        v394 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        // goto LABEL_378;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_378;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_378;
                        }
                        v468 = &aBxes[2];
                        v385.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        // goto LABEL_378;
                        if (Class.class == 0) {
                            // goto LABEL_378;
                        }
                        v399 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_378;
                        }
                        v399[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_378;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_378;
                        }
                        v399[1] = Long.TYPE;
                        v399[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_378;
                        }
                        v408 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_378;
                        }
                        v410 = new Object[3];
                        v410[0] = v385;
                        v410[1] = "j";
                        v410[2] = v408;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_378;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_378;
                        }
                        v474 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_378;
                        }
                        v474 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_378;
                        }
                        v416 = NewGlobalRef(v474);
                        v474 = sub_46EF4360ED20(a1, 21813, v416);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_378;
                    }
                    v372 = new Object[3];
                    v372[0] = v313;
                    if (Long.class == 0) {
                        // goto LABEL_378;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_378;
                    }
                    v377 = Long.valueOf();
                    v372[1] = v377;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    v378 = Long.valueOf();
                    v372[2] = v378;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_378;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_378;
                    }
                    v382 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    if (v382 != 0) {
                        // goto LABEL_324;
                    }
                    // goto LABEL_375;
                }
                v434 = env;
                v435 = NativeSupport.raw(a1, 3, Class.class, 0, v469, v426, InternalUtil.class);
                v434 = env;
                NativeSupport.raw(a1, v435, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_437;
                }
                v440 = env;
                if (Long.TYPE == 0) {
                    v453 = NativeSupport.raw(a1);
                    // goto LABEL_446;
                }
                v442 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v435[1] = v442;
                v435[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_437;
                }
                v445 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_437;
                }
                v434 = env;
                v447 = NativeSupport.raw(a1, 3, Object.class, 0, v435);
                v447[0] = v312;
                v447[1] = "j";
                v447[2] = v445;
                v474 = InternalUtil.invokeMethodHandle();
                v474 = InternalUtil.spreadOf();
                v458 = NewGlobalRef(v474);
                v474 = sub_46EF4360ED20(a1, 21812, v458);
                // goto LABEL_280;
                // label LABEL_437:
                v453 = NativeSupport.exceptionOccurred();
                // label LABEL_446:
                if ((v453 instanceof Pl) == 0) {
                    Throw(v453);
                    // goto LABEL_378;
                }
                // goto LABEL_364;
                v453 = NativeSupport.raw(a1);
                // goto LABEL_446;
                v286 = NativeSupport.exceptionOccurred();
                // label LABEL_307:
                // goto LABEL_410;
                v313 = NativeSupport.raw(a1);
                // goto LABEL_297;
                // goto LABEL_306;
            }
            v63 = 0.0;
            if (0x4BF4FDBD23318B91 != 0) {
                v63 = 26.0;
            }
            v453 = v63 + v453;
            v477 = 0;
            if (Object.class == 0) {
                // goto LABEL_310;
            }
            v477 = COERCE_DOUBLE(new Object[(int)v477]);
            if (v477 == 0.0) {
                // goto LABEL_310;
            }
            if (CEn.class == 0) {
                // goto LABEL_310;
            }
            if (self.h == 0) {
                // goto LABEL_310;
            }
            if (v475 == 0) {
                break;
            }
            v476 = v475.h(v477);
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v66 = 0.0;
            if (((int)v476) != 0) {
                v66 = 34.0;
            }
            v67 = v66 + v453;
            v476 = 1132068864;
            v477 = 8.09200980403909e57;
            if (((int)(NativeSupport.raw(21816, v474))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                if (lookup == 0) {
                    // goto LABEL_378;
                }
                v69 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v71 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                v71[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_378;
                }
                v71[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v71[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_378;
                }
                v78 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_378;
                }
                v460 = &aBxes[2];
                v486 = v69.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v84 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_378;
                }
                v84[0] = Long.TYPE;
                v84[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v92 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                v94 = new Object[3];
                v94[0] = v69;
                v94[1] = "\u00ec";
                v94[2] = v92;
                if (InternalUtil.class == 0) {
                    // goto LABEL_378;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v100 = NewGlobalRef(v474);
                v474 = sub_46EF4360ED20(a1, 21816, v100);
            }
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v102 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_378;
            }
            v107 = Long.valueOf();
            v102[0] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v108 = Long.valueOf();
            v102[1] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_378;
            }
            v112 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v478 = 1096810496;
            if (((int)(NativeSupport.raw(21817, v474))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                if (lookup == 0) {
                    // goto LABEL_378;
                }
                v114 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v116 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                v116[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_378;
                }
                v116[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v116[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_378;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_378;
                }
                v463 = &aBxes[2];
                v488 = v114.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v129 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                v129[0] = Object.class;
                if (Float.class == 0) {
                    // goto LABEL_378;
                }
                if (Float.TYPE == 0) {
                    // goto LABEL_378;
                }
                v129[1] = Float.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_378;
                }
                v129[2] = Long.TYPE;
                v129[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v142 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                v144 = new Object[3];
                v144[0] = v114;
                v144[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v144[2] = v142;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v148 = NewGlobalRef(v474);
                v474 = sub_46EF4360ED20(a1, 21817, v148);
            }
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v150 = new Object[4];
            v150[0] = COERCE_DOUBLE(v112);
            if (Float.class == 0) {
                // goto LABEL_378;
            }
            if (Float.valueOf == 0) {
                // goto LABEL_378;
            }
            v154 = Float.valueOf();
            v150[1] = v154;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_378;
            }
            v159 = Long.valueOf();
            v150[2] = v159;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v160 = Long.valueOf();
            v150[3] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_378;
            }
            v164 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v479 = 0;
            if (Object.class == 0) {
                // goto LABEL_378;
            }
            v479 = new Object[(int)v479];
            if (v479 == 0) {
                // goto LABEL_378;
            }
            if (CEn.class == 0) {
                // goto LABEL_378;
            }
            if (self.f == 0) {
                // goto LABEL_378;
            }
            if (v475 == 0) {
                // goto LABEL_411;
            }
            v478 = v475.f(v479);
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (((int)(NativeSupport.raw(21820, v474))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                if (lookup == 0) {
                    // goto LABEL_378;
                }
                v169 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v171 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                v171[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_378;
                }
                v171[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v171[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_378;
                }
                v177 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_378;
                }
                &aBxes[2];
                v488 = v169.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (Float.class == 0) {
                    // goto LABEL_378;
                }
                if (Float.TYPE == 0) {
                    // goto LABEL_378;
                }
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v185 = new Class[4];
                v185[0] = Object.class;
                v185[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_378;
                }
                v185[2] = Long.TYPE;
                v185[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v193 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v194 = new Object[3];
                v194[0] = v169;
                v194[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v194[2] = v193;
                if (InternalUtil.class == 0) {
                    // goto LABEL_378;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v474 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v200 = NewGlobalRef(v474);
                v474 = sub_46EF4360ED20(a1, 21820, v200);
            }
            v201 = new Object[4];
            v201[0] = COERCE_DOUBLE(v164);
            v201[1] = v478;
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_378;
            }
            v206 = Long.valueOf();
            v201[2] = v206;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v207 = Long.valueOf();
            v201[3] = v207;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_378;
            }
            v211 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (Float.class == 0) {
                // goto LABEL_378;
            }
            if (self.floatValue == 0) {
                // goto LABEL_378;
            }
            v213 = v211.floatValue();
            v477 = (int)v213;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v478 = v67 + v54;
            v477 = (float)(((float)(v67 + v54)) + v477);
            v477 = double(a1);
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v477 = v477;
            v215 = sub_46EF4360F760(a1);
            v476 = (int)v215;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (v35 == 0) {
                // goto LABEL_267;
            }
            if (((int)v485) >= 0xFF) {
            } else {
                v217 = v485 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_378;
            }
        }
        v320 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_310:
            v321 = NativeSupport.exceptionOccurred();
        } else {
            v321 = NativeSupport.raw(a1);
        }
        v315 = env;
        if (Pl.class == 0) {
            // goto LABEL_325;
        }
        if ((NativeSupport.raw(a1, v321, Pl.class)) == 0) {
            // goto LABEL_410;
        }
        if (((int)(NativeSupport.raw(21814, v474))) != 0) {
            // label LABEL_314:
            v324 = new Object[3];
            v324[0] = v321;
            v329 = Long.valueOf();
            v324[1] = v329;
            v330 = Long.valueOf();
            v324[2] = v330;
            v334 = InternalUtil.invokeSpread();
            if (v334 != 0) {
                // label LABEL_324:
                Throw();
                // goto LABEL_378;
            }
            // label LABEL_411:
            // label LABEL_377:
        } else {
            v336 = Object.lookup();
            v338 = new Class[3];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v345 = MethodType.methodType();
            v467 = &aBxes[2];
            v336.findStatic();
            v350 = new Class[3];
            v350[0] = Object.class;
            v350[1] = Long.TYPE;
            v350[2] = Long.TYPE;
            v359 = MethodType.methodType();
            v361 = new Object[3];
            v361[0] = v336;
            v361[1] = "j";
            v361[2] = v359;
            v474 = InternalUtil.invokeMethodHandle();
            v474 = InternalUtil.spreadOf();
            v367 = NewGlobalRef(v474);
            v474 = sub_46EF4360ED20(a1, 21814, v367);
            // goto LABEL_314;
        }
        // label LABEL_378:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fa283a0  ((FFFF)V)
    // lift confidence: medium
    protected void I(float arg0, float arg1, float arg2, float arg3) {
            long v13;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v48;
            long v49;
            long v53;
            double v55;
            int v56;
            long v62;
            long v64;
            long v67;
            long v72;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v102;
            long v104;
            long v107;
            long v112;
            long v118;
            long v121;
            long v129;
            long v131;
            long v135;
            long v138;
            long v141;
            long v146;
            long v152;
            long v155;
            long v164;
            long v166;
            long v170;
            long v174;
            long v179;
            long v181;
            long v182;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;

        v13 = q_.ab ^ 0x61ECC83D571B;
        v185 = __PAIR64__((int)(v13 >>> 32), (int)arg0);
        if (((int)(NativeSupport.raw(21818, v179))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            &aBxes[2];
            v62.findStatic();
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Object.class);
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v62;
            v94[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v94[2] = v92;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 21818, v100);
        }
        v17 = new Object[3];
        v17[0] = self.VD;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v186 = v27.floatValue();
        if (((int)(NativeSupport.raw(21819, v179))) == 0) {
            v102 = Object.lookup();
            return;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            v174 = &aBxes[2];
            v102.findStatic();
            return;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v102;
            v131[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v131[2] = v129;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 21819, v135);
        }
        v30 = new Object[3];
        v30[0] = self;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21821, v179))) == 0) {
            v181 = Object.lookup();
            return;
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v146 = MethodType.methodType();
            return;
            &aBxes[2];
            v182 = v181.findStatic();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v181;
            v166[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v166[2] = v164;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 21821, v170);
        }
        v42 = new Object[3];
        v42[0] = v40;
        v48 = Long.valueOf();
        v42[1] = v48;
        v49 = Long.valueOf();
        v42[2] = v49;
        v53 = InternalUtil.invokeSpread();
        v53.floatValue();
        sub_46EF4360F650(a1);
        v55 = sub_46EF4360F760(a1);
        v56 = (int)v55;
        v186 = v56;
        v187 = v56;
        v188 = arg2;
        v189 = arg3;
        if (self != 0) {
            super.I(v186);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fa2a1f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fa2a200  ((JJ)I)
    // lift confidence: low
    private static int q(long arg0, long arg1) {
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
        if (q_.class == 0) {
            // goto LABEL_138;
        }
        if (q_.tb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (q_.tb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= q_.tb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (q_.tb[0] != 0) {
            // goto LABEL_7;
        }
        if (q_.class == 0) {
            // goto LABEL_138;
        }
        if (q_.gb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (q_.gb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= q_.gb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((q_.gb[0] != 0) && ((q_.gb[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = q_.gb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (q_.gb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = q_.gb[0].toCharArray();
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
                        if (q_.class == 0) {
                            break;
                        }
                        if (q_.tb == 0) {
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
                        if (q_.tb == 0) {
                            // goto LABEL_135;
                        }
                        q_.tb[(int)v6] = v50;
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

    // native EA: 0x46ef3fa2b0c0  (()V)
    // lift confidence: low
    private static void n() {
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
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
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
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            Object[] v159 = new Object[3];
            Object[] v162 = new Object[5];
            Object[] v171 = new Object[6];
            Object[] v173 = new Object[8];
            Object[] v176 = new Object[8];
            Object[] v179 = new Object[8];
            Object[] v182 = new Object[4];
            Object[] v183 = new Object[4];
            Object[] v184 = new Object[6];
            Object[] v185 = new Object[6];
            Object[] v186 = new Object[11];

        if (((int)(NativeSupport.raw(21822, v123))) != 0) {
            if (q_.gb == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0xA0014006E003F);
            v123 = v31.intern();
            v33 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 21822, v33);
            if (q_.gb == 0) {
                // goto LABEL_72;
            }
        }
        q_.gb[0] = v123;
        if (((int)(NativeSupport.raw(21823, v122))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6F00020047004C);
            v122 = v35.intern();
            v37 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 21823, v37);
        }
        q_.gb[1] = v122;
        if (((int)(NativeSupport.raw(21824, v121))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x77007C00690012);
            v121 = v38.intern();
            v40 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 21824, v40);
        }
        q_.gb[2] = v121;
        if (((int)(NativeSupport.raw(21825, v120))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x16004D00110037);
            v120 = v41.intern();
            v43 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 21825, v43);
        }
        q_.gb[3] = v120;
        if (((int)(NativeSupport.raw(21826, v119))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x60003B0012001A);
            v119 = v44.intern();
            v46 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(env, 21826, v46);
        }
        q_.gb[4] = v119;
        q_.gb[5] = Float.TYPE;
        if (((int)(NativeSupport.raw(21827, v118))) != 0) {
            if (q_.tb != 0) {
                // goto LABEL_29;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            v118 = v47.intern();
            v49 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 21827, v49);
            if (q_.tb != 0) {
                // label LABEL_29:
                q_.tb[5] = v118;
                if (((int)(NativeSupport.raw(21828, v117))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x4001E0000002B);
                    v117 = v50.intern();
                    v52 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 21828, v52);
                }
                q_.gb[6] = v117;
                if (((int)(NativeSupport.raw(21829, v116))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x19002300010032);
                    v116 = v53.intern();
                    v55 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 21829, v55);
                }
                q_.gb[7] = v116;
                if (((int)(NativeSupport.raw(21830, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x26002B001D006E);
                    v115 = v56.intern();
                    v58 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 21830, v58);
                }
                q_.gb[8] = v115;
                if (((int)(NativeSupport.raw(21831, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v114 = v59.intern();
                    v61 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 21831, v61);
                }
                q_.gb[9] = v114;
                if (((int)(NativeSupport.raw(21832, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x1C0013006E0078);
                    v113 = v62.intern();
                    v64 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 21832, v64);
                }
                q_.gb[10] = v113;
                if (((int)(NativeSupport.raw(21833, v112))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x7A003000330079);
                    v112 = v65.intern();
                    v67 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 21833, v67);
                }
                q_.gb[11] = v112;
                if (((int)(NativeSupport.raw(21834, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v111 = v68.intern();
                    v70 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 21834, v70);
                }
                q_.gb[12] = v111;
                if (((int)(NativeSupport.raw(21835, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v110 = v71.intern();
                    v73 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 21835, v73);
                }
                q_.gb[13] = v110;
                if (((int)(NativeSupport.raw(21848, v109))) != 0) {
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
                    v109 = v74.intern();
                    v76 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 21848, v76);
                }
                q_.gb[14] = v109;
                if (((int)(NativeSupport.raw(21849, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v108 = v77.intern();
                    v79 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 21849, v79);
                }
                q_.gb[15] = v108;
                if (((int)(NativeSupport.raw(21850, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v107 = v80.intern();
                    v82 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 21850, v82);
                }
                q_.gb[16] = v107;
                if (((int)(NativeSupport.raw(21852, v106))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v106 = v83.intern();
                    v85 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 21852, v85);
                }
                q_.gb[17] = v106;
                if (((int)(NativeSupport.raw(21853, v105))) != 0) {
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
                    v105 = v86.intern();
                    v88 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 21853, v88);
                }
                q_.gb[18] = v105;
                if (((int)(NativeSupport.raw(21856, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v104 = v90.intern();
                    v92 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 21856, v92);
                }
                q_.gb[19] = v104;
                if (((int)(NativeSupport.raw(21858, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(&0x600009004B0060);
                    v103 = v94.intern();
                    v96 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 21858, v96);
                }
                q_.gb[20] = v103;
                if (((int)(NativeSupport.raw(21861, v102))) != 0) {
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
                    v98 = NativeSupport.newString(stack);
                    v102 = v98.intern();
                    v100 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 21861, v100);
                }
                q_.gb[21] = v102;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3fa2d360  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class r(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = q_.q(arg0);
        v54 = v53;
        if (q_.gb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= q_.gb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((q_.gb[0] == 0) || (v15 = q_.gb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((q_.gb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (q_.class == 0) {
            // goto LABEL_41;
        }
        if (q_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (q_.tb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, q_.class, q_.tb);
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
        if (q_.class == 0) {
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
        if (q_.class == 0) {
            // goto LABEL_41;
        }
        if (q_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, q_.class, q_.gb);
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

    // native EA: 0x46ef3fa2db40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field i(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3fa2dfc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (q_.class == 0) {
            // goto LABEL_4;
        }
        if (q_.i == 0) {
            // goto LABEL_4;
        }
        v30 = q_.i(arg0);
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
                if (q_.class == 0) {
                    // goto LABEL_4;
                }
                if (q_.j == 0) {
                    // goto LABEL_4;
                }
                v30 = q_.j(v30);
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

    // native EA: 0x46ef3fa2e3a0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field s(long arg0, long arg1) {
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

        if (q_.class == 0) {
            // goto LABEL_4;
        }
        if (q_.q == 0) {
            // goto LABEL_4;
        }
        v150 = q_.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (q_.gb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (q_.gb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= q_.gb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (q_.gb[0] != 0) {
            v16 = q_.gb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (q_.tb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (q_.tb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < q_.tb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (q_.tb[0] != 0) {
                        v150 = q_.tb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (q_.tb[0] != 0) {
                            v150 = q_.tb[0].substring(v151);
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
                            if (q_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (q_.r == 0) {
                                // goto LABEL_4;
                            }
                            v150 = q_.r(v150);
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
                            if (q_.tb[0] != 0) {
                                v150 = q_.tb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (q_.tb[0] != 0) {
                                    v150 = q_.tb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (q_.tb[0] != 0) {
                                        v150 = q_.tb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = q_.r(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (q_.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = q_.i(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (q_.gb == 0) {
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
                                                if (q_.gb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                q_.gb[(int)v151] = v124;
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
                                                        if (q_.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (q_.j == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = q_.j(v150);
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
                                            if (q_.tb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = q_.tb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21840, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 21840, v94);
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
                                                if (((int)(NativeSupport.raw(21841, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 21841, v148);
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
                                            if (q_.tb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = q_.tb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = q_.tb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (q_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (q_.r == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = q_.r(&0x303B3AE508B12);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = q_.tb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (q_.class == 0) {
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
        v108 = q_.gb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (q_.gb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = q_.gb[0].getKey();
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

    // native EA: 0x46ef3fa303b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3fa30b30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (q_.class == 0) {
            // goto LABEL_4;
        }
        if (q_.i == 0) {
            // goto LABEL_4;
        }
        v37 = q_.i(arg0);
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
                if (q_.class == 0) {
                    // goto LABEL_4;
                }
                if (q_.j == 0) {
                    // goto LABEL_4;
                }
                v37 = q_.j(v37);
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

    // native EA: 0x46ef3fa30f90  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method t(long arg0, long arg1) {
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

        if (q_.class == 0) {
            // goto LABEL_4;
        }
        if (q_.q == 0) {
            // goto LABEL_4;
        }
        v315 = q_.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (q_.gb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (q_.gb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= q_.gb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((q_.gb[0] == 0) || (v16 = q_.gb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = q_.gb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (q_.gb[0] != 0) {
                v315 = q_.gb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.tb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.tb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.tb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.tb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.tb[0].substring(v316);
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
        if (q_.class == 0) {
            // goto LABEL_4;
        }
        if (q_.r == 0) {
            // goto LABEL_4;
        }
        v315 = q_.r(v315);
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
        if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.tb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.tb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.tb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.tb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.tb[0].substring(v316);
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
                if (q_.class == 0) {
                    // goto LABEL_4;
                }
                if (q_.r == 0) {
                    // goto LABEL_4;
                }
                v315 = q_.r(v315);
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
        if (q_.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (q_.i == 0) {
                // goto LABEL_4;
            }
            v315 = q_.i(&AbstractMap.SimpleImmutableEntry.tb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.tb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(21836, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21836, v105);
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
            if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.tb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = q_.r(&0x303B3AE508B12);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.tb[0].getInterfaces();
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
                            if (q_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (q_.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = q_.j(v315);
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
                        if (q_.gb == 0) {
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
                        if (q_.gb == 0) {
                            // goto LABEL_289;
                        }
                        q_.gb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21837, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21837, v172);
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
                        if (((int)(NativeSupport.raw(21838, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21838, v197);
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
                        if (q_.gb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = q_.gb[0].getName();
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
                        if (q_.gb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = q_.gb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.tb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.tb[0][0];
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
                                if (((int)(NativeSupport.raw(21839, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21839, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.tb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.tb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.tb[0].toString();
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
                        if (q_.class == 0) {
                            // goto LABEL_4;
                        }
                        if (q_.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = q_.r(&0x303B3AE508B12);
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
            if (q_.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.gb == 0) {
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
        if (Class.gb == 0) {
            // goto LABEL_289;
        }
        Class.gb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3fa344b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 201)) > 0x35) || (, !(_bittest64(&0x20000800000001, (int)(v139 + 55))))) {
            if (((int)v139) != 116) {
                if (q_.class == 0) {
                    // goto LABEL_19;
                }
                if (q_.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (q_.t == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, q_.class, q_.t, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (q_.gb == 0) {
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
                v139 = NativeSupport.raw(a1, q_.class, q_.gb);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (q_.q == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, q_.class, q_.q, arg4);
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
                                    if (v139 == 106) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 112) {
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
        if (q_.class == 0) {
            // goto LABEL_19;
        }
        if (q_.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, q_.class, q_.s, arg4);
        v20 = env;
        if (q_.gb == 0) {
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
        v139 = NativeSupport.raw(a1, q_.class, q_.gb);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (q_.q == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, q_.class, q_.q, arg4);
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
                            case 236:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 201:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 116:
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
        if (((int)(NativeSupport.raw(21842, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 21842, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21843, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 21843, v111);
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
        if (((int)(NativeSupport.raw(21844, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 21844, v114);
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

    // native EA: 0x46ef3fa362f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = q_.e(arg0);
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

    // native EA: 0x46ef3fa36970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite e(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (q_.class == 0) {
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
        if (q_.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, &aBxes[2]);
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
        if (((int)(NativeSupport.raw(21845, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21845, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21846, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21846, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21847, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21847, v79);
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
            super.<init>(v86, q_.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fa37b20  (()V)
    // lift confidence: high
    private static void _005c483c431589a20885cb1d996decb4() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            q_.ab = odd.QK(v5.lookupClass());
            q_.gb = new Object[(int)22];
            q_.tb = new String[(int)22];
            q_.n();
        }
    }

}
