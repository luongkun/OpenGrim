package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Sz
public class Sz implements AutoCloseable {

    private static int H; // I
    private Object F; // Ljava/lang/Object;
    private boolean m; // Z
    private HK R; // La/HK;
    private double O; // D
    private double q; // D
    private long E; // J
    private long i; // J
    private int I; // I
    private int Q; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Sz(Object arg0, HK arg1, double arg2, double arg3, boolean arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4034d710  ((La/HK;DD)V)
    // lift confidence: low
    public void v(HK arg0, double arg1, double arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            int v26;
            long v31;
            long v35;
            long v37;
            long v39;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            int v82;
            long v86;
            long v91;
            long v92;
            long v96;
            double v113;
            long v121;
            long v125;
            long v131;
            long v139;
            long v145;
            long v147;
            long v153;
            long v155;
            long v158;
            long v159;
            long v163;
            double v169;
            long v172;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v193;
            long v194;
            long v200;
            long v201;
            long v205;
            long v207;
            long v208;
            long v211;
            long v212;
            long v215;
            long v219;
            long v221;
            long v227;
            long v228;
            long v233;
            long v235;
            long v238;
            long v239;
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
            long v319;
            long v325;
            long v326;
            long v330;
            long v332;
            long v333;
            long v335;
            long v342;
            long v344;
            long v350;
            long v351;
            long v356;
            long v358;
            long v361;
            long v362;
            long v365;
            long v370;
            long v371;
            long v375;
            long v377;
            long v379;
            long v386;
            long v391;
            long v400;
            long v402;
            long v408;
            long v412;
            long v414;
            long v416;
            long v419;
            long v420;
            long v422;
            long v425;
            long v431;
            long v434;
            long v436;
            long v438;
            long v441;
            long v447;
            long v450;
            long v453;
            long v459;
            long v466;
            long v472;
            long v475;
            long v476;
            long v479;
            long v481;
            long v485;
            long v487;
            long v493;
            long v502;
            long v510;
            long v512;
            long v518;
            long v521;
            long v522;
            long v528;
            long v530;
            long v537;
            long v542;
            long v551;
            long v553;
            long v559;
            long v561;
            long v563;
            long v565;
            long v573;
            double v574;
            Object[] v575 = new Object[9];
            double v576;
            long v578;

        v574 = COERCE_DOUBLE(Sz.a);
        v12 = v574 ^ 0x30F01B26AA14;
        v575 = 0x4F674723505C;
        v574 = -3.830032791306498e-236;
        v575 = v12;
        if (((int)(NativeSupport.raw(63102, v573))) == 0) {
            v37 = Object.lookup();
            return;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v37.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "\u00f0";
            v65[2] = v63;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 63102, v71);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v574 = v24.intValue();
        v26 = (int)v574;
        v575 = v574 ^ 0x4246184713AD;
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        v575 = new Object[(int)3];
        if (v575 == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        v31 = env;
        if (Long.valueOf == 0) {
            // label LABEL_212:
            v172 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_168;
        }
        v575 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v575[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        // label LABEL_167:
        v172 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // label LABEL_168:
        v35 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_586;
        }
        if ((NativeSupport.raw(a1, v172, IllegalArgumentException.class)) == 0) {
            // goto LABEL_587;
        }
        // goto LABEL_170;
        v31 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_212;
        }
        v575 = NativeSupport.raw(a1, v73, Long.valueOf, stack+3);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v575[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v575 = Long.valueOf(arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v575[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Sz.class == 0) {
            // goto LABEL_167;
        }
        if (Sz.class == 0) {
            // goto LABEL_167;
        }
        v31 = env;
        if (Sz.Y == 0) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_24:
            v172 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v35 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_586;
            }
            if ((NativeSupport.raw(a1, v172, IllegalArgumentException.class)) == 0) {
                // goto LABEL_587;
            }
            // goto LABEL_170;
        }
        if (((int)v574) != 0) {
            // label LABEL_66:
            if (self == 0.0) {
            }
            v574 = COERCE_DOUBLE(COERCE_DOUBLE(self).E);
            if (v574 <= 0) {
                v82 = -(v574 != 0);
            }
            // goto LABEL_72;
        }
        v575 = self;
        if (self == 0.0) {
            v436 = env;
            if (NullPointerException.class == 0) {
                v434 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_448:
                v450 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_384;
                }
                if ((NativeSupport.raw(a1, v434, IllegalArgumentException.class)) == 0) {
                    if ((v434 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_587;
                    }
                    // goto LABEL_190;
                }
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_432;
            }
        }
        v434 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_448;
        v575 = NativeSupport.getField(v575, v420);
        if (NativeSupport.hasException()) {
            // label LABEL_432:
            v434 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v438 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_549;
            }
            if ((NativeSupport.raw(a1, v434, IllegalArgumentException.class)) == 0) {
                if ((v434 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_587;
                }
                // goto LABEL_190;
            }
            // label LABEL_170:
            if (((int)(NativeSupport.raw(63105, v573))) != 0) {
                // label LABEL_171:
                v175 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0);
                v176[0] = COERCE_DOUBLE(v434);
                v182 = Long.valueOf();
                v176[1] = v182;
                v183 = Long.valueOf();
                v176[2] = v183;
                v187 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v187 == 0.0) {
                    v412 = env;
                    if (NullPointerException.class == 0) {
                        v190 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // goto LABEL_188;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_187;
                v434 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v35 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_586;
                }
                if ((NativeSupport.raw(a1, v434, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_587;
                }
                // label LABEL_190:
                // goto LABEL_191;
            }
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            if (lookup == 0) {
                // goto LABEL_187;
            }
            v189 = Object.lookup();
            // goto LABEL_187;
            v211 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
            v211 = env;
            // label LABEL_232:
            v190 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_188;
            NativeSupport.raw(a1, v212, 2, v215);
            if (methodType == 0) {
                // goto LABEL_187;
            }
            v219 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            // goto LABEL_187;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v221 = env;
            if (self.findStatic == 0) {
                v190 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_188;
            }
            v559 = NativeSupport.raw(a1, "c");
            v189.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_187:
                v190 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // label LABEL_188:
                v35 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_586;
                }
                if ((NativeSupport.raw(a1, v190, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_587;
                }
                // goto LABEL_190;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_383;
            }
            v227 = env;
            v228 = NativeSupport.raw(a1, 3, Class.class, 0, v559, v219, MethodHandles.Lookup.class, v573);
            v227 = env;
            NativeSupport.raw(a1, v228, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            v233 = env;
            if (Long.TYPE == 0) {
                v239 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_426;
            }
            v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[1] = v235;
            v228[2] = Long.TYPE;
            // label LABEL_231:
            // label LABEL_426:
            if ((v239 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_489;
            }
            // label LABEL_191:
            if (((int)(NativeSupport.raw(63108, v573))) != 0) {
                // goto LABEL_192;
            }
            // label LABEL_208:
            v208 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_253:
            v35 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_586;
            }
            if ((NativeSupport.raw(a1, v208, IllegalArgumentException.class)) == 0) {
                // goto LABEL_587;
            }
            // goto LABEL_255;
            v193 = env;
            if (Class.class == 0) {
                // goto LABEL_252;
            }
            v241 = NativeSupport.raw(a1, 3, Class.class, 0);
            v193 = env;
            // label LABEL_252:
            v208 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_253;
            NativeSupport.raw(a1, v241, 2, v244);
            if (methodType == 0) {
                // goto LABEL_208;
            }
            v248 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            // goto LABEL_208;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_208;
            }
            v250 = env;
            if (self.findStatic == 0) {
                v208 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_253;
            }
            v561 = NativeSupport.raw(a1, "c");
            v207.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_383;
            }
            v256 = env;
            v257 = NativeSupport.raw(a1, 3, Class.class, 0, v561, v248, MethodHandles.Lookup.class);
            v256 = env;
            NativeSupport.raw(a1, v257, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            v262 = env;
            if (Long.TYPE == 0) {
                v268 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_444;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v257[1] = v264;
            v257[2] = Long.TYPE;
            // label LABEL_251:
            // label LABEL_444:
            if ((v268 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_489;
            }
            // label LABEL_256:
            if (((int)(NativeSupport.raw(63113, v573))) != 0) {
                // goto LABEL_257;
            }
            // label LABEL_273:
            v286 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_294:
            v35 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_586;
            }
            if ((NativeSupport.raw(a1, v286, IllegalArgumentException.class)) == 0) {
                // goto LABEL_587;
            }
            // goto LABEL_296;
            v271 = env;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v271 = env;
            // label LABEL_293:
            v286 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_294;
            NativeSupport.raw(a1, v288, 2, v291);
            if (methodType == 0) {
                // goto LABEL_273;
            }
            v295 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_273;
            }
            // goto LABEL_273;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_273;
            }
            v297 = env;
            if (self.findStatic == 0) {
                v286 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_294;
            }
            v563 = NativeSupport.raw(a1, "c");
            v285.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_273;
            }
            v303 = env;
            v304 = NativeSupport.raw(a1, 3, Class.class, 0, v563, v295, MethodHandles.Lookup.class);
            v303 = env;
            NativeSupport.raw(a1, v304, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_292;
            }
            v309 = env;
            if (Long.TYPE == 0) {
                v315 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_461;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v304[1] = v311;
            v304[2] = Long.TYPE;
            // label LABEL_292:
            // label LABEL_461:
            if ((v315 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_489;
            }
            // label LABEL_297:
            if (((int)(NativeSupport.raw(63115, v573))) != 0) {
                // goto LABEL_298;
            }
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            if (lookup == 0) {
                // goto LABEL_314;
            }
            v332 = Object.lookup();
            // goto LABEL_314;
            v318 = env;
            if (Class.class == 0) {
                // goto LABEL_334;
            }
            v335 = NativeSupport.raw(a1, 3, Class.class, 0);
            v318 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
            v318 = env;
            if (String.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v335, 1, String.class);
            v318 = env;
            if (MethodType.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v335, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_314;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            // goto LABEL_314;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            v344 = env;
            if (self.findStatic == 0) {
                v333 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_335;
            }
            v565 = NativeSupport.raw(a1, "c");
            v332.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v350 = env;
            v351 = NativeSupport.raw(a1, 3, Class.class, 0, v565, v342, MethodHandles.Lookup.class);
            v350 = env;
            NativeSupport.raw(a1, v351, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_333:
                v362 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_487;
            }
            v356 = env;
            if (Long.TYPE == 0) {
                v362 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_487;
            }
            v358 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v351[1] = v358;
            v351[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_333;
            }
            v361 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v350 = env;
            v466 = NativeSupport.raw(a1, 3, Object.class, 0, v351);
            v466[0] = v332;
            v466[1] = "\u00f0";
            v466[2] = v361;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v472 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 63115, v472);
            // label LABEL_298:
            v318 = env;
            v319 = NativeSupport.raw(a1, 3, Object.class, 0);
            v319[0] = COERCE_DOUBLE(v315);
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_314;
            }
            v325 = Long.valueOf();
            v319[1] = v325;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v326 = Long.valueOf();
            v319[2] = v326;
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
            v330 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (v330 != 0.0) {
                Throw();
                // label LABEL_314:
                v333 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_335;
            }
            v419 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_314;
            v333 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_335:
            v35 = env;
            if ((NativeSupport.raw(a1, v333, IllegalArgumentException.class)) != 0) {
                // label LABEL_337:
                // label LABEL_338:
                if (((int)(NativeSupport.raw(63118, v573))) != 0) {
                    // goto LABEL_339;
                }
                v377 = Object.lookup();
                return;
                v379 = new Class[3];
                v379[0] = MethodHandles.Lookup.class;
                v379[1] = String.class;
                v379[2] = MethodType.class;
                v386 = MethodType.methodType();
                return;
                v377.findStatic();
                return;
                v391 = new Class[3];
                v391[0] = Object.class;
                v391[1] = Long.TYPE;
                v391[2] = Long.TYPE;
                v400 = MethodType.methodType();
                v402 = new Object[3];
                v402[0] = v377;
                v402[1] = "\u00f0";
                v402[2] = v400;
                v573 = InternalUtil.invokeMethodHandle();
                v573 = InternalUtil.spreadOf();
                v408 = NewGlobalRef(v573);
                // goto LABEL_378;
            }
            // label LABEL_587:
            Throw(v333);
            return;
            // label LABEL_586:
            NativeSupport.raw(a1);
            // goto LABEL_587;
            // label LABEL_334:
            v333 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_335;
            // goto LABEL_333;
            v362 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_487:
            if ((v362 instanceof IllegalArgumentException) != 0) {
                // goto LABEL_338;
            }
            // label LABEL_489:
            Throw(COERCE_DOUBLE(v362));
            return;
            // goto LABEL_383;
            v303 = env;
            v453 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
            v453[0] = v285;
            v453[1] = "\u00f0";
            v453[2] = v314;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v459 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 63113, v459);
            // label LABEL_257:
            v271 = env;
            v272 = NativeSupport.raw(a1, 3, Object.class, 0);
            v272[0] = COERCE_DOUBLE(v362);
            v278 = Long.valueOf();
            v272[1] = v278;
            v279 = Long.valueOf();
            v272[2] = v279;
            v283 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v283 == 0.0) {
                v416 = env;
                if (NullPointerException.class == 0) {
                    v286 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_273;
            // goto LABEL_293;
            // goto LABEL_292;
            v315 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_461;
            // label LABEL_383:
            v333 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_384:
            // goto LABEL_587;
            v256 = env;
            v441 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
            v441[0] = v207;
            v441[1] = "\u00f0";
            v441[2] = v267;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v447 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 63108, v447);
            // label LABEL_192:
            v193 = env;
            v194 = NativeSupport.raw(a1, 3, Object.class, 0);
            v194[0] = COERCE_DOUBLE(v283);
            v200 = Long.valueOf();
            v194[1] = v200;
            v201 = Long.valueOf();
            v194[2] = v201;
            v205 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v205 == 0.0) {
                v414 = env;
                if (NullPointerException.class == 0) {
                    v208 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_208;
            // goto LABEL_252;
            // goto LABEL_251;
            v268 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_444;
            v227 = env;
            v425 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
            v425[0] = v189;
            v425[1] = "\u00f0";
            v425[2] = v238;
            v573 = InternalUtil.invokeMethodHandle();
            v573 = InternalUtil.spreadOf();
            v431 = NewGlobalRef(v573);
            v573 = sub_46EF4360ED20(a1, 63105, v431);
            // goto LABEL_171;
            // goto LABEL_231;
            v239 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_426;
        }
        if (COERCE_DOUBLE(v205) != v575) {
            if (v26 != 0) {
                // goto LABEL_74;
            }
            // label LABEL_468:
            v575 = arg0;
            if (self == 0.0) {
                v481 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_554;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
            }
            if (Sz.class == 0) {
                // goto LABEL_498;
            }
            if (self.R == 0) {
                // goto LABEL_498;
            }
            COERCE_DOUBLE(self).R = v575;
            if (NativeSupport.hasException()) {
                // goto LABEL_501;
            }
            if (self == 0.0) {
                v481 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_554;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_501;
                }
            }
            if (self.O == 0) {
                // label LABEL_498:
                v479 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // label LABEL_555:
                v35 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_586;
                }
                if ((NativeSupport.raw(a1, v479, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_587;
                }
                // label LABEL_557:
                if (((int)(NativeSupport.raw(63120, v573))) != 0) {
                    // label LABEL_339:
                    v365 = new Object[3];
                    v365[0] = COERCE_DOUBLE(v479);
                    v370 = Long.valueOf();
                    v365[1] = v370;
                    v371 = Long.valueOf();
                    v365[2] = v371;
                    v375 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v375 != 0.0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_394;
                }
                v528 = Object.lookup();
                return;
                v530 = new Class[3];
                v530[0] = MethodHandles.Lookup.class;
                v530[1] = String.class;
                v530[2] = MethodType.class;
                v537 = MethodType.methodType();
                return;
                v528.findStatic();
                return;
                v542 = new Class[3];
                v542[0] = Object.class;
                v542[1] = Long.TYPE;
                v542[2] = Long.TYPE;
                v551 = MethodType.methodType();
                v553 = new Object[3];
                v553[0] = v528;
                v553[1] = "\u00f0";
                v553[2] = v551;
                v573 = InternalUtil.invokeMethodHandle();
                v573 = InternalUtil.spreadOf();
                v408 = NewGlobalRef(v573);
                // label LABEL_378:
                v573 = sub_46EF4360ED20(a1, 63120, v408);
                // goto LABEL_339;
            }
            COERCE_DOUBLE(v375).O = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_501;
            }
            if (self != 0.0) {
                // goto LABEL_476;
            }
            v481 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_476:
            COERCE_DOUBLE(self).q = arg0;
            // goto LABEL_66;
            // goto LABEL_501;
            // goto LABEL_498;
            // label LABEL_501:
            v479 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v35 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_586;
            }
            if ((NativeSupport.raw(a1, v479, IllegalArgumentException.class)) == 0) {
                // goto LABEL_587;
            }
            // goto LABEL_557;
            // label LABEL_554:
            v479 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_555;
        }
        v575 = self;
        if (self == 0.0) {
            v475 = env;
            if (NullPointerException.class == 0) {
                v476 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_493:
                v438 = env;
                if ((NativeSupport.raw(a1, v476, IllegalArgumentException.class)) == 0) {
                    if ((v476 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_587;
                    }
                    // label LABEL_255:
                    // goto LABEL_256;
                }
                // goto LABEL_190;
                // label LABEL_549:
                NativeSupport.raw(a1);
                // goto LABEL_587;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
        }
        // label LABEL_492:
        v476 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_493;
        v422.m128d_f64[0] = arg2;
        if (v476 <= arg2) {
            if (arg2 <= v476) {
                v82 = (int)((_mm_cmpneq_sd((__m128d)*(unsigned __int64 *)v574, v422).m128d_f64)[0]);
            }
        }
        if (v26 == 0) {
            if (v82 != 0) {
                // label LABEL_413:
                // goto LABEL_468;
            }
            v575 = self;
            if (self != 0.0) {
                // goto LABEL_506;
            }
            v521 = env;
            if (NullPointerException.class == 0) {
                v522 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_545:
                v438 = env;
                if ((NativeSupport.raw(a1, v522, IllegalArgumentException.class)) == 0) {
                    if ((v522 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_587;
                    }
                    // goto LABEL_337;
                }
                // label LABEL_296:
                // goto LABEL_297;
                // goto LABEL_549;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_506:
            if (v522 == v575.q) {
                return;
            }
            // goto LABEL_413;
            v522 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_545;
        }
        // label LABEL_72:
        if (v82 == 0) {
            return;
        }
        // label LABEL_74:
        v575 = self;
        v575 = v575.E;
        v575 = arg0;
        if (v575 != 0) {
            if (((int)(NativeSupport.raw(63124, v573))) == 0) {
                v485 = Object.lookup();
                return;
                v487 = new Class[3];
                v487[0] = MethodHandles.Lookup.class;
                v487[1] = String.class;
                v487[2] = MethodType.class;
                v493 = MethodType.methodType();
                return;
                v578 = v485.findStatic();
                v502 = new Class[2];
                v502[0] = Long.TYPE;
                v502[1] = Long.TYPE;
                v510 = MethodType.methodType();
                v512 = new Object[3];
                v512[0] = v485;
                v512[1] = "\u00f0";
                v512[2] = v510;
                v573 = InternalUtil.invokeMethodHandle();
                v573 = InternalUtil.spreadOf();
                v518 = NewGlobalRef(v573);
                v573 = sub_46EF4360ED20(a1, 63124, v518);
            }
            v86 = new Object[2];
            v91 = Long.valueOf();
            v86[0] = v91;
            v92 = Long.valueOf();
            v86[1] = v92;
            v96 = InternalUtil.invokeSpread();
            v575 = v574 ^ 0x3C64A74DB974;
            v575 = new Object[(int)6];
            if (v575 == 0) {
                return;
            }
            v575 = Double.valueOf(v575);
            v575[0] = /*value unresolved*/ null;
            v575 = Long.valueOf(v575);
            v575[0] = /*value unresolved*/ null;
            v575 = Double.valueOf(arg2);
            arg2[0] = /*value unresolved*/ null;
            v575 = Double.valueOf();
            v575[0] = /*value unresolved*/ null;
            v113 = v575.ordinal();
            v575 = Integer.valueOf(v113);
            if (v575 != 0) {
                v575[0] = /*value unresolved*/ null;
                v121 = env;
                v575 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                v575[0] = /*value unresolved*/ null;
                if (((int)(NativeSupport.raw(63127, v573))) == 0) {
                    v576 = COERCE_DOUBLE(Object.lookup());
                    return;
                    v125 = new Class[3];
                    v125[0] = MethodHandles.Lookup.class;
                    v125[1] = String.class;
                    v125[2] = MethodType.class;
                    v131 = MethodType.methodType();
                    return;
                    v576 = COERCE_DOUBLE(v576.findStatic());
                    v139 = new Class[3];
                    v139[0] = Object.class;
                    v139[1] = Long.TYPE;
                    v139[2] = Long.TYPE;
                    v145 = MethodType.methodType();
                    v147 = new Object[3];
                    v147[0] = COERCE_DOUBLE(v576);
                    v147[1] = "\u00f0";
                    v147[2] = v145;
                    v573 = InternalUtil.invokeMethodHandle();
                    v573 = InternalUtil.spreadOf();
                    v153 = NewGlobalRef(v573);
                    v573 = sub_46EF4360ED20(a1, 63127, v153);
                }
                v155 = new Object[3];
                v155[0] = v575;
                v158 = Long.valueOf();
                v155[1] = v158;
                v159 = Long.valueOf();
                v155[2] = v159;
                v163 = InternalUtil.invokeSpread();
                v575 = v163.longValue();
                v575 = v574 ^ 0x7F975C05FA48;
                v575 = new Object[(int)2];
                if (v575 == 0) {
                    return;
                }
                v575 = Long.valueOf(-3.7530280117095286e-236);
                v169 = -3.7530280117095286e-236;
                v575[0] = /*value unresolved*/ null;
                v575 = Long.valueOf(v575.q);
                v575[0] = /*value unresolved*/ null;
                if (self != 0.0) {
                    COERCE_DOUBLE(self).q(v575.q);
                    return;
                }
            }
        }
        // label LABEL_394:
    }

    // native EA: 0x46ef403545c0  (()V)
    // lift confidence: low
    public void K() {
            long v8;
            long v16;
            long v21;
            long v22;
            long v26;
            double v28;
            long v44;
            long v47;
            long v48;
            long v52;
            double v58;
            long v64;
            long v67;
            long v72;
            long v82;
            long v86;
            long v89;
            long v91;
            long v97;
            long v100;
            long v103;
            long v108;
            long v112;
            long v114;
            long v120;
            long v122;
            long v128;
            long v134;
            long v135;
            Object[] v137 = new Object[6];
            long v139;
            long v142;

        v8 = Sz.a ^ 0x33061575CE9C;
        v137 = self;
        v137 = v8;
        v137 = new Object[(int)1];
        if (v137 != 0) {
            v137 = Long.valueOf(1);
            v137[0] = /*value unresolved*/ null;
            if (v137 == 0) {
                // label LABEL_63:
                return;
            }
            v137 = v137.i(1);
            v137 = Sz.a ^ 0x23CA35E71741;
            if (((int)(NativeSupport.raw(63104, v134))) == 0) {
                v139 = Object.lookup();
                return;
                v64 = new Class[3];
                v67 = env;
                NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
                v64[1] = String.class;
                v64[2] = MethodType.class;
                v72 = MethodType.methodType();
                v139 = v139.findStatic();
                v82 = new Class[2];
                v86 = GetStaticObjectField(Long.class);
                v82[0] = v86;
                v82[1] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v139;
                v91[1] = "\u00f0";
                v91[2] = v89;
                v134 = InternalUtil.invokeMethodHandle();
                v134 = InternalUtil.spreadOf();
                v97 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(a1, 63104, v97);
            }
            v16 = new Object[2];
            v21 = Long.valueOf();
            v16[0] = v21;
            v22 = Long.valueOf();
            v16[1] = v22;
            v26 = InternalUtil.invokeSpread();
            v28 = v26.floatValue();
            v137 = Sz.a ^ 0x248DD18E3151;
            v137 = new Object[(int)3];
            if (v137 != 0) {
                v137 = Long.valueOf(1);
                1[0] = /*value unresolved*/ null;
                v137 = Double.valueOf(v137);
                v137[0] = /*value unresolved*/ null;
                v137 = Long.valueOf(v137);
                v137[0] = /*value unresolved*/ null;
                v137 = Sz.a ^ 0x23CA35E71741;
                if (((int)(NativeSupport.raw(63106, v134))) == 0) {
                    v139 = Object.lookup();
                    v100 = new Class[3];
                    v103 = env;
                    NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
                    v100[1] = String.class;
                    v100[2] = MethodType.class;
                    v108 = MethodType.methodType();
                    v135 = v139.findStatic();
                    v112 = env;
                    v142 = NativeSupport.raw(a1, Long.class);
                    v114 = new Class[3];
                    v114[0] = Object.class;
                    v114[1] = Long.TYPE;
                    v114[2] = Long.TYPE;
                    v120 = MethodType.methodType();
                    v122 = new Object[3];
                    v122[0] = v139;
                    v122[1] = "\u00f0";
                    v122[2] = v120;
                    v134 = InternalUtil.invokeMethodHandle();
                    v134 = InternalUtil.spreadOf();
                    v128 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(a1, 63106, v128);
                }
                v44 = new Object[3];
                v44[0] = v137;
                v47 = Long.valueOf();
                v44[1] = v47;
                v48 = Long.valueOf();
                v44[2] = v48;
                v52 = InternalUtil.invokeSpread();
                v137 = v52.longValue();
                v137 = Sz.a ^ 0x7F975C05FA48;
                v137 = new Object[(int)2];
                if (v137 != 0) {
                    v137 = Long.valueOf(4.125291943118405e-66);
                    v58 = 4.125291943118405e-66;
                    v137[0] = /*value unresolved*/ null;
                    v137 = Long.valueOf(v137);
                    v137[0] = /*value unresolved*/ null;
                    self.q(v137);
                    return;
                    // goto LABEL_63;
                }
            }
        }
    }

    // native EA: 0x46ef40356070  ((Ljava/util/function/BooleanSupplier;)I)
    // lift confidence: low
    public int t(BooleanSupplier arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            int v28;
            int v29;
            long v35;
            long v37;
            long v40;
            long v45;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v75;
            long v76;
            long v81;
            long v87;
            long v89;
            long v91;
            long v93;
            long v97;
            long v103;
            long v104;
            long v109;
            long v110;
            long v111;
            long v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            byte v129;
            long v131;
            long v132;
            long v134;
            long v135;
            long v137;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v170;
            long v174;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v201;
            long v204;
            long v209;
            long v210;
            long v214;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v249;
            long v252;
            long v258;
            long v262;
            long v264;
            long v271;
            long v275;
            long v282;
            long v288;
            long v290;
            long v296;
            long v298;
            long v305;
            long v306;
            Object[] v307 = new Object[6];
            long v308;
            long v309;
            long v314;
            long v316;

        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = Sz.a ^ 0x54B33CB120F1;
        if (((int)(NativeSupport.raw(63103, v305))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v35 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v37 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v37[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v37[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v35.findStatic();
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
            v52 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "\u00f0";
            v63[2] = v61;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v305 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v305 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v69 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 63103, v69);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v306 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v309 = Sz.a ^ 0x7765F41B6A2D;
        v316 = Sz.a ^ 0x7F975C05FA48;
        while (1) {
            v308 = 0;
            v306 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (Sz.class == 0) {
                // goto LABEL_4;
            }
            if (self.I == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v306) >= ((int)self.I)) {
                break;
            }
            if (v306 == 0) {
                // goto LABEL_113;
            }
            if (BooleanSupplier.class == 0) {
                // goto LABEL_116;
            }
            if (self.getAsBoolean == 0) {
                // goto LABEL_116;
            }
            if (arg0 == 0) {
                v109 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_116:
                    v110 = NativeSupport.exceptionOccurred();
                } else {
                    v110 = NativeSupport.raw(a1);
                }
                v113 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v110, IllegalArgumentException.class)) == 0) {
                        v129 = v110 instanceof IllegalArgumentException;
                        // goto LABEL_200;
                    }
                    if (((int)(NativeSupport.raw(63107, v305))) != 0) {
                        // goto LABEL_120;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_139;
                    }
                    if (lookup == 0) {
                        // goto LABEL_139;
                    }
                    v131 = Object.lookup();
                    // goto LABEL_139;
                    v116 = env;
                    if (Class.class == 0) {
                        // goto LABEL_197;
                    }
                    v174 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v116 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_197;
                    }
                    NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
                    v116 = env;
                    if (String.class == 0) {
                        // goto LABEL_197;
                    }
                    NativeSupport.raw(a1, v174, 1, String.class);
                    v116 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_197;
                    }
                    NativeSupport.raw(a1, v174, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_139;
                    }
                    v181 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_139;
                    }
                    // goto LABEL_139;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_139;
                    }
                    v183 = env;
                    if (self.findStatic == 0) {
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_198;
                    }
                    v298 = NativeSupport.raw(a1, "c");
                    v131.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_139;
                    }
                    v189 = env;
                    if (Class.class == 0) {
                        // goto LABEL_262;
                    }
                    v190 = NativeSupport.raw(a1, 3, Class.class, 0, v298, v181, MethodHandles.Lookup.class, v305);
                    v189 = env;
                    if (Object.class == 0) {
                        // goto LABEL_262;
                    }
                    NativeSupport.raw(a1, v190, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_196;
                    }
                    v195 = env;
                    if (Long.TYPE != 0) {
                        v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v190[1] = v197;
                        v190[2] = Long.TYPE;
                        // label LABEL_196:
                        // goto LABEL_263;
                        v189 = env;
                        v252 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                        v252[0] = v131;
                        v252[1] = "\u00f0";
                        v252[2] = v200;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_196;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_196;
                        }
                        v305 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_196;
                        }
                        v305 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_196;
                        }
                        v258 = NewGlobalRef(v305);
                        v305 = sub_46EF4360ED20(a1, 63107, v258);
                        // label LABEL_120:
                        v116 = env;
                        v117 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v117[0] = v110;
                        v123 = Long.valueOf();
                        v117[1] = v123;
                        v124 = Long.valueOf();
                        v117[2] = v124;
                        v128 = InternalUtil.invokeSpread();
                        if (v128 != 0) {
                            Throw();
                            // goto LABEL_139;
                        }
                        v249 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_139;
                        v132 = NativeSupport.raw(a1);
                        // label LABEL_198:
                        v137 = env;
                        v129 = NativeSupport.raw(a1, v132, IllegalArgumentException.class);
                        // label LABEL_200:
                        if (v129 != 0) {
                            // goto LABEL_202;
                        }
                        // label LABEL_215:
                        Throw(v132);
                        // goto LABEL_4;
                        // label LABEL_214:
                        NativeSupport.raw(a1);
                        // goto LABEL_215;
                        // label LABEL_139:
                        v132 = NativeSupport.exceptionOccurred();
                        // goto LABEL_198;
                        // label LABEL_197:
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_198;
                        // label LABEL_262:
                        v201 = NativeSupport.raw(a1);
                    } else {
                        v201 = NativeSupport.raw(a1);
                    }
                    // label LABEL_263:
                    if ((v201 instanceof IllegalArgumentException) != 0) {
                        // label LABEL_202:
                        if (((int)(NativeSupport.raw(63110, v305))) != 0) {
                            // goto LABEL_203;
                        }
                        v216 = Object.lookup();
                        v218 = new Class[3];
                        v218[0] = MethodHandles.Lookup.class;
                        v218[1] = String.class;
                        v218[2] = MethodType.class;
                        v225 = MethodType.methodType();
                        v216.findStatic();
                        v230 = new Class[3];
                        v230[0] = Object.class;
                        v230[1] = Long.TYPE;
                        v230[2] = Long.TYPE;
                        v239 = MethodType.methodType();
                        v241 = new Object[3];
                        v241[0] = v216;
                        v241[1] = "\u00f0";
                        v241[2] = v239;
                        v305 = InternalUtil.invokeMethodHandle();
                        v305 = InternalUtil.spreadOf();
                        v170 = NewGlobalRef(v305);
                        // goto LABEL_244;
                    } else {
                        Throw(v201);
                    }
                    // goto LABEL_4;
                    v111 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_215;
            }
            v306 = (int)(v201.getAsBoolean());
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v25 = v308 - ((((int)v306) == 0) - 1);
            v306 = v306;
            if (0 > 0xFE) {
            } else {
                ++v29;
            }
            ++v28;
        }
        v306 = v308;
        if (v306 == 0) {
            // label LABEL_140:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return 0;
        }
        if (((int)v308) <= 0) {
            // label LABEL_113:
            v306 = v308;
            // goto LABEL_140;
        }
        // goto LABEL_66;
        v134 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_66:
        if (Sz.class == 0) {
            // goto LABEL_146;
        }
        if (self.E == 0) {
            // goto LABEL_146;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Object.class == 0) {
            // goto LABEL_146;
        }
        // goto LABEL_146;
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        v75 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        v76 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v309[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Integer.class == 0) {
            // goto LABEL_146;
        }
        if (Integer.class == 0) {
            // goto LABEL_146;
        }
        v75 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        v81 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
        if (v308 == 0) {
            // goto LABEL_252;
        }
        v308[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        v75 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        v87 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        self.E[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (((int)(NativeSupport.raw(63116, v305))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_146;
            }
            if (lookup == 0) {
                // goto LABEL_146;
            }
            v262 = Object.lookup();
            // goto LABEL_146;
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v264 = NativeSupport.raw(a1, 3, Class.class, 0);
            v75 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
            v75 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v264, 1, String.class);
            v75 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v264, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_146;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (Sz.class == 0) {
                // goto LABEL_146;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_146;
            }
            v275 = env;
            if (self.findStatic == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, "c");
            v309 = v262.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            v134 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_293;
            }
            v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v282 = NativeSupport.raw(a1, 3, Class.class, 0);
            v75 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v282, 0, Object.class);
            v282[1] = Long.TYPE;
            v282[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_146;
            }
            v288 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v75 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v290 = NativeSupport.raw(a1, 3, Object.class, 0, v282, v271);
            v290[0] = v262;
            v290[1] = "\u00f0";
            v290[2] = v288;
            if (InternalUtil.class == 0) {
                // goto LABEL_146;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_146;
            }
            v305 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_146;
            }
            v305 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v296 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 63116, v296);
        }
        v75 = env;
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = self.E;
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        v91 = Long.valueOf();
        v89[1] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        v93 = Long.valueOf();
        v89[2] = v93;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_146;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_146;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_146;
        }
        v97 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        if (self.longValue == 0) {
            // goto LABEL_146;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Object.class == 0) {
            // goto LABEL_146;
        }
        // goto LABEL_146;
        v75 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        v103 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v316[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        v104 = Long.valueOf(v97.longValue());
        v97.longValue()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Sz.class == 0) {
            // goto LABEL_146;
        }
        if (self.q == 0) {
            // goto LABEL_146;
        }
        self.q(v97.longValue());
        // goto LABEL_113;
        // goto LABEL_146;
        // label LABEL_252:
        v134 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_146;
        // label LABEL_293:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_147;
        // label LABEL_294:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_147;
        // label LABEL_146:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_147:
        v137 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1, v135, IllegalArgumentException.class)) == 0) {
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(63119, v305))) != 0) {
            // label LABEL_203:
            v204 = new Object[3];
            v204[0] = v135;
            v209 = Long.valueOf();
            v204[1] = v209;
            v210 = Long.valueOf();
            v204[2] = v210;
            v214 = InternalUtil.invokeSpread();
            if (v214 != 0) {
                Throw();
        }
        } else {
            v139 = Object.lookup();
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            v139.findStatic();
            v153 = new Class[3];
            v153[0] = Object.class;
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v139;
            v164[1] = "\u00f0";
            v164[2] = v162;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v305);
            // label LABEL_244:
            v305 = sub_46EF4360ED20(a1, 63119, v170);
            // goto LABEL_203;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef403598b0  (()Z)
    // lift confidence: low
    public boolean e() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v62;
            long v64;
            long v70;
            long v71;
            long v75;
            long v76;
            long v80;
            long v82;
            long v89;
            long v94;
            long v97;
            long v105;
            long v107;
            long v113;
            long v119;

        if (((int)(NativeSupport.raw(63109, v119))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "\u00f0";
            v51[2] = v49;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 63109, v57);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v18.intValue();
        // goto LABEL_18;
        v21 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_52;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_18:
        v21 = env;
        NativeSupport.raw(a1, self, self.I);
        return false;
        // goto LABEL_51;
        // label LABEL_52:
        v59 = NativeSupport.raw(a1);
        // label LABEL_53:
        v62 = env;
        if (IllegalArgumentException.class != 0) {
            if ((NativeSupport.raw(a1, v59, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(63111, v119))) == 0) {
                    v80 = Object.lookup();
                    return false;
                    v82 = new Class[3];
                    v82[0] = MethodHandles.Lookup.class;
                    v82[1] = String.class;
                    v82[2] = MethodType.class;
                    v89 = MethodType.methodType();
                    return false;
                    v80.findStatic();
                    return false;
                    v94 = new Class[3];
                    v97 = env;
                    NativeSupport.raw(a1, v94, 0, Object.class);
                    v94[1] = Long.TYPE;
                    v94[2] = Long.TYPE;
                    v105 = MethodType.methodType();
                    v107 = new Object[3];
                    v107[0] = v80;
                    v107[1] = "\u00f0";
                    v107[2] = v105;
                    v119 = InternalUtil.invokeMethodHandle();
                    v119 = InternalUtil.spreadOf();
                    v113 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(a1, 63111, v113);
                }
                v64 = new Object[3];
                v64[0] = v59;
                v70 = Long.valueOf();
                v64[1] = v70;
                v71 = Long.valueOf();
                v64[2] = v71;
                v75 = InternalUtil.invokeSpread();
                if (v75 == 0) {
                    return false;
                }
                v76 = env;
                // label LABEL_69:
                NativeSupport.raw(a1, v75);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v76 = env;
        // goto LABEL_69;
        // label LABEL_51:
        v59 = NativeSupport.exceptionOccurred();
        // goto LABEL_53;
    }

    // native EA: 0x46ef4035ac20  (()I)
    // lift confidence: high
    public int l() {
            return self.Q;
    }

    // native EA: 0x46ef4035ad20  (()V)
    // lift confidence: low
    public void close() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v29;
            long v32;
            long v33;
            long v35;
            long v37;
            long v39;
            long v44;
            long v45;
            long v47;
            long v49;
            long v56;
            long v64;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v104;
            byte v107;
            long v109;
            long v112;
            long v116;
            long v118;
            long v124;
            long v125;
            long v130;
            long v132;
            long v135;
            long v136;
            long v137;
            long v139;
            long v141;
            long v144;
            long v149;
            long v150;
            long v154;
            long v155;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v189;
            long v192;
            long v198;
            long v200;
            long v205;
            long v211;
            long v215;
            long v217;
            long v223;
            long v225;
            long v231;
            long v235;
            long v239;
            long v243;
            long v247;
            long v252;
            long v256;
            long v260;
            long v264;
            int v270;
            long v271;
            long v274;
            long v276;
            long v283;
            long v291;
            long v301;
            long v303;
            long v309;
            long v312;
            long v314;
            long v317;
            long v320;
            long v329;
            long v333;
            long v337;
            long v339;
            long v341;
            long v347;
            long v349;
            long v358;
            Object[] v359 = new Object[6];
            long v360;
            long v361;
            long v362;
            long v366;

        v7 = Sz.a ^ 0x61D67AF397DC;
        if (((int)(NativeSupport.raw(63114, v358))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v64[0] = Long.TYPE;
            v64[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "\u00f0";
            v74[2] = v72;
            v358 = InternalUtil.invokeMethodHandle();
            v358 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v358);
            v358 = sub_46EF4360ED20(a1, 63114, v80);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (v21 == 0) {
            // goto LABEL_247;
        }
        // goto LABEL_19;
        v82 = env;
        if (NullPointerException.class == 0) {
            v83 = NativeSupport.raw(a1);
            v85 = env;
            if ((NativeSupport.raw(a1, v83, IllegalArgumentException.class)) == 0) {
                v107 = v83 instanceof IllegalArgumentException;
                // goto LABEL_135;
            }
            // goto LABEL_78;
            // label LABEL_104:
            NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (self.E == 0) {
            // label LABEL_246:
            // label LABEL_247:
            if (((int)(NativeSupport.raw(63126, v358))) == 0) {
                v274 = Object.lookup();
                return;
                v276 = new Class[3];
                v276[0] = MethodHandles.Lookup.class;
                v276[1] = String.class;
                v276[2] = MethodType.class;
                v283 = MethodType.methodType();
                return;
                v274.findStatic();
                v291 = new Class[2];
                v291[0] = Integer.TYPE;
                v291[1] = Long.TYPE;
                v301 = MethodType.methodType();
                v303 = new Object[3];
                v303[0] = v274;
                v303[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v303[2] = v301;
                v358 = InternalUtil.invokeMethodHandle();
                v358 = InternalUtil.spreadOf();
                v309 = NewGlobalRef(v358);
                v358 = sub_46EF4360ED20(a1, 63126, v309);
            }
            v252 = new Object[2];
            v256 = Integer.valueOf();
            v252[0] = v256;
            v260 = Long.valueOf();
            v252[1] = v260;
            v264 = InternalUtil.invokeSpread();
            return;
            v270 = Sz.a ^ 0x7F975C05FA48;
            v270[0] = /*value unresolved*/ null;
            v271 = Long.valueOf(v264.longValue());
            v264.longValue()[0] = /*value unresolved*/ null;
            self.q(v264.longValue());
            return;
            // goto LABEL_302;
        }
        if (self == 0) {
            v139 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
        }
        if (Sz.class == 0) {
            // goto LABEL_97;
        }
        if (self.E == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        // goto LABEL_97;
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v29 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v32 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] Sz.a ^ 0x7143F4E28FB7[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v33 = Long.valueOf(self.E);
        self.E[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (((int)(NativeSupport.raw(63121, v358))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_97;
            }
            if (lookup == 0) {
                // goto LABEL_97;
            }
            v361 = Object.lookup();
            // goto LABEL_97;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_335;
            }
            v192 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v192, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v192, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_97;
            }
            v198 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v200 = env;
            if (self.findStatic == 0) {
                // goto LABEL_336;
            }
            NativeSupport.raw(a1, "c");
            v362 = v361.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (Void.class == 0) {
                // goto LABEL_97;
            }
            v139 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_334;
            }
            v366 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_335;
            }
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (Object.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v205, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v139 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_334;
            }
            v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[1] = v211;
            v205[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_97;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v29 = env;
            if (Object.class == 0) {
                // goto LABEL_335;
            }
            v217 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v198);
            v217[0] = v361;
            v217[1] = "\u00f0";
            v217[2] = v215;
            if (InternalUtil.class == 0) {
                // goto LABEL_97;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_97;
            }
            v358 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_97;
            }
            v358 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v223 = NewGlobalRef(v358);
            v358 = sub_46EF4360ED20(a1, 63121, v223);
        }
        v29 = env;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0);
        v35[0] = self.E;
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v37 = Long.valueOf();
        v35[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v39 = Long.valueOf();
        v35[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_97;
        }
        InternalUtil.invokeSpread();
        v44 = env;
        if (NativeSupport.hasException()) {
            v45 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_97;
        }
        if (((int)(NativeSupport.raw(63122, v358))) != 0) {
            // goto LABEL_225;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        if (lookup == 0) {
            // goto LABEL_97;
        }
        v312 = Object.lookup();
        // goto LABEL_97;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v314 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        // label LABEL_335:
        v45 = NativeSupport.raw(a1);
        // goto LABEL_98;
        NativeSupport.raw(a1, v361, 2, v317);
        if (methodType == 0) {
            // goto LABEL_97;
        }
        v320 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Sz.class == 0) {
            // goto LABEL_97;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_97;
        }
        v200 = env;
        NativeSupport.raw(a1, aBxes);
        v360 = v312.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v139 = env;
        NativeSupport.raw(a1, Long.class, Long.TYPE);
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v329 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_97;
        }
        v139 = env;
        v333 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v329[0] = v333;
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v139 = env;
        v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v329[1] = v337;
        if (MethodType.class == 0) {
            // goto LABEL_97;
        }
        v339 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v29 = env;
        v341 = NativeSupport.raw(a1, 3, Object.class, 0, v329, v320);
        v341[0] = v312;
        v341[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v341[2] = v339;
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_97;
        }
        v358 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_97;
        }
        v358 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v347 = NewGlobalRef(v358);
        v358 = sub_46EF4360ED20(a1, 63122, v347);
        // label LABEL_225:
        v29 = env;
        v235 = NativeSupport.raw(a1, 2, Object.class, 0, v35);
        if (Integer.class == 0) {
            // goto LABEL_97;
        }
        if (Integer.class == 0) {
            // goto LABEL_97;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_97;
        }
        v239 = Integer.valueOf();
        v235[0] = v239;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_97;
        }
        v243 = Long.valueOf();
        v235[1] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_97;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_97;
        }
        v247 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (self.longValue == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // goto LABEL_245;
        v139 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_245:
        self.E = v247.longValue();
        // goto LABEL_246;
        // label LABEL_97:
        v45 = NativeSupport.exceptionOccurred();
        // goto LABEL_98;
        // goto LABEL_334;
        // goto LABEL_335;
        // goto LABEL_335;
        // label LABEL_334:
        v45 = NativeSupport.raw(a1);
        // goto LABEL_98;
        // label LABEL_336:
        v45 = NativeSupport.raw(a1);
        // label LABEL_98:
        v104 = env;
        if ((NativeSupport.raw(a1, v45, IllegalArgumentException.class)) == 0) {
            // goto LABEL_150;
        }
        // goto LABEL_136;
        // goto LABEL_149;
        v83 = NativeSupport.exceptionOccurred();
        v85 = env;
        if ((NativeSupport.raw(a1, v83, IllegalArgumentException.class)) == 0) {
            if ((v83 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_150;
            }
            // label LABEL_136:
            // goto LABEL_137;
        }
        // label LABEL_78:
        if (((int)(NativeSupport.raw(63117, v358))) != 0) {
            // goto LABEL_79;
        }
        if (Object.class == 0) {
            // goto LABEL_132;
        }
        if (lookup == 0) {
            // goto LABEL_132;
        }
        v102 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // goto LABEL_132;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_125;
        }
        v109 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        // label LABEL_125:
        v137 = NativeSupport.raw(a1);
        // label LABEL_133:
        v104 = env;
        if (IllegalArgumentException.class == 0) {
            // label LABEL_149:
            NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v107 = NativeSupport.raw(a1, v137, IllegalArgumentException.class);
        // label LABEL_135:
        if (v107 != 0) {
            // goto LABEL_136;
        }
        // label LABEL_150:
        v155 = env;
        // goto LABEL_151;
        NativeSupport.raw(a1, v109, 2, v112);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v116 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // label LABEL_132:
        v137 = NativeSupport.exceptionOccurred();
        // goto LABEL_133;
        v118 = env;
        if (self.findStatic == 0) {
            v137 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v349 = NativeSupport.raw(a1, "c");
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v124 = env;
        v125 = NativeSupport.raw(a1, 3, Class.class, 0, v349, v116, v112, v358);
        v124 = env;
        NativeSupport.raw(a1, v125, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        v130 = env;
        if (Long.TYPE == 0) {
            v136 = NativeSupport.raw(a1);
            // goto LABEL_220;
        }
        v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v125[1] = v132;
        v125[2] = Long.TYPE;
        // label LABEL_124:
        // label LABEL_220:
        if ((v136 instanceof IllegalArgumentException) == 0) {
            v155 = env;
            // goto LABEL_151;
        }
        // label LABEL_137:
        if (((int)(NativeSupport.raw(63125, v358))) == 0) {
            v158 = Object.lookup();
            return;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v167 = MethodType.methodType();
            return;
            v158.findStatic();
            return;
            v172 = new Class[3];
            v172[0] = Object.class;
            v172[1] = Long.TYPE;
            v172[2] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v158;
            v183[1] = "\u00f0";
            v183[2] = v181;
            v358 = InternalUtil.invokeMethodHandle();
            v358 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v358);
            v358 = sub_46EF4360ED20(a1, 63125, v189);
        }
        v144 = new Object[3];
        v144[0] = v136;
        v149 = Long.valueOf();
        v144[1] = v149;
        v150 = Long.valueOf();
        v144[2] = v150;
        v154 = InternalUtil.invokeSpread();
        if (v154 != 0) {
            v155 = env;
            // label LABEL_151:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_302:
        return;
        v124 = env;
        v225 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
        v225[0] = v102;
        v225[1] = "\u00f0";
        v225[2] = v135;
        v358 = InternalUtil.invokeMethodHandle();
        v358 = InternalUtil.spreadOf();
        v231 = NewGlobalRef(v358);
        v358 = sub_46EF4360ED20(a1, 63117, v231);
        // label LABEL_79:
        v88 = env;
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = v154;
        v95 = Long.valueOf();
        v89[1] = v95;
        v96 = Long.valueOf();
        v89[2] = v96;
        v100 = InternalUtil.invokeSpread();
        if (v100 != 0) {
            Throw();
        } else {
            v141 = env;
            if (NullPointerException.class == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_132;
        // goto LABEL_125;
        // goto LABEL_124;
        v136 = NativeSupport.raw(a1);
        // goto LABEL_220;
        NativeSupport.exceptionOccurred();
        // label LABEL_105:
        // goto LABEL_150;
        // goto LABEL_104;
    }

    // native EA: 0x46ef4035efd0  (([Ljava/lang/Object;)J)
    // lift confidence: low
    private long i(Object[] arg0) {
            byte v8;
            double v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v34;
            long v41;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v66;
            long v72;
            long v77;
            double v82;
            long v86;
            long v91;
            int v92;
            double v93;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v118;
            long v121;
            long v127;
            long v129;
            long v135;
            long v137;
            long v143;
            long v144;
            long v148;
            long v158;
            long v160;
            long v167;
            long v175;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v195;
            long v198;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v216;
            long v217;
            long v218;
            long v220;
            long v222;
            long v223;
            long v224;
            long v230;
            long v237;
            long v239;
            long v245;
            long v246;
            long v251;
            long v253;
            long v256;
            long v257;
            long v260;
            long v261;
            long v267;
            long v268;
            long v272;
            long v274;
            long v275;
            long v278;
            long v285;
            long v287;
            long v293;
            long v294;
            long v299;
            long v301;
            long v304;
            long v305;
            long v308;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v324;
            long v331;
            long v333;
            long v339;
            long v340;
            long v345;
            long v347;
            long v350;
            long v351;
            long v355;
            long v356;
            long v361;
            long v366;
            long v367;
            long v371;
            long v372;
            long v376;
            long v378;
            long v385;
            long v390;
            long v399;
            long v401;
            long v407;
            long v409;
            long v416;
            long v419;
            long v421;
            long v424;
            long v426;
            long v431;
            long v434;
            long v440;
            long v444;
            long v450;
            long v455;
            long v461;
            long v465;
            long v469;
            long v471;
            long v477;
            long v486;
            long v491;
            long v494;
            long v496;
            long v502;
            long v504;
            long v522;
            long v531;
            long v540;
            long v542;
            long v544;
            long v552;
            long v553;
            Object[] v554 = new Object[10];
            long v555;
            long v558;

        v554 = arg0;
        if (arg0.length <= 0) {
            // goto LABEL_388;
        }
        v554 = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_388;
        }
        if (v554 != 0) {
            v554 = v554.longValue();
            v15 = Sz.a ^ v554[0];
            v554 = 0x2BFFBA78B3C;
            if (((int)(NativeSupport.raw(63123, v552))) == 0) {
                v158 = Object.lookup();
                return 0L;
                v160 = new Class[3];
                v160[0] = MethodHandles.Lookup.class;
                v160[1] = String.class;
                v160[2] = MethodType.class;
                v167 = MethodType.methodType();
                v158.findStatic();
                v175 = new Class[2];
                v181 = GetStaticObjectField(Long.class);
                v175[0] = v181;
                v175[1] = Long.TYPE;
                v184 = MethodType.methodType();
                v186 = new Object[3];
                v186[0] = v158;
                v186[1] = "\u00f0";
                v186[2] = v184;
                v552 = InternalUtil.invokeMethodHandle();
                v552 = InternalUtil.spreadOf();
                v192 = NewGlobalRef(v552);
                v552 = sub_46EF4360ED20(a1, 63123, v192);
            }
            v17 = new Object[2];
            v22 = Long.valueOf();
            v17[0] = v22;
            v23 = Long.valueOf();
            v17[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v553 = v27.intValue();
            v554 = Bm.e();
            if (((int)v553) == 0) {
                // label LABEL_167:
                if (self == 0) {
                }
                self.i = v554;
                // goto LABEL_171;
            }
            if (v15 <= 0) {
                v34 = -(v15 != 0);
            }
            if (signbit(v15)) {
                // label LABEL_43:
                v554 = self;
                // goto LABEL_654;
                v216 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_654:
                if (Sz.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (self.F == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                v554 = v554.F;
                if (CP1.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (CP1.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                v41 = env;
                if (CP1.Y == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_642;
                    }
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) != 0) {
                        // label LABEL_374:
                        // goto LABEL_375;
                    }
                    // label LABEL_643:
                    v372 = env;
                    // goto LABEL_644;
                }
                v554 = self;
                // goto LABEL_52;
                v409 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_52:
                if (Sz.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (self.R == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                v554 = v554.R;
                if (HK.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (self.ordinal == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (v554 == 0) {
                    v416 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        v224 = NativeSupport.exceptionOccurred();
                        v220 = env;
                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_643;
                        }
                        // goto LABEL_374;
                    } else {
                        v224 = NativeSupport.raw(a1);
                        v220 = env;
                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_643;
                        }
                        // goto LABEL_374;
                    }
                    // goto LABEL_642;
                }
                v554 = v15 ^ 0x2BFFBA78B3C;
                v554 = self;
                // goto LABEL_60;
                v424 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_60:
                if (Sz.class == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (self.O == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                v554 = self;
                // goto LABEL_64;
                v431 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_64:
                if (self.q == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                v554 = self;
                // goto LABEL_67;
                v465 = env;
                if (NullPointerException.class == 0) {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_67:
                if (self.m == 0) {
                    v224 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                    // goto LABEL_642;
                }
                if (((int)(NativeSupport.raw(63154, v552))) != 0) {
                    // goto LABEL_70;
                }
                if (Object.class == 0) {
                    // goto LABEL_640;
                }
                if (lookup == 0) {
                    // goto LABEL_640;
                }
                v469 = Object.lookup();
                // goto LABEL_640;
                v97 = env;
                if (Class.class == 0) {
                    // goto LABEL_553;
                }
                v471 = NativeSupport.raw(a1, 3, Class.class, 0);
                v97 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_553;
                }
                NativeSupport.raw(a1, v471, 0, MethodHandles.Lookup.class);
                v97 = env;
                if (String.class == 0) {
                    // goto LABEL_553;
                }
                NativeSupport.raw(a1, v471, 1, String.class);
                v97 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_553;
                }
                NativeSupport.raw(a1, v471, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_640;
                }
                v477 = MethodType.methodType();
                if (Sz.class == 0) {
                    // goto LABEL_640;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_640;
                }
                v110 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_563;
                }
                NativeSupport.raw(a1, "c");
                v555 = v469.findStatic();
                if (Float.class == 0) {
                    // goto LABEL_640;
                }
                v118 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_645;
                }
                v558 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v97 = env;
                if (Class.class == 0) {
                    // label LABEL_553:
                    v504 = NativeSupport.raw(a1);
                    // goto LABEL_641;
                }
                v486 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_640;
                }
                v118 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_645;
                }
                v491 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v486[0] = v491;
                v486[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_640;
                }
                v494 = MethodType.methodType();
                v97 = env;
                if (Object.class == 0) {
                    // goto LABEL_553;
                }
                v496 = NativeSupport.raw(a1, 3, Object.class, 0, v486, v477);
                v496[0] = v469;
                v496[1] = "\u00f0";
                v496[2] = v494;
                if (InternalUtil.class == 0) {
                    // goto LABEL_640;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_640;
                }
                v552 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_640;
                }
                v552 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                v502 = NewGlobalRef(v552);
                v552 = sub_46EF4360ED20(a1, 63154, v502);
                // label LABEL_70:
                v48 = env;
                if (Object.class != 0) {
                    v49 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class != 0) {
                        if (Long.class != 0) {
                            if (Long.valueOf != 0) {
                                v55 = Long.valueOf();
                                v49[0] = v55;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                v56 = Long.valueOf();
                                v49[1] = v56;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                if (InternalUtil.class != 0) {
                                    if (InternalUtil.class != 0) {
                                        if (InternalUtil.invokeSpread != 0) {
                                            v60 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_640;
                                            }
                                            if (Float.class != 0) {
                                                if (self.floatValue != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_640;
                                                    }
                                                    if (Object.class != 0) {
                                                        v554 = new Object[(int)7];
                                                        if (v554 != 0) {
                                                            if (Double.class != 0) {
                                                                if (Double.class != 0) {
                                                                    v66 = env;
                                                                    if (Double.valueOf != 0) {
                                                                        v554 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+8);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_640;
                                                                        }
                                                                        v554[0] = /*value unresolved*/ null;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_640;
                                                                        }
                                                                        if (Boolean.class != 0) {
                                                                            if (Boolean.class != 0) {
                                                                                v72 = env;
                                                                                if (Boolean.valueOf != 0) {
                                                                                    v554 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+7);
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_640;
                                                                                    }
                                                                                    if (v554 != 0) {
                                                                                        v554[0] = /*value unresolved*/ null;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_640;
                                                                                        }
                                                                                        if (Double.class != 0) {
                                                                                            if (Double.class != 0) {
                                                                                                v77 = env;
                                                                                                if (Double.valueOf != 0) {
                                                                                                    v554 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+6);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    v554[0] = /*value unresolved*/ null;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    v554 = Double.valueOf(v554.O);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    v554[0] = /*value unresolved*/ null;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    v82 = v554.ordinal();
                                                                                                    if (Integer.class != 0) {
                                                                                                        if (Integer.class != 0) {
                                                                                                            v86 = env;
                                                                                                            if (Integer.valueOf != 0) {
                                                                                                                v554 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_640;
                                                                                                                }
                                                                                                                if (v554 != 0) {
                                                                                                                    v554[0] = /*value unresolved*/ null;
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_640;
                                                                                                                    }
                                                                                                                    if (Long.class != 0) {
                                                                                                                        if (Long.class != 0) {
                                                                                                                            v91 = env;
                                                                                                                            v554 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v92 = v554.ordinal();
                                                                                                                            v92[0] = /*value unresolved*/ null;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v93 = NativeSupport.raw(a1, CP1.class, CP1.Y, stack);
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v97 = env;
                                                                                                                            if (Integer.valueOf == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            v554 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v554 = v93;
                                                                                                                            if (v554 == 0) {
                                                                                                                                v118 = env;
                                                                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                                                // goto LABEL_640;
                                                                                                                                // goto LABEL_645;
                                                                                                                            }
                                                                                                                            v554[0] = /*value unresolved*/ null;
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(63155, v552))) != 0) {
                                                                                                                                // label LABEL_148:
                                                                                                                                v97 = env;
                                                                                                                                v137 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                                                                                v137[0] = v554;
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (Long.valueOf == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                v143 = Long.valueOf();
                                                                                                                                v137[1] = v143;
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                v144 = Long.valueOf();
                                                                                                                                v137[2] = v144;
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (InternalUtil.invokeSpread == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                v148 = InternalUtil.invokeSpread();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (Long.class == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (self.longValue == 0) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                v554 = v148.longValue();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                if (v224 != 0) {
                                                                                                                                    // label LABEL_164:
                                                                                                                                    v224.E = v554;
                                                                                                                                    // goto LABEL_167;
                                                                                                                                    // goto LABEL_640;
                                                                                                                                }
                                                                                                                                v118 = env;
                                                                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                                                // goto LABEL_164;
                                                                                                                                // label LABEL_640:
                                                                                                                                v504 = NativeSupport.exceptionOccurred();
                                                                                                                                // goto LABEL_641;
                                                                                                                                // label LABEL_645:
                                                                                                                                v504 = NativeSupport.raw(a1);
                                                                                                                                // label LABEL_641:
                                                                                                                                v220 = env;
                                                                                                                                if (IllegalArgumentException.class == 0) {
                                                                                                                                    // goto LABEL_642;
                                                                                                                                }
                                                                                                                                // goto LABEL_357;
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v100 = Object.lookup();
                                                                                                                            // goto LABEL_640;
                                                                                                                            v97 = env;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            v102 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                                                            v97 = env;
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                                                                                                                            v97 = env;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            NativeSupport.raw(a1, v102, 1, String.class);
                                                                                                                            v97 = env;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            NativeSupport.raw(a1, v102, 2, MethodType.class);
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v108 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            // goto LABEL_640;
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v110 = env;
                                                                                                                            NativeSupport.raw(a1, "c");
                                                                                                                            v555 = v100.findStatic();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v118 = env;
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_645;
                                                                                                                            }
                                                                                                                            NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                                                            v97 = env;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            v121 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                                                            v97 = env;
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            NativeSupport.raw(a1, v121, 0, Object.class);
                                                                                                                            v121[1] = Long.TYPE;
                                                                                                                            v121[2] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v127 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v97 = env;
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_553;
                                                                                                                            }
                                                                                                                            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v121, v108);
                                                                                                                            v129[0] = v100;
                                                                                                                            v129[1] = "\u00f0";
                                                                                                                            v129[2] = v127;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v552 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v552 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v135 = NewGlobalRef(v552);
                                                                                                                            v552 = sub_46EF4360ED20(a1, 63155, v135);
                                                                                                                            // goto LABEL_148;
                                                                                                                            // label LABEL_563:
                                                                                                                            v504 = NativeSupport.raw(a1);
                                                                                                                            // goto LABEL_641;
                                                                                                                            v224 = NativeSupport.raw(a1);
                                                                                                                            v220 = env;
                                                                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                                // goto LABEL_643;
                                                                                                                            }
                                                                                                                            // goto LABEL_374;
                                                                                                                        } else {
                                                                                                                            v224 = NativeSupport.exceptionOccurred();
                                                                                                                            v220 = env;
                                                                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                                // goto LABEL_643;
                                                                                                                            }
                                                                                                                            // goto LABEL_374;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v224 = NativeSupport.exceptionOccurred();
                                                                                                                        v220 = env;
                                                                                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                            // goto LABEL_643;
                                                                                                                        }
                                                                                                                        // goto LABEL_374;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v531 = env;
                                                                                                                    if (NullPointerException.class == 0) {
                                                                                                                        v224 = NativeSupport.raw(a1);
                                                                                                                        v220 = env;
                                                                                                                        if (IllegalArgumentException.class == 0) {
                                                                                                                            // goto LABEL_642;
                                                                                                                        }
                                                                                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                            // goto LABEL_643;
                                                                                                                        }
                                                                                                                        // goto LABEL_374;
                                                                                                                    }
                                                                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                                                    v224 = NativeSupport.exceptionOccurred();
                                                                                                                    v220 = env;
                                                                                                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                        // goto LABEL_643;
                                                                                                                    }
                                                                                                                    // goto LABEL_374;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v224 = NativeSupport.raw(a1);
                                                                                                                v220 = env;
                                                                                                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                    // goto LABEL_643;
                                                                                                                }
                                                                                                                // goto LABEL_374;
                                                                                                            }
                                                                                                        } else {
                                                                                                            v224 = NativeSupport.exceptionOccurred();
                                                                                                            v220 = env;
                                                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                                // goto LABEL_643;
                                                                                                            }
                                                                                                            // goto LABEL_374;
                                                                                                        }
                                                                                                    } else {
                                                                                                        v224 = NativeSupport.exceptionOccurred();
                                                                                                        v220 = env;
                                                                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                            // goto LABEL_643;
                                                                                                        }
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                } else {
                                                                                                    v224 = NativeSupport.raw(a1);
                                                                                                    v220 = env;
                                                                                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                        // goto LABEL_643;
                                                                                                    }
                                                                                                    // goto LABEL_374;
                                                                                                }
                                                                                            } else {
                                                                                                v224 = NativeSupport.exceptionOccurred();
                                                                                                v220 = env;
                                                                                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                    // goto LABEL_643;
                                                                                                }
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                        } else {
                                                                                            v224 = NativeSupport.exceptionOccurred();
                                                                                            v220 = env;
                                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                // goto LABEL_643;
                                                                                            }
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                    } else {
                                                                                        v522 = env;
                                                                                        if (NullPointerException.class == 0) {
                                                                                            v224 = NativeSupport.raw(a1);
                                                                                            v220 = env;
                                                                                            if (IllegalArgumentException.class == 0) {
                                                                                                // goto LABEL_642;
                                                                                            }
                                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                                // goto LABEL_643;
                                                                                            }
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                        v224 = NativeSupport.exceptionOccurred();
                                                                                        v220 = env;
                                                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                            // goto LABEL_643;
                                                                                        }
                                                                                        // goto LABEL_374;
                                                                                    }
                                                                                } else {
                                                                                    v224 = NativeSupport.raw(a1);
                                                                                    v220 = env;
                                                                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                        // goto LABEL_643;
                                                                                    }
                                                                                    // goto LABEL_374;
                                                                                }
                                                                            } else {
                                                                                v224 = NativeSupport.exceptionOccurred();
                                                                                v220 = env;
                                                                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                    // goto LABEL_643;
                                                                                }
                                                                                // goto LABEL_374;
                                                                            }
                                                                        } else {
                                                                            v224 = NativeSupport.exceptionOccurred();
                                                                            v220 = env;
                                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                                // goto LABEL_643;
                                                                            }
                                                                            // goto LABEL_374;
                                                                        }
                                                                    } else {
                                                                        v224 = NativeSupport.raw(a1);
                                                                        v220 = env;
                                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                            // goto LABEL_643;
                                                                        }
                                                                        // goto LABEL_374;
                                                                    }
                                                                } else {
                                                                    v224 = NativeSupport.exceptionOccurred();
                                                                    v220 = env;
                                                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                        // goto LABEL_643;
                                                                    }
                                                                    // goto LABEL_374;
                                                                }
                                                            } else {
                                                                v224 = NativeSupport.exceptionOccurred();
                                                                v220 = env;
                                                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                    // goto LABEL_643;
                                                                }
                                                                // goto LABEL_374;
                                                            }
                                                        } else {
                                                            v224 = NativeSupport.exceptionOccurred();
                                                            v220 = env;
                                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                                // goto LABEL_643;
                                                            }
                                                            // goto LABEL_374;
                                                        }
                                                    } else {
                                                        v224 = NativeSupport.exceptionOccurred();
                                                        v220 = env;
                                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                            // goto LABEL_643;
                                                        }
                                                        // goto LABEL_374;
                                                    }
                                                } else {
                                                    v224 = NativeSupport.exceptionOccurred();
                                                    v220 = env;
                                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                        // goto LABEL_643;
                                                    }
                                                    // goto LABEL_374;
                                                }
                                            } else {
                                                v224 = NativeSupport.exceptionOccurred();
                                                v220 = env;
                                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                    // goto LABEL_643;
                                                }
                                                // goto LABEL_374;
                                            }
                                        } else {
                                            v224 = NativeSupport.exceptionOccurred();
                                            v220 = env;
                                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                                // goto LABEL_643;
                                            }
                                            // goto LABEL_374;
                                        }
                                    } else {
                                        v224 = NativeSupport.exceptionOccurred();
                                        v220 = env;
                                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                            // goto LABEL_643;
                                        }
                                        // goto LABEL_374;
                                    }
                                } else {
                                    v224 = NativeSupport.exceptionOccurred();
                                    v220 = env;
                                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                        // goto LABEL_643;
                                    }
                                    // goto LABEL_374;
                                }
                            } else {
                                v224 = NativeSupport.exceptionOccurred();
                                v220 = env;
                                if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                    // goto LABEL_643;
                                }
                                // goto LABEL_374;
                            }
                        } else {
                            v224 = NativeSupport.exceptionOccurred();
                            v220 = env;
                            if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                                // goto LABEL_643;
                            }
                            // goto LABEL_374;
                        }
                    } else {
                        v224 = NativeSupport.exceptionOccurred();
                        v220 = env;
                        if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_643;
                        }
                        // goto LABEL_374;
                    }
                } else {
                    v224 = NativeSupport.raw(a1);
                    v220 = env;
                    if ((NativeSupport.raw(a1, v224, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_374;
                }
                // label LABEL_642:
                NativeSupport.raw(a1);
                // goto LABEL_643;
                // goto LABEL_229;
            }
            // goto LABEL_32;
            v194 = env;
            if (NullPointerException.class == 0) {
                v195 = NativeSupport.raw(a1);
                // label LABEL_208:
                v198 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v195, IllegalArgumentException.class)) == 0) {
                    if ((v195 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_643;
                    }
                    // label LABEL_274:
                    // goto LABEL_275;
                }
                if (((int)(NativeSupport.raw(63151, v552))) != 0) {
                    // label LABEL_211:
                    v201 = env;
                    v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v202[0] = v195;
                    if (Long.class == 0) {
                        // goto LABEL_238;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_238;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_238;
                    }
                    v208 = Long.valueOf();
                    v202[1] = v208;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_238;
                    }
                    v209 = Long.valueOf();
                    v202[2] = v209;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_238;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_238;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_238;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_238;
                    }
                    v213 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_238;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_238;
                    }
                    if (v213 != 0) {
                        Throw();
                        // label LABEL_238:
                        v223 = NativeSupport.exceptionOccurred();
                        // goto LABEL_272;
                    }
                    v419 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_238;
                    v223 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v220 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_642;
                    }
                    if ((NativeSupport.raw(a1, v223, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_274;
                    // label LABEL_271:
                    v223 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                if (Object.class == 0) {
                    // goto LABEL_238;
                }
                if (lookup == 0) {
                    // goto LABEL_238;
                }
                v222 = Object.lookup();
                // goto LABEL_238;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_271;
                }
                v230 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
                v201 = env;
                if (String.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v230, 1, String.class);
                v201 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v230, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_238;
                }
                v237 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                // goto LABEL_238;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_238;
                }
                v239 = env;
                if (self.findStatic == 0) {
                    v223 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                v540 = NativeSupport.raw(a1, "c");
                v222.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_446;
                }
                v245 = env;
                v246 = NativeSupport.raw(a1, 3, Class.class, 0, v540, v237, MethodHandles.Lookup.class, v552);
                v245 = env;
                NativeSupport.raw(a1, v246, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_270;
                }
                v251 = env;
                if (Long.TYPE == 0) {
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_486;
                }
                v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v246[1] = v253;
                v246[2] = Long.TYPE;
                // label LABEL_270:
                // label LABEL_486:
                if ((v257 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_512;
                }
                // label LABEL_275:
                if (((int)(NativeSupport.raw(63152, v552))) != 0) {
                    // goto LABEL_276;
                }
                if (Object.class == 0) {
                    // goto LABEL_292;
                }
                if (lookup == 0) {
                    // goto LABEL_292;
                }
                v274 = Object.lookup();
                // goto LABEL_292;
                v260 = env;
                if (Class.class == 0) {
                    // goto LABEL_315;
                }
                v278 = NativeSupport.raw(a1, 3, Class.class, 0);
                v260 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_315;
                }
                NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
                v260 = env;
                if (String.class == 0) {
                    // goto LABEL_315;
                }
                NativeSupport.raw(a1, v278, 1, String.class);
                v260 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_315;
                }
                NativeSupport.raw(a1, v278, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_292;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                // goto LABEL_292;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_292;
                }
                v287 = env;
                if (self.findStatic == 0) {
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v542 = NativeSupport.raw(a1, "c");
                v274.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                v293 = env;
                v294 = NativeSupport.raw(a1, 3, Class.class, 0, v542, v285, MethodHandles.Lookup.class);
                v293 = env;
                NativeSupport.raw(a1, v294, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_314;
                }
                v299 = env;
                if (Long.TYPE == 0) {
                    v305 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v294[1] = v301;
                v294[2] = Long.TYPE;
                // label LABEL_314:
                // label LABEL_497:
                if ((v305 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_512;
                }
                // label LABEL_319:
                if (((int)(NativeSupport.raw(63153, v552))) != 0) {
                    // goto LABEL_320;
                }
                if (Object.class == 0) {
                    v218 = NativeSupport.exceptionOccurred();
                    v220 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_642;
                    }
                    // label LABEL_357:
                    if ((NativeSupport.raw(a1, v218, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_643;
                    }
                    // goto LABEL_232;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v322 = Object.lookup();
                // goto LABEL_229;
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_355;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v308 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
                v308 = env;
                if (String.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v324, 1, String.class);
                v308 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v324, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_229;
                }
                v331 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                v333 = env;
                if (self.findStatic == 0) {
                    v217 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v544 = NativeSupport.raw(a1, "c");
                v322.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v339 = env;
                v340 = NativeSupport.raw(a1, 3, Class.class, 0, v544, v331, MethodHandles.Lookup.class);
                v339 = env;
                NativeSupport.raw(a1, v340, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_354:
                    v351 = NativeSupport.exceptionOccurred();
                    // goto LABEL_510;
                }
                v345 = env;
                if (Long.TYPE == 0) {
                    v351 = NativeSupport.raw(a1);
                    // goto LABEL_510;
                }
                v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v340[1] = v347;
                v340[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_354;
                }
                v350 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v339 = env;
                v455 = NativeSupport.raw(a1, 3, Object.class, 0, v340);
                v455[0] = v322;
                v455[1] = "\u00f0";
                v455[2] = v350;
                v552 = InternalUtil.invokeMethodHandle();
                v552 = InternalUtil.spreadOf();
                v461 = NewGlobalRef(v552);
                v552 = sub_46EF4360ED20(a1, 63153, v461);
                // label LABEL_320:
                v308 = env;
                v309 = NativeSupport.raw(a1, 3, Object.class, 0);
                v309[0] = v305;
                if (Long.class == 0) {
                    // goto LABEL_229;
                }
                if (Long.class == 0) {
                    // goto LABEL_229;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_229;
                }
                v315 = Long.valueOf();
                v309[1] = v315;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v316 = Long.valueOf();
                v309[2] = v316;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_229;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_229;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_229;
                }
                v320 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (v320 != 0) {
                    Throw();
                    // label LABEL_229:
                    v217 = NativeSupport.exceptionOccurred();
                    // goto LABEL_230;
                }
                v426 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_229;
                v217 = NativeSupport.raw(a1);
                // label LABEL_230:
                v220 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_642;
                }
                if ((NativeSupport.raw(a1, v217, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_232;
                }
                // goto LABEL_643;
                // label LABEL_355:
                v217 = NativeSupport.raw(a1);
                // goto LABEL_230;
                // goto LABEL_354;
                v351 = NativeSupport.raw(a1);
                // label LABEL_510:
                if ((v351 instanceof IllegalArgumentException) != 0) {
                    // label LABEL_375:
                    if (((int)(NativeSupport.raw(63156, v552))) == 0) {
                        v376 = Object.lookup();
                        return 0L;
                        v378 = new Class[3];
                        v378[0] = MethodHandles.Lookup.class;
                        v378[1] = String.class;
                        v378[2] = MethodType.class;
                        v385 = MethodType.methodType();
                        return 0L;
                        v376.findStatic();
                        return 0L;
                        v390 = new Class[3];
                        v390[0] = Object.class;
                        v390[1] = Long.TYPE;
                        v390[2] = Long.TYPE;
                        v399 = MethodType.methodType();
                        v401 = new Object[3];
                        v401[0] = v376;
                        v401[1] = "\u00f0";
                        v401[2] = v399;
                        v552 = InternalUtil.invokeMethodHandle();
                        v552 = InternalUtil.spreadOf();
                        v407 = NewGlobalRef(v552);
                        v552 = sub_46EF4360ED20(a1, 63156, v407);
                    }
                    v361 = new Object[3];
                    v361[0] = v351;
                    v366 = Long.valueOf();
                    v361[1] = v366;
                    v367 = Long.valueOf();
                    v361[2] = v367;
                    v371 = InternalUtil.invokeSpread();
                    if (v371 != 0) {
                        v372 = env;
                        // label LABEL_644:
                        NativeSupport.raw(a1);
                        return 0L;
                    }
                    // goto LABEL_387;
                }
                // label LABEL_512:
                v372 = env;
                // goto LABEL_644;
                // goto LABEL_446;
                v293 = env;
                v444 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
                v444[0] = v274;
                v444[1] = "\u00f0";
                v444[2] = v304;
                v552 = InternalUtil.invokeMethodHandle();
                v552 = InternalUtil.spreadOf();
                v450 = NewGlobalRef(v552);
                v552 = sub_46EF4360ED20(a1, 63152, v450);
                // label LABEL_276:
                v260 = env;
                v261 = NativeSupport.raw(a1, 3, Object.class, 0);
                v261[0] = v371;
                if (Long.class == 0) {
                    // goto LABEL_292;
                }
                if (Long.class == 0) {
                    // goto LABEL_292;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_292;
                }
                v267 = Long.valueOf();
                v261[1] = v267;
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                v268 = Long.valueOf();
                v261[2] = v268;
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_292;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_292;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_292;
                }
                v272 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (v272 != 0) {
                    Throw();
                    // label LABEL_292:
                    v275 = NativeSupport.exceptionOccurred();
                    // goto LABEL_316;
                }
                v421 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_292;
                v275 = NativeSupport.raw(a1);
                // label LABEL_316:
                v220 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_642;
                }
                if ((NativeSupport.raw(a1, v275, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_643;
                }
                // goto LABEL_318;
                // label LABEL_315:
                v275 = NativeSupport.raw(a1);
                // goto LABEL_316;
                // goto LABEL_314;
                v305 = NativeSupport.raw(a1);
                // goto LABEL_497;
                // label LABEL_446:
                NativeSupport.exceptionOccurred();
                // goto LABEL_371;
                v245 = env;
                v434 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
                v434[0] = v222;
                v434[1] = "\u00f0";
                v434[2] = v256;
                v552 = InternalUtil.invokeMethodHandle();
                v552 = InternalUtil.spreadOf();
                v440 = NewGlobalRef(v552);
                v552 = sub_46EF4360ED20(a1, 63151, v440);
                // goto LABEL_211;
                // goto LABEL_270;
                v257 = NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_32:
            if (v272.E == 0) {
                // label LABEL_42:
                // goto LABEL_43;
            }
            if (v553 == 0) {
                // label LABEL_172:
                return 0L;
            }
            // goto LABEL_38;
            v355 = env;
            if (NullPointerException.class == 0) {
                v356 = NativeSupport.raw(a1);
                // label LABEL_366:
                v198 = env;
                if ((NativeSupport.raw(a1, v356, IllegalArgumentException.class)) == 0) {
                    if ((v356 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_643;
                    }
                    // label LABEL_232:
                    // goto LABEL_375;
                }
                // label LABEL_318:
                // goto LABEL_319;
                // label LABEL_370:
                NativeSupport.raw(a1);
                // label LABEL_371:
                // goto LABEL_643;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_38:
            if (v356.i == v15) {
                // label LABEL_171:
                // goto LABEL_172;
            }
            // goto LABEL_42;
            v356 = NativeSupport.exceptionOccurred();
            // goto LABEL_366;
            v195 = NativeSupport.exceptionOccurred();
            // goto LABEL_208;
        }
        // label LABEL_387:
        // label LABEL_388:
    }

    // native EA: 0x46ef40365dc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
            byte v8;
            long v12;
            long v24;
            long v28;
            long v32;
            long v36;
            byte v38;
            long v39;
            long v43;
            long v44;
            long v48;
            long v52;
            long v56;
            int v58;
            long v61;
            long v65;
            long v69;
            long v73;
            int v75;
            long v78;
            long v80;
            long v86;
            long v95;
            long v103;
            long v105;
            long v111;
            long v113;
            long v114;
            long v116;
            long v123;
            long v125;
            long v131;
            long v134;
            long v139;
            long v141;
            long v143;
            long v149;
            long v154;
            long v156;
            long v163;
            long v172;
            long v177;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v199;
            long v203;
            long v206;
            long v208;
            long v215;
            long v220;
            long v223;
            long v231;
            long v233;
            long v239;
            long v248;
            long v249;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_197;
        }
        v12 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_198;
        }
        if ((arg0[1] instanceof Long) == 0) {
            // goto LABEL_198;
        }
        if (arg0[1] == 0) {
            // label LABEL_197:
            // label LABEL_198:
            return;
        }
        arg0[1].longValue();
        if (v12 < 0) {
            if (((int)(NativeSupport.raw(63128, v248))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v113 = Object.lookup();
                // goto LABEL_119;
                v43 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v116 = NativeSupport.raw(a1, 3, Class.class, 0);
                v43 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                v43 = env;
                if (String.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v116, 1, String.class);
                v43 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v116, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v125 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, "a");
                v113.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Integer.class == 0) {
                    // goto LABEL_119;
                }
                v131 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_235;
                }
                v249 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v43 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v134 = NativeSupport.raw(a1, 2, Class.class, 0);
                v134[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v131 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_235;
                }
                v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v134[1] = v139;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v43 = env;
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                v143 = NativeSupport.raw(a1, 3, Object.class, 0, v134, v123);
                v143[0] = v113;
                v143[1] = "a";
                v143[2] = v141;
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_119;
                }
                v248 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_119;
                }
                v248 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v149 = NewGlobalRef(v248);
                v248 = sub_46EF4360ED20(a1, 63128, v149);
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v44 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_119;
            }
            if (Integer.class == 0) {
                // goto LABEL_119;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_119;
            }
            v48 = Integer.valueOf();
            v44[0] = v48;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_119;
            }
            v52 = Long.valueOf();
            v44[1] = v52;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_119;
            }
            v56 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Integer.class == 0) {
                // goto LABEL_119;
            }
            if (self.intValue == 0) {
                // goto LABEL_119;
            }
            v58 = v56.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (self == 0) {
                v131 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_235;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
            }
            if (Sz.class == 0) {
                // goto LABEL_119;
            }
            v43 = env;
            if (self.I == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, self, self.I, v58);
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (((int)(NativeSupport.raw(63131, v248))) != 0) {
                // label LABEL_67:
                v43 = env;
                v61 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_119;
                }
                if (Integer.class == 0) {
                    // goto LABEL_119;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_119;
                }
                v65 = Integer.valueOf();
                v61[0] = v65;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_119;
                }
                v69 = Long.valueOf();
                v61[1] = v69;
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_119;
                }
                v73 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Integer.class == 0) {
                    // goto LABEL_119;
                }
                if (self.intValue == 0) {
                    // goto LABEL_119;
                }
                v75 = v73.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // label LABEL_84:
                v43 = env;
                NativeSupport.raw(a1, self, self.Q, v75);
                return;
                // goto LABEL_119;
                // goto LABEL_182;
                // label LABEL_119:
                v114 = NativeSupport.exceptionOccurred();
                // goto LABEL_183;
                v131 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_84;
                // goto LABEL_235;
                // label LABEL_182:
                v114 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            if (lookup == 0) {
                // goto LABEL_119;
            }
            v154 = Object.lookup();
            // goto LABEL_119;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
            v43 = env;
            if (String.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, v156, 1, String.class);
            v43 = env;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            NativeSupport.raw(a1, v156, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_119;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v125 = env;
            NativeSupport.raw(a1, "a");
            v154.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Integer.class == 0) {
                // goto LABEL_119;
            }
            v131 = env;
            v249 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_182;
            }
            v172 = NativeSupport.raw(a1, 2, Class.class, 0);
            v172[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v131 = env;
            v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v172[1] = v177;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v181 = NativeSupport.raw(a1, 3, Object.class, 0, v172, v163);
            v181[0] = v154;
            v181[1] = "a";
            v181[2] = v179;
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_119;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_119;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v187 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 63131, v187);
            // goto LABEL_67;
            // label LABEL_235:
            v114 = NativeSupport.raw(a1);
            // label LABEL_183:
            v190 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v114, IllegalArgumentException.class)) != 0) {
                    if (((int)(NativeSupport.raw(63133, v248))) == 0) {
                        v206 = Object.lookup();
                        return;
                        v208 = new Class[3];
                        v208[0] = MethodHandles.Lookup.class;
                        v208[1] = String.class;
                        v208[2] = MethodType.class;
                        v215 = MethodType.methodType();
                        return;
                        v206.findStatic();
                        return;
                        v220 = new Class[3];
                        v223 = env;
                        NativeSupport.raw(a1, v220, 0, Object.class);
                        v220[1] = Long.TYPE;
                        v220[2] = Long.TYPE;
                        v231 = MethodType.methodType();
                        v233 = new Object[3];
                        v233[0] = v206;
                        v233[1] = "\u00f0";
                        v233[2] = v231;
                        v248 = InternalUtil.invokeMethodHandle();
                        v248 = InternalUtil.spreadOf();
                        v239 = NewGlobalRef(v248);
                        v248 = sub_46EF4360ED20(a1, 63133, v239);
                    }
                    v192 = new Object[3];
                    v192[0] = v114;
                    v198 = Long.valueOf();
                    v192[1] = v198;
                    v199 = Long.valueOf();
                    v192[2] = v199;
                    v203 = InternalUtil.invokeSpread();
                    if (v203 != 0) {
                        Throw(v203);
                        return;
                    }
                    // goto LABEL_197;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v114);
            return;
            // label LABEL_231:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(63135, v248))) == 0) {
            v78 = Object.lookup();
            return;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return;
            v78.findStatic();
            v95 = new Class[2];
            v95[0] = Integer.TYPE;
            v95[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v78;
            v105[1] = "a";
            v105[2] = v103;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 63135, v111);
        }
        v24 = new Object[2];
        v28 = Integer.valueOf();
        v24[0] = v28;
        v32 = Long.valueOf();
        v24[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.intValue();
        v39 = ((long)v12) >> v38;
        self.I = (int)v39;
        self.Q = (int)v12;
    }

    // native EA: 0x46ef403689c0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double Y(Object[] arg0) {
            byte v7;
            long v11;
            long v14;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            boolean v40;
            long v45;
            long v47;
            long v54;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v89;
            long v92;
            long v97;
            long v98;
            long v102;
            long v103;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v142;
            long v143;
            long v144;

        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if (arg0.length <= 0) {
            // goto LABEL_43;
        }
        v7 = arg0[0] instanceof Double;
        if (v7 == 0) {
            // label LABEL_44:
            // label LABEL_45:
            // goto LABEL_106;
        }
        if (arg0[0] == 0) {
            // goto LABEL_105;
        }
        v144 = arg0[0].doubleValue();
        v11 = (long)((long)v144);
        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_43;
        }
        if ((arg0[1] instanceof Double) == 0) {
            // goto LABEL_45;
        }
        if (arg0[1] == 0) {
            // goto LABEL_105;
        }
        v144 = arg0[1].doubleValue();
        v14 = (long)((long)v144);
        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // label LABEL_43:
            // goto LABEL_106;
        }
        v18 = arg0[2] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_44;
        }
        if (arg0[2] == 0) {
            // label LABEL_105:
            // label LABEL_106:
            return 0.0;
        }
        v144 = arg0[2].longValue();
        v24 = Sz.a ^ v144;
        if (((int)(NativeSupport.raw(63129, v142))) == 0) {
            v45 = Object.lookup();
            return 0.0;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v62[0] = Long.TYPE;
            v62[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v45;
            v72[1] = "\u00f0";
            v72[2] = v70;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 63129, v78);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v143 = v36.intValue();
        v39.m128d_f64[0] = 0.0;
        v40 = ((int)v143) == 0;
        if (v40) {
            return 0.0;
        }
        if (v11.m128d_f64[0] <= 0.0) {
            v143 = (int)((_mm_cmpneq_sd(v11, v39).m128d_f64)[0]);
        } else {
            if (v14.m128d_f64[0] > v11.m128d_f64[0]) {
                return 0.0;
            }
            if (v11.m128d_f64[0] <= v14.m128d_f64[0]) {
                v143 = (int)((_mm_cmpneq_sd(v14, v11).m128d_f64)[0]);
                if (v14.m128d_f64[0] == v11.m128d_f64[0]) {
                    return 0.0;
                }
            } else {
                v143 = -1;
            }
        }
        v80 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            v84 = env;
            // label LABEL_109:
            NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        v82 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v82 == 0) {
            v86 = NativeSupport.exceptionOccurred();
            if ((v86 instanceof IllegalArgumentException) == 0) {
                v103 = env;
                // goto LABEL_111;
            }
            // goto LABEL_93;
        }
        if (self. >= init>) {
            // goto LABEL_89;
        }
        if (v82 != 0) {
            super.<init>(0);
            Throw(v86);
            // goto LABEL_89;
        }
        v88 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_89:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
        v89 = NativeSupport.raw(a1);
        // label LABEL_90:
        v84 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_109;
        }
        if ((NativeSupport.raw(a1, v89)) == 0) {
            // label LABEL_110:
            v103 = env;
            // goto LABEL_111;
        }
        // label LABEL_93:
        if (((int)(NativeSupport.raw(63136, v142))) == 0) {
            v107 = Object.lookup();
            return 0.0;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v116 = MethodType.methodType();
            return 0.0;
            v107.findStatic();
            return 0.0;
            v121 = new Class[3];
            v121[0] = Object.class;
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v107;
            v132[1] = "\u00f0";
            v132[2] = v130;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 63136, v138);
        }
        v92 = new Object[3];
        v92[0] = v89;
        v97 = Long.valueOf();
        v92[1] = v97;
        v98 = Long.valueOf();
        v92[2] = v98;
        v102 = InternalUtil.invokeSpread();
        if (v102 != 0) {
            v103 = env;
            // label LABEL_111:
            NativeSupport.raw(a1);
            return 0.0;
        }
        // goto LABEL_105;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4036a1f0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef4036a200  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x56F7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Sz.c == 0) {
            // goto LABEL_206;
        }
        v158 = Sz.c.get(v9);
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
        if (Sz.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Sz.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Sz.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Sz.b, v40, 2);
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
        if (Sz.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Sz.d.get(v158);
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
            if (((int)(NativeSupport.raw(63140, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 63140, v119);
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
            if (((int)(NativeSupport.raw(63141, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 63141, v125);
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
                        if (((int)(NativeSupport.raw(63142, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x7A0053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 63142, v155);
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
            if (Sz.class == 0) {
                // goto LABEL_185;
            }
            if (Sz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Sz.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Sz.class, Sz.d);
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
        if (Sz.c == 0) {
            // goto LABEL_206;
        }
        v158 = Sz.c.putIfAbsent(v9);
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

    // native EA: 0x46ef4036c4e0  ((IJIIJ)I)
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

    // native EA: 0x46ef4036c5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Sz.a(v73);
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

    // native EA: 0x46ef4036d1e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Sz.class == 0) {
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
        if (((int)(NativeSupport.raw(63137, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63137, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63138, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63138, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63139, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63139, v86);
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

    // native EA: 0x46ef4036e450  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x30D8;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (Sz.f == 0) {
            // goto LABEL_214;
        }
        v166 = Sz.f.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (Sz.e == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= Sz.e.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(Sz.e, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(Sz.e, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (Sz.g == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = Sz.g.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(63171, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 63171, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(63172, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 63172, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(63178, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x7A0053002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 63178, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Sz.class == 0) {
                // goto LABEL_193;
            }
            if (Sz.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (Sz.g == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, Sz.class, Sz.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (Sz.f == 0) {
            // goto LABEL_214;
        }
        v166 = Sz.f.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef40370930  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef40370a00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = Sz.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef40371600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Sz.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(63143, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63143, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63144, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63144, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63145, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63145, v86);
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

    // native EA: 0x46ef40372870  ((JJ)I)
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
        if (Sz.class == 0) {
            // goto LABEL_138;
        }
        if (Sz.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sz.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Sz.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Sz.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Sz.class == 0) {
            // goto LABEL_138;
        }
        if (Sz.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Sz.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Sz.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Sz.h[0] != 0) && ((Sz.h[0] instanceof String) != 0)) {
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
                        v26 = Sz.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Sz.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Sz.h[0].toCharArray();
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
                        if (Sz.class == 0) {
                            break;
                        }
                        if (Sz.j == 0) {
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
                        if (Sz.j == 0) {
                            // goto LABEL_135;
                        }
                        Sz.j[(int)v6] = v50;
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

    // native EA: 0x46ef40373730  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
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
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            Object[] v183 = new Object[3];
            Object[] v186 = new Object[4];
            Object[] v189 = new Object[4];
            Object[] v192 = new Object[4];
            Object[] v195 = new Object[4];
            Object[] v198 = new Object[4];
            Object[] v201 = new Object[3];
            Object[] v203 = new Object[3];
            Object[] v205 = new Object[4];
            Object[] v207 = new Object[5];
            Object[] v210 = new Object[8];
            Object[] v213 = new Object[8];
            Object[] v216 = new Object[8];
            Object[] v219 = new Object[8];
            Object[] v222 = new Object[8];
            Object[] v225 = new Object[8];
            Object[] v228 = new Object[4];
            Object[] v229 = new Object[8];
            Object[] v231 = new Object[6];
            Object[] v232 = new Object[11];

        if (((int)(NativeSupport.raw(63146, v154))) != 0) {
            if (Sz.h == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x770017005E0013);
            v154 = v48.intern();
            v50 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(env, 63146, v50);
            if (Sz.h == 0) {
                // goto LABEL_76;
            }
        }
        Sz.h[0] = v154;
        Sz.h[1] = Float.TYPE;
        if (((int)(NativeSupport.raw(63147, v153))) != 0) {
            if (Sz.j == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v153 = v52.intern();
            v54 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(env, 63147, v54);
            if (Sz.j == 0) {
                // goto LABEL_76;
            }
        }
        Sz.j[1] = v153;
        if (((int)(NativeSupport.raw(63148, v152))) != 0) {
        } else {
            __rdtsc();
            v55 = NativeSupport.newString(&0x7F004F005D0033);
            v152 = v55.intern();
            v57 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(env, 63148, v57);
        }
        Sz.h[2] = v152;
        Sz.h[3] = Integer.TYPE;
        if (((int)(NativeSupport.raw(63149, v151))) != 0) {
            if (Sz.j == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v151 = v58.intern();
            v60 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(env, 63149, v60);
            if (Sz.j == 0) {
                // goto LABEL_76;
            }
        }
        Sz.j[3] = v151;
        if (((int)(NativeSupport.raw(63150, v150))) != 0) {
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x38002E00360059);
            v150 = v61.intern();
            v63 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 63150, v63);
        }
        Sz.h[4] = v150;
        if (((int)(NativeSupport.raw(63237, v149))) != 0) {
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
            v64 = NativeSupport.newString(stack);
            v149 = v64.intern();
            v66 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 63237, v66);
        }
        Sz.h[5] = v149;
        if (((int)(NativeSupport.raw(63282, v148))) != 0) {
        } else {
            __rdtsc();
            v67 = NativeSupport.newString(&0x69006100600021);
            v148 = v67.intern();
            v69 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 63282, v69);
        }
        Sz.h[6] = v148;
        if (((int)(NativeSupport.raw(63283, v147))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v70 = NativeSupport.newString(stack);
            v147 = v70.intern();
            v72 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 63283, v72);
        }
        Sz.h[7] = v147;
        Sz.h[8] = Long.TYPE;
        if (((int)(NativeSupport.raw(63284, v146))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v73 = NativeSupport.newString(stack);
            v146 = v73.intern();
            v75 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 63284, v75);
            if (Sz.j == 0) {
                // goto LABEL_76;
            }
            // goto LABEL_52;
        }
        if (Sz.j != 0) {
            // label LABEL_52:
            Sz.j[8] = v146;
            if (((int)(NativeSupport.raw(63285, v145))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                v145 = v76.intern();
                v78 = NewGlobalRef(v145);
                v145 = sub_46EF4360ED20(env, 63285, v78);
            }
            Sz.h[9] = v145;
            Sz.h[10] = Void.TYPE;
            if (((int)(NativeSupport.raw(63288, v144))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v44 = NativeSupport.newString(stack);
                v144 = v44.intern();
                v46 = NewGlobalRef(v144);
                v144 = sub_46EF4360ED20(env, 63288, v46);
            }
            if (Sz.j != 0) {
                Sz.j[10] = v144;
                if (((int)(NativeSupport.raw(63289, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v143 = v79.intern();
                    v81 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 63289, v81);
                }
                Sz.h[11] = v143;
                if (((int)(NativeSupport.raw(63292, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v142 = v83.intern();
                    v85 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 63292, v85);
                }
                Sz.h[12] = v142;
                if (((int)(NativeSupport.raw(63293, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v141 = v87.intern();
                    v89 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 63293, v89);
                }
                Sz.h[13] = v141;
                if (((int)(NativeSupport.raw(63295, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v91 = NativeSupport.newString(stack);
                    v140 = v91.intern();
                    v93 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 63295, v93);
                }
                Sz.h[14] = v140;
                if (((int)(NativeSupport.raw(63296, v139))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v139 = v95.intern();
                    v97 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 63296, v97);
                }
                Sz.h[15] = v139;
                if (((int)(NativeSupport.raw(63297, v138))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v99 = NativeSupport.newString(stack);
                    v138 = v99.intern();
                    v101 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 63297, v101);
                }
                Sz.h[16] = v138;
                if (((int)(NativeSupport.raw(63299, v137))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v137 = v103.intern();
                    v105 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 63299, v105);
                }
                Sz.h[17] = v137;
                if (((int)(NativeSupport.raw(63302, v136))) != 0) {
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
                    v107 = NativeSupport.newString(stack);
                    v136 = v107.intern();
                    v109 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 63302, v109);
                }
                Sz.h[18] = v136;
                if (((int)(NativeSupport.raw(63304, v135))) != 0) {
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
                    v135 = v111.intern();
                    v113 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 63304, v113);
                }
                Sz.h[19] = v135;
                if (((int)(NativeSupport.raw(63306, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v115 = NativeSupport.newString(stack);
                    v134 = v115.intern();
                    v117 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 63306, v117);
                }
                Sz.h[20] = v134;
                if (((int)(NativeSupport.raw(63309, v133))) != 0) {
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
                    v119 = NativeSupport.newString(stack);
                    v133 = v119.intern();
                    v121 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 63309, v121);
                }
                Sz.h[21] = v133;
                if (((int)(NativeSupport.raw(63310, v132))) != 0) {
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
                    v123 = NativeSupport.newString(stack);
                    v132 = v123.intern();
                    v125 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 63310, v125);
                }
                Sz.h[22] = v132;
                if (((int)(NativeSupport.raw(63312, v131))) != 0) {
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
                    v127 = NativeSupport.newString(stack);
                    v131 = v127.intern();
                    v129 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 63312, v129);
                }
                Sz.h[23] = v131;
                return;
            }
        }
        // label LABEL_76:
    }

    // native EA: 0x46ef40376380  ((JJ)Ljava/lang/Class;)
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

        v53 = Sz.a(arg0);
        v54 = v53;
        if (Sz.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Sz.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Sz.h[0] == 0) || (v15 = Sz.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Sz.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Sz.class == 0) {
            // goto LABEL_41;
        }
        if (Sz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Sz.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Sz.class, Sz.j);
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
        if (Sz.class == 0) {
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
        if (Sz.class == 0) {
            // goto LABEL_41;
        }
        if (Sz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Sz.class, Sz.h);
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

    // native EA: 0x46ef40376b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40376fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        v30 = Sz.a(arg0);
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
                if (Sz.class == 0) {
                    // goto LABEL_4;
                }
                if (Sz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Sz.b(v30);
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

    // native EA: 0x46ef403773c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        v150 = Sz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Sz.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Sz.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.h[0] != 0) {
            v16 = Sz.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Sz.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Sz.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Sz.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Sz.j[0] != 0) {
                        v150 = Sz.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Sz.j[0] != 0) {
                            v150 = Sz.j[0].substring(v151);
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
                            if (Sz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Sz.b(v150);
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
                            if (Sz.j[0] != 0) {
                                v150 = Sz.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Sz.j[0] != 0) {
                                    v150 = Sz.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Sz.j[0] != 0) {
                                        v150 = Sz.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Sz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Sz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Sz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Sz.h == 0) {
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
                                                if (Sz.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Sz.h[(int)v151] = v124;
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
                                                        if (Sz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Sz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Sz.b(v150);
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
                                            if (Sz.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sz.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63157, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 63157, v94);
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
                                                if (((int)(NativeSupport.raw(63158, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 63158, v148);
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
                                            if (Sz.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Sz.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Sz.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Sz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Sz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Sz.b(&0x3B4AD99AD9ABA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Sz.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Sz.class == 0) {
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
        v108 = Sz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Sz.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Sz.h[0].getKey();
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

    // native EA: 0x46ef403793a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40379b20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        v37 = Sz.a(arg0);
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
                if (Sz.class == 0) {
                    // goto LABEL_4;
                }
                if (Sz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Sz.b(v37);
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

    // native EA: 0x46ef40379f80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        v315 = Sz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Sz.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Sz.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Sz.h[0] == 0) || (v16 = Sz.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Sz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Sz.h[0] != 0) {
                v315 = Sz.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.b == 0) {
            // goto LABEL_4;
        }
        v315 = Sz.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Sz.class == 0) {
                    // goto LABEL_4;
                }
                if (Sz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Sz.b(v315);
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
        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Sz.a == 0) {
                // goto LABEL_4;
            }
            v315 = Sz.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(63159, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 63159, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Sz.b(&0x3B4AD99AD9ABA);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Sz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Sz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Sz.b(v315);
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
                        if (Sz.h == 0) {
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
                        if (Sz.h == 0) {
                            // goto LABEL_289;
                        }
                        Sz.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(63160, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 63160, v172);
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
                        if (((int)(NativeSupport.raw(63161, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 63161, v197);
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
                        if (Sz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sz.h[0].getName();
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
                        if (Sz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Sz.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(63162, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 63162, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Sz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Sz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Sz.b(&0x3B4AD99AD9ABA);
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
            if (Sz.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4037d4a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 197) {
            if ((((int)v138) != 75) && (((int)v138) != 101)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 252) || (((int)v138) == 198)) {
            // label LABEL_11:
            if (Sz.class == 0) {
                // goto LABEL_22;
            }
            if (Sz.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Sz.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Sz.class, Sz.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Sz.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Sz.class, Sz.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Sz.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Sz.class, Sz.a, arg4);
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
                        case 101:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 252:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 198:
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
        if (Sz.class == 0) {
            // goto LABEL_22;
        }
        if (Sz.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Sz.class, Sz.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Sz.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Sz.class, Sz.h);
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
        if (Sz.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Sz.class, Sz.a, arg4);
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
                                if (v138 == 240) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 89) {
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
        if (((int)(NativeSupport.raw(63163, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 63163, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(63164, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 63164, v110);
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
        if (((int)(NativeSupport.raw(63165, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 63165, v113);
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

    // native EA: 0x46ef4037f2c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Sz.a(arg0);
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

    // native EA: 0x46ef4037f940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Sz.class == 0) {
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
        if (Sz.class == 0) {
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
        if (((int)(NativeSupport.raw(63166, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 63166, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(63167, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 63167, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(63168, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 63168, v79);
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
            super.<init>(v86, Sz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40380af0  (()V)
    // lift confidence: low
    private static void _bea7fddcf366e18ddd0f7351ad3a019f() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v84;
            long v85;
            long v87;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            int v108;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            int v169;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v200;
            long v206;
            long v212;
            long v214;
            long v220;
            long v228;
            long v235;
            long v237;
            long v243;
            long v245;
            long v249;
            long v253;
            long v257;
            long v264;
            long v269;
            long v270;
            long v272;
            long v277;
            long v278;
            long v280;
            long v284;
            long v287;
            int v288;
            int v289;
            int v299;
            long v312;
            long v317;
            long v319;
            long v320;
            long v322;
            int v329;
            long v332;
            long v333;
            long v335;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            int v359;
            int v361;
            long v363;
            int v364;
            long v366;
            int v367;
            long v369;
            int v370;
            long v372;
            int v373;
            int v375;
            int v379;
            long v380;
            int v381;
            long v382;
            int v383;
            long v384;
            int v385;
            long v386;
            int v387;
            long v388;
            int v389;
            long v390;
            int v391;
            long v392;
            int v393;
            long v394;
            int v402;
            int v409;
            int v412;
            long v421;
            long v430;
            long v431;
            long v432;
            long v433;
            long v436;
            long v437;
            long v438;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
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
            int v530;
            int v543;
            Object[] v544 = new Object[2];
            Object[] v546 = new Object[2];
            Object[] v548 = new Object[2];
            Object[] v550 = new Object[4];
            Object[] v552 = new Object[4];
            Object[] v554 = new Object[4];
            Object[] v555 = new Object[4];
            Object[] v556 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v430 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v430 == 0) {
            // goto LABEL_434;
        }
        v430 = v430.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Bu == 0) {
            // goto LABEL_4;
        }
        v430 = odd.Bu(v430);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        Sz.a = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v430 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v430 = new Object[(int)v430];
        if (v430 == 0) {
            // goto LABEL_4;
        }
        if (Sz.h == 0) {
            // goto LABEL_4;
        }
        Sz.h = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v430 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v430 = new String[(int)v430];
        if (v430 == 0) {
            // goto LABEL_4;
        }
        if (Sz.j == 0) {
            // goto LABEL_4;
        }
        Sz.j = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        Sz.a();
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
        v432.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_434;
        }
        super.<init>(v432);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.class == 0) {
            // goto LABEL_4;
        }
        if (Sz.d == 0) {
            // goto LABEL_4;
        }
        Sz.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Sz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Sz.a ^ 0x6EFE2B5411D;
        if (((int)(NativeSupport.raw(63169, v477))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v477 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v477);
            v30 = sub_46EF4360ED20(env, 63169, v49);
        }
        v430 = Cipher.getInstance(v30);
        v431 = (int)(((int)(v430 >>> 32)) >>> 32);
        v431 = 2;
        if (((int)(NativeSupport.raw(63170, v476))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v476 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v476);
            v35 = sub_46EF4360ED20(env, 63170, v52);
        }
        v432.m256i_i64[0] = v35;
        v432.m256i_i64[0] = SecretKeyFactory.getInstance(v432);
        v432.m256i_i32[2] = 8;
        v39 = new byte[8];
        v432.m256i_i64[1] = v39;
        if (v39 != 0) {
            v432.m256i_i64[2] = v39;
            v432.m256i_i32[6] = 0;
            v464 = HIBYTE(Sz.a);
            v460 = SHIBYTE(Sz.a);
            v433 = (int)(SHIBYTE(Sz.a));
            if ((v432.m256i_i32[6] >= v39.length) || (v432.m256i_i32[6] < 0)) {
                // label LABEL_422:
                // goto LABEL_435;
            }
            NativeSupport.setByteArrayRegion(v39, v432.m256i_u32[6], 1, v433);
            while (1) {
                v432.m256i_i64[2] = v432.m256i_i64[1];
                v432.m256i_i32[6] = 1;
                v433 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v432.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v432.m256i_i64[1].length;
                if ((v432.m256i_i32[6] >= v57) || (v432.m256i_i32[6] < 0)) {
                    // goto LABEL_422;
                }
                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                if (0 >= 0xFF) {
                    v543 = *v432.m256i_i8;
                    *v432.m256i_i8 = v543;
                } else {
                    v54 = 0 + 1;
                }
                v432.m256i_i32[4] = ++v44;
                v432.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v432.m256i_i64[2] = new DESKeySpec();
                    if (v432.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v432.m256i_u64[2]) = *(v432.m256i_u64[1]);
                    v432.m256i_i64[1] = v432.m256i_i64[3];
                    v432.m256i_i64[2] = v432.m256i_i64[3];
                    v432.m256i_i64[3] = v432.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v432.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v432.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v432.m256i_i64[0] == 0) {
                        break;
                    }
                    v432.m256i_i64[0] = v432.m256i_i64[0].generateSecret(v432.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v432.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v432.m256i_i64[2] = v64;
                    v432.m256i_i32[6] = 8;
                    v432.m256i_i64[3] = new byte[8];
                    if (v432.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v432.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v432.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v430 == 0) {
                        break;
                    }
                    v430.init(v431);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v430 = 4;
                    v69 = new long[4];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v430 = 0;
                    if (((int)(NativeSupport.raw(63173, v475))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v475 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v475);
                        v71 = sub_46EF4360ED20(env, 63173, v74);
                    }
                    v430 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v431 = 0;
                    v432.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v461 = v54;
                    v437 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v430 = v71.substring(v431);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(63174, v474))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v85 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v474 = v85.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v87 = NewGlobalRef(v474);
                        v84 = sub_46EF4360ED20(env, 63174, v87);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v430 != 0) {
                        v430 = v430.getBytes(v84);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v431 = 0;
                        v432.m256i_i64[0] = v430;
                        v432.m256i_i32[2] = 0;
                        if (v430 != 0) {
                            if ((v432.m256i_i32[2] < v430.length) && (v432.m256i_i32[2] >= 0)) {
                                v91 = GetPrimitiveArrayCritical(v430, 0);
                                v432.m256i_i32[0] = *(v91 + v432.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v430, v91, 2);
                                v432.m256i_i64[0] = ((long)v432.m256i_u32[0]) << 56;
                                v432.m256i_i64[1] = v430;
                                v432.m256i_i32[4] = 1;
                                if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                    v93 = GetPrimitiveArrayCritical(v430, 0);
                                    v432.m256i_i32[2] = *(v93 + v432.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v430, v93, 2);
                                    v432.m256i_i64[2] = 2;
                                    v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 48;
                                    v432.m256i_i64[1] = v430;
                                    if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                        v95 = GetPrimitiveArrayCritical(v430, 0);
                                        v432.m256i_i32[2] = *(v95 + v432.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v430, v95, 2);
                                        v432.m256i_i64[2] = 3;
                                        v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 40;
                                        v432.m256i_i64[1] = v430;
                                        if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                            v97 = GetPrimitiveArrayCritical(v430, 0);
                                            v432.m256i_i32[2] = *(v97 + v432.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v430, v97, 2);
                                            v432.m256i_i64[2] = 4;
                                            v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 32;
                                            v432.m256i_i64[1] = v430;
                                            if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                                v99 = GetPrimitiveArrayCritical(v430, 0);
                                                v432.m256i_i32[2] = *(v99 + v432.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v430, v99, 2);
                                                v432.m256i_i64[2] = 5;
                                                v432.m256i_i64[0] = (int)(v432.m256i_i32[2] << 24);
                                                v432.m256i_i64[1] = v430;
                                                if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                                    v101 = GetPrimitiveArrayCritical(v430, 0);
                                                    v432.m256i_i32[2] = *(v101 + v432.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v430, v101, 2);
                                                    v432.m256i_i64[2] = 6;
                                                    v432.m256i_i64[0] = v432.m256i_u8[8] << 16;
                                                    v432.m256i_i64[1] = v430;
                                                    if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                                        v103 = GetPrimitiveArrayCritical(v430, 0);
                                                        v432.m256i_i32[2] = *(v103 + v432.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v430, v103, 2);
                                                        v432.m256i_i64[2] = 7;
                                                        v432.m256i_i64[0] = (int)(v432.m256i_i16[4] << 8);
                                                        v432.m256i_i64[1] = v430;
                                                        if ((v432.m256i_i32[4] < v430.length) && (v432.m256i_i32[4] >= 0)) {
                                                            v105 = GetPrimitiveArrayCritical(v430, 0);
                                                            v432.m256i_i32[2] = *(v105 + v432.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v430, v105, 2);
                                                            v432.m256i_i64[0] = v432.m256i_u8[8];
                                                            v432.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v432.m256i_u64[1]) = *v432.m256i_i8;
                                                            v432.m256i_i64[0] = v432.m256i_i64[2];
                                                            v432.m256i_i32[2] = 8;
                                                            v107 = new byte[8];
                                                            v432.m256i_i64[1] = v107;
                                                            if (v107 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v108 = 0 + 1;
                                                            while (1) {
                                                                v463 = v430;
                                                                v438 = v461;
                                                                v432.m256i_i64[2] = v107;
                                                                v432.m256i_i32[6] = 0;
                                                                v433 = (int)(SHIBYTE(v432.m256i_u64[1]));
                                                                v119 = jni_558(env);
                                                                if (v432.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v107, v432.m256i_u32[6], 1, v433);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 1;
                                                                v433 = (int)(SBYTE6(v432.m256i_u64[1]));
                                                                v121 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 2;
                                                                v433 = (int)(SBYTE5(v432.m256i_u64[1]));
                                                                v123 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 3;
                                                                v125 = (int)(v432.m256i_u64[1] >>> 32);
                                                                v125 = SBYTE4(v432.m256i_u64[1]);
                                                                v126 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v126) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v125);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 4;
                                                                v128 = v432.m256i_u64[1] >> 24;
                                                                v128 = SBYTE3(v432.m256i_u64[1]);
                                                                v129 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v129) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v128);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 5;
                                                                v131 = v432.m256i_u64[1] >> 16;
                                                                v131 = SBYTE2(v432.m256i_u64[1]);
                                                                v132 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v132) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v131);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 6;
                                                                v134 = v432.m256i_u64[1] >> 8;
                                                                v134 = SBYTE1(v432.m256i_u64[1]);
                                                                v135 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v135) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v134);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 7;
                                                                v433 = (int)(((int)(v432.m256i_u64[1] >>> 32)) >>> 32);
                                                                v433 = (byte)v432.m256i_u64[1];
                                                                v137 = v432.m256i_i64[1].length;
                                                                if ((v432.m256i_i32[6] >= v137) || (v432.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                v432.m256i_i64[1] = v430;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v432.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v432.m256i_i64[1] = v432.m256i_i64[1].doFinal(v432.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v432.m256i_i32[4] = 0;
                                                                if (v432.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v141 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[4] >= v141) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[2] = *(v142 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v142, 2);
                                                                v432.m256i_i64[1] = ((long)v432.m256i_u32[2]) << 56;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v432.m256i_i32[6] = 1;
                                                                v143 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v144 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v144, 2);
                                                                v432.m256i_i64[3] = 2;
                                                                v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 48;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v145 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v146 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v146, 2);
                                                                v432.m256i_i64[3] = 3;
                                                                v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 40;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v147 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v148 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v148, 2);
                                                                v432.m256i_i64[3] = 4;
                                                                v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 32;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v149 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v150 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v150, 2);
                                                                v432.m256i_i64[3] = 5;
                                                                v432.m256i_i64[1] = (int)(v432.m256i_i32[4] << 24);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v151 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v152 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v152, 2);
                                                                v432.m256i_i64[3] = 6;
                                                                v432.m256i_i64[1] = v432.m256i_u8[16] << 16;
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v153 = v432.m256i_i64[1].length;
                                                                if (v432.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v432.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v154 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v154, 2);
                                                                v432.m256i_i64[3] = 7;
                                                                v432.m256i_i64[1] = (int)(v432.m256i_i16[8] << 8);
                                                                v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                v155 = v432.m256i_i64[1].length;
                                                                if ((v432.m256i_i32[6] >= v155) || (v432.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                v432.m256i_i32[4] = *(v156 + v432.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v156, 2);
                                                                v432.m256i_i64[3] = 255;
                                                                v432.m256i_i64[1] = v432.m256i_u8[16];
                                                                *(v432.m256i_u64[1]) = *v432.m256i_i8;
                                                                v432.m256i_i64[0] = v432.m256i_i64[2];
                                                                if (((int)v438) >= 0xFF) {
                                                                } else {
                                                                    v157 = v438 + 1;
                                                                }
                                                                v437 = v157;
                                                                if (v432.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_434;
                                                                    }
                                                                    if ((((int)v431) >= v69.length) || (((int)v431) < 0)) {
                                                                        // goto LABEL_422;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v431, 1, v432.m256i_i64[0]);
                                                                    v430 = v437;
                                                                    v431 = v463;
                                                                    if (v437 < ((int)v463)) {
                                                                        if (((int)v437) == 255) {
                                                                        } else {
                                                                            v54 = v437 + 1;
                                                                        }
                                                                        v431 = v437;
                                                                        v200 = v437 + 8;
                                                                        v432.m256i_i32[0] = v200;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(63175, v473))) != 0) {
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
                                                                        v473 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v473);
                                                                        v164 = sub_46EF4360ED20(env, 63175, v172);
                                                                    }
                                                                    v430 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v430 == 0) {
                                                                        // goto LABEL_434;
                                                                    }
                                                                    if ((((int)v164) >= v430.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_422;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v432.m256i_i64[0]);
                                                                    v430 = 0;
                                                                    v431 = v463;
                                                                    if (0 >= ((int)v463)) {
                                                                        Sz.b = v69;
                                                                        v206 = new ConcurrentHashMap();
                                                                        if (v206 != 0) {
                                                                            if (v206 == 0) {
                                                                                // goto LABEL_434;
                                                                            }
                                                                            super.<init>();
                                                                            Sz.c = v206;
                                                                            v430 = 11716;
                                                                            v432.m256i_i64[0] = 0x321A3908B57F1F30;
                                                                            v431 = Sz.a ^ 0x321A3FE757CA5E2D;
                                                                            if (((int)(NativeSupport.raw(63177, v466))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v212 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v212.findStatic();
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
                                                                                v228 = new Class[2];
                                                                                v228[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v228[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v235 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v237 = new Object[3];
                                                                                v237[0] = v212;
                                                                                v237[1] = "a";
                                                                                v237[2] = v235;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v466 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v466 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = NewGlobalRef(v466);
                                                                                v466 = sub_46EF4360ED20(env, 63177, v243);
                                                                            }
                                                                            v245 = new Object[2];
                                                                            v249 = Integer.valueOf();
                                                                            v245[0] = v249;
                                                                            v253 = Long.valueOf();
                                                                            v245[1] = v253;
                                                                            v257 = InternalUtil.invokeSpread();
                                                                            v430 = v257.intValue();
                                                                            Sz.H = (int)v430;
                                                                            v264 = new HashMap();
                                                                            if (v264 != 0) {
                                                                                v432.m256i_i32[0] = 13;
                                                                                if (v264 == 0) {
                                                                                    // goto LABEL_434;
                                                                                }
                                                                                super.<init>(v432);
                                                                                Sz.g = v264;
                                                                                if (((int)(NativeSupport.raw(63179, v471))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v270 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v471 = v270.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v272 = NewGlobalRef(v471);
                                                                                    v269 = sub_46EF4360ED20(env, 63179, v272);
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v430 = Cipher.getInstance(v269);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = (int)(((int)(v430 >>> 32)) >>> 32);
                                                                                v431 = 2;
                                                                                if (((int)(NativeSupport.raw(63180, v470))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    v278 = NativeSupport.newString(&4522052);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v470 = v278.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v280 = NewGlobalRef(v470);
                                                                                    v277 = sub_46EF4360ED20(env, 63180, v280);
                                                                                }
                                                                                v432.m256i_i64[0] = v277;
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432.m256i_i64[0] = SecretKeyFactory.getInstance(v432);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432.m256i_i32[2] = 8;
                                                                                v284 = new byte[8];
                                                                                v432.m256i_i64[1] = v284;
                                                                                if (v284 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432.m256i_i64[2] = v284;
                                                                                v432.m256i_i32[6] = 0;
                                                                                v433 = __PAIR64__((int)(v464 >>> 32), v460);
                                                                                if ((v432.m256i_i32[6] >= v284.length) || (v432.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_422;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v284, v432.m256i_u32[6], 1, v433);
                                                                                while (1) {
                                                                                    v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                    v437 = 1;
                                                                                    v432.m256i_i32[6] = 1;
                                                                                    v433 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                                    if (v432.m256i_i64[1] == 0) {
                                                                                        // goto LABEL_434;
                                                                                    }
                                                                                    v299 = v432.m256i_i64[1].length;
                                                                                    if ((v432.m256i_i32[6] >= v299) || (v432.m256i_i32[6] < 0)) {
                                                                                        // goto LABEL_422;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                                    if (v437 >= 0xFF) {
                                                                                        v530 = *v432.m256i_i8;
                                                                                        *v432.m256i_i8 = v530;
                                                                                    } else {
                                                                                        ++v289;
                                                                                    }
                                                                                    v288 = v437 + 1;
                                                                                    v432.m256i_i32[4] = v437 + 1;
                                                                                    v432.m256i_i32[6] = 8;
                                                                                    v287 = 8 + 8;
                                                                                    v436 = 0;
                                                                                    if (v287 == 64) {
                                                                                        v432.m256i_i64[2] = new DESKeySpec();
                                                                                        if (v432.m256i_i64[2] != 0) {
                                                                                            *(v432.m256i_u64[2]) = *(v432.m256i_u64[1]);
                                                                                            v432.m256i_i64[1] = v432.m256i_i64[3];
                                                                                            v432.m256i_i64[2] = v432.m256i_i64[3];
                                                                                            v432.m256i_i64[3] = v432.m256i_i64[2];
                                                                                            if (v432.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_434;
                                                                                            }
                                                                                            super.<init>(v432.m256i_u64[3]);
                                                                                            if (v432.m256i_i64[0] == 0) {
                                                                                                // goto LABEL_434;
                                                                                            }
                                                                                            v432.m256i_i64[0] = v432.m256i_i64[0].generateSecret(v432.m256i_u64[1]);
                                                                                            v312 = new IvParameterSpec();
                                                                                            v432.m256i_i64[1] = v312;
                                                                                            if (v312 != 0) {
                                                                                                v432.m256i_i64[2] = v312;
                                                                                                v432.m256i_i32[6] = 8;
                                                                                                v432.m256i_i64[3] = new byte[8];
                                                                                                if (v432.m256i_i64[3] != 0) {
                                                                                                    if (v432.m256i_i64[2] == 0) {
                                                                                                        // goto LABEL_434;
                                                                                                    }
                                                                                                    super.<init>(v432.m256i_u64[3]);
                                                                                                    if (v430 == 0) {
                                                                                                        // goto LABEL_434;
                                                                                                    }
                                                                                                    v430.init(v431);
                                                                                                    v430 = 2;
                                                                                                    v317 = new long[2];
                                                                                                    if (v317 != 0) {
                                                                                                        v430 = 0;
                                                                                                        if (((int)(NativeSupport.raw(63181, v469))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v320 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v469 = v320.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v322 = NewGlobalRef(v469);
                                                                                                            v319 = sub_46EF4360ED20(env, 63181, v322);
                                                                                                        }
                                                                                                        v430 = sub_46EF4360F510(env, v319);
                                                                                                        v467 = v430;
                                                                                                        v431 = 0;
                                                                                                        v432.m256i_i32[0] = 8;
                                                                                                        while (1) {
                                                                                                            v462 = 0;
                                                                                                            v463 = v436;
                                                                                                            v464 = 8;
                                                                                                            if (self.substring == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v319 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v430 = v319.substring(v431);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(63182, v468))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v333 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v468 = v333.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v335 = NewGlobalRef(v468);
                                                                                                                v332 = sub_46EF4360ED20(env, 63182, v335);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v430 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v430 = v430.getBytes(v332);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v431 = v462;
                                                                                                            v432.m256i_i64[0] = v430;
                                                                                                            v432.m256i_i32[2] = 0;
                                                                                                            if (v430 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[2] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v339 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[0] = *(v339 + v432.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v339, 2);
                                                                                                            v432.m256i_i64[0] = ((long)v432.m256i_u32[0]) << 56;
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            v432.m256i_i32[4] = 1;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v341 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v341 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v341, 2);
                                                                                                            v432.m256i_i64[2] = 2;
                                                                                                            v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 48;
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v343 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v343 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v343, 2);
                                                                                                            v432.m256i_i64[2] = 3;
                                                                                                            v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 40;
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v345 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v345 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v345, 2);
                                                                                                            v432.m256i_i64[2] = 4;
                                                                                                            v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 32;
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v347 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v347 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v347, 2);
                                                                                                            v432.m256i_i64[2] = 5;
                                                                                                            v432.m256i_i64[0] = (int)(v432.m256i_i32[2] << 24);
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v349 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v349 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v349, 2);
                                                                                                            v432.m256i_i64[2] = 6;
                                                                                                            v432.m256i_i64[0] = v432.m256i_u8[8] << 16;
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if (v432.m256i_i32[4] >= v430.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v351 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v351 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v351, 2);
                                                                                                            v432.m256i_i64[2] = 7;
                                                                                                            v432.m256i_i64[0] = (int)(v432.m256i_i16[4] << 8);
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            if ((v432.m256i_i32[4] >= v430.length) || (v432.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v353 = GetPrimitiveArrayCritical(v430, 0);
                                                                                                            v432.m256i_i32[2] = *(v353 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v430, v353, 2);
                                                                                                            v432.m256i_i64[0] = v432.m256i_u8[8];
                                                                                                            v432.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                            *(v432.m256i_u64[1]) = *v432.m256i_i8;
                                                                                                            v432.m256i_i64[0] = v432.m256i_i64[2];
                                                                                                            v432.m256i_i32[2] = 8;
                                                                                                            v355 = new byte[8];
                                                                                                            v432.m256i_i64[1] = v355;
                                                                                                            if (v355 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v432.m256i_i64[2] = v355;
                                                                                                            v432.m256i_i32[6] = 0;
                                                                                                            v433 = (int)(SHIBYTE(v432.m256i_u64[1]));
                                                                                                            if (v432.m256i_i32[6] >= v355.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v355, v432.m256i_u32[6], 1, v433);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 1;
                                                                                                            v433 = (int)(SBYTE6(v432.m256i_u64[1]));
                                                                                                            v359 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v359) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 2;
                                                                                                            v433 = (int)(SBYTE5(v432.m256i_u64[1]));
                                                                                                            v361 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v361) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 3;
                                                                                                            v363 = (int)(v432.m256i_u64[1] >>> 32);
                                                                                                            v363 = SBYTE4(v432.m256i_u64[1]);
                                                                                                            v364 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v364) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v363);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 4;
                                                                                                            v366 = v432.m256i_u64[1] >> 24;
                                                                                                            v366 = SBYTE3(v432.m256i_u64[1]);
                                                                                                            v367 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v367) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v366);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 5;
                                                                                                            v369 = v432.m256i_u64[1] >> 16;
                                                                                                            v369 = SBYTE2(v432.m256i_u64[1]);
                                                                                                            v370 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v370) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v369);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 6;
                                                                                                            v372 = v432.m256i_u64[1] >> 8;
                                                                                                            v372 = SBYTE1(v432.m256i_u64[1]);
                                                                                                            v373 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v373) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v372);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 7;
                                                                                                            v433 = (int)(((int)(v432.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                            v433 = (byte)v432.m256i_u64[1];
                                                                                                            v375 = v432.m256i_i64[1].length;
                                                                                                            if ((v432.m256i_i32[6] >= v375) || (v432.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v432.m256i_i64[1], v432.m256i_u32[6], 1, v433);
                                                                                                            v432.m256i_i64[1] = v430;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v432.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v432.m256i_i64[1] = v432.m256i_i64[1].doFinal(v432.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v432.m256i_i32[4] = 0;
                                                                                                            if (v432.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v379 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[4] >= v379) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v380 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[2] = *(v380 + v432.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v380, 2);
                                                                                                            v432.m256i_i64[1] = ((long)v432.m256i_u32[2]) << 56;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v432.m256i_i32[6] = 1;
                                                                                                            v381 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v381) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v382 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v382 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v382, 2);
                                                                                                            v432.m256i_i64[3] = 2;
                                                                                                            v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 48;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v383 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v383) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v384 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v384 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v384, 2);
                                                                                                            v432.m256i_i64[3] = 3;
                                                                                                            v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 40;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v385 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v385) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v386 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v386 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v386, 2);
                                                                                                            v432.m256i_i64[3] = 4;
                                                                                                            v432.m256i_i64[1] = ((long)v432.m256i_u8[16]) << 32;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v387 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v387) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v388 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v388 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v388, 2);
                                                                                                            v432.m256i_i64[3] = 5;
                                                                                                            v432.m256i_i64[1] = (int)(v432.m256i_i32[4] << 24);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v389 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v389) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v390 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v390 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v390, 2);
                                                                                                            v432.m256i_i64[3] = 6;
                                                                                                            v432.m256i_i64[1] = v432.m256i_u8[16] << 16;
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v391 = v432.m256i_i64[1].length;
                                                                                                            if (v432.m256i_i32[6] >= v391) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v432.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v392 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v392 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v392, 2);
                                                                                                            v432.m256i_i64[3] = 7;
                                                                                                            v432.m256i_i64[1] = (int)(v432.m256i_i16[8] << 8);
                                                                                                            v432.m256i_i64[2] = v432.m256i_i64[1];
                                                                                                            v393 = v432.m256i_i64[1].length;
                                                                                                            if ((v432.m256i_i32[6] >= v393) || (v432.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v394 = GetPrimitiveArrayCritical(v432.m256i_i64[1], 0);
                                                                                                            v432.m256i_i32[4] = *(v394 + v432.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v432.m256i_i64[1], v394, 2);
                                                                                                            v432.m256i_i64[3] = 255;
                                                                                                            v432.m256i_i64[1] = v432.m256i_u8[16];
                                                                                                            *(v432.m256i_u64[1]) = *v432.m256i_i8;
                                                                                                            v432.m256i_i64[0] = v432.m256i_i64[2];
                                                                                                            if (((int)v463) < 0xFF) {
                                                                                                                v402 = v463 + 1;
        }
                                                                                                            if (v317 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            if ((((int)v431) >= v317.length) || (((int)v431) < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v317, (int)v431, 1, v432.m256i_i64[0]);
                                                                                                            v430 = v464;
                                                                                                            v431 = v467;
                                                                                                            if (((int)v464) >= ((int)v467)) {
                                                                                                                Sz.e = v317;
                                                                                                                v421 = new ConcurrentHashMap();
                                                                                                                if (v421 != 0) {
                                                                                                                    if (v421 == 0) {
                                                                                                                        // goto LABEL_434;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    Sz.f = v421;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (0 == 255) {
                                                                                                            } else {
                                                                                                                v409 = 0 + 1;
                                                                                                            }
                                                                                                            v431 = v464;
                                                                                                            v412 = v464 + 8;
                                                                                                            v432.m256i_i32[0] = v464 + 8;
                                                                                                            v329 = v462 + 1;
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
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v71) == 255) {
                                                                    } else {
                                                                        v169 = v71 + 1;
                                                                    }
                                                                }
                                                                v438 = v169;
                                                                v431 = 0;
                                                                v432.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v432.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v430 = v432.m256i_i64[1].substring(v431);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(63176, v472))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v472 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v472);
                                                                    v176 = sub_46EF4360ED20(env, 63176, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v430 == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v430 = v430.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v431 = v108;
                                                                v432.m256i_i64[0] = v430;
                                                                v432.m256i_i32[2] = 0;
                                                                if (v430 == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                if (v432.m256i_i32[2] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[2] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[0] = *(v182 + v432.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v430, v182, 2);
                                                                v432.m256i_i64[0] = ((long)v432.m256i_u32[0]) << 56;
                                                                v432.m256i_i64[1] = v430;
                                                                v432.m256i_i32[4] = 1;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v184 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v184, 2);
                                                                v432.m256i_i64[2] = 2;
                                                                v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 48;
                                                                v432.m256i_i64[1] = v430;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v186 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v186, 2);
                                                                v432.m256i_i64[2] = 3;
                                                                v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 40;
                                                                v432.m256i_i64[1] = v430;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v188 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v188, 2);
                                                                v432.m256i_i64[2] = 4;
                                                                v432.m256i_i64[0] = ((long)v432.m256i_u8[8]) << 32;
                                                                v432.m256i_i64[1] = v430;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v190 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v190, 2);
                                                                v432.m256i_i64[2] = 5;
                                                                v432.m256i_i64[0] = (int)(v432.m256i_i32[2] << 24);
                                                                v432.m256i_i64[1] = v430;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v192 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v192, 2);
                                                                v432.m256i_i64[2] = 6;
                                                                v432.m256i_i64[0] = v432.m256i_u8[8] << 16;
                                                                v432.m256i_i64[1] = v430;
                                                                if (v432.m256i_i32[4] >= v430.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v432.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v194 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v194, 2);
                                                                v432.m256i_i64[2] = 7;
                                                                v432.m256i_i64[0] = (int)(v432.m256i_i16[4] << 8);
                                                                v432.m256i_i64[1] = v430;
                                                                if ((v432.m256i_i32[4] >= v430.length) || (v432.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v430, 0);
                                                                v432.m256i_i32[2] = *(v196 + v432.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v430, v196, 2);
                                                                *v432.m256i_i8 = v432.m256i_u8[8] | ((int)v432.m256i_u64[0]);
                                                                *(v432.m256i_u64[1]) = *v432.m256i_i8;
                                                                v432.m256i_i64[0] = v432.m256i_i64[2];
                                                                v432.m256i_i32[2] = 8;
                                                                v432.m256i_i64[1] = new byte[8];
                                                                v108 = v108 + 1;
                                                                if (v432.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_422;
                        }
                    }
                    break;
                }
            }
            // label LABEL_434:
            // label LABEL_435:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
